package p000X;

/* renamed from: X.DQg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28208DQg implements InterfaceC36411HRl {
    public final String A00;
    public final int A01;
    public final EnumC34131dQ A02;
    public final String A03;
    public final String A04;

    public C28208DQg(EnumC34131dQ enumC34131dQ, String str, int i) {
        this.A01 = i;
        this.A00 = str;
        this.A02 = enumC34131dQ;
        this.A04 = str;
        this.A03 = str;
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
        return this.A01;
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
        return this.A00;
    }
}
