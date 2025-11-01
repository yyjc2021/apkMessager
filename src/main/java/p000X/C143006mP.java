package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Base64;
import java.io.File;
import java.nio.charset.Charset;

/* renamed from: X.6mP */
/* loaded from: classes4.dex */
public final class C143006mP {
    public static final C143006mP A00 = new C143006mP();

    public static final String A00(Context context, Uri uri, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(AbstractC10760Rg.A0Z("media_platform_tam_uri_local_file_mapping_", str), 0);
        C24750yX.A0C(sharedPreferences);
        C66O c66o = C66O.A00;
        Uri uriBuild = uri.buildUpon().scheme("https").clearQuery().build();
        C24750yX.A0C(uriBuild);
        return sharedPreferences.getString(c66o.A00(uriBuild).toString(), null);
    }

    public static final String A01(String str) {
        String strA03 = C24750yX.A03(C66O.A00.A00(AbstractC93734aB.A0F(str)));
        Charset charsetForName = Charset.forName("UTF-8");
        C24750yX.A0C(charsetForName);
        return C0DI.A03(AbstractC93744aC.A1Z(strA03, charsetForName));
    }

    public static final void A02(Context context, Uri uri, Uri uri2, String str) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(uri, 2);
        String strA00 = A00(context, uri, str);
        String path = uri2.getPath();
        if (path != null) {
            File file = new File(path);
            if (file.exists()) {
                if (strA00 == null || !AnonymousClass001.A0G(strA00).equals(file)) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(AbstractC10760Rg.A0Z("media_platform_tam_uri_local_file_mapping_", str), 0);
                    C24750yX.A0C(sharedPreferences);
                    C66O c66o = C66O.A00;
                    Uri uriBuild = uri.buildUpon().scheme("https").clearQuery().build();
                    C24750yX.A0C(uriBuild);
                    sharedPreferences.edit().putString(c66o.A00(uriBuild).toString(), file.toString()).apply();
                }
            }
        }
    }

    public final Uri A03(Uri uri, C1290166a c1290166a, C1291466p c1291466p, File file, String str) {
        C24750yX.A0G(file, 2);
        int i = c1291466p.A02;
        String str2 = c1291466p.A0F;
        byte[] bArr = c1291466p.A0Q;
        int i2 = c1291466p.A03;
        return A04(uri, c1290166a, file, str2, c1291466p.A0K, c1291466p.A0L, str, bArr, c1291466p.A0R, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Uri A04(Uri uri, C1290166a c1290166a, File file, String str, String str2, String str3, String str4, byte[] bArr, byte[] bArr2, int i, int i2) {
        String strEncodeToString;
        boolean z;
        int iA00;
        if (uri != null) {
            return uri;
        }
        if (str3 != null) {
            strEncodeToString = A01(str3);
        } else {
            if (str4 == null) {
                if (bArr == null) {
                    return null;
                }
                strEncodeToString = Base64.encodeToString(bArr, 11);
                C24750yX.A0C(strEncodeToString);
                z = true;
                z = true;
                if (c1290166a == null || !c1290166a.A0G) {
                    iA00 = i;
                } else {
                    Integer num = C0RG.A0C;
                    if (i2 == AbstractC1291666r.A00(num) && ((i != AbstractC1291566q.A00(num) || i2 != AbstractC1291666r.A00(num) || c1290166a.A07) && bArr2 != null && str2 != null)) {
                        iA00 = AbstractC1291566q.A00(num);
                        if (Integer.valueOf(iA00) == null) {
                        }
                    }
                }
                return Uri.fromFile(C5KD.A01(file, strEncodeToString, str, iA00, z, z));
            }
            strEncodeToString = A01(str4);
        }
        boolean z2 = false;
        if (str3 != null || str4 != null) {
            z = false;
            if (str3 == null && str4 == null) {
            }
            if (c1290166a == null) {
                iA00 = i;
            }
            return Uri.fromFile(C5KD.A01(file, strEncodeToString, str, iA00, z, z2));
        }
        z = true;
        z2 = true;
        if (c1290166a == null) {
        }
        return Uri.fromFile(C5KD.A01(file, strEncodeToString, str, iA00, z, z2));
    }
}
