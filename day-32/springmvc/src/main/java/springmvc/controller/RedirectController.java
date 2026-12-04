package springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class RedirectController {
	@RequestMapping("/one")
	public RedirectView one()
	{
		RedirectView redirectView=new RedirectView();
		
		System.out.println("this is One");
		redirectView.setUrl("http://google.com");
		
		return redirectView;
	}
	@RequestMapping("/two")
	public String two()
	{
		System.out.println("This is Two");
		return "";
	}
	

}
