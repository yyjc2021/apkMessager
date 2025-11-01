package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.5zn */
/* loaded from: classes4.dex */
public final class C127605zn implements OWP {
    public static final Uri A07 = AbstractC93734aB.A0F("content://com.android.badge/badge");
    public Context A00;
    public C127425zQ A01;
    public TriState A02;
    public C02P A03;
    public C1Ae A04;
    public C273418w A05;
    public String A06;

    @Override // p000X.OWP
    public String AYw() {
        return "OppoLauncherBadgesInterface";
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x007b  */
    @Override // p000X.OWP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TriState Cwd(FbUserSession fbUserSession, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean zEquals;
        long j;
        C24750yX.A0G(fbUserSession, 0);
        TriState triStateValueOf = this.A02;
        if (triStateValueOf == TriState.UNSET) {
            String str = Build.BRAND;
            if (((str == null || !str.equalsIgnoreCase("oppo")) && (str == null || !str.equalsIgnoreCase("realme"))) || !C127425zQ.A00(this.A01).getPackageName().equals("com.android.launcher")) {
                zEquals = C127425zQ.A00(this.A01).getPackageName().equals("com.oppo.launcher");
                triStateValueOf = TriState.valueOf(zEquals);
                this.A02 = triStateValueOf;
            } else {
                zEquals = false;
                try {
                    Object objInvoke = Class.forName(AnonymousClass000.A00(60)).getDeclaredMethod("get", String.class).invoke(null, "ro.build.version.oplusrom");
                    C24750yX.A0K(objInvoke, C18M.A00(5));
                    if (((String) objInvoke).length() != 0) {
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        C02P c02p = this.A03;
                        if (c02p != C02P.A0D) {
                            j = c02p == C02P.A0Q ? 36315352942061213L : 36315352941995676L;
                        }
                        zEquals = C18N.A1X(interfaceC90164IoA08, j);
                    }
                } catch (Exception e) {
                    C273418w.A06(this.A05).softReport("oppo_badging", "Failed to check OPPO build version", e);
                }
                triStateValueOf = TriState.valueOf(zEquals);
                this.A02 = triStateValueOf;
            }
        }
        TriState triState = TriState.NO;
        if (triStateValueOf != triState) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("app_badge_packageName", this.A06);
            bundleA0G.putInt("app_badge_count", i);
            try {
                this.A00.getContentResolver().call(A07, "setAppBadgeCount", (String) null, bundleA0G);
                return TriState.YES;
            } catch (IllegalArgumentException e2) {
                AbstractC19000nL.A04("OppoLauncherBadgesInterface", "Failed to set badge count due to illegal argument", e2);
                this.A02 = triState;
                return triState;
            } catch (Exception e3) {
                C273418w.A06(this.A05).softReport("oppo_badging", "Failed to set app badge count.", e3);
                this.A02 = triState;
                return triState;
            }
        }
        return triState;
    }
}
