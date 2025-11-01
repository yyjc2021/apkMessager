package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class GJO {
    public static final Uri A00(Uri uri, Integer num) {
        int i;
        C24750yX.A0G(num, 1);
        Uri.Builder builderBuildUpon = C0C4.A04(AbstractC10760Rg.A0Z(C33651cP.A1C, "auto_login")).buildUpon();
        C24750yX.A0C(builderBuildUpon);
        switch (num.intValue()) {
            case 0:
                i = 1;
                break;
            case 1:
                i = 2;
                break;
            default:
                i = 3;
                break;
        }
        builderBuildUpon.appendQueryParameter("src", String.valueOf(i));
        builderBuildUpon.appendQueryParameter("redirect", uri.toString());
        return ECG.A06(builderBuildUpon);
    }

    public final ListenableFuture A01(Context context, FbUserSession fbUserSession, FLL fll, String str) {
        C24750yX.A0G(fll, 2);
        C34421GQn c34421GQn = (C34421GQn) C272118f.A01(69414);
        C45651zZ c45651zZ = (C45651zZ) C272118f.A01(67777);
        C273418w c273418wA00 = C273318u.A00(101213);
        boolean zA04 = C0Nt.A04(context.getPackageManager(), "com.facebook.katana");
        AbstractC272018e.A05(101213);
        PackageInfo packageInfoA01 = ((AbstractC18840mw) C272118f.A01(16709)).A01("com.facebook.katana", 0);
        boolean z = false;
        if ((packageInfoA01 != null ? packageInfoA01.versionName : null) != null && new C51V().compare(packageInfoA01.versionName, "411.0.0.0.101") >= 0) {
            z = true;
        }
        c45651zZ.A0A(true);
        c34421GQn.A07(str, "is_auto_login_enabled", true);
        c34421GQn.A07(str, "is_fb4a_installed", zA04);
        c34421GQn.A07(str, "is_fb4a_app_version_satisfied", z);
        GHW ghw = (GHW) AbstractC272018e.A05(101212);
        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
        GHW.A00(fll, ghw, Long.valueOf(Long.parseLong(str2)), null, "msgr_auto_login_entry_point");
        if (!zA04 || !z) {
            return new C1FJ(false);
        }
        c45651zZ.A07();
        GHW.A00(fll, ghw, C18O.A0c(str2), null, "msgr_eligibility_check_fb_installed_with_min_app_version");
        C2AC c2acA00 = AbstractC47460MiU.A00(context, "messenger_android_access_library_xav_auto_login_eligibility_check", "account_manager", C18N.A13(EnumC1081956b.A03), C18N.A13(EnumC1082056c.A02));
        EL1 el1 = new EL1(new HKG(c45651zZ, fll, ghw, c34421GQn, fbUserSession, str, str2, 1), 2);
        C1E5 c1e5 = C1E5.A01;
        return C2AA.A00(new EL1(new HKH(context, fbUserSession, fll, ghw, c273418wA00, c45651zZ, c34421GQn, str, str2), 2), C2AA.A00(el1, c2acA00, c1e5), c1e5);
    }
}
