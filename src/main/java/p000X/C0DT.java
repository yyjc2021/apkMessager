package p000X;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.0DT, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0DT {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.content.pm.PackageInfo] */
    public static void A00(PackageManager packageManager, C19700oY c19700oY, Integer num) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        try {
            try {
                packageManager = packageManager.getPackageInfo("com.google.android.art", Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                packageInfo = packageManager;
            } catch (PackageManager.NameNotFoundException e) {
                AbstractC23000uN.A00().C3q("ArtVer", e, null);
                return;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = packageManager.getPackageInfo("com.android.art", Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        }
        if (packageInfo != null) {
            Integer num2 = C0RG.A01;
            c19700oY.A0A(num == num2 ? AbstractC19630oQ.A4f : AbstractC19630oQ.A4g, packageInfo.versionName);
            c19700oY.A09(num == num2 ? AbstractC19630oQ.A1K : AbstractC19630oQ.A1L, Long.valueOf(packageInfo.getLongVersionCode()));
        }
    }
}
