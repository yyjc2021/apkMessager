package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;

/* renamed from: X.5zT */
/* loaded from: classes4.dex */
public final class C127455zT implements OWP {
    public Context A00;
    public Intent A01;
    public TriState A02;
    public C1Ae A03;
    public C273418w A04;
    public String A05;
    public String A06;

    @Override // p000X.OWP
    public String AYw() {
        return "GenericLauncherBadgesInterface";
    }

    @Override // p000X.OWP
    public TriState Cwd(FbUserSession fbUserSession, int i) {
        TriState triStateValueOf = this.A02;
        if (triStateValueOf == TriState.UNSET) {
            Intent intent = this.A01;
            C24750yX.A0G(intent, 0);
            PackageManager packageManager = this.A00.getPackageManager();
            if (packageManager == null) {
                throw AnonymousClass001.A0O();
            }
            C24750yX.A0C(packageManager.queryBroadcastReceivers(intent, 0));
            triStateValueOf = TriState.valueOf(!r0.isEmpty());
            this.A02 = triStateValueOf;
        }
        TriState triState = TriState.NO;
        if (triStateValueOf == triState) {
            return triState;
        }
        try {
            Intent intent2 = this.A01;
            intent2.putExtra("badge_count", i);
            intent2.putExtra("badge_count_package_name", this.A06);
            intent2.putExtra("badge_count_class_name", this.A05);
            this.A00.sendBroadcast(intent2);
            return TriState.YES;
        } catch (Exception e) {
            C273418w.A06(this.A04).softReport("generic_launcher_badging", "exception", e);
            return triState;
        }
    }
}
