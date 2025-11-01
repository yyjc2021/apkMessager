package p000X;

import java.lang.ref.WeakReference;

/* renamed from: X.EMj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30421EMj implements HNX {
    public WeakReference A00;

    @Override // p000X.HNX
    public void BzG(EMV emv, InterfaceC36393HQs interfaceC36393HQs, G65 g65, Object obj) {
        C30415EMd c30415EMd = (C30415EMd) this.A00.get();
        if (c30415EMd != null) {
            if (C30415EMd.A0C(c30415EMd)) {
                C30415EMd.A06(c30415EMd, "onDataChangedForSource DataSource (%s) input: %s data: %d status: %s)", interfaceC36393HQs.getFriendlyName(), obj, Integer.valueOf(emv.A00), AbstractC33305FnL.A00(emv.A02));
            }
            if (!ECF.A0M(c30415EMd.A05).A0A()) {
                C30415EMd.A03(c30415EMd, emv, interfaceC36393HQs, g65, obj);
                return;
            }
            GD3 gd3 = c30415EMd.A0C;
            G49 g49 = (G49) c30415EMd.A0A.A00.A01();
            g49.A01 = interfaceC36393HQs;
            g49.A04 = obj;
            g49.A00 = emv;
            g49.A02 = g65;
            gd3.A02(g49, 2);
        }
    }
}
