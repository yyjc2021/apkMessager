package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.KOm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42864KOm implements InterfaceC44494Kxb {
    public final C41767JnC A00;
    public final C41767JnC A01;
    public final JZI A02;
    public final Integer A03;

    public C42864KOm(C41767JnC c41767JnC, C41767JnC c41767JnC2, JZI jzi, Integer num) {
        this.A01 = c41767JnC;
        this.A00 = c41767JnC2;
        this.A02 = jzi;
        this.A03 = num;
    }

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "media_images";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42864KOm) {
                C42864KOm c42864KOm = (C42864KOm) obj;
                if (!C24750yX.areEqual(this.A01, c42864KOm.A01) || !C24750yX.areEqual(this.A00, c42864KOm.A00) || !C24750yX.areEqual(this.A02, c42864KOm.A02) || this.A03 != c42864KOm.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04 = 0;
        int iA03 = (AnonymousClass002.A03(this.A00, C18N.A06(this.A01)) + AnonymousClass001.A00(this.A02)) * 31;
        Integer num = this.A03;
        if (num != null) {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "FETCHED";
                    break;
                case 2:
                    str = "FAILED";
                    break;
                default:
                    str = "FETCHING";
                    break;
            }
            iA04 = AbstractC22353AkE.A04(str, iIntValue);
        }
        return iA03 + iA04;
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RichResponseMediaImagesContent(preview=");
        sbA0k.append(this.A01);
        sbA0k.append(", full=");
        sbA0k.append(this.A00);
        sbA0k.append(", source=");
        sbA0k.append(this.A02);
        sbA0k.append(", assetQueryStatus=");
        Integer num = this.A03;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "FETCHED";
                    break;
                case 2:
                    str = "FAILED";
                    break;
                default:
                    str = "FETCHING";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        return AbstractC22360AkL.A0t(str, sbA0k);
    }
}
