package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Ere, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31739Ere extends C0JW {
    public long A00;
    public Integer A01;
    public Long A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31739Ere) {
                C31739Ere c31739Ere = (C31739Ere) obj;
                if (!C24750yX.areEqual(this.A02, c31739Ere.A02) || !C24750yX.areEqual(this.A03, c31739Ere.A03) || this.A00 != c31739Ere.A00 || this.A01 != c31739Ere.A01 || !C24750yX.areEqual(this.A09, c31739Ere.A09) || !C24750yX.areEqual(this.A08, c31739Ere.A08) || !C24750yX.areEqual(this.A07, c31739Ere.A07) || !C24750yX.areEqual(this.A05, c31739Ere.A05) || !C24750yX.areEqual(this.A04, c31739Ere.A04) || !C24750yX.areEqual(this.A06, c31739Ere.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iHashCode;
        int iA00 = AbstractC22364AkP.A00(this.A00, ((AnonymousClass001.A00(this.A02) * 31) + AnonymousClass001.A00(this.A03)) * 31);
        Integer num = this.A01;
        if (num == null) {
            iHashCode = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "CM_DI_PRESET_INVITE";
                    break;
                case 2:
                    str = "CM_DI_SEE_MORE";
                    break;
                default:
                    str = "CM_DI_MAIN";
                    break;
            }
            iHashCode = str.hashCode() + iIntValue;
        }
        return ((AnonymousClass001.A04(this.A05, (AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A09, (iA00 + iHashCode) * 31)) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A06);
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GroupThreadDirectInviteModel(communityId=");
        sbA0k.append(this.A02);
        sbA0k.append(", threadKeyId=");
        sbA0k.append(this.A03);
        sbA0k.append(", resultGroupThreadId=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC36434HSp.A00(29));
        Integer num = this.A01;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "CM_DI_PRESET_INVITE";
                    break;
                case 2:
                    str = "CM_DI_SEE_MORE";
                    break;
                default:
                    str = "CM_DI_MAIN";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", title=");
        sbA0k.append(this.A09);
        sbA0k.append(", subtitle=");
        sbA0k.append(this.A08);
        sbA0k.append(", secondary_subtitle=");
        sbA0k.append(this.A07);
        sbA0k.append(", profile_picture_url=");
        sbA0k.append(this.A05);
        sbA0k.append(", fallback_url=");
        sbA0k.append(this.A04);
        sbA0k.append(", secondary_profile_picture_url=");
        return AbstractC22360AkL.A0t(this.A06, sbA0k);
    }
}
