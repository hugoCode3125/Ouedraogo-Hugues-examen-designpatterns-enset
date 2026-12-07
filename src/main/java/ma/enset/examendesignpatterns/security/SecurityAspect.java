package ma.enset.examendesignpatterns.security;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(2)
public class SecurityAspect {

    @Around("@annotation(ma.enset.examendesignpatterns.security.RequiresRole)")
    public Object verifierRole(ProceedingJoinPoint joinPoint) throws Throwable {

        RequiresRole annotation = ((MethodSignature) joinPoint.getSignature())
                .getMethod()
                .getAnnotation(RequiresRole.class);

        String roleRequis = annotation.value();
        String roleActuel = UserContext.getRole();

        if (!roleRequis.equals(roleActuel)) {
            throw new SecurityException("Accès refusé. Rôle requis : " + roleRequis);
        }

        return joinPoint.proceed();
    }
}