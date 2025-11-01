package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetUserModel;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.BQi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23905BQi extends C0JW {
    public FbUserSession A00;
    public RestrictUserBottomSheetUserModel A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23905BQi) {
                C23905BQi c23905BQi = (C23905BQi) obj;
                if (!C24750yX.areEqual(this.A00, c23905BQi.A00) || !C24750yX.areEqual(this.A01, c23905BQi.A01) || !C24750yX.areEqual(this.A05, c23905BQi.A05) || !C24750yX.areEqual(this.A03, c23905BQi.A03) || !C24750yX.areEqual(this.A06, c23905BQi.A06) || !C24750yX.areEqual(this.A04, c23905BQi.A04) || this.A07 != c23905BQi.A07 || this.A02 != c23905BQi.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01(AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A05, AnonymousClass002.A03(this.A01, C18N.A06(this.A00)))))), this.A07);
        int iIntValue = this.A02.intValue();
        return iA01 + AbstractC22353AkE.A04(1 != iIntValue ? "RESTRICT" : "UNRESTRICT", iIntValue);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RestrictUserBottomSheetViewModel(fbUserSession=");
        sbA0k.append(this.A00);
        sbA0k.append(", user=");
        sbA0k.append(this.A01);
        sbA0k.append(", headerText=");
        sbA0k.append(this.A05);
        sbA0k.append(", bodyText=");
        sbA0k.append(this.A03);
        sbA0k.append(", learnMoreText=");
        sbA0k.append(this.A06);
        sbA0k.append(AbstractC36434HSp.A00(61));
        sbA0k.append(this.A04);
        sbA0k.append(", operationInProgress=");
        sbA0k.append(this.A07);
        sbA0k.append(", operation=");
        Integer num = this.A02;
        return AbstractC22360AkL.A0t(num != null ? 1 - num.intValue() != 0 ? "RESTRICT" : "UNRESTRICT" : StrictModeDI.empty, sbA0k);
    }
}
