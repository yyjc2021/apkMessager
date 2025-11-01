package p000X;

import android.util.SparseArray;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Ab */
/* loaded from: classes4.dex */
public class C152197Ab implements InterfaceC55606RlT {
    public InterfaceC116245dM A00 = InterfaceC116245dM.A00;

    @Override // p000X.InterfaceC55606RlT
    public InterfaceC55607RlU ALU(C132756Mc c132756Mc, C6M5 c6m5, InterfaceC55965RtN interfaceC55965RtN, List list, int i, boolean z) {
        InterfaceC164687mb interfaceC164687mbA00;
        String str = c132756Mc.A0X;
        if (AbstractC116985ea.A08(str)) {
            return null;
        }
        if (AbstractC116985ea.A07(str)) {
            try {
                interfaceC164687mbA00 = (InterfaceC164687mb) Class.forName("androidx.media3.extractor.mkv.MatroskaExtractor").getConstructor(null).newInstance(null);
            } catch (Exception e) {
                throw AnonymousClass001.A0U(e);
            }
        } else {
            int i2 = z ? 4 : 0;
            C53518QMf c53518QMf = new C53518QMf();
            c53518QMf.A00 = this.A00;
            interfaceC164687mbA00 = c53518QMf.A00(interfaceC55965RtN, list, i2);
        }
        R0T r0t = new R0T();
        r0t.A03 = interfaceC164687mbA00;
        r0t.A00 = i;
        r0t.A02 = c132756Mc;
        r0t.A01 = new SparseArray();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r0t;
    }
}
