package Abhirat_02.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import Abhirat_02.Entity.Contact;

public interface ContactRepo extends JpaRepository<Contact,Integer>
{

}
