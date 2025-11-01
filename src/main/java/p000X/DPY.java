package p000X;

import android.content.res.Resources;

/* loaded from: classes6.dex */
public final class DPY implements InterfaceC30147EAh {
    public int A00;
    public C273418w A01;
    public boolean A02;

    @Override // p000X.InterfaceC30147EAh
    public EnumC34131dQ As2() {
        return !this.A02 ? EnumC34131dQ.A5S : EnumC34131dQ.A1o;
    }

    @Override // p000X.InterfaceC30147EAh
    public boolean AuR() {
        return this.A02;
    }

    @Override // p000X.InterfaceC30147EAh
    public String BDI() {
        return "change_password";
    }

    @Override // p000X.InterfaceC30147EAh
    public String BGp(Resources resources) {
        String string = !this.A02 ? resources.getString(2132031899) : AbstractC93744aC.A0l(resources, AbstractC22354AkF.A0y((C78543ks) C273418w.A0D(this.A01), C0RG.A04, AbstractC22355AkG.A04(this.A00)), 2132031902);
        C24750yX.A0F(string);
        return string;
    }

    @Override // p000X.InterfaceC30147EAh
    public String BK1(Resources resources) {
        return AbstractC93744aC.A0k(resources, this.A02 ? 2132031910 : 2132031907);
    }
}
