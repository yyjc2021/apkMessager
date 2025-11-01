package p000X;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: X.2AA */
/* loaded from: classes2.dex */
public abstract class C2AA extends AbstractC89694Gi implements Runnable {
    public static final String __redex_internal_original_name = "AbstractTransformFuture";
    public ListenableFuture A00;
    public Object A01;

    public static C2AC A00(InterfaceC878647k input, ListenableFuture function, Executor executor) {
        if (executor != null) {
            C2AC c2ac = new C2AC();
            if (function != null) {
                c2ac.A00 = function;
                c2ac.A01 = input;
                if (executor != C1E5.A01) {
                    executor = new C2AE(c2ac, executor);
                }
                function.addListener(c2ac, executor);
                return c2ac;
            }
            Preconditions.checkNotNull(function);
        } else {
            Preconditions.checkNotNull(executor);
        }
        throw C0RU.createAndThrow();
    }

    public static C2AH A01(Function function, ListenableFuture listenableFuture) {
        return A02(function, listenableFuture, C1E5.A01);
    }

    public static C2AH A02(Function input, ListenableFuture function, Executor executor) {
        if (input != null) {
            C2AH c2ah = new C2AH();
            if (function != null) {
                c2ah.A00 = function;
                c2ah.A01 = input;
                if (executor != null) {
                    if (executor != C1E5.A01) {
                        executor = new C2AE(c2ah, executor);
                    }
                    function.addListener(c2ah, executor);
                    return c2ah;
                }
                Preconditions.checkNotNull(executor);
            } else {
                Preconditions.checkNotNull(function);
            }
        } else {
            Preconditions.checkNotNull(input);
        }
        throw C0RU.createAndThrow();
    }

    public abstract Object A03(Object function, Object result);

    public abstract void A04(Object result);

    @Override // p000X.AbstractC62992t9
    public final void afterDone() {
        maybePropagateCancellationTo(this.A00);
        this.A00 = null;
        this.A01 = null;
    }

    @Override // p000X.AbstractC62992t9
    public String pendingToString() {
        String string;
        StringBuilder sbA0n;
        ListenableFuture listenableFuture = this.A00;
        Object obj = this.A01;
        String strPendingToString = super.pendingToString();
        if (listenableFuture != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("inputFuture=[");
            sb.append(listenableFuture);
            sb.append("], ");
            string = sb.toString();
        } else {
            string = "";
        }
        if (obj != null) {
            sbA0n = new StringBuilder();
            sbA0n.append(string);
            sbA0n.append("function=[");
            sbA0n.append(obj);
            sbA0n.append("]");
        } else {
            if (strPendingToString == null) {
                return null;
            }
            sbA0n = AnonymousClass001.A0n(string);
            sbA0n.append(strPendingToString);
        }
        return sbA0n.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable e;
        ListenableFuture listenableFuture = this.A00;
        Object obj = this.A01;
        boolean zIsCancelled = isCancelled() | (listenableFuture == null);
        if (obj == null || zIsCancelled) {
            return;
        }
        this.A00 = null;
        if (listenableFuture.isCancelled()) {
            setFuture(listenableFuture);
            return;
        }
        try {
            try {
                Object objA03 = A03(obj, C1E6.A0B(listenableFuture));
                this.A01 = null;
                A04(objA03);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        AnonymousClass001.A16();
                    }
                    setException(th);
                } finally {
                    this.A01 = null;
                }
            }
        } catch (Error | Exception e2) {
            e = e2;
            setException(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e3) {
            e = e3.getCause();
            setException(e);
        }
    }
}
