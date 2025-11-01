package p000X;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DR3 implements E8F {
    public final /* synthetic */ C23118AxU A00;

    public DR3(C23118AxU c23118AxU) {
        this.A00 = c23118AxU;
    }

    @Override // p000X.E8F
    public void CQR(List list) {
        Object value;
        ArrayList arrayListA0t;
        boolean z;
        Set set;
        C24750yX.A0G(list, 0);
        C0WC c0wc = this.A00.A03;
        do {
            value = c0wc.getValue();
            BTJ btj = (BTJ) value;
            arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                if (((BQY) obj).A0A != null) {
                    arrayListA0t.add(obj);
                }
            }
            z = btj.A02;
            set = (Set) btj.A01;
            C24750yX.A0G(set, 1);
        } while (!c0wc.AH4(value, new BTJ(arrayListA0t, set, z)));
    }
}
