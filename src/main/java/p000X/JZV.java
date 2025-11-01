package p000X;

import android.net.Uri;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class JZV {
    public final Uri A00;
    public final Integer A01;
    public final Integer A02;
    public final Integer A03;
    public final String A04;
    public final String A05;

    @NeverInline
    public JZV(Uri uri, Integer num, Integer num2, Integer num3, String str, String str2) {
        C18P.A1J(str, uri);
        this.A04 = str;
        this.A05 = str2;
        this.A00 = uri;
        this.A02 = num;
        this.A03 = num2;
        this.A01 = num3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZV) {
                JZV jzv = (JZV) obj;
                if (!C24750yX.areEqual(this.A04, jzv.A04) || !C24750yX.areEqual(this.A05, jzv.A05) || !C24750yX.areEqual(this.A00, jzv.A00) || this.A02 != jzv.A02 || !C24750yX.areEqual(this.A03, jzv.A03) || !C24750yX.areEqual(this.A01, jzv.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04;
        int iA03 = AnonymousClass002.A03(this.A00, (AbstractC93734aB.A03(this.A04) + C18P.A05(this.A05)) * 31);
        Integer num = this.A02;
        if (num == null) {
            iA04 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    str = "VIDEO";
                    break;
                case 2:
                    str = "OTHER";
                    break;
                default:
                    str = "PHOTO";
                    break;
            }
            iA04 = AbstractC22353AkE.A04(str, iIntValue);
        }
        return ((((iA03 + iA04) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PickedMedia(mediaId=");
        sbA0k.append(this.A04);
        sbA0k.append(", thumbnailPath=");
        sbA0k.append(this.A05);
        sbA0k.append(", originalUri=");
        sbA0k.append(this.A00);
        sbA0k.append(", mediaType=");
        Integer num = this.A02;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "VIDEO";
                    break;
                case 2:
                    str = "OTHER";
                    break;
                default:
                    str = "PHOTO";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", width=");
        sbA0k.append(this.A03);
        sbA0k.append(", height=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
