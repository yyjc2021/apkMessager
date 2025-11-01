package p000X;

import android.content.Context;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.55S, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C55S implements C45K {
    public Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;

    public C55S() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A03 = new C27801Bb(contextA00, 65619);
        this.A05 = C271918d.A00(16396);
        this.A02 = C271818c.A00(16691);
        this.A04 = C271918d.A00(69206);
        this.A01 = AbstractC93744aC.A0F();
    }

    @Override // p000X.C45K
    public void onDetectionFinished(EnumC57432hl enumC57432hl, String str, Context context) {
        if (AbstractC93734aB.A0t(this.A02).A05("external_zbd")) {
            String str2 = enumC57432hl.balanceUpgrade;
            C0M4 c0m4 = this.A01;
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
            C0M4 c0m42 = this.A04;
            String strBGI = fbSharedPreferencesA0Q.BGI(C18N.A0T(((C28991He) c0m42.get()).A0J), XplatRemoteAsset.UNKNOWN);
            C48c c48cA0V = C18P.A0V(c0m4);
            c48cA0V.CkF(C18N.A0T(((C28991He) c0m42.get()).A0J), str2);
            c48cA0V.commit();
            if (!str2.equals(strBGI)) {
                AbstractC93734aB.A0I(this.A05).post(new KVY(AbstractC93754aD.A0N(context), this));
            }
        }
    }
}
