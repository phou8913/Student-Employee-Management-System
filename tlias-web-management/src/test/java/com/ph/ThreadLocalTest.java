package com.ph;

public class ThreadLocalTest {
    private static ThreadLocal<String> local =new ThreadLocal<>();

    public static void main(String[] args) {
        local.set("Main Message");

        //Create a thread
        new Thread(new Runnable() {
            @Override
            public void run() {
                local.set("Sub Message");
                System.out.println(Thread.currentThread().getName()+": "+local.get());
            }
        }).start();



        System.out.println(Thread.currentThread().getName()+": "+local.get());

        local.remove();
        System.out.println(Thread.currentThread().getName()+": "+local.get());
    }
}
