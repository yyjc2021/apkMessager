package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes6.dex */
public final class CZI {
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZI) {
                CZI czi = (CZI) obj;
                if (this.A00 != czi.A00 || !C24750yX.areEqual(this.A02, czi.A02) || !C24750yX.areEqual(this.A03, czi.A03) || !C24750yX.areEqual(this.A05, czi.A05) || !C24750yX.areEqual(this.A06, czi.A06) || !C24750yX.areEqual(this.A07, czi.A07) || !C24750yX.areEqual(this.A01, czi.A01) || !C24750yX.areEqual(this.A04, czi.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04;
        Integer num = this.A00;
        if (num == null) {
            iA04 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "CUSTOM";
                    break;
                case 2:
                    str = "META_AI_VOICE";
                    break;
                case 3:
                    str = "PUBLIC_FIGURE";
                    break;
                default:
                    str = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                    break;
            }
            iA04 = AbstractC22353AkE.A04(str, iIntValue);
        }
        return (((((((((((((iA04 * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIVoiceOption(category=");
        Integer num = this.A00;
        sbA0k.append(num != null ? AbstractC26620Cgk.A00(num) : StrictModeDI.empty);
        sbA0k.append(", identifier=");
        sbA0k.append(this.A02);
        sbA0k.append(", name=");
        sbA0k.append(this.A03);
        sbA0k.append(", sampleAudioUrl=");
        sbA0k.append(this.A05);
        sbA0k.append(", subTitle=");
        sbA0k.append(this.A06);
        sbA0k.append(", thumbnailUrl=");
        sbA0k.append(this.A07);
        sbA0k.append(", displayCategoryName=");
        sbA0k.append(this.A01);
        sbA0k.append(", ringColor=");
        return AbstractC22360AkL.A0t(this.A04, sbA0k);
    }
}
