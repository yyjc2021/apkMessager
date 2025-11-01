package p000X;

/* loaded from: classes6.dex */
public final class BWD extends C0JW implements U8T {
    public long A00;
    public long A01;
    public Object A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // p000X.U8T
    public long BD4() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BWD) {
                BWD bwd = (BWD) obj;
                if (this.A00 != bwd.A00 || !C24750yX.areEqual(this.A06, bwd.A06) || !C24750yX.areEqual(this.A02, bwd.A02) || !C24750yX.areEqual(this.A03, bwd.A03) || !C24750yX.areEqual(this.A05, bwd.A05) || !C24750yX.areEqual(this.A04, bwd.A04) || this.A01 != bwd.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A03, (AnonymousClass001.A04(this.A06, AnonymousClass002.A00(this.A00)) + AnonymousClass001.A00(this.A02)) * 31)) + AbstractC93734aB.A04(this.A04)) * 31;
        long j = this.A01;
        return iA04 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MDCoreAddMessageDeltaModel(sequenceId=");
        sbA0k.append(this.A00);
        sbA0k.append(", threadId=");
        sbA0k.append(this.A06);
        sbA0k.append(", newMessage=");
        sbA0k.append(this.A02);
        sbA0k.append(ECE.A00(1));
        sbA0k.append(this.A03);
        sbA0k.append(", senderId=");
        sbA0k.append(this.A05);
        sbA0k.append(AbstractC56223RyW.A00(0));
        sbA0k.append(this.A04);
        sbA0k.append(", timestampMs=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
