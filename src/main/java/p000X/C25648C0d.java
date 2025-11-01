package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.C0d */
/* loaded from: classes6.dex */
public final class C25648C0d extends C4C0 {
    public FbUserSession A00;
    public C2S9 A01;
    public CB2 A02;
    public C4D0 A03;
    public InterfaceC880948m A04;

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        this.A04 = AbstractC42681u7.A02(null, null, new C22429AlT(this, null, 46), this.A03, 3);
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        InterfaceC880948m interfaceC880948m = this.A04;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A04 = null;
    }
}
