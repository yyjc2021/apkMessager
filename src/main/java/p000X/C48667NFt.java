package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.NFt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48667NFt {
    public final C273418w A00;
    public final C273418w A01;

    public C48667NFt(int i) {
    }

    public C3lQ A00(FbUserSession fbUserSession, String str) {
        C24750yX.A0I(fbUserSession, str);
        C3lQ c3lQA00 = ((C78823lP) C273418w.A0D(this.A00)).A00(fbUserSession, str);
        C24750yX.A0C(c3lQA00);
        return c3lQA00;
    }

    public final void A01(C3lQ c3lQ, String str) {
        C24750yX.A0G(str, 0);
        ((C78823lP) C273418w.A0D(this.A00)).A00.put(str, c3lQ);
        ((C114775aW) C273418w.A0D(this.A01)).A0C(str);
    }

    public C48667NFt() {
        this.A00 = C273518x.A00(32836);
        this.A01 = C273518x.A00(68226);
    }
}
