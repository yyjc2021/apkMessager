package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.stickers.model.Sticker;
import java.util.List;

/* renamed from: X.9Hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C194929Hh extends C0JW {

    /* renamed from: $t */
    public final int f670$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;

    public C194929Hh(InterfaceC1519178w interfaceC1519178w, InterfaceC22064Af0 interfaceC22064Af0, Integer num, String str, String str2, String str3, String str4, String str5, List list, long j) {
        this.f670$t = 1;
        AbstractC165637oT.A1O(num, list);
        this.A00 = j;
        this.A04 = interfaceC22064Af0;
        this.A09 = str;
        this.A08 = str2;
        this.A06 = str3;
        this.A02 = interfaceC1519178w;
        this.A07 = str4;
        this.A01 = num;
        this.A03 = list;
        this.A05 = str5;
    }

    public boolean equals(Object obj) {
        C194929Hh c194929Hh;
        if (this.f670$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C194929Hh)) {
                return false;
            }
            c194929Hh = (C194929Hh) obj;
            if (c194929Hh.f670$t != 1 || this.A00 != c194929Hh.A00 || !C24750yX.areEqual(this.A04, c194929Hh.A04) || !C24750yX.areEqual(this.A09, c194929Hh.A09) || !C24750yX.areEqual(this.A08, c194929Hh.A08) || !C24750yX.areEqual(this.A06, c194929Hh.A06) || !C24750yX.areEqual(this.A02, c194929Hh.A02) || !C24750yX.areEqual(this.A07, c194929Hh.A07) || this.A01 != c194929Hh.A01 || !C24750yX.areEqual(this.A03, c194929Hh.A03)) {
                return false;
            }
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C194929Hh)) {
                return false;
            }
            c194929Hh = (C194929Hh) obj;
            if (c194929Hh.f670$t != 0 || this.A00 != c194929Hh.A00 || !C24750yX.areEqual(this.A09, c194929Hh.A09) || this.A04 != c194929Hh.A04 || !C24750yX.areEqual(this.A08, c194929Hh.A08) || !C24750yX.areEqual(this.A07, c194929Hh.A07) || !C24750yX.areEqual(this.A06, c194929Hh.A06) || !C24750yX.areEqual(this.A03, c194929Hh.A03) || !C24750yX.areEqual(this.A02, c194929Hh.A02) || this.A01 != c194929Hh.A01) {
                return false;
            }
        }
        return C24750yX.areEqual(this.A05, c194929Hh.A05);
    }

    public int hashCode() {
        int iA03;
        Object obj;
        int iHashCode;
        int i = this.f670$t;
        int iA00 = C18O.A00(this.A00) * 31;
        if (i == 0) {
            iA03 = (((((((((AnonymousClass002.A03(this.A04, AnonymousClass001.A04(this.A09, iA00)) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31;
            obj = this.A01;
            if (obj == null) {
                iHashCode = 0;
            }
            return ((iA03 + iHashCode) * 31) + AbstractC93734aB.A04(this.A05);
        }
        int iA04 = (((AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A09, (iA00 + AnonymousClass001.A00(this.A04)) * 31))) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A07)) * 31;
        int iA01 = AnonymousClass001.A01(this.A01);
        iA03 = AbstractC93754aD.A05(1 != iA01 ? "VIDEO" : "PRODUCT", iA01, iA04);
        obj = this.A03;
        iHashCode = obj.hashCode();
        return ((iA03 + iHashCode) * 31) + AbstractC93734aB.A04(this.A05);
    }

    public String toString() {
        if (1 - this.f670$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Subattachment(attachmentIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", xmaMedia=");
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC93724aA.A00(226));
        sbA0k.append(this.A09);
        sbA0k.append(", subtitleText=");
        sbA0k.append(this.A08);
        sbA0k.append(", faviconUrl=");
        sbA0k.append(this.A06);
        sbA0k.append(", cta=");
        sbA0k.append(this.A02);
        sbA0k.append(", previewUrl=");
        sbA0k.append(this.A07);
        sbA0k.append(", attachmentContentType=");
        Number number = (Number) this.A01;
        sbA0k.append(number != null ? 1 - number.intValue() != 0 ? "VIDEO" : "PRODUCT" : StrictModeDI.empty);
        sbA0k.append(", ctas=");
        sbA0k.append(this.A03);
        sbA0k.append(", bodyText=");
        sbA0k.append(this.A05);
        return C18P.A0o(sbA0k);
    }

    public C194929Hh(Sticker sticker, EnumC78663l7 enumC78663l7, C9YZ c9yz, Long l, String str, String str2, String str3, String str4, String str5, int i, long j) {
        this.f670$t = 0;
        str2 = (i & 8) != 0 ? null : str2;
        str3 = (i & 16) != 0 ? null : str3;
        str4 = (i & 32) != 0 ? null : str4;
        sticker = (i & 64) != 0 ? null : sticker;
        l = (i & 128) != 0 ? null : l;
        enumC78663l7 = (i & 256) != 0 ? null : enumC78663l7;
        str5 = (i & 512) != 0 ? null : str5;
        this.f670$t = 0;
        C24750yX.A0G(str, 2);
        this.A00 = j;
        this.A09 = str;
        this.A04 = c9yz;
        this.A08 = str2;
        this.A07 = str3;
        this.A06 = str4;
        this.A03 = sticker;
        this.A02 = l;
        this.A01 = enumC78663l7;
        this.A05 = str5;
    }
}
