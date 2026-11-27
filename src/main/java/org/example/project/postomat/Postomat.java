package org.example.project.postomat;

import org.example.project.Package;

public interface Postomat {

    int deposit (org.example.project.Package pak);

    Package retrieve(int code);


}
