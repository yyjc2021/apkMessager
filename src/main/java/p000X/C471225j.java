package p000X;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.fragment.app.Fragment;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.notify.permissions.AndroidTNotificationsPermissionDialogActivity;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.25j */
/* loaded from: classes2.dex */
public final class C471225j implements InterfaceC879447u {
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public static final C28051Cd A0A;
    public static final C28051Cd A0B;
    public static final C28051Cd A0C;
    public static final C28051Cd A0D;
    public static final C28051Cd A0E;
    public static final C28051Cd A0F;
    public Long A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final Context A07;

    static {
        C28051Cd c28051Cd = AbstractC471325k.A00;
        C4JC c4jcA06 = c28051Cd.A06("system_permission_requested");
        C24750yX.A0C(c4jcA06);
        A0E = (C28051Cd) c4jcA06;
        C4JC c4jcA062 = c28051Cd.A06("system_permission_requested_after_denial");
        C24750yX.A0C(c4jcA062);
        A0F = (C28051Cd) c4jcA062;
        C4JC c4jcA063 = c28051Cd.A06("system_permission_max_retry_reached");
        C24750yX.A0C(c4jcA063);
        A0C = (C28051Cd) c4jcA063;
        C4JC c4jcA064 = c28051Cd.A06("system_permission_granted");
        C24750yX.A0C(c4jcA064);
        A0B = (C28051Cd) c4jcA064;
        C4JC c4jcA065 = c28051Cd.A06("system_permission_denied");
        C24750yX.A0C(c4jcA065);
        A0A = (C28051Cd) c4jcA065;
        C4JC c4jcA066 = c28051Cd.A06("system_permission_canceled");
        C24750yX.A0C(c4jcA066);
        A09 = (C28051Cd) c4jcA066;
        C4JC c4jcA067 = c28051Cd.A06("nux_denied");
        C24750yX.A0C(c4jcA067);
        A08 = (C28051Cd) c4jcA067;
        C4JC c4jcA068 = c28051Cd.A06("system_permission_prompt_impression_count");
        C24750yX.A0C(c4jcA068);
        A0D = (C28051Cd) c4jcA068;
    }

    public C471225j() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = contextA00;
        this.A03 = C273518x.A00(65725);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A07 = contextA002;
        this.A05 = C27791Ba.A00(contextA002, 131210);
        this.A04 = C273518x.A00(65663);
        this.A06 = C273318u.A00(66643);
        this.A02 = C273318u.A00(68100);
    }

    @Override // p000X.InterfaceC879447u
    public Integer BAO() {
        return ((C471425l) this.A06.A00.get()).A00();
    }

    @Override // p000X.InterfaceC879447u
    public boolean BRy() {
        C273418w c273418w = this.A04;
        return C273418w.A0B(c273418w).Ac7(A0B, false) || C273418w.A0B(c273418w).Ac7(A0A, false) || C273418w.A0B(c273418w).Ac7(A09, false);
    }

    @Override // p000X.InterfaceC879447u
    public boolean BZb() {
        return ((NotificationManager) this.A05.A00.get()).areNotificationsEnabled() || AbstractC08530Ft.A00(this.A01, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    @Override // p000X.InterfaceC879447u
    public void CI4() {
        String str = (String) C273318u.A05(this.A01, 66274);
        C273418w c273418w = this.A04;
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c273418w);
        C28051Cd c28051Cd = A08;
        C18O.A1H(C273418w.A0B(c273418w).edit(), C18O.A0K(c28051Cd, AbstractC10760Rg.A0N(str, '/')), C18N.A05(fbSharedPreferencesA0B, C18O.A0K(c28051Cd, AbstractC10760Rg.A0N(str, '/'))));
    }

    @Override // p000X.InterfaceC879447u
    public void CrR(Fragment fragment) {
        Context context;
        this.A00 = Long.valueOf(RealtimeSinceBootClock.A00.now());
        Context context2 = this.A01;
        Context context3 = context2;
        if (fragment != null && (context = fragment.getContext()) != null) {
            context3 = context;
        }
        Intent intentA0E = C18N.A0E(context3, AndroidTNotificationsPermissionDialogActivity.class);
        if (fragment == null) {
            intentA0E.setFlags(276824064);
        }
        if (fragment != null) {
            intentA0E.putExtra("with_calling_fragment", true);
            AbstractC10200Or.A04(intentA0E, fragment, 1);
        } else {
            intentA0E.putExtra("with_calling_fragment", false);
            AbstractC10200Or.A09(context2, intentA0E);
        }
        C273418w c273418w = this.A04;
        C18N.A1I(C273418w.A0B(c273418w).edit(), A0E, true);
        if (C273418w.A0B(c273418w).Ac7(A0A, false)) {
            C18N.A1I(C273418w.A0B(c273418w).edit(), A0F, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x004b  */
    @Override // p000X.InterfaceC879447u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D8T() {
        Long l = this.A00;
        if ((l == null || RealtimeSinceBootClock.A00.now() - l.longValue() >= 3000) && !BZb()) {
            C273418w c273418w = this.A04;
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c273418w);
            C28051Cd c28051Cd = A0E;
            if (!fbSharedPreferencesA0B.BRj(c28051Cd)) {
                C273418w.A0G(this.A03);
                if (C1GO.A04()) {
                    C18N.A1I(C273418w.A0B(c273418w).edit(), c28051Cd, false);
                    return true;
                }
                if (BAO() == C0RG.A0j) {
                    if (C273418w.A0B(c273418w).Atr(C18O.A0K(A08, AbstractC10760Rg.A0N((String) C273318u.A05(this.A01, 66274), '/')), 0) <= C18N.A0A(C1DO.A07, C273418w.A09(this.A02), 36603287549778642L)) {
                        if (!C273418w.A0B(c273418w).Ac7(c28051Cd, false)) {
                            return true;
                        }
                        if (Build.VERSION.SDK_INT >= 33) {
                            return !C273418w.A0B(c273418w).Ac7(A0C, false);
                        }
                    }
                }
            }
        }
        return false;
    }
}
