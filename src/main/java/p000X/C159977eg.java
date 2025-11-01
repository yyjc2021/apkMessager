package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.7eg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159977eg implements InterfaceC44494Kxb {
    public C42860KOi A00;
    public C42864KOm A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public boolean A05;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "rich_list_item_layout";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return this.A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C159977eg) {
                C159977eg c159977eg = (C159977eg) obj;
                if (!C24750yX.areEqual(this.A00, c159977eg.A00) || !C24750yX.areEqual(this.A01, c159977eg.A01) || this.A02 != c159977eg.A02 || this.A04 != c159977eg.A04 || this.A03 != c159977eg.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA03 = AnonymousClass002.A03(this.A01, C18N.A06(this.A00));
        int iIntValue = this.A02.intValue();
        int iA05 = AbstractC93754aD.A05(1 != iIntValue ? "START" : "END", iIntValue, iA03);
        int iIntValue2 = this.A04.intValue();
        int iA052 = AbstractC93754aD.A05(1 != iIntValue2 ? "TOP" : "CENTER", iIntValue2, iA05);
        int iIntValue3 = this.A03.intValue();
        switch (iIntValue3) {
            case 1:
                str = "SQUARE";
                break;
            case 2:
                str = "VERTICAL";
                break;
            default:
                str = "CIRCLE";
                break;
        }
        return iA052 + str.hashCode() + iIntValue3;
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RichListItemLayoutSectionContent(textContent=");
        sbA0k.append(this.A00);
        sbA0k.append(", mediaContent=");
        sbA0k.append(this.A01);
        sbA0k.append(", mediaHorizontalAlignment=");
        Integer num = this.A02;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "START" : "END" : StrictModeDI.empty);
        sbA0k.append(", mediaVerticalAlignment=");
        Integer num2 = this.A04;
        sbA0k.append(num2 != null ? 1 - num2.intValue() != 0 ? "TOP" : "CENTER" : StrictModeDI.empty);
        sbA0k.append(", mediaShape=");
        Integer num3 = this.A03;
        if (num3 != null) {
            switch (num3.intValue()) {
                case 1:
                    str = "SQUARE";
                    break;
                case 2:
                    str = "VERTICAL";
                    break;
                default:
                    str = "CIRCLE";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        return C18P.A0o(sbA0k);
    }
}
