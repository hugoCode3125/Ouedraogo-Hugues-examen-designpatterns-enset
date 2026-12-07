package ma.enset.examendesignpatterns.aspect;

package ma.enset.expedition.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

    @Around("execution(public * ma.enset.expedition.service..*(..))")
    public Object journaliser(ProceedingJoinPoint joinPoint)
            throws Throwable {

        String methode = joinPoint.getSignature().toShortString();

        try {

            Object resultat = joinPoint.proceed();

            System.out.println(
                    "[LOG] Méthode : " + methode + " | Issue : SUCCES"
            );

            return resultat;

        } catch (Throwable exception) {

            System.out.println(
                    "[LOG] Méthode : " + methode
                            + " | Issue : EXCEPTION | "
                            + exception.getMessage()
            );

            throw exception;
        }
    }
}