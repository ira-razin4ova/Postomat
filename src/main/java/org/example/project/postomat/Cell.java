package org.example.project.postomat;

import org.example.project.Package;

import java.util.ArrayList;
import java.util.List;

public class Cell {

    private static int ID = 1;
    private int id;
    private Package pak;

    private Cell (){
        this.id = ID++;
    }

    static  List<Cell> createCell (int countCell) {
        List<Cell> listCell = new ArrayList<>();
        for (int i = 0; i < countCell ; i++) {
            Cell cell = new Cell();
            listCell.add(cell);
        }
        return listCell;
    }

    void putPackage (Package pak){
        this.pak = pak;
    }

    Package extractPackage() {
        Package p = this.pak;
        this.pak = null;
        return p;
    }

    boolean isFree () {
        return pak == null;
    }
}
