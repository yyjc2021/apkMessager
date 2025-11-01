package p000X;

import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes9.dex */
public final class NEU {
    public static final NEU A00 = new NEU();

    public final void A00(FragmentActivity fragmentActivity, OYX oyx, String str, String str2, String str3) {
        C24750yX.A0G(str2, 2);
        oyx.CVo();
        if (str.length() != 0) {
            Intent data = AbstractC93734aB.A0C().setFlags(268435456).setData(AbstractC93734aB.A0F(str));
            C24750yX.A0C(data);
            PackageManager packageManager = fragmentActivity.getPackageManager();
            if (packageManager != null && data.resolveActivity(packageManager) != null) {
                oyx.CVn();
                fragmentActivity.startActivity(data);
                return;
            }
        }
        if (str3 == null) {
            str3 = "IAB_BACKED_BY_ASWEB_CCT";
        }
        if (str2.length() == 0) {
            oyx.C2u();
            return;
        }
        C03G c03gA0x = AbstractC22352AkD.A0x();
        LJz lJz = new LJz();
        C48854NcB c48854NcB = new C48854NcB(oyx, str3, c03gA0x);
        oyx.CWB(str3);
        C071509p c071509p = new C071509p(fragmentActivity.activityResultRegistry.A02(c48854NcB, new C071009j(lJz, AbstractC22359AkK.A0q().A06()), "FxThirdPartyOAuthLibrary"));
        c03gA0x.element = c071509p;
        c071509p.A01(C18N.A17(str2, str3));
    }
}
