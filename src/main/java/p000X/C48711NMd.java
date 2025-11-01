package p000X;

import android.util.Base64;
import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.base.Preconditions;
import com.meta.common.appcontext.AppContext;

/* renamed from: X.NMd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48711NMd {
    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(String str, String str2) {
        boolean z;
        if (str != null) {
            z = str.isEmpty() ? false : true;
        }
        Preconditions.checkArgument(z);
        String strConcat = str2.concat(str);
        if (C29101Hq.A00(AppContext.A01()).contains(strConcat)) {
            C06F c06fAQD = C29101Hq.A00(AppContext.A01()).AQD();
            c06fAQD.A07(strConcat);
            c06fAQD.A0D();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(String str, String str2, byte[] bArr) {
        boolean z;
        if (str != null) {
            z = str.isEmpty() ? false : true;
        }
        Preconditions.checkArgument(z);
        String strConcat = str2.concat(str);
        A00(str, str2);
        C06F c06fAQD = C29101Hq.A00(AppContext.A01()).AQD();
        c06fAQD.A0A(strConcat, Base64.encodeToString(bArr, 3));
        c06fAQD.A0D();
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] A02(String str, String str2) {
        boolean z;
        if (str != null) {
            z = str.isEmpty() ? false : true;
        }
        Preconditions.checkArgument(z);
        String string = C29101Hq.A00(AppContext.A01()).getString(str2.concat(str), null);
        if (string != null) {
            return Base64.decode(string, 3);
        }
        C1NI.A00("SecureMessagePrefs", C0RG.A01, StringFormatUtil.formatStrLocaleSafe("Shared preferences doesn't contain %s", str2));
        return null;
    }
}
