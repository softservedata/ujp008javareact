package com.softserve.edu.check;

import com.softserve.edu.dao.IProductDao;
import com.softserve.edu.dao.ProductDao;
import com.softserve.edu.service.PrivateService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class PrivateServiceTest {

    @Test
    public void checkLastText() {
        PrivateService privateService = new PrivateService();
        //
        String actual;
        String expected;
        //
        expected = PrivateService.EXPECTED_DATA;
        actual = privateService.getLastText();
        System.out.println("actual = " + actual);
        //
        Assertions.assertEquals(expected, actual, "LastText ERROR");
    }

    @Test
    public void checkReflectLastText() throws Exception {
        PrivateService privateService = new PrivateService();
        //
        //Class<?> clazz = privateService.getClass();
        //Class<?> clazz = Class.forName("com.softserve.edu.service.PrivateService");
        //
        Class<?> clazz = PrivateService.class;
        Class<?>[] paramTypes = new Class[] { String.class };
        Method method = clazz.getDeclaredMethod("getLastText", paramTypes);
        method.setAccessible(true);
        //
        Object[] params = new Object[] { new String(PrivateService.INPUT_DATA) };
        //
        String actual;
        String expected;
        //
        expected = PrivateService.EXPECTED_DATA;
        actual = (String) method.invoke(privateService, params);
        System.out.println("actual = " + actual);
        //
        Assertions.assertEquals(expected, actual, "LastText ERROR");
    }

    //@Test
    public void checkSpyLastText() throws Exception {
        PrivateService privateService = Mockito.spy(new PrivateService());
        //PowerMockito.verifyPrivate(classUnderTest, times(2)).invoke("methodToMock", "parameter1");
        //Mockito.doCallRealMethod().when(privateService).getLastText("");
        //
        String actual;
        String expected;
        //
        expected = PrivateService.EXPECTED_DATA;
        actual = PrivateService.EXPECTED_DATA;
        System.out.println("actual = " + actual);
        //
        Assertions.assertEquals(expected, actual, "LastText ERROR");
    }

}
