package p000X;

import com.facebook.analytics.NetworkDataCategorizer;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.93i */
/* loaded from: classes5.dex */
public final class C1920593i implements C4GU, InterfaceC75403cz {

    /* renamed from: $t */
    public final int f636$t;
    public final Object A00;

    @NeverInline
    public C1920593i(Object obj, int i) {
        this.f636$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C143816no c143816noA00;
        switch (this.f636$t) {
            case 0:
                NetworkDataCategorizer networkDataCategorizer = (NetworkDataCategorizer) this.A00;
                synchronized (networkDataCategorizer) {
                    networkDataCategorizer.A01 = null;
                    networkDataCategorizer.A02 = null;
                }
                return;
            case 1:
                C24750yX.A0G(c28051Cd, 1);
                C28051Cd c28051Cd2 = C1DM.A5F;
                ThreadKey threadKeyA00 = C5S3.A00(c28051Cd);
                C5O3 c5o3 = (C5O3) this.A00;
                if (C24750yX.areEqual(c5o3.A07, threadKeyA00)) {
                    if (!((C40321pS) C273418w.A0D(c5o3.A04)).A0B(c5o3.A01, r2)) {
                        C171067yi c171067yi = c5o3.A06;
                        c171067yi.A00 = c5o3.A05;
                        c143816noA00 = c171067yi.A00();
                    } else {
                        c143816noA00 = null;
                    }
                    c5o3.A09(c143816noA00);
                    return;
                }
                return;
            case 2:
                C5OD c5od = (C5OD) this.A00;
                if (C5OD.A01(c5od, c5od.A0A)) {
                    c5od.A09(null);
                    C141526ji c141526ji = c5od.A0B;
                    if (c141526ji != null) {
                        c141526ji.A01();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                C5OC.A00((C5OC) this.A00);
                return;
            default:
                C8HP c8hp = (C8HP) this.A00;
                C8KG c8kgA00 = C8HP.A00(c8hp);
                boolean z = false;
                if (((Boolean) c8hp.A08.A00.get()).booleanValue() && C273418w.A0B(c8hp.A0A).Ac7(C8KF.A00, false)) {
                    z = true;
                }
                c8kgA00.A04 = z;
                c8hp.A0a(new C8KH(c8kgA00));
                return;
        }
    }
}
