package p000X;

import android.content.res.Resources;
import java.lang.reflect.Field;

/* renamed from: X.1GQ, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1GQ {
    public static final void A00(Resources resources, Class cls) {
        try {
            Field declaredField = Resources.class.getDeclaredField("mClassLoader");
            declaredField.setAccessible(true);
            declaredField.set(resources, cls.getClassLoader());
        } catch (Exception e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
