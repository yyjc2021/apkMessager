package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C182778iv {
    public final C273418w A00;
    public final C0K4 A01;

    public C182778iv(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = C273318u.A00(65674);
        this.A01 = AnonymousClass016.A00(C0RG.A00, new C186698qT(9, fbUserSession, this));
    }

    public final synchronized void A00(long... jArr) {
        C24750yX.A0G(jArr, 0);
        C0K4 c0k4 = this.A01;
        C06F c06fAQD = ((InterfaceC056402f) c0k4.getValue()).AQD();
        for (long j : jArr) {
            InterfaceC056402f interfaceC056402f = (InterfaceC056402f) c0k4.getValue();
            String strValueOf = String.valueOf(j);
            c06fAQD.A09(AbstractC10760Rg.A0k("safety_interventions_prefs_", Uri.encode(strValueOf), "_counter"), interfaceC056402f.getLong(AbstractC10760Rg.A0k("safety_interventions_prefs_", Uri.encode(strValueOf), "_counter"), 0L) + 1);
        }
        c06fAQD.A0D();
    }
}
