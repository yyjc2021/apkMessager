package p000X;

/* renamed from: X.JAo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40345JAo {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40345JAo) {
                C40345JAo c40345JAo = (C40345JAo) obj;
                if (!C24750yX.areEqual(this.A04, c40345JAo.A04) || !C24750yX.areEqual(this.A02, c40345JAo.A02) || !C24750yX.areEqual(this.A01, c40345JAo.A01) || !C24750yX.areEqual(this.A03, c40345JAo.A03) || !C24750yX.areEqual(this.A06, c40345JAo.A06) || !C24750yX.areEqual(this.A00, c40345JAo.A00) || !C24750yX.areEqual(this.A05, c40345JAo.A05) || this.A07 != c40345JAo.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass001.A04(this.A00, (AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A04)))) + C18P.A05(this.A06)) * 31) + AbstractC93734aB.A04(this.A05)) * 31, this.A07);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WriteWithAIResponse(result=");
        AbstractC36440HSv.A1M(sbA0k, this.A04);
        sbA0k.append(this.A02);
        sbA0k.append(", metagenRequestId=");
        AbstractC36440HSv.A1N(sbA0k, this.A01);
        sbA0k.append(this.A03);
        sbA0k.append(", trackingToken=");
        sbA0k.append(this.A06);
        sbA0k.append(", bottomsheetSessionId=");
        sbA0k.append(this.A00);
        sbA0k.append(", suggestionId=");
        sbA0k.append(this.A05);
        sbA0k.append(", isPrefetched=");
        return AbstractC36440HSv.A0i(sbA0k, this.A07);
    }
}
