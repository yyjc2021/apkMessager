package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;

/* loaded from: classes6.dex */
public final class D5V {
    public final CZ9 A00;
    public final CQC A01;
    public final List A02;
    public final Integer A03;

    public D5V(CZ9 cz9, CQC cqc, Integer num, List list) {
        this.A01 = cqc;
        this.A02 = list;
        this.A00 = cz9;
        this.A03 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof D5V) {
                D5V d5v = (D5V) obj;
                if (!C24750yX.areEqual(this.A01, d5v.A01) || !C24750yX.areEqual(this.A02, d5v.A02) || !C24750yX.areEqual(this.A00, d5v.A00) || this.A03 != d5v.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04;
        int iA03 = (AnonymousClass002.A03(this.A02, C18N.A06(this.A01)) + AnonymousClass001.A00(this.A00)) * 31;
        Integer num = this.A03;
        if (num == null) {
            iA04 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "SELECTED";
                    break;
                case 2:
                    str = "LIST";
                    break;
                default:
                    str = "NULL_STATE";
                    break;
            }
            iA04 = AbstractC22353AkE.A04(str, iIntValue);
        }
        return (iA03 + iA04) * 31;
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiCustomizationModes(state=");
        sbA0k.append(this.A01);
        sbA0k.append(", content=");
        sbA0k.append(this.A02);
        sbA0k.append(", selectedMode=");
        sbA0k.append(this.A00);
        sbA0k.append(", componentState=");
        Integer num = this.A03;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "SELECTED";
                    break;
                case 2:
                    str = "LIST";
                    break;
                default:
                    str = "NULL_STATE";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", nullState=");
        return AnonymousClass001.A0a(null, sbA0k);
    }

    public D5V() {
        this(null, C25873CHt.A00, null, C17700kr.A00);
    }
}
