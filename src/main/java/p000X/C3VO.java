package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.3VO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3VO implements ListenableFuture {
    public SettableFuture A00;
    public InterfaceC880948m A01;
    public boolean A02;

    @NeverInline
    public final void A00(Throwable th) {
        boolean z = th instanceof CancellationException;
        SettableFuture settableFuture = this.A00;
        if (!z) {
            if (settableFuture.setException(th)) {
                this.A02 = true;
            }
        } else {
            C3Am c3Am = new C3Am();
            c3Am.A00 = (CancellationException) th;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            settableFuture.set(c3Am);
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.A00.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        if (!this.A00.cancel(z)) {
            return false;
        }
        this.A01.ADv(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws Throwable {
        Object obj = this.A00.get(j, timeUnit);
        if (obj instanceof C3Am) {
            throw new CancellationException().initCause(((C3Am) obj).A00);
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        SettableFuture settableFuture = this.A00;
        if (!settableFuture.isCancelled()) {
            if (!isDone() || this.A02) {
                return false;
            }
            try {
                return C1FZ.A00(settableFuture) instanceof C3Am;
            } catch (CancellationException unused) {
            } catch (ExecutionException unused2) {
                this.A02 = true;
                return false;
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.A00.isDone();
    }

    public String toString() {
        StringBuilder sbA0k;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(super.toString());
        sbA0k2.append("[status=");
        if (isDone()) {
            try {
                Object objA00 = C1FZ.A00(this.A00);
                if (objA00 instanceof C3Am) {
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append("CANCELLED, cause=[");
                    sbA0k3.append(((C3Am) objA00).A00);
                    sbA0k3.append(']');
                    AnonymousClass001.A1H(sbA0k2, sbA0k3);
                } else {
                    StringBuilder sbA0k4 = AnonymousClass001.A0k();
                    sbA0k4.append("SUCCESS, result=[");
                    sbA0k4.append(objA00);
                    sbA0k4.append(']');
                    AnonymousClass001.A1H(sbA0k2, sbA0k4);
                }
            } catch (CancellationException unused) {
                sbA0k2.append("CANCELLED");
            } catch (ExecutionException e) {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AnonymousClass000.A00(99));
                sbA0k.append(e.getCause());
                sbA0k.append(']');
            } catch (Throwable th) {
                sbA0k = AnonymousClass001.A0k();
                AnonymousClass001.A1D(th, AnonymousClass000.A00(106), sbA0k);
                sbA0k.append(AnonymousClass000.A00(85));
            }
            sbA0k2.append(']');
            return C24750yX.A03(sbA0k2);
        }
        sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PENDING, delegate=[");
        sbA0k.append(this.A00);
        sbA0k.append(']');
        AnonymousClass001.A1H(sbA0k2, sbA0k);
        sbA0k2.append(']');
        return C24750yX.A03(sbA0k2);
    }

    @Override // java.util.concurrent.Future
    public Object get() throws Throwable {
        Object obj = this.A00.get();
        if (!(obj instanceof C3Am)) {
            return obj;
        }
        throw new CancellationException().initCause(((C3Am) obj).A00);
    }
}
