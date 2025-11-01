package p000X;

/* renamed from: X.Gtc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35513Gtc implements InterfaceC36411HRl {
    public final int A00;
    public final String A01;
    public final EnumC34131dQ A02;
    public final String A03;
    public final String A04;

    public C35513Gtc(EnumC34131dQ enumC34131dQ, String str, String str2, int i) {
        C24750yX.A0G(str, 2);
        this.A00 = i;
        this.A01 = str;
        this.A03 = str2;
        this.A02 = enumC34131dQ;
        this.A04 = str;
    }

    @Override // p000X.InterfaceC36411HRl
    public String AYw() {
        return this.A03;
    }

    @Override // p000X.InterfaceC36411HRl
    public String Ajd() {
        return this.A04;
    }

    @Override // p000X.InterfaceC36411HRl
    public EnumC34131dQ As2() {
        return this.A02;
    }

    @Override // p000X.InterfaceC36411HRl
    public int As9() {
        return this.A00;
    }

    @Override // p000X.InterfaceC36411HRl
    public /* synthetic */ G2C Ash() {
        return null;
    }

    @Override // p000X.InterfaceC36411HRl
    public /* synthetic */ EnumC1083756x BK6() {
        return EnumC1083756x.REGULAR;
    }

    @Override // p000X.InterfaceC36411HRl
    public /* bridge */ /* synthetic */ CharSequence getTitle() {
        return this.A01;
    }
}
