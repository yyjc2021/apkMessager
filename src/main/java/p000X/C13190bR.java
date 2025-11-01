package p000X;

import android.os.Message;
import android.os.MessageQueue;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import redex.C$StoreFenceHelper;

/* renamed from: X.0bR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13190bR {
    public static final C13190bR A04;
    public Field A00;
    public Field A01;
    public Method A02;
    public Method A03;

    static {
        Field declaredField;
        Field declaredField2;
        C13190bR c13190bR;
        Method declaredMethod = null;
        try {
            declaredMethod = MessageQueue.class.getDeclaredMethod("next", null);
            declaredMethod.setAccessible(true);
        } catch (Throwable unused) {
        }
        Method declaredMethod2 = null;
        try {
            declaredMethod2 = Message.class.getDeclaredMethod("recycleUnchecked", null);
            declaredMethod2.setAccessible(true);
        } catch (Throwable unused2) {
        }
        try {
            declaredField = MessageQueue.class.getDeclaredField("mMessages");
            try {
                declaredField.setAccessible(true);
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
            declaredField = null;
        }
        try {
            declaredField2 = Message.class.getDeclaredField("next");
            try {
                declaredField2.setAccessible(true);
            } catch (Throwable unused5) {
            }
        } catch (Throwable unused6) {
            declaredField2 = null;
        }
        if (declaredMethod == null || declaredMethod2 == null || declaredField == null || declaredField2 == null) {
            c13190bR = null;
        } else {
            c13190bR = new C13190bR();
            c13190bR.A02 = declaredMethod;
            c13190bR.A03 = declaredMethod2;
            c13190bR.A00 = declaredField;
            c13190bR.A01 = declaredField2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        A04 = c13190bR;
    }
}
