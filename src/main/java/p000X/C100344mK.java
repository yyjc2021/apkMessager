package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.4mK */
/* loaded from: classes4.dex */
public final class C100344mK {
    public long A00;
    public C100394mP A02;
    public C100354mL A03;
    public final C0M4 A06 = AbstractC93744aC.A0I(49595);
    public Context A01 = FbInjector.A00();
    public final C0M4 A04 = AbstractC93744aC.A0H();
    public final C0M4 A08 = C271818c.A00(68228);
    public final C0M4 A07 = C271918d.A00(16442);
    public final C0M4 A05 = AbstractC93744aC.A0G();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.4mK) */
    public static synchronized ListenableFuture A00(FbUserSession fbUserSession, C100344mK c100344mK) {
        ListenableFuture listenableFutureSubmit;
        synchronized (c100344mK) {
            if (c100344mK.A03 != null) {
                c100344mK.A03 = null;
            }
            listenableFutureSubmit = ((C48J) c100344mK.A07.get()).submit(new AnonymousClass958(fbUserSession, c100344mK, 2));
            C100354mL c100354mL = new C100354mL();
            c100354mL.A00 = listenableFutureSubmit;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c100344mK.A03 = c100354mL;
        }
        return listenableFutureSubmit;
    }

    public synchronized C100394mP A01() {
        return this.A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A02(FbUserSession fbUserSession) {
        boolean z;
        if (this.A00 > 0) {
            long jA0D = C18P.A0D(this.A04) - this.A00;
            this.A08.get();
            InterfaceC90164Io interfaceC90164IoA0A = C1CO.A0A(fbUserSession);
            C1DO c1doA02 = AbstractC62132rj.A02();
            ((AbstractC62132rj) c1doA02).A00 = true;
            z = jA0D > C18N.A0A(c1doA02.A02(), interfaceC90164IoA0A, 36595427759491880L) * 1000;
        }
        return z;
    }
}
