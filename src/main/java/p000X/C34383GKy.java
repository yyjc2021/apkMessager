package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.GKy */
/* loaded from: classes7.dex */
public final class C34383GKy {
    public static final C28051Cd A04 = new C28051Cd("last_redirect_ms");
    public final Context A03 = FbInjector.A00();
    public final C273418w A02 = AbstractC93734aB.A0b();
    public final C273418w A01 = C18N.A0L();
    public final C273418w A00 = AbstractC93734aB.A0d();

    public final void A00() {
        C48c c48cA0A = C273418w.A0A(this.A01);
        c48cA0A.CkB(A04, C273418w.A00(this.A00));
        c48cA0A.commitImmediately();
        Context context = this.A03;
        C34403GPs c34403GPs = new C34403GPs();
        c34403GPs.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c34403GPs.A05 = "com.facebook.katana";
        c34403GPs.A02 = AnonymousClass001.A0K();
        c34403GPs.A06 = "messenger_launch_url";
        c34403GPs.A03 = 268435456;
        c34403GPs.A0D = A22.A01.A01(C0RG.A01);
        C34403GPs.A01(c34403GPs);
    }

    public final boolean A01(String str) {
        C24750yX.A0F(str);
        Uri uriA0F = AbstractC93734aB.A0F(str);
        String scheme = uriA0F.getScheme();
        String host = uriA0F.getHost();
        if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
            return false;
        }
        if (!"www.facebook.com".equalsIgnoreCase(host) && !"m.facebook.com".equalsIgnoreCase(host)) {
            return false;
        }
        Context context = this.A03;
        C24750yX.A0B(context);
        try {
            if (context.getPackageManager().getPackageInfo("com.facebook.katana", 0).versionCode > 1) {
                return false;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        try {
            if (context.getPackageManager().getPackageInfo("com.facebook.lite", 0).versionCode > 1) {
                return false;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        if (!GLz.A02(context)) {
            return false;
        }
        C0M4 c0m4 = this.A02.A00;
        if (C18N.A1X((InterfaceC90164Io) c0m4.get(), 36315825388464420L) && !GLz.A01(context)) {
            return false;
        }
        long jAxM = C273418w.A0B(this.A01).AxM(A04, -1L);
        if (jAxM != -1) {
            long jA00 = C273418w.A00(this.A00) - jAxM;
            if (jA00 != -1) {
                if (jA00 < C18N.A0A(C1DO.A0A, (InterfaceC90164Io) c0m4.get(), 36595191536355992L) * 3600000) {
                    return false;
                }
            }
        }
        return C18N.A1X((InterfaceC90164Io) c0m4.get(), 36313716559519300L);
    }
}
