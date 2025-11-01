package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GvB implements HPY {

    /* renamed from: $t */
    public final int f1930$t;
    public final Object A00;
    public final Object A01;

    public GvB(FbUserSession fbUserSession, C3IP c3ip, int i) {
        this.f1930$t = i;
        this.A00 = c3ip;
        this.A01 = fbUserSession;
    }

    @Override // p000X.HPY
    public void CA3() {
    }

    @Override // p000X.HPY
    public void CeO() {
        int i = this.f1930$t;
        C3IP c3ip = (C3IP) this.A00;
        if (i == 0) {
            C24750yX.A0G(this.A01, 0);
        }
        C3IP.A00(c3ip, (short) 2);
    }
}
