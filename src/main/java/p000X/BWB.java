package p000X;

/* loaded from: classes6.dex */
public final class BWB extends C0JW implements U8T {
    public long A00;
    public Long A01;
    public String A02;

    @Override // p000X.U8T
    public long BD4() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BWB) {
                BWB bwb = (BWB) obj;
                if (this.A00 != bwb.A00 || !C24750yX.areEqual(this.A02, bwb.A02) || !C24750yX.areEqual(this.A01, bwb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A04(this.A02, AbstractC22358AkJ.A03(this.A00)) + AnonymousClass001.A00(this.A01)) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MDCoreThreadThemeChangeDelta(sequenceId=");
        sbA0k.append(this.A00);
        sbA0k.append(", threadId=");
        sbA0k.append(this.A02);
        sbA0k.append(", themeFbId=");
        sbA0k.append(this.A01);
        sbA0k.append(C18M.A00(645));
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
