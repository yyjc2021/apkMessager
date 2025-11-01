package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9Lx */
/* loaded from: classes5.dex */
public final class C196029Lx extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public InterfaceC22548AnS A02;
    public InterfaceC30163EAx A03;
    public C137236bs A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        C29X c29x = this.A01;
        C22387Akn c22387Akn = new C22387Akn(this, 45);
        boolean z = this.A06;
        EnumC78663l7 enumC78663l7 = z ? EnumC78663l7.A0p : EnumC78663l7.A0q;
        InterfaceC22548AnS interfaceC22548AnS = this.A02;
        boolean z2 = this.A05;
        return new C25067Bpw(fbUserSession, c29x, enumC78663l7, Integer.valueOf(interfaceC22548AnS.CsH(z2 ? C0RG.A0Y : C0RG.A0D)), AbstractC480029j.A08(c479229a, z ? 2132028971 : 2132034890), c22387Akn, interfaceC22548AnS.CsH(z2 ? C0RG.A0Q : C0RG.A0P), z2);
    }
}
