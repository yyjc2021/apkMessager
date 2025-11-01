package p000X;

import androidx.lifecycle.LifecycleOwner;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.Deprecated;

/* renamed from: X.Sv0 */
/* loaded from: classes11.dex */
public abstract class AbstractC57778Sv0 {
    public static final S4M A00;

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0027, code lost:
    
        r1 = r4.invoke(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x002d, code lost:
    
        if ((r1 instanceof p000X.S4M) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x002f, code lost:
    
        r1 = (p000X.S4M) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0039, code lost:
    
        r1 = null;
     */
    static {
        Object c0ak;
        try {
            ClassLoader classLoader = LifecycleOwner.class.getClassLoader();
            C24750yX.A0F(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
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
            s4mA00 = S4J.A00(new C59815Ty7(13));
        }
        A00 = s4mA00;
    }
}
