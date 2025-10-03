
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;


public class Main {
    
    public static void main(String[] args){
        
        
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("alunos");
        
        EntityManager em = factory.createEntityManager();
        
        Aluno aluno = new Aluno();
        aluno.setNomeCompleto("João Silva");
        aluno.setMatricula(202511020);
        aluno.setCurso("Sistemas Internet");
        aluno.setPeriodo("2025/2");
        aluno.setDataNascimento(parseData("09/09/2000"));
        
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(aluno);
        
       
        tx.commit();
        em.close();
        factory.close();
 
    }
       
    
        private static Calendar parseData(String data){
            
            try{
                
                Date date = new SimpleDateFormat("dd/MM/yyyy").parse(data);
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);
                return calendar;
            }catch (ParseException ex){
                throw new IllegalArgumentException("Formato de data inválido: " + data, ex);

                
              }
            }
        }
    
    

