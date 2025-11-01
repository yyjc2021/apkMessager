package p000X;

import com.facebook.fury.context.ReqContext;
import java.util.concurrent.Callable;

/* renamed from: X.0vy */
/* loaded from: classes.dex */
public abstract class AbstractCallableC23810vy implements Callable {
    public Callable A00;

    @Override // java.util.concurrent.Callable
    public Object call() {
        try {
            C23820vz c23820vz = (C23820vz) this;
            ReqContext reqContext = c23820vz.A00;
            if (reqContext != null) {
                c23820vz.A00 = C03H.A01(reqContext, reqContext.getTag(), reqContext.getType());
            }
            Object objCall = this.A00.call();
            ReqContext reqContext2 = c23820vz.A00;
            if (reqContext2 != null) {
                c23820vz.A00 = null;
                reqContext2.close();
            }
            return objCall;
        } catch (Throwable th) {
            try {
                ReqContext reqContext3 = ((C23820vz) this).A00;
                if (reqContext3 != null) {
                    C03H.A05(reqContext3, th);
                }
                throw th;
            } catch (Throwable th2) {
                C23820vz c23820vz2 = (C23820vz) this;
                ReqContext reqContext4 = c23820vz2.A00;
                if (reqContext4 != null) {
                    c23820vz2.A00 = null;
                    reqContext4.close();
                }
                throw th2;
            }
        }
    }
}
