package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ByFunctionOrdering;
import com.google.common.collect.CompoundOrdering;
import com.google.common.collect.NaturalOrdering;
import java.lang.ref.Reference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: X.4mS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC100424mS {
    public static final AbstractC40221pF A00;
    public static final AbstractC40221pF A01;

    static {
        NaturalOrdering naturalOrdering = NaturalOrdering.A02;
        AbstractC40221pF abstractC40221pFA03 = new CompoundOrdering(new ByFunctionOrdering(new C187488rs(14), naturalOrdering), new ByFunctionOrdering(new C187488rs(15), naturalOrdering)).A03();
        A01 = abstractC40221pFA03;
        A00 = new ByFunctionOrdering(new C187488rs(16), abstractC40221pFA03);
    }

    public static Exception A00(Class exceptionClass, Throwable cause) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        List listAsList = Arrays.asList(exceptionClass.getConstructors());
        AbstractC40221pF abstractC40221pF = A00;
        Object[] objArrA0D = AbstractC53412Zr.A0D(listAsList);
        Arrays.sort(objArrA0D, abstractC40221pF);
        Iterator it = AbstractC29301Ir.A02(Arrays.asList(objArrA0D)).iterator();
        while (it.hasNext()) {
            Constructor constructor = (Constructor) it.next();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            int length = parameterTypes.length;
            Object[] objArr = new Object[length];
            int i = 0;
            while (true) {
                objNewInstance = null;
                if (i < length) {
                    Class<?> cls = parameterTypes[i];
                    if (!cls.equals(String.class)) {
                        if (!cls.equals(Throwable.class)) {
                            break;
                        }
                        objArr[i] = cause;
                    } else {
                        objArr[i] = cause.toString();
                    }
                    i++;
                } else {
                    try {
                        objNewInstance = constructor.newInstance(objArr);
                        break;
                    } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused) {
                    }
                }
            }
            Exception exc = (Exception) objNewInstance;
            if (exc != null) {
                if (exc.getCause() == null) {
                    exc.initCause(cause);
                }
                return exc;
            }
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("No appropriate constructor for exception of type ");
        sbA0k.append(exceptionClass);
        throw new IllegalArgumentException(AnonymousClass001.A0e(" in response to chained exception", sbA0k), cause);
    }

    public static Object A01(Class future, Future exceptionClass) throws Exception {
        boolean z;
        InterfaceC161657hT interfaceC161657hT = AbstractC100434mW.A00;
        Set set = EnumC100444mX.A00;
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                Preconditions.checkArgument(!RuntimeException.class.isAssignableFrom(future), "Futures.getChecked exception type (%s) must not be a RuntimeException", future);
                try {
                    A00(future, new Exception());
                    z = true;
                } catch (Throwable unused) {
                    z = false;
                }
                Preconditions.checkArgument(z, "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", future);
                if (set.size() > 1000) {
                    set.clear();
                }
                set.add(AbstractC93734aB.A1C(future));
            } else if (!future.equals(((Reference) it.next()).get())) {
            }
        }
        try {
            return exceptionClass.get();
        } catch (InterruptedException e) {
            AnonymousClass001.A16();
            throw A00(future, e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof Error) {
                throw new C39T(cause);
            }
            if (cause instanceof RuntimeException) {
                throw new C3bL(cause);
            }
            throw A00(future, cause);
        }
    }
}
