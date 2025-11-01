package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class FDJ extends C4IT {

    /* renamed from: $t */
    public final int f1740$t;
    public final Object A00;

    public FDJ(Object obj, int i) {
        this.f1740$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4H8
    public void CJD() {
        switch (this.f1740$t) {
            case 1:
                F33.A02((F33) this.A00);
                break;
            case 2:
                F34 f34 = (F34) this.A00;
                F34.A02(C31775EtA.A00(f34.A09, null, null, null, F34.A00(f34), null, F34.A01(f34), 0, 32725, false, F34.A03(f34), false, false, false, false, false), f34);
                break;
            case 3:
                F3B f3b = (F3B) this.A00;
                f3b.A00.postValue(f3b.A04());
                break;
            case 4:
                C8Kt.A00((C8Kt) this.A00);
                break;
            case 5:
                EGE ege = (EGE) this.A00;
                ECI.A1M(ege.A03);
                C0AF c0af = ege.A01;
                int iA00 = c0af.A00();
                for (int i = 0; i < iA00; i++) {
                    int iA02 = c0af.A02(i);
                    FXp fXp = (FXp) c0af.A05(i);
                    if (fXp != null) {
                        Set set = fXp.A01;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            C8MC c8mcB4a = ((C4FH) AbstractC29061Hl.A06(ege.A02, 65714)).B4a(AnonymousClass001.A0h(it));
                            if (c8mcB4a != null) {
                                arrayListA0t.add(c8mcB4a);
                            }
                        }
                        if (EGE.A01(arrayListA0t)) {
                            EGE.A00(ege, iA02, true);
                        }
                    }
                }
                break;
            case 6:
                ((AbstractC35279GpM) this.A00).ClA();
                break;
            case 7:
                ((AbstractC35280GpN) this.A00).ClA();
                break;
        }
    }

    @Override // p000X.C4IT, p000X.C4H8
    public void CJG() {
        switch (this.f1740$t) {
            case 0:
                ((F3F) this.A00).A0d(null, null);
                break;
            case 1:
                F33.A02((F33) this.A00);
                break;
            case 4:
                C8Kt.A00((C8Kt) this.A00);
                break;
            case 6:
                ((AbstractC35279GpM) this.A00).ClA();
                break;
            case 7:
                ((AbstractC35280GpN) this.A00).ClA();
                break;
            case 8:
                C35281GpO.A01((C35281GpO) this.A00);
                break;
        }
    }
}
