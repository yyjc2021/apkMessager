package p000X;

import java.util.List;

/* renamed from: X.JAu */
/* loaded from: classes8.dex */
public final class C40351JAu {
    public JAL A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public List A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40351JAu) {
                C40351JAu c40351JAu = (C40351JAu) obj;
                if (!C24750yX.areEqual(this.A09, c40351JAu.A09) || !C24750yX.areEqual(this.A08, c40351JAu.A08) || !C24750yX.areEqual(this.A03, c40351JAu.A03) || !C24750yX.areEqual(this.A05, c40351JAu.A05) || !C24750yX.areEqual(this.A06, c40351JAu.A06) || !C24750yX.areEqual(this.A02, c40351JAu.A02) || !C24750yX.areEqual(this.A0A, c40351JAu.A0A) || !C24750yX.areEqual(this.A00, c40351JAu.A00) || !C24750yX.areEqual(this.A07, c40351JAu.A07) || !C24750yX.areEqual(this.A04, c40351JAu.A04) || !C24750yX.areEqual(this.A01, c40351JAu.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A08, AbstractC93734aB.A03(this.A09)))))) + AnonymousClass001.A00(this.A0A)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiLookupResponseData(title=");
        sbA0k.append(this.A09);
        sbA0k.append(", subtitle=");
        sbA0k.append(this.A08);
        sbA0k.append(", bottomSubtitle=");
        AbstractC36440HSv.A1J(sbA0k, this.A03);
        sbA0k.append(this.A05);
        sbA0k.append(", mediaId=");
        sbA0k.append(this.A06);
        sbA0k.append(", bodyContent=");
        sbA0k.append(this.A02);
        sbA0k.append(", sources=");
        sbA0k.append(this.A0A);
        sbA0k.append(", attributionQuery=");
        sbA0k.append(this.A00);
        sbA0k.append(", responseId=");
        sbA0k.append(this.A07);
        sbA0k.append(", contextToken=");
        sbA0k.append(this.A04);
        sbA0k.append(", contextTokenType=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
