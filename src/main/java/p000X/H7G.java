package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Function;

/* loaded from: classes7.dex */
public final class H7G implements Function {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ Uri A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ C45611zV A05;
    public final /* synthetic */ Integer A06;

    public H7G(Context context, Uri uri, Uri uri2, FbUserSession fbUserSession, C45611zV c45611zV, Integer num, long j) {
        this.A05 = c45611zV;
        this.A04 = fbUserSession;
        this.A06 = num;
        this.A02 = uri;
        this.A01 = context;
        this.A00 = j;
        this.A03 = uri2;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        FbUserSession fbUserSession;
        Integer num;
        int i;
        QuickPerformanceLogger quickPerformanceLoggerA02;
        int i2;
        String str;
        boolean zA1U = AnonymousClass001.A1U(obj);
        C45611zV c45611zV = this.A05;
        if (zA1U) {
            C45611zV.A00(c45611zV).A0A(true);
            C62162rm c62162rmA02 = C45611zV.A02(c45611zV);
            fbUserSession = this.A04;
            num = this.A06;
            i = 1;
            C24750yX.A0G(num, 1);
            Integer num2 = C0RG.A0Y;
            if (num == num2) {
                C62162rm.A02(c62162rmA02).markerAnnotate(263198927, "is_eligible_for_xav_auto_login", true);
            }
            Intent intentA0D = AbstractC93734aB.A0D(GJO.A00(this.A02, num == num2 ? C0RG.A0C : C0RG.A01));
            Context context = this.A01;
            if (GPM.A01(context, intentA0D)) {
                C45611zV.A00(c45611zV).A09(C0RG.A0j);
                C62162rm c62162rmA022 = C45611zV.A02(c45611zV);
                if (num == num2) {
                    C62162rm.A02(c62162rmA022).markerAnnotate(263198927, "is_xav_auto_login_intent_resolvable_to_component", true);
                }
                C45611zV.A01(c45611zV).A00("DeepLinkLauncher", "launchSameKeyActivity with autoLogInDeepLinkIntent");
                C45651zZ.A01(context, intentA0D, c45611zV, num);
                C62172rn.A01(C45611zV.A03(c45611zV)).flowAnnotate(this.A00, "intent_profile_switch", 1);
                return true;
            }
            C62162rm c62162rmA023 = C45611zV.A02(c45611zV);
            if (num == num2) {
                quickPerformanceLoggerA02 = C62162rm.A02(c62162rmA023);
                i2 = 263198927;
                str = "is_xav_auto_login_intent_resolvable_to_component";
                quickPerformanceLoggerA02.markerAnnotate(i2, str, false);
            }
        } else {
            C62162rm c62162rmA024 = C45611zV.A02(c45611zV);
            fbUserSession = this.A04;
            num = this.A06;
            i = 1;
            C24750yX.A0G(num, 1);
            if (num == C0RG.A0Y) {
                quickPerformanceLoggerA02 = C62162rm.A02(c62162rmA024);
                i2 = 263198927;
                str = "is_eligible_for_xav_auto_login";
                quickPerformanceLoggerA02.markerAnnotate(i2, str, false);
            }
        }
        C62172rn.A01(C45611zV.A03(c45611zV)).flowAnnotate(this.A00, "iab_profile_switch_ineligible", i);
        c45611zV.A0F(this.A01, this.A03, fbUserSession, num);
        return false;
    }
}
