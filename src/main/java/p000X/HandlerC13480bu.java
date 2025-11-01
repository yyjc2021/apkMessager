package p000X;

import android.os.Binder;
import android.os.Message;
import android.os.MessageQueue;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC13480bu extends HandlerC13460bs {
    public static final String __redex_internal_original_name = "MessageQueueLooperXiaomi";
    public C13510bx A00;

    @Override // p000X.HandlerC13460bs, p000X.AbstractHandlerC13430bp
    public String A03() {
        return "looperMi";
    }

    @Override // p000X.HandlerC13460bs
    public boolean A05(MessageQueue messageQueue) {
        Message messageA01 = A01(messageQueue);
        if (messageA01 == null) {
            return false;
        }
        C13510bx c13510bx = this.A00;
        Field field = c13510bx.A01;
        Object obj = null;
        if (field != null) {
            try {
                obj = field.get(messageA01);
            } catch (Throwable unused) {
            }
        }
        Method method = c13510bx.A02;
        if (method != null && obj != null) {
            try {
                method.invoke(c13510bx.A00, messageA01, obj);
            } catch (Throwable unused2) {
            }
        }
        A02(messageA01);
        Method method2 = c13510bx.A03;
        if (method2 != null && obj != null) {
            try {
                method2.invoke(c13510bx.A00, messageA01, obj);
            } catch (Throwable unused3) {
            }
        }
        Binder.clearCallingIdentity();
        try {
            this.A04.A03.invoke(messageA01, null);
            return true;
        } catch (Throwable unused4) {
            return true;
        }
    }
}
