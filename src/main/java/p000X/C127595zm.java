package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5zm */
/* loaded from: classes4.dex */
public final class C127595zm implements OWP {
    public static final Uri A07 = AbstractC93734aB.A0F("content://com.hihonor.android.launcher.settings/badge/");
    public Context A00;
    public TriState A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public String A06;

    @Override // p000X.OWP
    public String AYw() {
        return "HonorLauncherBadgesInterface";
    }

    @Override // p000X.OWP
    public TriState Cwd(FbUserSession fbUserSession, int i) {
        C0NH c0nh;
        String str = "huawei_badging";
        C24750yX.A0G(fbUserSession, 0);
        TriState triState = this.A01;
        if (triState == TriState.UNSET) {
            triState = (C127425zQ.A00((C127425zQ) this.A05.A00.get()).getPackageName().equals("com.hihonor.android.launcher") && Boolean.parseBoolean(Settings.Global.getString(this.A00.getContentResolver(), "msc.launcher.enable_number_badge")) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319055203810196L)) ? TriState.YES : TriState.NO;
            this.A01 = triState;
        }
        TriState triState2 = TriState.NO;
        if (triState != triState2) {
            Bundle bundle = new Bundle();
            bundle.putString("package", this.A06);
            bundle.putString("class", (String) this.A03.A00.get());
            bundle.putInt("badgenumber", i);
            try {
                this.A00.getContentResolver().call(A07, "change_badge", (String) null, bundle);
                return TriState.YES;
            } catch (IllegalArgumentException | SecurityException e) {
                e = e;
                c0nh = (C0NH) this.A04.A00.get();
                c0nh.softReport(str, "Failed to set app badge count.", e);
                this.A01 = triState2;
                return triState2;
            } catch (Exception e2) {
                e = e2;
                c0nh = (C0NH) this.A04.A00.get();
                str = "honor_badging";
                c0nh.softReport(str, "Failed to set app badge count.", e);
                this.A01 = triState2;
                return triState2;
            }
        }
        return triState2;
    }
}
