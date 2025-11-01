package p000X;

/* renamed from: X.Lpo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46087Lpo extends C0JW {
    public long A00;
    public Long A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46087Lpo) {
                C46087Lpo c46087Lpo = (C46087Lpo) obj;
                if (this.A00 != c46087Lpo.A00 || !C24750yX.areEqual(this.A03, c46087Lpo.A03) || !C24750yX.areEqual(this.A02, c46087Lpo.A02) || !C24750yX.areEqual(this.A01, c46087Lpo.A01) || this.A05 != c46087Lpo.A05 || this.A04 != c46087Lpo.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((AnonymousClass001.A04(this.A02, ((C18O.A00(this.A00) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A02(this.A01)) * 31, this.A05), this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaMessageData(threadId=");
        sbA0k.append(this.A00);
        sbA0k.append(", messageID=");
        sbA0k.append(this.A03);
        sbA0k.append(", attachmentID=");
        sbA0k.append(this.A02);
        sbA0k.append(", attachmentPK=");
        sbA0k.append(this.A01);
        sbA0k.append(", isSelfSent=");
        sbA0k.append(this.A05);
        sbA0k.append(", isEncrypted=");
        return AbstractC36440HSv.A0i(sbA0k, this.A04);
    }
}
