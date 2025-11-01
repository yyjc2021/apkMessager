package p000X;

import android.os.Handler;
import android.os.MessageQueue;
import com.facebook.common.hiddenapis2.ApiExemption;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.7Yc, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7Yc {
    public Constructor A00;
    public Field A01;
    public Method A02;

    public C7Yc() {
        ApiExemption.removeRestriction_DO_NOT_USE();
        try {
            Field declaredField = Handler.class.getDeclaredField("mQueue");
            this.A01 = declaredField;
            declaredField.setAccessible(true);
            Constructor declaredConstructor = MessageQueue.class.getDeclaredConstructor(Boolean.TYPE);
            this.A00 = declaredConstructor;
            declaredConstructor.setAccessible(true);
            Method declaredMethod = MessageQueue.class.getDeclaredMethod("next", null);
            this.A02 = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Throwable unused) {
        }
    }
}
