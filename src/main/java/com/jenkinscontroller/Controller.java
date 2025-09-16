package com.jenkinscontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

public class Controller {
	@RestController
	public class devopsController {
		@GetMapping(value="/getname")
		public String getName() {
			return "satheesh";
		}

	}

}
