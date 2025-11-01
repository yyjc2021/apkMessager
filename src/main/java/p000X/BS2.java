package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes6.dex */
public final class BS2 extends C0JW {
    public final int A00;
    public final Drawable A01;
    public final Uri A02;
    public final EnumC78663l7 A03;
    public final InterfaceC30058E6v A04;
    public final String A05;
    public final String A06;
    public final Integer A07;

    public BS2(Drawable drawable, Uri uri, EnumC78663l7 enumC78663l7, InterfaceC30058E6v interfaceC30058E6v, Integer num, String str, String str2, int i) {
        C24750yX.A0G(num, 8);
        this.A00 = i;
        this.A05 = str;
        this.A04 = interfaceC30058E6v;
        this.A06 = str2;
        this.A03 = enumC78663l7;
        this.A02 = uri;
        this.A01 = drawable;
        this.A07 = num;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "SAVED";
            case 2:
                return "SEARCH";
            case 3:
                return "NONE";
            default:
                return "RECENT";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BS2) {
                BS2 bs2 = (BS2) obj;
                if (this.A00 != bs2.A00 || !C24750yX.areEqual(this.A05, bs2.A05) || !C24750yX.areEqual(this.A04, bs2.A04) || !C24750yX.areEqual(this.A06, bs2.A06) || this.A03 != bs2.A03 || !C24750yX.areEqual(this.A02, bs2.A02) || !C24750yX.areEqual(this.A01, bs2.A01) || this.A07 != bs2.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (((((AnonymousClass001.A04(this.A06, AnonymousClass002.A03(this.A04, AnonymousClass001.A04(this.A05, this.A00 * 31))) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A01)) * 31;
        Integer num = this.A07;
        return iA04 + C18Q.A03(num, A00(num));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NavigationTabModel(id=");
        sbA0k.append(this.A00);
        sbA0k.append(", contentDescription=");
        sbA0k.append(this.A05);
        sbA0k.append(", sendSurface=");
        sbA0k.append(this.A04);
        sbA0k.append(", searchQuery=");
        sbA0k.append(this.A06);
        sbA0k.append(", iconName=");
        sbA0k.append(this.A03);
        sbA0k.append(", imageUri=");
        sbA0k.append(this.A02);
        sbA0k.append(", errorDrawable=");
        sbA0k.append(this.A01);
        sbA0k.append(", tabType=");
        Integer num = this.A07;
        return AbstractC22360AkL.A0t(num != null ? A00(num) : StrictModeDI.empty, sbA0k);
    }
}
