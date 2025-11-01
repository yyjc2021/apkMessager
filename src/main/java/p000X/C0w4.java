package p000X;

import com.facebook.fury.context.ReqContext;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.RunnableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.0w4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0w4 extends C0w3 implements RunnableFuture {
    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ReqContext reqContext = this.A00;
        ReqContext reqContextA01 = C03H.A01(reqContext, reqContext.getTag(), reqContext.getType());
        try {
            ((RunnableFuture) this.A01).run();
            if (reqContextA01 != null) {
                reqContextA01.close();
            }
        } catch (Throwable th) {
            if (reqContextA01 != null) {
                try {
                    reqContextA01.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    @NeverInline
    public C0w4(String str, RunnableFuture runnableFuture, int i) {
        this.A01 = runnableFuture;
        ReqContext reqContextA04 = C03H.A04(str, i);
        reqContextA04.close();
        this.A00 = reqContextA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
