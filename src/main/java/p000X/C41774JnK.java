package p000X;

import android.net.Uri;

/* renamed from: X.JnK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41774JnK {
    public final Uri A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;

    public C41774JnK(Uri uri, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C18P.A1I(str, str2);
        C24750yX.A0G(num, 9);
        this.A02 = str;
        this.A06 = str2;
        this.A07 = str3;
        this.A03 = str4;
        this.A05 = str5;
        this.A04 = str6;
        this.A08 = str7;
        this.A00 = uri;
        this.A01 = num;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "SERVER";
            case 1:
                return "CLIENT_GALLERY_IMAGE";
            case 2:
                return "CLIENT_GALLERY_ICON";
            default:
                return "CLIENT_GALLERY_PERMISSIONS";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41774JnK) {
                C41774JnK c41774JnK = (C41774JnK) obj;
                if (!C24750yX.areEqual(this.A02, c41774JnK.A02) || !C24750yX.areEqual(this.A06, c41774JnK.A06) || !C24750yX.areEqual(this.A07, c41774JnK.A07) || !C24750yX.areEqual(this.A03, c41774JnK.A03) || !C24750yX.areEqual(this.A05, c41774JnK.A05) || !C24750yX.areEqual(this.A04, c41774JnK.A04) || !C24750yX.areEqual(this.A08, c41774JnK.A08) || !C24750yX.areEqual(this.A00, c41774JnK.A00) || this.A01 != c41774JnK.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (((((((((((AnonymousClass001.A04(this.A06, AbstractC93734aB.A03(this.A02)) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A08)) * 31) + AbstractC93734aB.A02(this.A00)) * 31;
        Integer num = this.A01;
        return iA04 + C18Q.A03(num, A00(num));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineCanvasBottomsheetItem(displayPrompt=");
        AbstractC36440HSv.A1H(sbA0k, this.A02);
        sbA0k.append(this.A06);
        sbA0k.append(", promptFbt=");
        AbstractC36440HSv.A1J(sbA0k, this.A07);
        AbstractC36440HSv.A1L(sbA0k, this.A03);
        sbA0k.append(this.A05);
        sbA0k.append(", imagineType=");
        AbstractC36440HSv.A1K(sbA0k, this.A04);
        sbA0k.append(this.A08);
        sbA0k.append(", localImageUri=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC165597oP.A00(116));
        return AbstractC22360AkL.A0t(A00(this.A01), sbA0k);
    }
}
