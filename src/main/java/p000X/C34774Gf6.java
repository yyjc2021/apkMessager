package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gf6 */
/* loaded from: classes7.dex */
public final class C34774Gf6 implements InterfaceC162087iA {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C24750yX.A0G(c51k, 0);
        if (!c51k.A01()) {
            return false;
        }
        C32909Feb c32909Feb = (C32909Feb) C273418w.A0D(this.A01);
        FbUserSession fbUserSessionA00 = c51k.A00();
        C24750yX.A0C(fbUserSessionA00);
        return c32909Feb.A00(fbUserSessionA00);
    }
}
