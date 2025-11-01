package p000X;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.Deprecated;

/* renamed from: X.Sv2 */
/* loaded from: classes11.dex */
public abstract class AbstractC57780Sv2 {
    public static final S4M A00;

    /* JADX WARN: Code restructure failed: missing block: B:34:0x002a, code lost:
    
        r1 = r4.invoke(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0030, code lost:
    
        if ((r1 instanceof p000X.S4M) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0032, code lost:
    
        r1 = (p000X.S4M) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0035, code lost:
    
        r1 = null;
     */
    static {
        Object c0ak;
        try {
            ClassLoader classLoader = InterfaceC09720Mh.class.getClassLoader();
            C24750yX.A0F(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            C24750yX.A0C(annotations);
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (annotations[i] instanceof Deprecated) {
                    break;
                } else {
                    i++;
                }
            }
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        S4M s4mA00 = (S4M) (c0ak instanceof C0AK ? null : c0ak);
        if (s4mA00 == null) {
            s4mA00 = S4J.A00(new C59815Ty7(14));
        }
        A00 = s4mA00;
    }
}
