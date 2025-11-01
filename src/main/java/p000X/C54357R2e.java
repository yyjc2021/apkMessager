package p000X;

import android.util.SparseArray;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.R2e, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54357R2e implements InterfaceC55629Rlr {
    public QFP A00;
    public InterfaceC55908RsA A01;
    public HashMap A02;

    public final float A00(String str, float f, int i) {
        Float fA00;
        C53536QNb c53536QNb = (C53536QNb) this.A02.get(str);
        return (c53536QNb == null || (fA00 = c53536QNb.A00(i)) == null) ? f : fA00.floatValue();
    }

    public final void A01(QQX qqx, String str, float f, int i) {
        AbstractC93754aD.A1L(str, qqx);
        HashMap map = this.A02;
        C53536QNb c53536QNbAKf = (C53536QNb) map.get(str);
        if (c53536QNbAKf == null) {
            c53536QNbAKf = this.A01.AKf(this.A00, str);
            map.put(str, c53536QNbAKf);
        }
        SparseArray sparseArray = c53536QNbAKf.A01;
        C52452Pnc c52452Pnc = new C52452Pnc();
        c52452Pnc.A00 = f;
        c52452Pnc.A01 = qqx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sparseArray.put(i, c52452Pnc);
    }

    @Override // p000X.InterfaceC55629Rlr
    public void DHq(Long l) {
        if (l == null || this.A02.isEmpty()) {
            return;
        }
        this.A01.DHN(this, (int) (l.longValue() / 1000000));
    }
}
