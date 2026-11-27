package org.example.project.postomat;

import org.junit.jupiter.api.Test;
import org.example.project.Package;
import static org.junit.jupiter.api.Assertions.*;

public class PostomatImpTest {

    @Test
    void when_deposit_then_success() {
        PostomatImp postomat = PostomatImp.cratePostomat();
        Package expectedPackage = new Package();
        int code = postomat.deposit(expectedPackage);
        Package actualPackage = postomat.retrieve(code);
        assertEquals(expectedPackage, actualPackage);
    }

    @Test
    void when_retrieve_then_success() {
        PostomatImp postomat = PostomatImp.cratePostomat();
        Package expectedPackage = new Package();
        int code = postomat.deposit(expectedPackage);
        Package actual = postomat.retrieve(code);
        assertSame(expectedPackage, actual);

    }
}