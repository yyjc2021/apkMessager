package p000X;

import android.provider.Settings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.bubbles.settings.BubblesSettingsManager;

/* renamed from: X.GfI */
/* loaded from: classes7.dex */
public final class C34786GfI implements InterfaceC162087iA {
    public final C273418w A00 = C273518x.A00(82835);
    public final C273418w A01 = C273518x.A00(98885);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C24750yX.A0G(c51k, 0);
        if (!c51k.A01()) {
            return false;
        }
        FbUserSession fbUserSessionA00 = c51k.A00();
        C0M4 c0m4 = this.A00.A00;
        C112495Pa c112495Pa = (C112495Pa) c0m4.get();
        C24750yX.A0F(fbUserSessionA00);
        C0M4 c0m42 = this.A01.A00;
        c112495Pa.A06(fbUserSessionA00, "interval_logging", ((BubblesSettingsManager) c0m42.get()).A00());
        ((C112495Pa) c0m4.get()).A07(fbUserSessionA00, Settings.Global.getInt(((C48202Ak) C273418w.A0D(((BubblesSettingsManager) c0m42.get()).A00)).A00.getContentResolver(), AbstractC93724aA.A00(1432), 0) == 1, "interval_logging");
        return true;
    }
}
