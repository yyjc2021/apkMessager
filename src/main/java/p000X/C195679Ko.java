package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9Ko */
/* loaded from: classes5.dex */
public final class C195679Ko extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public InterfaceC22548AnS A02;
    public C137236bs A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        C29X c29x = this.A01;
        C61692qy c61692qyA0S = AbstractC165617oR.A0S(C0RG.A0D, "AiBotComposerOverflowPlusIconComponent");
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61692qyA0S);
        C22398Aky c22398Aky = new C22398Aky(7, c479229a, this);
        return new C25067Bpw(fbUserSession, c29xA0d, EnumC78663l7.A11, null, AbstractC480029j.A08(c479229a, 2132033894), c22398Aky, this.A02.CsH(C0RG.A0Q), true);
    }
}
