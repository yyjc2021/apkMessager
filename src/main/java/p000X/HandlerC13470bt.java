package p000X;

import android.os.Message;
import android.os.Process;
import java.lang.reflect.Method;

/* renamed from: X.0bt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC13470bt extends HandlerC13460bs {
    public static final String __redex_internal_original_name = "MessageQueueLooperRealme";
    public C13500bw A00;

    @Override // p000X.HandlerC13460bs, p000X.AbstractHandlerC13430bp
    public String A03() {
        return "looperRealme";
    }

    @Override // p000X.HandlerC13460bs, p000X.AbstractHandlerC13430bp
    public void A04() {
        C13500bw c13500bw;
        Method method;
        Object obj;
        Message message = super.A00;
        if (message != null && (method = (c13500bw = this.A00).A02) != null && (obj = c13500bw.A00) != null) {
            try {
                method.invoke(obj, message, Integer.valueOf(Process.myPid()), true);
            } catch (Throwable unused) {
            }
        }
        super.A04();
    }
}
