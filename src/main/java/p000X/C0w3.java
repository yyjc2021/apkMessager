package p000X;

import com.facebook.fury.context.ReqContext;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0w3, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0w3 implements Future {
    public ReqContext A00;
    public Future A01;

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.A01.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ReqContext reqContext = this.A00;
        ReqContext reqContextA02 = C03H.A02(reqContext, reqContext.getTag(), reqContext.getType());
        try {
            Object obj = this.A01.get(j, timeUnit);
            if (reqContextA02 != null) {
                reqContextA02.close();
            }
            return obj;
        } catch (Throwable th) {
            if (reqContextA02 != null) {
                try {
                    reqContextA02.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.A01.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.A01.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ReqContext reqContext = this.A00;
        ReqContext reqContextA02 = C03H.A02(reqContext, reqContext.getTag(), reqContext.getType());
        try {
            Object obj = this.A01.get();
            if (reqContextA02 != null) {
                reqContextA02.close();
            }
            return obj;
        } catch (Throwable th) {
            if (reqContextA02 != null) {
                try {
                    reqContextA02.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }
}
