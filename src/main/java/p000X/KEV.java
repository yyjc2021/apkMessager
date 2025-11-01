package p000X;

import com.facebook.litho.LithoView;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class KEV implements InterfaceC44527Ky9 {
    public boolean A00 = true;
    public boolean A01 = false;
    public final /* synthetic */ C37763Hx3 A02;
    public final /* synthetic */ List A03;

    public KEV(C37763Hx3 c37763Hx3, List list) {
        this.A02 = c37763Hx3;
        this.A03 = list;
    }

    @Override // p000X.InterfaceC44527Ky9
    public boolean BSw() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44527Ky9
    public boolean BYo() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44527Ky9
    public void D5p(List list, boolean z, boolean z2) {
        C37763Hx3 c37763Hx3;
        LithoView lithoView;
        int i;
        C2Sd c2SdA05;
        IXJ ixjA00;
        int i2;
        II9 ii9A05;
        C118825ig c118825ig;
        C1GB c1gbA2N;
        this.A00 = z;
        this.A01 = z2;
        if (!z) {
            if (z2) {
                ArrayList arrayListA0v = AnonymousClass001.A0v(list);
                Iterator it = this.A03.iterator();
                while (it.hasNext()) {
                    L02 l02A14 = AbstractC36435HSq.A14(it);
                    C37763Hx3 c37763Hx32 = this.A02;
                    arrayListA0v.add(AbstractC42032JuC.A00(c37763Hx32.A06, C37763Hx3.__redex_internal_original_name).A09(c37763Hx32.A06, "NativeTemplateTypeaheadFragment.setTypeaheadState", l02A14.Aeo()));
                }
                c37763Hx3 = this.A02;
                lithoView = c37763Hx3.A02;
                i = 0;
                c2SdA05 = C2SV.A05(c37763Hx3.A01);
                AbstractC22358AkJ.A1L(new C2SW(), AbstractC36440HSv.A0P(new C2SX(), AbstractC1287864x.A00()), c2SdA05);
                c2SdA05.A29(Integer.toString(list.hashCode()));
                ixjA00 = C38744IXh.A00(new C44101wk(c37763Hx3.A01));
                ixjA00.A01.A03 = arrayListA0v;
            } else {
                boolean zIsEmpty = list.isEmpty();
                c37763Hx3 = this.A02;
                lithoView = c37763Hx3.A02;
                if (zIsEmpty) {
                    i2 = 0;
                    ii9A05 = C38651ITs.A05(c37763Hx3.A01);
                    ii9A05.A29("no_results_state");
                    c118825ig = c37763Hx3.A04;
                } else {
                    i = 0;
                    c2SdA05 = C2SV.A05(c37763Hx3.A01);
                    AbstractC22358AkJ.A1L(new C2SW(), AbstractC36440HSv.A0P(new C2SX(), AbstractC1287864x.A00()), c2SdA05);
                    c2SdA05.A29(Integer.toString(list.hashCode()));
                    ixjA00 = C38744IXh.A00(new C44101wk(c37763Hx3.A01));
                    ixjA00.A01.A03 = list;
                }
            }
            BitSet bitSet = ixjA00.A02;
            bitSet.set(1);
            ixjA00.A01.A02 = c37763Hx3.A06;
            bitSet.set(i);
            C4DK.A00(bitSet, ixjA00.A03, 2);
            c2SdA05.A2W(ixjA00.A01);
            c2SdA05.A2P(null);
            c2SdA05.A2a(true);
            c1gbA2N = c2SdA05.A2N();
            lithoView.A10(c1gbA2N);
        }
        C37763Hx3 c37763Hx33 = this.A02;
        lithoView = c37763Hx33.A02;
        i2 = 0;
        ii9A05 = C38651ITs.A05(c37763Hx33.A01);
        c118825ig = c37763Hx33.A05;
        ii9A05.A01.A02 = c118825ig;
        BitSet bitSet2 = ii9A05.A02;
        bitSet2.set(i2);
        AbstractC88894Cm.A01(bitSet2, ii9A05.A03);
        ii9A05.A0D();
        c1gbA2N = ii9A05.A01;
        lithoView.A10(c1gbA2N);
    }
}
