package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import java.util.List;

/* renamed from: X.1dT */
/* loaded from: classes2.dex */
public final class C34161dT {
    public String A00;
    public int A01;
    public int A02 = 0;
    public String A03;
    public final Context A04;

    public C34161dT(Context context) {
        this.A04 = context;
    }

    private final PackageInfo A00(String str) {
        try {
            return this.A04.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            String strValueOf = String.valueOf(e);
            Log.w("FirebaseInstanceId", C18P.A0n("Failed to find package ", strValueOf, AnonymousClass001.A0l(C18O.A04(strValueOf) + 23)));
            return null;
        }
    }

    public static String A01(C32301Zf c32301Zf) {
        C32301Zf.A01(c32301Zf);
        C32291Zb c32291Zb = c32301Zf.A01;
        String str = c32291Zb.A01;
        if (str == null) {
            C32301Zf.A01(c32301Zf);
            str = c32291Zb.A00;
            if (str.startsWith("1:")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length >= 2) {
                    str = strArrSplit[1];
                    if (str.isEmpty()) {
                    }
                }
                return null;
            }
        }
        return str;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.1dT) */
    public static final synchronized void A02(C34161dT c34161dT) {
        synchronized (c34161dT) {
            PackageInfo packageInfoA00 = c34161dT.A00(c34161dT.A04.getPackageName());
            if (packageInfoA00 != null) {
                c34161dT.A03 = Integer.toString(packageInfoA00.versionCode);
                c34161dT.A00 = packageInfoA00.versionName;
            }
        }
    }

    public final synchronized int A03() {
        int i = this.A02;
        if (i != 0) {
            return i;
        }
        PackageManager packageManager = this.A04.getPackageManager();
        int i2 = 0;
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", SignInWithGoogleFetchHelper.PROVIDER_PACKAGE) == -1) {
            Log.e("FirebaseInstanceId", "Google Play services missing or without correct permission.");
        } else {
            Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
            intent.setPackage(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE);
            List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
            i2 = 2;
            if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
                Log.w("FirebaseInstanceId", "Failed to resolve IID implementation package, falling back");
            }
            this.A02 = 2;
        }
        return i2;
    }

    public final synchronized int A04() {
        PackageInfo packageInfoA00;
        if (this.A01 == 0 && (packageInfoA00 = A00(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE)) != null) {
            this.A01 = packageInfoA00.versionCode;
        }
        return this.A01;
    }

    public final synchronized String A05() {
        if (this.A03 == null) {
            A02(this);
        }
        return this.A03;
    }
}
