package com.listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.annotations.ITestAnnotation;
import org.testng.internal.annotations.IAnnotationTransformer;

import com.utilities.DataProviderUtil;

public class AnnotationTransformer implements IAnnotationTransformer {

	public void transform( ITestAnnotation annotation, Class testClass,Constructor testConstructor,Method testMethod,
			Class<?> occurringClazz)
	{
		annotation.setDataProvider("getDataDetails");
		annotation.setDataProviderClass(DataProviderUtil.class);
		annotation.setRetryAnalyzer(RetryListener.class);
	}
}
