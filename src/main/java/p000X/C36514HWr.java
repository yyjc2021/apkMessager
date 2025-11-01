package p000X;

/* renamed from: X.HWr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36514HWr extends C0JW implements InterfaceC55946Rsz {
    public String A00;
    public String A01;
    public final EnumC131656Hr A02;
    public final Integer A03;
    public final Integer A04;
    public final String A05;
    public final String A06;

    public C36514HWr(EnumC131656Hr enumC131656Hr, Integer num, Integer num2, String str, String str2) {
        this.A06 = str;
        this.A02 = enumC131656Hr;
        this.A03 = num;
        this.A04 = num2;
        this.A05 = str2;
    }

    @Override // p000X.InterfaceC55946Rsz
    public String AuP() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55946Rsz
    public String BOL() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55946Rsz
    public void D0G(String str) {
        this.A00 = str;
    }

    @Override // p000X.InterfaceC55946Rsz
    public void D6k(String str) {
        this.A01 = str;
    }

    @Override // p000X.InterfaceC55946Rsz
    public EnumC39845Ivq DEY() {
        return EnumC39845Ivq.A09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36514HWr) {
                C36514HWr c36514HWr = (C36514HWr) obj;
                if (!C24750yX.areEqual(this.A06, c36514HWr.A06) || this.A02 != c36514HWr.A02 || !C24750yX.areEqual(this.A03, c36514HWr.A03) || !C24750yX.areEqual(this.A04, c36514HWr.A04) || !C24750yX.areEqual(this.A05, c36514HWr.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC93734aB.A03(this.A06) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A04(this.A05);
    }
}
