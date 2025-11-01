package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5zo */
/* loaded from: classes4.dex */
public final class C127615zo implements OWP {
    public Context A00;
    public Intent A01;
    public C127425zQ A02;
    public TriState A03;
    public C1Ae A04;
    public C273418w A05;
    public String A06;
    public String A07;

    @Override // p000X.OWP
    public String AYw() {
        return "VivoLauncherBadgesInterface";
    }

    @Override // p000X.OWP
    public TriState Cwd(FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 0);
        TriState triStateValueOf = this.A03;
        if (triStateValueOf == TriState.UNSET) {
            triStateValueOf = C18N.A1X(C1CO.A08(), 36314618502586985L) ? TriState.valueOf(this.A02.A01()) : TriState.NO;
            this.A03 = triStateValueOf;
            if (triStateValueOf == TriState.NO) {
                if (C18N.A1X(C1CO.A08(), 36325605028944533L)) {
                    ImmutableList immutableList = C127425zQ.A03;
                    triStateValueOf = TriState.valueOf(Build.BRAND.equalsIgnoreCase("jovi"));
                } else {
                    triStateValueOf = TriState.NO;
                }
                this.A03 = triStateValueOf;
            }
        }
        TriState triState = TriState.NO;
        if (triStateValueOf == triState) {
            return triState;
        }
        try {
            Intent intent = this.A01;
            intent.putExtra("notificationNum", i);
            intent.putExtra("packageName", this.A07);
            intent.putExtra("className", this.A06);
            intent.addFlags(EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
            this.A00.sendBroadcast(intent);
            return TriState.YES;
        } catch (Exception e) {
            C273418w.A06(this.A05).softReport("vivo_badging", "Failed to set app badge count.", e);
            return triState;
        }
    }
}
