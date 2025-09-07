/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tv_seriesapp;

import java.lang.reflect.Field;
import java.util.ArrayList;

/**
 *
 * @author Mintirho
 */
public class Testhelper {
 
    @SuppressWarnings("unchecked")
    public static void addSeriesDirect(SeriesModel s) {
        try {
            Field field = Series.class.getDeclaredField("seriesList");
            field.setAccessible(true);
            ArrayList<SeriesModel> list = (ArrayList<SeriesModel>) field.get(null);
            list.add(s);
        } catch (Exception e) {
            throw new RuntimeException("Failed to add series directly", e);
        }
    }
}
 

