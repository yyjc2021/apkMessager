package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.auth.usersession.FbUserSession;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.MYj */
/* loaded from: classes9.dex */
public final class C46964MYj {
    public C1Ae A00;
    public MVR A01;

    public final void A00() {
        MVR mvr = this.A01;
        if (mvr.A06) {
            mvr.A06 = false;
            mvr.A00.unregisterReceiver(mvr.A04);
            Set set = mvr.A05;
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    public final void A01(FbUserSession fbUserSession, Integer num) throws PackageManager.NameNotFoundException {
        int i;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, num);
        MVR mvr = this.A01;
        if (mvr.A06 || !C18N.A1X(C18N.A0N(mvr.A02), 2324152768332059987L)) {
            return;
        }
        int iA00 = AbstractC44810L6p.A00(mvr.A00, GoogleApiAvailability.A00);
        if (iA00 != 0 && iA00 != 2) {
            Set set = mvr.A05;
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                return;
            }
            return;
        }
        PackageInfo packageInfoA02 = mvr.A01.A02(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 0);
        if (packageInfoA02 != null && (i = packageInfoA02.versionCode) != -1 && i <= 10200000) {
            Set set2 = mvr.A05;
            if (set2 != null) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
                return;
            }
            return;
        }
        mvr.A06 = zA0Q;
        C39011Iej c39011Iej = mvr.A04;
        Context context = mvr.A00;
        C09a.A00();
        C23940wd.A04(context, c39011Iej);
        AnonymousClass416 anonymousClass416A04 = new M8A(mvr.A00, InterfaceC33531cC.A00, M8A.A00, C33561cF.A02).A04();
        anonymousClass416A04.A03(new C49906O3o(mvr, 6), C41O.A00);
        anonymousClass416A04.A0A(new C49900O3c(mvr, 4));
        Set set3 = mvr.A05;
        if (set3 != null) {
            Iterator it3 = set3.iterator();
            while (it3.hasNext()) {
                it3.next();
            }
        }
    }
}
