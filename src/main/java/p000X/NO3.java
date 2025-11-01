package p000X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import com.spotify.sdk.android.auth.AuthorizationRequest;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public final class NO3 {
    public static final String[] A03 = {".debug", ".canary", ".partners", ""};
    public static final String[] A04 = {"25a9b2d2745c098361edaa3b87936dc29a28e7f1", "80abdd17dcc4cb3a33815d354355bf87c9378624", "88df4d670ed5e01fc7b3eff13b63258628ff5a00", "d834ae340d1e854c5f4092722f9788216d9221e5", "1cbedd9e7345f64649bad2b493a20d9eea955352", "4b3d76a2de89033ea830f476a1f815692938e33b"};
    public Activity A00;
    public AuthorizationRequest A01;
    public C47875Mpk A02;

    public static Intent A00(Context context, C47875Mpk c47875Mpk) {
        String[] strArr = A03;
        int i = 0;
        do {
            String strA0Z = AbstractC10760Rg.A0Z("com.spotify.music", strArr[i]);
            Intent intentA08 = AnonymousClass001.A08("com.spotify.sso.action.START_AUTH_FLOW");
            intentA08.setPackage(strA0Z);
            ComponentName componentNameResolveActivity = intentA08.resolveActivity(context.getPackageManager());
            if (componentNameResolveActivity != null && A02(context, c47875Mpk, componentNameResolveActivity.getPackageName())) {
                return intentA08;
            }
            i++;
        } while (i < 4);
        return null;
    }

    public static boolean A01(Context context) throws PackageManager.NameNotFoundException {
        C47875Mpk c47875Mpk = new C47875Mpk();
        String[] strArr = A03;
        int i = 0;
        do {
            String strA0Z = AbstractC10760Rg.A0Z("com.spotify.music", strArr[i]);
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(strA0Z, 0);
                if (A02(context, c47875Mpk, strA0Z)) {
                    return packageInfo.versionCode >= 132384743;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            i++;
        } while (i < 4);
        return false;
    }

    public static boolean A02(Context context, C47875Mpk c47875Mpk, String str) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 134217728);
            SigningInfo signingInfo = packageInfo.signingInfo;
            if (signingInfo == null) {
                return false;
            }
            return signingInfo.hasMultipleSigners() ? A03(c47875Mpk, packageInfo.signingInfo.getApkContentsSigners()) : A03(c47875Mpk, packageInfo.signingInfo.getSigningCertificateHistory());
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean A03(C47875Mpk c47875Mpk, Signature[] signatureArr) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        int length;
        String str;
        if (signatureArr != null && (length = signatureArr.length) != 0) {
            int i = 0;
            do {
                String charsString = signatureArr[i].toCharsString();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                    byte[] bytes = charsString.getBytes("UTF-8");
                    messageDigest.update(bytes, 0, bytes.length);
                    byte[] bArrDigest = messageDigest.digest();
                    int length2 = bArrDigest.length;
                    char[] cArr = new char[length2 * 2];
                    for (int i2 = 0; i2 < length2; i2++) {
                        int i3 = bArrDigest[i2] & 255;
                        int i4 = i2 * 2;
                        char[] cArr2 = c47875Mpk.A00;
                        cArr[i4] = cArr2[i3 >>> 4];
                        cArr[i4 + 1] = cArr2[i3 & 15];
                    }
                    str = new String(cArr);
                } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
                    str = null;
                }
                String[] strArr = A04;
                int i5 = 0;
                while (!strArr[i5].equalsIgnoreCase(str)) {
                    i5++;
                    if (i5 < 6) {
                    }
                }
                i++;
            } while (i < length);
            return true;
        }
        return false;
    }
}
