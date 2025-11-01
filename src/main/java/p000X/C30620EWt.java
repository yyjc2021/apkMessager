package p000X;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.EWt */
/* loaded from: classes7.dex */
public final class C30620EWt extends L7A {
    public C30620EWt() {
        super(C273518x.A00(9), C273518x.A00(99357));
    }

    @Override // p000X.L7A
    public /* bridge */ /* synthetic */ void A01(Context context, Intent intent, Object obj) {
        C5GY c5gy = (C5GY) obj;
        AbstractC93754aD.A1K(context, c5gy);
        C24750yX.A0G(AbstractC93764aE.A08(context), 0);
        String strBGH = ((C1D8) C273418w.A0D(c5gy.A00)).A00.BGH(C1D9.A00);
        if (strBGH == null) {
            strBGH = "device";
        }
        if (strBGH.equals("device")) {
            C273418w.A0G(c5gy.A02);
            C24750yX.A0C(Locale.getDefault());
            Set set = c5gy.A03;
            ArrayList arrayListA0u = AnonymousClass001.A0u(set.size());
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((HMT) it.next()).CDA();
            }
            C1E6.A00(arrayListA0u);
        }
    }
}
