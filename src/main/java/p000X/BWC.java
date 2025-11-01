package p000X;

/* loaded from: classes6.dex */
public final class BWC extends C0JW implements U8T {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public String A04;
    public String A05;

    @Override // p000X.U8T
    public long BD4() {
        return this.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BWC) {
                BWC bwc = (BWC) obj;
                if (this.A03 != bwc.A03 || !C24750yX.areEqual(this.A05, bwc.A05) || !C24750yX.areEqual(this.A04, bwc.A04) || this.A00 != bwc.A00 || this.A01 != bwc.A01 || this.A02 != bwc.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (((AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A05, AnonymousClass002.A00(this.A03))) + this.A00) * 31) + this.A01) * 31;
        long j = this.A02;
        return iA04 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MDCoreThreadImageDelta(sequenceId=");
        sbA0k.append(this.A03);
        sbA0k.append(", threadId=");
        sbA0k.append(this.A05);
        sbA0k.append(", imageUri=");
        sbA0k.append(this.A04);
        sbA0k.append(", imageHeight=");
        sbA0k.append(this.A00);
        sbA0k.append(", imageWidth=");
        sbA0k.append(this.A01);
        sbA0k.append(", lastActivityTimestamp=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
