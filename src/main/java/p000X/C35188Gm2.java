package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.Gm2, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35188Gm2 implements InterfaceC36390HQp {
    public String A00;
    public String A01;

    @Override // p000X.InterfaceC36390HQp
    public void ATO(GAB gab, ImmutableMap immutableMap) {
        this.A00 = "";
        this.A01 = "";
        gab.A00();
    }

    @Override // p000X.InterfaceC36390HQp
    public String AjE() {
        String str = this.A00;
        return str == null ? "" : str;
    }

    @Override // p000X.InterfaceC36390HQp
    public C58472je B9P() {
        return AbstractC22352AkD.A0H(90);
    }

    @Override // p000X.InterfaceC36390HQp
    public String B9Q() {
        String str = this.A01;
        return str == null ? "" : str;
    }

    @Override // p000X.InterfaceC36390HQp
    public String B9R() {
        return "DEFAULT";
    }
}
