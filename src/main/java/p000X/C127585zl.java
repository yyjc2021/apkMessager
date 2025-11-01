package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;

/* renamed from: X.5zl */
/* loaded from: classes4.dex */
public final class C127585zl implements OWP {
    public static final Uri A07 = AbstractC93734aB.A0F("content://com.huawei.android.launcher.settings/badge/");
    public Context A00;
    public C127425zQ A01;
    public TriState A02;
    public C1Ae A03;
    public C273418w A04;
    public String A05;
    public String A06;

    @Override // p000X.OWP
    public String AYw() {
        return "HuaweiLauncherBadgesInterface";
    }

    @Override // p000X.OWP
    public TriState Cwd(FbUserSession fbUserSession, int i) {
        TriState triState = this.A02;
        if (triState == TriState.UNSET) {
            triState = C127425zQ.A00(this.A01).getPackageName().equals("com.huawei.android.launcher") ? TriState.YES : TriState.NO;
            this.A02 = triState;
        }
        TriState triState2 = TriState.NO;
        if (triState == triState2) {
            return triState2;
        }
        Bundle bundle = new Bundle();
        bundle.putString("package", this.A06);
        bundle.putString("class", this.A05);
        bundle.putInt("badgenumber", i);
        try {
            this.A00.getContentResolver().call(A07, "change_badge", (String) null, bundle);
            return TriState.YES;
        } catch (IllegalArgumentException | SecurityException unused) {
            this.A02 = triState2;
            return triState2;
        } catch (Exception e) {
            ((C0NH) this.A04.A00.get()).softReport("huawei_badging", "Failed to set app badge count.", e);
            this.A02 = triState2;
            return triState2;
        }
    }
}
