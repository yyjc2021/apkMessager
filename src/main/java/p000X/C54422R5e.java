package p000X;

import android.util.SparseArray;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.R5e, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54422R5e implements InterfaceC55908RsA {
    public final R71 A00;

    @NeverInline
    public C54422R5e(R71 r71) {
        C24750yX.A0G(r71, 1);
        this.A00 = r71;
    }

    @Override // p000X.InterfaceC55908RsA
    public C53536QNb AKf(QFP qfp, String str) {
        C24750yX.A0G(qfp, 1);
        return new C53536QNb(qfp, str.equals("rotation") ? 360.0f : -1.0f);
    }

    @Override // p000X.InterfaceC55908RsA
    public void CAq() {
        QX4 qx4 = this.A00.A02;
        SparseArray sparseArray = qx4.A02;
        if (sparseArray.get(2) != null) {
            sparseArray.remove(2);
            QX4.A00(qx4);
        }
    }

    @Override // p000X.InterfaceC55908RsA
    public void DHN(C54357R2e c54357R2e, int i) {
        this.A00.A02(2, 1.0f / c54357R2e.A00("scale", 1.0f, i), -c54357R2e.A00("rotation", 0.0f, i), -c54357R2e.A00("position_x", 0.0f, i), -c54357R2e.A00("position_Y", 0.0f, i));
    }

    @Override // p000X.InterfaceC55908RsA
    public void DIK(C54357R2e c54357R2e, Map map, int i) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            long jA07 = AnonymousClass001.A07(entryA13.getKey());
            InterfaceC55544RkD interfaceC55544RkD = (InterfaceC55544RkD) entryA13.getValue();
            int i2 = ((int) jA07) + i;
            if (interfaceC55544RkD instanceof RB1) {
                QQX qqx = ((RB1) interfaceC55544RkD).A00;
                c54357R2e.A01(qqx, "scale", 1.0f, i2);
                c54357R2e.A01(qqx, "rotation", 0.0f, i2);
                c54357R2e.A01(qqx, "position_x", 0.0f, i2);
                c54357R2e.A01(qqx, "position_Y", 0.0f, i2);
            }
        }
    }
}
