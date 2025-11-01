package p000X;

/* loaded from: classes9.dex */
public final class NzH implements OX0 {
    public final /* synthetic */ LT8 A00;

    public NzH(LT8 lt8) {
        this.A00 = lt8;
    }

    @Override // p000X.OX0
    public void C4g(String str, String str2, Integer num, String str3) {
        NP2 np2;
        EnumC46668MKu enumC46668MKu;
        C24750yX.A0G(num, 3);
        LT8 lt8 = this.A00;
        if (num == C0RG.A0Y) {
            np2 = lt8.A08;
            if (np2 != null) {
                enumC46668MKu = EnumC46668MKu.A0f;
                np2.A0C(enumC46668MKu, null);
            }
        } else if (num == C0RG.A0j && (np2 = lt8.A08) != null) {
            enumC46668MKu = EnumC46668MKu.A06;
            np2.A0C(enumC46668MKu, null);
        }
        InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
        if (interfaceC50565OYz != null) {
            interfaceC50565OYz.Cmi(str, str2, str3);
        }
    }

    @Override // p000X.OX0
    public void CYG(Integer num, Object obj, String str) {
        NP2 np2;
        EnumC46668MKu enumC46668MKu;
        C24750yX.A0G(num, 2);
        LT8 lt8 = this.A00;
        if (num == C0RG.A0Y) {
            np2 = lt8.A08;
            if (np2 != null) {
                enumC46668MKu = EnumC46668MKu.A0e;
                np2.A0C(enumC46668MKu, null);
            }
        } else if (num == C0RG.A0j && (np2 = lt8.A08) != null) {
            enumC46668MKu = EnumC46668MKu.A05;
            np2.A0C(enumC46668MKu, null);
        }
        InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
        if (interfaceC50565OYz != null) {
            interfaceC50565OYz.CsM(str, obj);
        }
    }
}
