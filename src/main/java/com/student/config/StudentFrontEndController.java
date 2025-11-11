package com.student.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class StudentFrontEndController extends AbstractAnnotationConfigDispatcherServletInitializer {

	@Override
	protected Class<?>[] getRootConfigClasses() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		// TODO Auto-generated method stub
		Class [] configurationclasses= {StudentConfig.class};
		return configurationclasses;
	}

	@Override
	protected String[] getServletMappings() {
		// TODO Auto-generated method stub
		String [] mapping= {"/"};
		return mapping;
	}
}
