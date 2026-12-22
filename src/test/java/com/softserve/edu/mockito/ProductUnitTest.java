package com.softserve.edu.mockito;

import com.softserve.edu.dao.IProductDao;
import com.softserve.edu.dao.ProductDao;
import com.softserve.edu.service.ProductService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedConstruction;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

//@ExtendWith(MockitoExtension.class)
public class ProductUnitTest { // extends PowerMockTestCase {

    @Test
    public void checkMockito() throws Exception {
        IProductDao productDao = Mockito.mock(IProductDao.class); // interface
        //IProductDao productDao = Mockito.mock(ProductDao.class); // class
        Mockito.when(productDao.getIPAddress()).thenReturn(".123");
        ProductService productService = new ProductService(productDao);
        //
        String actual;
        String expected;
        //
        expected = "123";
        actual = productService.getLastDigits();
        //
        Assertions.assertEquals(expected, actual, "LastDigits ERROR");
    }

    @Test
    public void checkSpy() throws Exception {
        IProductDao productDao = Mockito.spy(new ProductDao());
        //Mockito.when(productDao.getIPAddress()).thenReturn(".123");
        Mockito.doReturn(".123").when(productDao).getIPAddress();
        Mockito.doCallRealMethod().when(productDao).getIPAddress("");
        ProductService productService = new ProductService(productDao);
        //
        String actual;
        String expected;
        //
        expected = "123";
        actual = productService.getLastDigits();
        //
        Assertions.assertEquals(expected, actual, "LastDigits ERROR");
        //
        expected = "181";
        actual = productService.getLastDigits("");
        //
        Assertions.assertEquals(expected, actual, "LastDigits ERROR");
    }

    @Test
    public void checkConstructor() throws Exception {
        // ProductDao productDao = PowerMockito.mock(ProductDao.class);
        // PowerMockito.when(productDao.getIPAddress()).thenReturn(".123");
        //
        //PowerMockito.whenNew(ProductDao.class).withNoArguments().thenReturn(productDao);
        //
        //MockedConstruction<ProductDao> productDaoMock = Mockito.mockConstruction(ProductDao.class);
        //
        MockedConstruction<ProductDao> productServiceMock = Mockito.mockConstruction(ProductDao.class,
                (mock, context)-> {
                    Mockito.when(mock.getIPAddress()).thenReturn(".123");
                }
        );
        ProductService productService = new ProductService();
        //
        String actual;
        String expected;
        //
        expected = "123";
        actual = productService.getLastDigits();
        //
        Assertions.assertEquals(expected, actual, "LastDigits ERROR");
    }

}