package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.Set;

/* renamed from: X.55W, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C55W implements C45K {
    public static final String A0D = AbstractC10760Rg.A0Z(C55W.class.getName(), ".ZeroOptin");
    public static final Set A0E = AnonymousClass001.A0y(new String[]{"freemium_fup_interstitial", "freemium_non_dismissible_fup_interstitial"});
    public final C0M4 A04;
    public final C0M4 A07;
    public final Context A0C;
    public final C0M4 A01 = C271818c.A00(98397);
    public final C0M4 A03 = C271818c.A00(16691);
    public final C0M4 A00 = AbstractC93744aC.A0H();
    public final C0M4 A06 = C271818c.A00(115155);
    public final C0M4 A02 = AbstractC93744aC.A0F();
    public final C0M4 A08 = C271818c.A00(115182);
    public final C0M4 A0A = C271818c.A00(16676);
    public final C0M4 A09 = C271818c.A00(115160);
    public final C0M4 A0B = C271918d.A00(65997);
    public final C0M4 A05 = C271818c.A00(115159);

    public C55W() {
        Context contextA00 = FbInjector.A00();
        this.A0C = contextA00;
        this.A07 = new C271918d(contextA00, 16826);
        this.A04 = C271818c.A00(16860);
    }

    public static void A00(C55W c55w) {
        C48c c48cA0V = C18P.A0V(c55w.A02);
        c48cA0V.CkB(C18N.A0T(C18O.A0N().A0O), C18P.A0D(c55w.A00) + 3600000);
        c48cA0V.commit();
    }

    @Override // p000X.C45K
    public void onDetectionFinished(EnumC57432hl enumC57432hl, String str, Context context) {
        boolean zEquals = enumC57432hl.equals(EnumC57432hl.FULL_BALANCE);
        Activity activityA0C = AbstractC93754aD.A0C(this.A01);
        if (activityA0C == null || !AbstractC93734aB.A0t(this.A03).A06("freemium_models")) {
            return;
        }
        activityA0C.runOnUiThread(new KZ5(activityA0C, AbstractC93754aD.A0N(context), this, str, zEquals));
    }
}
