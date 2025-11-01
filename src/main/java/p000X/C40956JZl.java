package p000X;

/* renamed from: X.JZl */
/* loaded from: classes8.dex */
public final class C40956JZl {
    public final EnumC40032Iyw A00;
    public final J1C A01;
    public final EnumC40033Iyx A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C40956JZl(EnumC40032Iyw enumC40032Iyw, J1C j1c, EnumC40033Iyx enumC40033Iyx, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A05 = z;
        this.A04 = z2;
        this.A03 = z3;
        this.A06 = z4;
        this.A01 = j1c;
        this.A07 = z5;
        this.A00 = enumC40032Iyw;
        this.A02 = enumC40033Iyx;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40956JZl) {
                C40956JZl c40956JZl = (C40956JZl) obj;
                if (this.A05 != c40956JZl.A05 || this.A04 != c40956JZl.A04 || this.A03 != c40956JZl.A03 || this.A06 != c40956JZl.A06 || !C24750yX.areEqual(this.A01, c40956JZl.A01) || this.A07 != c40956JZl.A07 || this.A00 != c40956JZl.A00 || this.A02 != c40956JZl.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, (AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC93734aB.A06(this.A05), this.A04) + AbstractC56782gY.A00()) * 31, this.A03), this.A06)) * 31, this.A07) + AbstractC93734aB.A02(this.A00)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VoiceCardUIConfig(isSettingsHeaderButtonEnabled=");
        sbA0k.append(this.A05);
        sbA0k.append(", isInfoHeaderButtonEnabled=");
        sbA0k.append(this.A04);
        AbstractC165647oU.A1K(sbA0k, ", isStudioHeaderButtonEnabled=");
        sbA0k.append(", isFullScreenEnabled=");
        sbA0k.append(this.A03);
        sbA0k.append(", shouldShowHeader=");
        sbA0k.append(this.A06);
        sbA0k.append(", headerAlignment=");
        sbA0k.append(this.A01);
        AbstractC36440HSv.A1R(sbA0k, ", bottomSheetInitialHeightPercent=");
        sbA0k.append(", shouldShowMetaAiDonut=");
        sbA0k.append(this.A07);
        sbA0k.append(", navigationIconName=");
        sbA0k.append(this.A00);
        sbA0k.append(", headerIconTintColor=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
