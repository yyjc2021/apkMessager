package p000X;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;

/* renamed from: X.0or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19880or implements InterfaceC13230bV {
    public final Application A00;
    public final Integer A01;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0i;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = this.A00.getPackageManager();
        if (Build.VERSION.SDK_INT >= 29) {
            C0DT.A00(packageManager, c19700oY, this.A01);
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo("com.google.android.webview", 0);
            if (packageInfo != null) {
                String str = packageInfo.versionName;
                if (str != null) {
                    c19700oY.A0A(this.A01 == C0RG.A01 ? AbstractC19630oQ.AAk : AbstractC19630oQ.AAl, str);
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            AbstractC23000uN.A00().C3q("WebviewVer", e, null);
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 0);
            if (packageInfo2 != null) {
                Integer num = this.A01;
                Integer num2 = C0RG.A01;
                C19700oY.A02(num == num2 ? AbstractC19630oQ.A1u : AbstractC19630oQ.A1v, c19700oY, packageInfo2.versionCode);
                c19700oY.A0A(num == num2 ? AbstractC19630oQ.A6H : AbstractC19630oQ.A6I, packageInfo2.versionName);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            AbstractC23000uN.A00().C3q("GMSVer", e2, null);
        }
    }

    public C19880or(Application application, Integer num) {
        this.A00 = application;
        this.A01 = num;
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
