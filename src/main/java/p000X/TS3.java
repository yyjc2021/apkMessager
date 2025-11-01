package p000X;

import android.os.BaseBundle;

/* loaded from: classes11.dex */
public final class TS3 {
    public C63082tI A00;
    public String A01;

    public static void A00(BaseBundle baseBundle, TS3 ts3, String str) {
        ts3.A00.A0D(str, baseBundle.getString(str));
        ts3.A03();
    }

    public static void A01(BaseBundle baseBundle, TS3 ts3, String str) {
        ts3.A00.A0D(str, baseBundle.getString(str));
    }

    public static boolean A02(TS3 ts3) {
        return ts3.A00.A0F();
    }

    public void A03() {
        C63082tI c63082tI = this.A00;
        c63082tI.A0D(C18M.A00(32), this.A01);
        c63082tI.A09();
    }
}
