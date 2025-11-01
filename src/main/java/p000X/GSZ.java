package p000X;

import android.content.Context;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GSZ {
    public int A00;
    public EnumC34131dQ A01;
    public G2C A02;
    public EnumC1083756x A03;
    public CharSequence A04;
    public Set A07 = AnonymousClass001.A0x();
    public String A05 = "";
    public String A06 = "";

    public static GSZ A00(Object obj) {
        C24750yX.A0G(obj, 0);
        return new GSZ();
    }

    public static void A01(Context context, GSZ gsz, int i) {
        gsz.A07(context.getString(i));
    }

    public static void A02(Context context, GSZ gsz, int i) {
        gsz.A06(context.getString(i));
    }

    public static void A03(Context context, GSZ gsz, int i) {
        gsz.A06(context.getString(i));
        gsz.A07(context.getString(i));
    }

    public static void A04(GSZ gsz, String str) {
        if (gsz.A07.contains(str)) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(gsz.A07);
        gsz.A07 = hashSetA0y;
        hashSetA0y.add(str);
    }

    public void A05(EnumC34131dQ enumC34131dQ) {
        this.A01 = enumC34131dQ;
        A04(this, "icon");
    }

    public void A06(CharSequence charSequence) {
        this.A04 = charSequence;
        C2N6.A07(charSequence, "title");
        A04(this, "title");
    }

    public void A07(String str) {
        this.A06 = str;
        C2N6.A07(str, "description");
    }
}
