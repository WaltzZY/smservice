//package com.inspur.dsp.direct.customfilter;
//
//import com.alibaba.fastjson.JSONObject;
//import com.inspur.dsp.direct.constant.HttpStatus;
//import com.inspur.dsp.direct.domain.Resp;
//import com.inspur.dsp.direct.enums.RespCode;
//import org.springframework.stereotype.Component;
//
//import javax.servlet.Filter;
//import javax.servlet.FilterChain;
//import javax.servlet.FilterConfig;
//import javax.servlet.ServletException;
//import javax.servlet.ServletRequest;
//import javax.servlet.ServletResponse;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//import java.io.IOException;
//import java.util.Objects;
//
//@Component
//public class UserInfoFilter implements Filter {
//
//   @Override
//   public void init(FilterConfig filterConfig) throws ServletException {
//       Filter.super.init(filterConfig);
//   }
//
//   @Override
//   public void destroy() {
//       Filter.super.destroy();
//   }
//
//   @Override
//   public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
//       chain.doFilter(request, response); // 直接放行
//   }
//}
