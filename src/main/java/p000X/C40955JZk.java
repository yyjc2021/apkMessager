package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JZk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40955JZk {
    public int A00;
    public EnumC39811IvI A01;
    public EnumC39904Iwn A02;
    public Integer A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;

    public C40955JZk(EnumC39811IvI enumC39811IvI, EnumC39904Iwn enumC39904Iwn, Integer num, String str, String str2, String str3, List list, int i) {
        AbstractC165617oR.A1U(enumC39811IvI, 6, list);
        this.A02 = enumC39904Iwn;
        this.A04 = str;
        this.A06 = str2;
        this.A05 = str3;
        this.A00 = i;
        this.A01 = enumC39811IvI;
        this.A03 = num;
        this.A07 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40955JZk) {
                C40955JZk c40955JZk = (C40955JZk) obj;
                if (this.A02 != c40955JZk.A02 || !C24750yX.areEqual(this.A04, c40955JZk.A04) || !C24750yX.areEqual(this.A06, c40955JZk.A06) || !C24750yX.areEqual(this.A05, c40955JZk.A05) || this.A00 != c40955JZk.A00 || this.A01 != c40955JZk.A01 || this.A03 != c40955JZk.A03 || !C24750yX.areEqual(this.A07, c40955JZk.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = 0;
        int iA03 = AnonymousClass002.A03(this.A01, (((AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A04, C18N.A06(this.A02))) + C18P.A05(this.A05)) * 31) + this.A00) * 31);
        Integer num = this.A03;
        if (num != null) {
            int iIntValue = num.intValue();
            iA04 = AbstractC22353AkE.A04(1 != iIntValue ? "H_SCROLL" : "V_SCROLL", iIntValue);
        }
        return C18N.A07(this.A07, (iA03 + iA04) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineCanvasHeader(type=");
        sbA0k.append(this.A02);
        sbA0k.append(", imageId=");
        AbstractC36440HSv.A1G(sbA0k, this.A04);
        AbstractC36440HSv.A1J(sbA0k, this.A06);
        sbA0k.append(this.A05);
        sbA0k.append(", maxSelections=");
        sbA0k.append(this.A00);
        sbA0k.append(", suggestionLayout=");
        sbA0k.append(this.A01);
        sbA0k.append(", sectionLayout=");
        Integer num = this.A03;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "H_SCROLL" : "V_SCROLL" : StrictModeDI.empty);
        sbA0k.append(", bottomsheetItems=");
        return AnonymousClass001.A0a(this.A07, sbA0k);
    }
}
