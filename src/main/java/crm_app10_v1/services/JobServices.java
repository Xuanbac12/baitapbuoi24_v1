package crm_app10_v1.services;

import java.util.List;

import crm_app10_v1.repository.JobRepository;
import entity.Job;

public class JobServices {
      private JobRepository jobRepository = new JobRepository();
      
      public List<Job> getAll(){
    	  return jobRepository.findAll();
      }
}
