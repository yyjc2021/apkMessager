package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.0DR */
/* loaded from: classes.dex */
public abstract class C0DR {
    public static C07740Cb A01(Context context, String str) {
        try {
            C24750yX.A0G(context, 0);
            C24750yX.A0G(str, 1);
            C07740Cb c07740CbA02 = AbstractC08370Ex.A02(context, str, 134217728);
            String str2 = c07740CbA02.A02;
            if (str.equals(str2)) {
                return c07740CbA02;
            }
            throw new C16860jF(AbstractC10760Rg.A0x("Package name mismatch: expected=", str, ", was=", str2));
        } catch (PackageManager.NameNotFoundException e) {
            throw new C16850jD(AbstractC10760Rg.A0Z(str, " not found by PackageManager."), e);
        } catch (RuntimeException e2) {
            throw new SecurityException(e2);
        }
    }

    public static Signature A00(C07740Cb c07740Cb) {
        C0EG c0egA00 = c07740Cb.A00();
        if (c0egA00 != null) {
            return (Signature) c0egA00.A00.get(0);
        }
        throw new C0OR(c07740Cb.A02);
    }

    public static C061204t A02(Context context, String str) {
        byte[] byteArray = A00(A01(context, str)).toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(byteArray);
            return new C061204t(Base64.encodeToString(messageDigest.digest(), 11));
        } catch (NoSuchAlgorithmException unused) {
            throw AnonymousClass001.A0V("Error obtaining SHA1/SHA256");
        }
    }

    public static boolean A03(Context context) {
        return C0Cj.A0e.contains(A02(context, context.getPackageName()));
    }

    public static boolean A04(Context context, int i, int i2) {
        if (!AnonymousClass001.A1P(i, i2)) {
            try {
                if (context.getPackageManager().checkSignatures(i, i2) != 0) {
                    return false;
                }
            } catch (RuntimeException e) {
                throw new SecurityException(e);
            }
        }
        return true;
    }

    public static boolean A05(Context context, String str) {
        ApplicationInfo applicationInfo = A01(context, context.getPackageName()).A00;
        if (applicationInfo == null) {
            throw new C17150jo(context.getPackageName());
        }
        ApplicationInfo applicationInfo2 = A01(context, str).A00;
        if (applicationInfo2 != null) {
            return A04(context, applicationInfo.uid, applicationInfo2.uid);
        }
        throw new C17150jo(str);
    }
}
