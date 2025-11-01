package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.KGw */
/* loaded from: classes8.dex */
public final class C42678KGw implements InterfaceC50482OUt {

    /* renamed from: $t */
    public final int f2420$t;
    public final Object A00;
    public final Object A01;

    public C42678KGw(FbUserSession fbUserSession, C42674KGs c42674KGs, int i) {
        this.f2420$t = i;
        this.A00 = c42674KGs;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC50482OUt
    public final void COL(ImmutableList immutableList) {
        int i = this.f2420$t;
        C42674KGs c42674KGs = (C42674KGs) this.A00;
        FbUserSession fbUserSession = (FbUserSession) this.A01;
        SIQ siq = c42674KGs.A00;
        if (i == 0) {
            SIQ.A0B(fbUserSession, siq, 3);
        }
        if (!SIQ.A0H(siq)) {
            SIQ.A0A(fbUserSession, siq);
        }
    }
}
