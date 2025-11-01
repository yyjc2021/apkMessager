package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public final class ND3 {
    public final PackageManager A00;
    public final Context A01;

    public ND3() {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        PackageManager packageManager = contextA0D.getPackageManager();
        C24750yX.A0C(packageManager);
        this.A00 = packageManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(ND3 nd3, String str) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        Class<ND3> cls;
        String str2;
        MessageDigest messageDigest;
        Signature[] signatureArr;
        AbstractC93754aD.A14(nd3.A01);
        byte[] bArrDigest = null;
        try {
            PackageInfo packageInfo = nd3.A00.getPackageInfo(str, 64);
            C24750yX.A0F(packageInfo);
            try {
                messageDigest = MessageDigest.getInstance("SHA-1");
                C24750yX.A0F(messageDigest);
                signatureArr = packageInfo.signatures;
            } catch (NoSuchAlgorithmException unused) {
                cls = ND3.class;
                str2 = "Failed to instantiate SHA-1 algorithm. It is evidently missing from this system.";
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            cls = ND3.class;
            str2 = "Failed to read calling package's signature.";
        }
        if (signatureArr == null) {
            cls = ND3.class;
            str2 = "Failed to extract signatures from package as the returned signature array was null.";
            C18960nH.A02(cls, str2);
            if (bArrDigest != null) {
                return null;
            }
            return Base64.encodeToString(bArrDigest, 9);
        }
        messageDigest.update(signatureArr[0].toByteArray());
        bArrDigest = messageDigest.digest();
        if (bArrDigest != null) {
        }
    }
}
