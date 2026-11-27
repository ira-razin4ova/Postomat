package org.example.project.postomat;

public interface CallCounter {
    void release();
    void populate();
    int getCountFreeCall();
    Cell getFreCell();
}
