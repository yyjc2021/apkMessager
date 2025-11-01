package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class Ffg {
    public FbUserSession A00;
    public C84793wt A01;
    public C1OB A02;
    public C273418w A03;
    public C273418w A04;
    public HOC A05;
    public H8D A06;
    public ListenableFuture A07;

    public final void A00(HOC hoc) {
        if (C18N.A1X(((C32678FVt) C273418w.A0D(this.A03)).A01, 72341938052865974L)) {
            this.A05 = hoc;
            C1OB c1ob = this.A02;
            C84793wt c84793wt = this.A01;
            AbstractC93734aB.A1N(c84793wt, 131090082449123L);
            SettableFuture settableFutureA06 = c1ob.A06(c84793wt);
            this.A07 = settableFutureA06;
            C273418w.A0J(this.A04, this.A06, settableFutureA06);
        }
    }
}
