package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;

/* renamed from: X.Gi0 */
/* loaded from: classes7.dex */
public final class C34947Gi0 implements OWP {
    public static final Uri A04 = AbstractC93734aB.A0F("content://com.motorola.launcher3.unread_badge");
    public TriState A00;
    public final C273418w A01 = C273318u.A00(66216);
    public final Context A02;
    public final C127425zQ A03;

    public C34947Gi0() {
        Context contextA00 = FbInjector.A00();
        this.A02 = contextA00;
        contextA00.getPackageName();
        this.A00 = TriState.UNSET;
        this.A03 = (C127425zQ) AbstractC272018e.A07(contextA00, 49734);
    }

    @Override // p000X.OWP
    public String AYw() {
        return "MotorolaLauncherBadgesInterface";
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0023  */
    @Override // p000X.OWP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TriState Cwd(FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 0);
        TriState triStateValueOf = this.A00;
        if (triStateValueOf == TriState.UNSET) {
            if (Build.VERSION.SDK_INT >= 36) {
                boolean z = C127425zQ.A00(this.A03).getPackageName().equals("com.motorola.launcher3");
                triStateValueOf = TriState.valueOf(z);
                this.A00 = triStateValueOf;
            }
        }
        TriState triState = TriState.NO;
        if (triStateValueOf != triState) {
            Bundle bundleA0G = C18N.A0G();
            if (!C18N.A1X(C1CO.A08(), 36326738900311245L)) {
                i = 0;
            }
            bundleA0G.putInt("badgenumber", i);
            try {
                this.A02.getContentResolver().call(A04, "change_badge", (String) null, bundleA0G);
                return TriState.YES;
            } catch (IllegalArgumentException e) {
                AbstractC19000nL.A04("MotorolaLauncherBadgesInterface", AbstractC93724aA.A00(694), e);
                this.A00 = triState;
                return triState;
            } catch (Exception e2) {
                AbstractC93754aD.A1H((C0NX) C273418w.A0D(this.A01), "motorola_launcher_badge_error", e2, 817897396);
                this.A00 = triState;
                return triState;
            }
        }
        return triState;
    }
}
