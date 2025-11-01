package p000X;

/* loaded from: classes6.dex */
public final class BWF extends C0JW implements InterfaceC22344Ak5 {
    public final CQ1 A00;
    public final C6FS A01;
    public final CharSequence A02;
    public final Integer A03;
    public final boolean A04;

    public BWF(CQ1 cq1, CharSequence charSequence, Integer num, boolean z) {
        C18Q.A0W(charSequence, cq1, num);
        this.A02 = charSequence;
        this.A00 = cq1;
        this.A03 = num;
        this.A04 = z;
        this.A01 = C6FS.A0D;
    }

    @Override // p000X.InterfaceC1519178w
    public C6FS AX7() {
        return this.A01;
    }

    @Override // p000X.InterfaceC1519178w
    public /* synthetic */ int BAW() {
        return this.A01.requiredCapability;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BWF) {
                BWF bwf = (BWF) obj;
                if (!C24750yX.areEqual(this.A02, bwf.A02) || !C24750yX.areEqual(this.A00, bwf.A00) || this.A03 != bwf.A03 || this.A04 != bwf.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A00, C18N.A06(this.A02));
        int iIntValue = this.A03.intValue();
        return AbstractC93734aB.A00(AbstractC93754aD.A05(1 != iIntValue ? "RENUX" : "TRAINING", iIntValue, iA03), this.A04);
    }
}
