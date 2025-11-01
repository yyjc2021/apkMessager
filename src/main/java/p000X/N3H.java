package p000X;

import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.locationpermission.LocationPermissionRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N3H {
    public static long A05;
    public static final String[] A06 = {"gps", "network"};
    public Activity A00;
    public Context A01;
    public LocationManager A02;
    public Fragment A03;
    public M11 A04;

    public void A00() {
        if (this.A04 != null) {
            this.A01.getApplicationContext().unregisterReceiver(this.A04);
            this.A04 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[LOOP:0: B:45:0x0009->B:83:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(OWV owv) {
        boolean z;
        Context contextRequireContext;
        C24750yX.A0G(owv, 0);
        String[] strArr = A06;
        Integer num = null;
        int i = 0;
        while (true) {
            String str = strArr[i];
            LocationManager locationManager = this.A02;
            if (locationManager.getProvider(str) == null) {
                i++;
                if (i < 2) {
                    if (num == null) {
                        num = C0RG.A0C;
                    }
                }
            } else if (locationManager.isProviderEnabled(str)) {
                num = C0RG.A00;
                break;
            } else {
                num = C0RG.A01;
                i++;
                if (i < 2) {
                }
            }
        }
        long j = A05;
        if (j >= 0) {
            z = SystemClock.elapsedRealtime() - j <= 10000;
        }
        if (num == C0RG.A00) {
            owv.CDE();
            return;
        }
        if (z || num == C0RG.A0C) {
            owv.CDD();
            return;
        }
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(this.A01);
        if (this.A04 == null) {
            C49598NrD c49598NrD = new C49598NrD(owv, this);
            C49813Nzq c49813Nzq = new C49813Nzq();
            c49813Nzq.A00 = c49598NrD;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C49812Nzp c49812Nzp = new C49812Nzp();
            c49812Nzp.A00 = c49598NrD;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            M11 m11 = new M11((InterfaceC09600Lq[]) Arrays.copyOf(new InterfaceC09600Lq[]{c49813Nzq, c49812Nzp}, 2));
            ((AbstractC09270Ju) m11).A00 = new C0FH(AbstractC22620tg.A00, AbstractC22620tg.A01, C0RG.A01);
            this.A04 = m11;
            C09a.A00();
            C23940wd.A04(this.A01.getApplicationContext(), this.A04);
        }
        Activity activity = this.A00;
        Fragment fragment = this.A03;
        LocationSettingsRequest locationSettingsRequest = AbstractC48522N8p.A00;
        C24750yX.A0G(fbUserSessionA0M, 0);
        if (activity != null) {
            contextRequireContext = activity;
        } else {
            if (fragment == null) {
                throw AnonymousClass001.A0O();
            }
            contextRequireContext = fragment.requireContext();
        }
        C24750yX.A0F(contextRequireContext);
        M83 m83 = new M83(contextRequireContext, InterfaceC33531cC.A00, M86.A01, C33561cF.A02);
        LocationSettingsRequest locationSettingsRequest2 = AbstractC48522N8p.A00;
        LGG lggA00 = LGF.A00();
        O2V o2v = new O2V();
        o2v.A00 = locationSettingsRequest2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = o2v;
        AnonymousClass416 anonymousClass416A00 = LGG.A00(m83, lggA00, 2426, 0);
        anonymousClass416A00.A03(new C49907O3p(fbUserSessionA0M, contextRequireContext, 0), C41O.A00);
        anonymousClass416A00.A0A(new C49902O3f(activity, contextRequireContext, fragment, fbUserSessionA0M));
        A05 = SystemClock.elapsedRealtime();
    }

    public abstract void A02(OWV owv, LocationPermissionRequest locationPermissionRequest);
}
