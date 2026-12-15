package com.harsgaur.learn_spring_aop.aopexample.data;

import org.springframework.stereotype.Repository;

import com.harsgaur.learn_spring_aop.aopexample.annotations.TrackTime;

/**
 * DataService2
 */
@Repository
public class DataService2 {

    @TrackTime
    public int[] retrieveData(){
        try {
            Thread.sleep(30);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return new int[] {111, 222, 333, 444, 555};
    }
}
