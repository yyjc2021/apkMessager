package p000X;

import android.content.Context;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.http.internal.tigonengine.TigonHttpClientAdapterImpl;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: X.2oE */
/* loaded from: classes2.dex */
public final class C60192oE {
    public final C58822kk A04;
    public volatile boolean A05;
    public final C0M4 A00 = new C271818c(16424);
    public final C0M4 A03 = new C271818c(66312);
    public final C0M4 A01 = new C271918d(16875);
    public final C0M4 A02 = new C271818c(16414);

    public C60192oE() {
        C58822kk c58822kk = (C58822kk) C272118f.A01(98394);
        this.A04 = c58822kk;
        Context context = (Context) c58822kk.A00.get();
        C24750yX.A0G(context, 0);
        if (C16320gt.A01(context).A3q) {
            return;
        }
        ((Executor) this.A02.get()).execute(new Runnable() { // from class: X.2oF
            public static final String __redex_internal_original_name = "FbHttpRequestProcessor$1";

            public RunnableC60202oF() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C60192oE c60192oE = this.A00;
                synchronized (c60192oE) {
                    if (!((InterfaceC75663dQ) c60192oE.A01.get()).DG6()) {
                        throw new UnsatisfiedLinkError("Failed to load Liger libraries.");
                    }
                    C0M4 c0m4 = c60192oE.A03;
                    if (c0m4.get() == null || !((TigonHttpClientAdapterImpl) c0m4.get()).isAvailable()) {
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C85723yy A00(C61402qR c61402qR) {
        ListenableFuture c4xg;
        CallerContext callerContext = c61402qR.A06;
        if (this.A05) {
            if (callerContext != null) {
                String str = callerContext.A04;
                if (str == null) {
                    str = XplatRemoteAsset.UNKNOWN;
                }
                if (!"MAGIC_LOGOUT_TAG".equals(str)) {
                }
            }
            IOException iOExceptionA0H = AnonymousClass001.A0H("In lame duck mode");
            FJ2 fj2 = new FJ2();
            fj2.setException(iOExceptionA0H);
            c4xg = fj2;
        } else {
            SettableFuture settableFuture = new SettableFuture();
            ((TigonHttpClientAdapterImpl) this.A03.get()).executeAsync(c61402qR, settableFuture);
            c4xg = C0w1.A00() != C0w0.NONE ? new C4XG(settableFuture, "TigonRequestEngineExecuteAsyncFuture", ReqContextTypeResolver.sProvider == null ? 0 : 7) : settableFuture;
        }
        C85723yy c85723yy = new C85723yy();
        c85723yy.A01 = c61402qR;
        c85723yy.A02 = c4xg;
        c85723yy.A00 = this;
        return c85723yy;
    }

    public Object A01(C61402qR c61402qR) throws C38Q {
        C0M4 c0m4 = this.A00;
        if (c0m4.get() != null) {
            ((C1CI) c0m4.get()).A00();
        }
        try {
            return C1FZ.A00(A00(c61402qR).A02);
        } catch (CancellationException e) {
            throw new C38Q("Network request was canceled.", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            Preconditions.checkNotNull(cause);
            if (cause != null) {
                Throwables.throwIfInstanceOf(cause, IOException.class);
            }
            Throwables.propagate(cause);
            throw C0RU.createAndThrow();
        }
    }

    public void A02(C61402qR c61402qR) {
        ((TigonHttpClientAdapterImpl) this.A03.get()).cancel(c61402qR.A03);
    }

    public void enterLameDuckMode() {
        this.A05 = true;
    }

    public void exitLameDuckMode() {
        this.A05 = false;
    }
}
