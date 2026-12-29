package com.hr.Servlet;


import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.hr.dao.EASYBUY_PRODUCTDao;
import com.hr.dao.ESDao;
import com.hr.entity.EASYBUY_PRODUCT;
import com.hr.entity.EASYBUY_USER;
import com.hr.entity.eb_shop;

public class ShopAdd2Servlet extends HttpServlet {
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
//		  es_id           NUMBER primary key not null,--id
//		  es_ep_file_name NVARCHAR2(30),--图片名称
//		  es_ep_name      NVARCHAR2(30),--商品名
//		  es_ep_price     NUMBER,--商品单价
//		  es_eod_quantity NUMBER,--购买数量
//		  es_ep_stock     NUMBER,--商品库存
//		  es_ep_id        NUMBER,--商品id
//		  es_EU_USER_ID   NVARCHAR2(30),--用户id
//		  es_valid	  NUMBER --是否结账，1未结账，2已结账
		EASYBUY_PRODUCT p = null;
		String pid = req.getParameter("id");
		String count = req.getParameter("count");
		if(pid!=null){
			p = EASYBUY_PRODUCTDao.selectById(Integer.parseInt(pid));
		}
		resp.setContentType("text/html;charset=utf-8");
		PrintWriter out = resp.getWriter();
		HttpSession session = req.getSession();
		EASYBUY_USER user=(EASYBUY_USER)session.getAttribute("name");
		
		if(user!=null){
			System.out.println("登录好了,加购");
			//当前用户id
			String id=(String)user.getEU_USER_ID();
			
			//当前用户购物车
			ArrayList<eb_shop> list=ESDao.getShop(id);
			
			int valid = 1;
			eb_shop sp = new eb_shop(0, p.getEP_FILE_NAME(), p.getEP_NAME(), p.getEP_PRICE(), Integer.parseInt(count), p.getEP_STOCK(), p.getEP_ID(), id, valid);
			int epid=p.getEP_ID();
			Boolean  flag = false;
			for (eb_shop eb_shop : list) {
				//获取商品id
				Integer   es_ep_id = eb_shop.getEs_ep_id();
				if(es_ep_id.equals(p.getEP_ID())) {
					System.out.println("已有改商品");
					
					sp.setEs_ep_id(es_ep_id);
					/*当前购物车已经有该商品  
					查询已有商品数量+count会不会大于库存，大于库存则设置改商品在购物车数量为库存数，
					不大于库存数，就当前商品购物车数量+count*/
					Integer  total = eb_shop.getEs_eod_quantity()+Integer.parseInt(count);
					if(total > eb_shop.getEs_ep_stock()) {
						sp.setEs_eod_quantity(eb_shop.getEs_ep_stock());
					}else {
						
						sp.setEs_eod_quantity(total);
					}
					//修改购买数量
					int i=ESDao.updateQuantity(sp);
					flag = true;
				}
			}
			
			if(!flag) {
				//新增一行数据
				System.out.println("添加新商品");
				ESDao.insert(sp);
			}
			ArrayList<eb_shop> list2=ESDao.getShop(id);
			req.setAttribute("shoplist",list2);

			resp.sendRedirect("selectProductView?id="+epid);
			//req.getRequestDispatcher("shopping.jsp").forward(req, resp);
		}else{
			out.print("<script>");
			out.print("alert('请先登录');");
			out.print("location.href='login.jsp';");
			out.print("</script>");
			out.close();
			return;
		}
	}
}
