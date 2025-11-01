package p000X;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: X.2Bg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractRunnableC48392Bg extends AbstractC89694Gi implements Runnable {
    public static final String __redex_internal_original_name = "AbstractCatchingFuture";
    public ListenableFuture A00;
    public Class A01;
    public Object A02;

    public static C48402Bh A00(Function input, ListenableFuture exceptionType, Class fallback, Executor executor) {
        C48402Bh c48402Bh = new C48402Bh();
        if (exceptionType != null) {
            c48402Bh.A00 = exceptionType;
            c48402Bh.A01 = fallback;
            c48402Bh.A02 = input;
            if (executor != null) {
                if (executor != C1E5.A01) {
                    executor = new C2AE(c48402Bh, executor);
                }
                exceptionType.addListener(c48402Bh, executor);
                return c48402Bh;
            }
            Preconditions.checkNotNull(executor);
        } else {
            Preconditions.checkNotNull(exceptionType);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC62992t9
    public final void afterDone() {
        maybePropagateCancellationTo(this.A00);
        this.A00 = null;
        this.A01 = null;
        this.A02 = null;
    }

    @Override // p000X.AbstractC62992t9
    public String pendingToString() {
        String strA0e;
        StringBuilder sbA0n;
        ListenableFuture listenableFuture = this.A00;
        Class cls = this.A01;
        Object obj = this.A02;
        String strPendingToString = super.pendingToString();
        if (listenableFuture != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("inputFuture=[");
            sbA0k.append(listenableFuture);
            strA0e = AnonymousClass001.A0e("], ", sbA0k);
        } else {
            strA0e = "";
        }
        if (cls != null && obj != null) {
            sbA0n = AnonymousClass001.A0n(strA0e);
            sbA0n.append("exceptionType=[");
            sbA0n.append(cls);
            sbA0n.append("], fallback=[");
            sbA0n.append(obj);
            sbA0n.append("]");
        } else {
            if (strPendingToString == null) {
                return null;
            }
            sbA0n = AnonymousClass001.A0n(strA0e);
            sbA0n.append(strPendingToString);
        }
        return sbA0n.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objA8o;
        ListenableFuture listenableFuture = this.A00;
        Class cls = this.A01;
        Object obj = this.A02;
        boolean z = (listenableFuture == 0) | (cls == null);
        if (obj == null || z || isCancelled()) {
            return;
        }
        this.A00 = null;
        try {
            if (!(listenableFuture instanceof AnonymousClass457) || (th = ((AnonymousClass457) listenableFuture).tryInternalFastPathGetFailure()) == null) {
                set(C1E6.A0B(listenableFuture));
                return;
            }
        } catch (ExecutionException e) {
            th = e.getCause();
            if (th == null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                AnonymousClass001.A1D(listenableFuture, "Future type ", sbA0k);
                AnonymousClass001.A1D(e, AbstractC44809L6o.A00(75), sbA0k);
                th = AnonymousClass001.A0R(AnonymousClass001.A0e(" without a cause", sbA0k));
            }
        } catch (Throwable th) {
            th = th;
        }
        ListenableFuture listenableFuture2 = listenableFuture;
        if (cls.isInstance(th)) {
            try {
                boolean z2 = this instanceof C48402Bh;
                if (z2) {
                    objA8o = ((Function) obj).apply(th);
                } else {
                    InterfaceC878647k interfaceC878647k = (InterfaceC878647k) obj;
                    objA8o = interfaceC878647k.A8o(th);
                    Preconditions.checkNotNull(objA8o, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", interfaceC878647k);
                }
                if (z2) {
                    set(objA8o);
                    return;
                }
                listenableFuture2 = (ListenableFuture) objA8o;
            } catch (Throwable th2) {
                try {
                    if (th2 instanceof InterruptedException) {
                        AnonymousClass001.A16();
                    }
                    setException(th2);
                    return;
                } finally {
                    this.A01 = null;
                    this.A02 = null;
                }
            }
        }
        setFuture(listenableFuture2);
    }
}
