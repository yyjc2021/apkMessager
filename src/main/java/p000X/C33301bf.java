package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.google.android.gms.common.zzj;
import com.google.android.gms.common.zzk;
import com.google.android.gms.common.zzl;

/* renamed from: X.1bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33301bf {
    public static C33301bf A01;
    public final Context A00;

    public C33301bf(Context context) {
        this.A00 = context.getApplicationContext();
    }

    public static C33301bf A00(Context context) {
        if (context == null) {
            C1ZW.A02(context);
            throw C0RU.createAndThrow();
        }
        synchronized (C33301bf.class) {
            if (A01 == null) {
                zzl zzlVar = AbstractC33321bh.A01;
                synchronized (AbstractC33321bh.class) {
                    if (AbstractC33321bh.A00 == null) {
                        AbstractC33321bh.A00 = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                A01 = new C33301bf(context);
            }
        }
        return A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(PackageInfo packageInfo, boolean z) {
        Signature[] signatureArr;
        if (z) {
            if (packageInfo != null) {
                String str = packageInfo.packageName;
                if ("com.android.vending".equals(str) || SignInWithGoogleFetchHelper.PROVIDER_PACKAGE.equals(str)) {
                    ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                    if (applicationInfo != null) {
                        z = true;
                        if ((applicationInfo.flags & 129) == 0) {
                            z = false;
                        }
                    }
                }
                signatureArr = packageInfo.signatures;
                if (signatureArr != null) {
                    zzj[] zzjVarArr = z ? AbstractC33381bs.A00 : new zzj[]{AbstractC33381bs.A00[0]};
                    if (signatureArr.length != 1) {
                        Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                    } else {
                        int i = 0;
                        zzk zzkVar = new zzk(signatureArr[0].toByteArray());
                        while (true) {
                            if (i >= zzjVarArr.length) {
                                break;
                            }
                            if (!zzjVarArr[i].equals(zzkVar)) {
                                i++;
                            } else if (zzjVarArr[i] != null) {
                                return true;
                            }
                        }
                    }
                }
            }
        } else if (packageInfo != null) {
            signatureArr = packageInfo.signatures;
            if (signatureArr != null) {
            }
        }
        return false;
    }
}
