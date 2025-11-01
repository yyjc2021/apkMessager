package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.5sU */
/* loaded from: classes4.dex */
public final class C123945sU {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ListenableFuture A07;
    public AtomicBoolean A08;

    public final synchronized ListenableFuture A00() {
        SettableFuture settableFutureA0f = C18N.A0f();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (C18N.A1X(interfaceC90164IoA08, 2342163460281876859L)) {
            ListenableFuture listenableFuture = this.A07;
            if (listenableFuture != null) {
                return listenableFuture;
            }
            if (this.A08.getAndSet(false)) {
                ((C4GJ) C273418w.A0D(this.A04)).A09(new C44867L9g(1, this, settableFutureA0f, interfaceC90164IoA08));
            } else {
                C18960nH.A0E("OdmlTaskMessengerMantleManager", "getAndInitializeMantle() is called while initializing");
                settableFutureA0f.set(null);
            }
        } else {
            settableFutureA0f.set(null);
        }
        return settableFutureA0f;
    }
}
