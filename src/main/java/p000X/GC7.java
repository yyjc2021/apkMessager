package p000X;

import android.preference.Preference;

/* loaded from: classes7.dex */
public final class GC7 {
    public final C273418w A01 = ECG.A0G();
    public final C273418w A00 = C273318u.A00(391);

    public final void A00(Preference preference, boolean z) {
        A01(preference.getKey(), Boolean.valueOf(((HTL) C273418w.A0D(this.A00)).A1D(preference).A03(false)), Boolean.valueOf(z));
    }

    public final void A01(String str, Object obj, Object obj2) {
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30494EPz.A00(ECH.A08(this.A01)), "preference");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("name", str);
            abstractC62122riA0G.A05(obj, "before");
            abstractC62122riA0G.A05(obj2, "after");
            abstractC62122riA0G.A03();
        }
    }
}
