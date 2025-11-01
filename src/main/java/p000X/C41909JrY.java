package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.JrY */
/* loaded from: classes8.dex */
public final class C41909JrY {
    public final EnumC39956Ixd A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final InterfaceC60216UDy A05;
    public final boolean A06;

    public C41909JrY() {
        this(EnumC39956Ixd.A03, null, "", null, null, U5H.A01, false);
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "SUGGESTED";
            case 2:
                return "POPULAR";
            case 3:
                return "SEARCH";
            default:
                return "RECENT_CONVERSATIONS";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41909JrY) {
                C41909JrY c41909JrY = (C41909JrY) obj;
                if (this.A00 != c41909JrY.A00 || !C24750yX.areEqual(this.A03, c41909JrY.A03) || !C24750yX.areEqual(this.A04, c41909JrY.A04) || this.A01 != c41909JrY.A01 || this.A06 != c41909JrY.A06 || !C24750yX.areEqual(this.A02, c41909JrY.A02) || !C24750yX.areEqual(this.A05, c41909JrY.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (AnonymousClass001.A04(this.A03, C18N.A06(this.A00)) + C18P.A05(this.A04)) * 31;
        Integer num = this.A01;
        return C18N.A07(this.A05, (AbstractC56782gY.A01((iA04 + (num == null ? 0 : C18Q.A03(num, A00(num)))) * 31, this.A06) + AbstractC93734aB.A04(this.A02)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SearchData(loadingState=");
        sbA0k.append(this.A00);
        sbA0k.append(", searchQuery=");
        sbA0k.append(this.A03);
        sbA0k.append(", sectionId=");
        sbA0k.append(this.A04);
        sbA0k.append(", queryType=");
        Integer num = this.A01;
        sbA0k.append(num != null ? A00(num) : StrictModeDI.empty);
        sbA0k.append(", hasNextPage=");
        sbA0k.append(this.A06);
        sbA0k.append(", afterCursor=");
        sbA0k.append(this.A02);
        sbA0k.append(", personas=");
        return AnonymousClass001.A0a(this.A05, sbA0k);
    }

    public C41909JrY(EnumC39956Ixd enumC39956Ixd, Integer num, String str, String str2, String str3, InterfaceC60216UDy interfaceC60216UDy, boolean z) {
        C18O.A1P(str, 2, interfaceC60216UDy);
        this.A00 = enumC39956Ixd;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = num;
        this.A06 = z;
        this.A02 = str3;
        this.A05 = interfaceC60216UDy;
    }
}
