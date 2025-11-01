package p000X;

import android.util.Log;
import com.facebook.common.dextricks.reflection.GetClassComponentRunnable;
import java.util.concurrent.Executors;

/* renamed from: X.0j2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC16800j2 {
    public static Object A00(Class cls, String str, String str2, int i) throws Exception {
        GetClassComponentRunnable getClassComponentRunnable = new GetClassComponentRunnable(cls, str, str2, i);
        Object obj = null;
        try {
            Executors.callable(getClassComponentRunnable, null).call();
            obj = getClassComponentRunnable.result;
            return obj;
        } catch (Exception | NoSuchFieldError | NoSuchMethodError e) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Could not get ");
            sbA0k.append(cls.getName());
            sbA0k.append(".");
            sbA0k.append(str);
            sbA0k.append(" ");
            sbA0k.append(str2);
            sbA0k.append(", kind = ");
            sbA0k.append(i);
            Log.w("dextricks.reflection.Reflection", sbA0k.toString(), e);
            return obj;
        }
    }
}
