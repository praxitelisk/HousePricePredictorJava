package com.example.demo;

import weka.core.converters.CSVLoader;
import weka.core.Instances;
import weka.classifiers.trees.REPTree;

import java.io.InputStream;

public class HousingModel {

    private REPTree tree;
    private Instances dataStructure;

    public void trainModel() {
        try {
            // Load CSV from resources
            InputStream is = getClass().getResourceAsStream("/Housing.csv");
            CSVLoader loader = new CSVLoader();
            loader.setSource(is);

            Instances data = loader.getDataSet();

            // Print column names
            System.out.println("\nColumns:");
            for (int i = 0; i < data.numAttributes(); i++) {
                System.out.print(data.attribute(i).name() + " ");
            }
            System.out.println("\n");

            // Print all rows
            System.out.println("CSV Data:");
            for (int i = 0; i < data.numInstances(); i++) {

                for (int j = 0; j < data.numAttributes(); j++) {
                    System.out.print(data.instance(i).value(j) + " ");
                }

                System.out.println();
            }


            // Set the first column as target (price)
            data.setClassIndex(0);

            tree = new REPTree(); // Decision tree regressor
            tree.buildClassifier(data);

            // Store data structure for creating new instances
            dataStructure = new Instances(data, 0);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public double predict(double area, double bedrooms, double bathrooms, double stories) {
        try {
            // Create a new instance
            double[] vals = new double[]{
                    0,
                    area,
                    bedrooms,
                    bathrooms,
                    stories,

            };

            weka.core.DenseInstance instance = new weka.core.DenseInstance(1.0, vals);
            instance.setDataset(dataStructure);

            return tree.classifyInstance(instance);

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
}