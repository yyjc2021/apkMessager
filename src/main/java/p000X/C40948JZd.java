package p000X;

import java.util.List;

/* renamed from: X.JZd */
/* loaded from: classes8.dex */
public final class C40948JZd {
    public final C41746Jmr A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final List A05;

    public C40948JZd(C41746Jmr c41746Jmr, String str, String str2, String str3, String str4, List list) {
        C24750yX.A0G(list, 1);
        this.A05 = list;
        this.A00 = c41746Jmr;
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A01 = str4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40948JZd) {
                C40948JZd c40948JZd = (C40948JZd) obj;
                if (!C24750yX.areEqual(this.A05, c40948JZd.A05) || !C24750yX.areEqual(this.A00, c40948JZd.A00) || !C24750yX.areEqual(this.A02, c40948JZd.A02) || !C24750yX.areEqual(this.A03, c40948JZd.A03) || !C24750yX.areEqual(this.A04, c40948JZd.A04) || !C24750yX.areEqual(this.A01, c40948JZd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass002.A03(this.A00, C18N.A06(this.A05)) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WriteWithAISuggestionStreamResponse(result=");
        sbA0k.append(this.A05);
        sbA0k.append(", errorInfo=");
        sbA0k.append(this.A00);
        sbA0k.append(", metagenRequestId=");
        AbstractC36440HSv.A1P(sbA0k, this.A02);
        sbA0k.append(this.A03);
        sbA0k.append(", trackingToken=");
        sbA0k.append(this.A04);
        sbA0k.append(", everstoreId=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
