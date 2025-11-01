package p000X;

/* renamed from: X.JAw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40353JAw {
    public int A00;
    public int A01;
    public EnumC39826IvX A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40353JAw) {
                C40353JAw c40353JAw = (C40353JAw) obj;
                if (!C24750yX.areEqual(this.A04, c40353JAw.A04) || !C24750yX.areEqual(this.A06, c40353JAw.A06) || !C24750yX.areEqual(this.A05, c40353JAw.A05) || this.A01 != c40353JAw.A01 || this.A00 != c40353JAw.A00 || !C24750yX.areEqual(this.A03, c40353JAw.A03) || this.A02 != c40353JAw.A02 || !C24750yX.areEqual(this.A07, c40353JAw.A07) || !C24750yX.areEqual(this.A08, c40353JAw.A08) || !C24750yX.areEqual(this.A09, c40353JAw.A09) || !C24750yX.areEqual(this.A0A, c40353JAw.A0A) || this.A0B != c40353JAw.A0B) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((((AnonymousClass001.A04(this.A07, AnonymousClass002.A03(this.A02, AnonymousClass001.A04(this.A03, (((AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A06, AbstractC93734aB.A03(this.A04))) + this.A01) * 31) + this.A00) * 31))) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A09)) * 31) + AbstractC93734aB.A04(this.A0A)) * 31, this.A0B);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineEditCanvasImage(imageId=");
        AbstractC36440HSv.A1J(sbA0k, this.A04);
        sbA0k.append(this.A06);
        sbA0k.append(", imageRemoteUrl=");
        sbA0k.append(this.A05);
        sbA0k.append(", mediaWidth=");
        sbA0k.append(this.A01);
        sbA0k.append(", mediaHeight=");
        sbA0k.append(this.A00);
        sbA0k.append(", bottomSheetSessionId=");
        AbstractC36440HSv.A1L(sbA0k, this.A03);
        sbA0k.append(this.A02);
        sbA0k.append(", prompt=");
        AbstractC36440HSv.A1M(sbA0k, this.A07);
        AbstractC36440HSv.A1N(sbA0k, this.A08);
        sbA0k.append(this.A09);
        sbA0k.append(", userInteractionInfoId=");
        sbA0k.append(this.A0A);
        sbA0k.append(", hasBeenEdited=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0B);
    }
}
