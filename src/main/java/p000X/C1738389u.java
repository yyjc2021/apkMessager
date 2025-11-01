package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.89u */
/* loaded from: classes5.dex */
public final class C1738389u {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C1738789y A04;
    public C205759pT A05;
    public C1738889z A06;
    public ThreadKey A07;
    public C1738489v A08;
    public C1738589w A09;
    public C123075qq A0A;
    public ListenableFuture A0B;
    public Long A0C;
    public String A0D;
    public boolean A0E;

    public static final void A00(C1738389u c1738389u, ListenableFuture listenableFuture) {
        ListenableFuture listenableFutureA09;
        Object objA01 = C272118f.A01(16421);
        ThreadKey threadKey = c1738389u.A07;
        Long l = c1738389u.A0C;
        if (l != null) {
            listenableFutureA09 = C1E6.A09(l);
            C24750yX.A0C(listenableFutureA09);
        } else if (threadKey == null) {
            l = null;
            listenableFutureA09 = C1E6.A09(l);
            C24750yX.A0C(listenableFutureA09);
        } else {
            Executor executorA0E = C273418w.A0E(c1738389u.A01);
            C4E6 c4e6A03 = C4E6.A03(((C5Rw) C273418w.A0D(c1738389u.A02)).A02(threadKey).A00());
            C24750yX.A0C(c4e6A03);
            listenableFutureA09 = AbstractRunnableC48392Bg.A00(new C187318rZ((Function1) C21789AaQ.A00, 12), C2AA.A02(new C187318rZ((Function1) new C22554AnZ(c1738389u, 44), 12), c4e6A03, executorA0E), Throwable.class, executorA0E);
        }
        C2XC c2xcA02 = C1E6.A02(listenableFutureA09, listenableFuture);
        C273418w.A0J(c1738389u.A01, new C190818yd(3, objA01, c1738389u, threadKey), c2xcA02);
    }

    public final void A01() {
        ThreadKey threadKey = this.A07;
        if (threadKey != null) {
            this.A09.A05.A06(threadKey.A0z());
        }
        ListenableFuture listenableFuture = this.A0B;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
        }
        this.A0B = null;
        this.A0E = false;
        this.A0D = "";
        this.A07 = null;
        this.A0C = null;
    }

    public final void A02(InterfaceC21953AdC interfaceC21953AdC, ThreadKey threadKey) {
        SettableFuture settableFutureA01 = this.A04.A01(threadKey, null);
        C273418w.A0J(this.A01, new C8sM(interfaceC21953AdC, 6), settableFutureA01);
    }
}
