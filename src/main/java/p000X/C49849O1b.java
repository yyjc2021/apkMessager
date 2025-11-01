package p000X;

import android.os.Bundle;
import androidx.lifecycle.LiveData;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* renamed from: X.O1b, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49849O1b implements OV7 {
    public N2K A00;

    @Override // p000X.OV7
    public LiveData DBk(Bundle bundle, C48643NDz c48643NDz) {
        N2K n2k = this.A00;
        C06D.A02(bundle);
        String string = bundle.getString("PAYMENT_TYPE");
        NM4 nm4 = C95914eP.A0A().A01;
        C47405Mha c47405Mha = new C47405Mha();
        Set setSingleton = Collections.singleton(c48643NDz);
        Map mapA02 = NHS.A02(bundle);
        C24750yX.A0G(nm4, 0);
        C24750yX.A0G(mapA02, 4);
        C46905MVr c46905MVrA00 = AbstractC47415Mhk.A00(NHT.A00(new C49866O1s(nm4), setSingleton == null ? C18170lm.A00 : setSingleton), c47405Mha, "DISABLE_FBPAY_PIN", null, null, null, null, mapA02, setSingleton);
        return C50238OHy.A00(NHU.A00(new C48859NcG(n2k, c46905MVrA00, string, 4), n2k, n2k.A03, c46905MVrA00), this, 9);
    }
}
