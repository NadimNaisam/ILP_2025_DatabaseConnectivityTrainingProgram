package com.training.utility;

import com.training.service.TrainingProgramService;
import com.training.service.TrainingProgramServiceImpl;

public class TrainingUtility {
    public static void main(String[] args) {
    	TrainingProgramService service = new TrainingProgramServiceImpl();
        service.showAll();
    }
}
