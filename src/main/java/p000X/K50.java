package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class K50 implements InterfaceC44416KwK {
    public final /* synthetic */ JYO A00;

    public K50(JYO jyo) {
        this.A00 = jyo;
    }

    @Override // p000X.InterfaceC44416KwK
    public void CbU() {
        JYO jyo = this.A00;
        InterfaceC44136Krg interfaceC44136Krg = jyo.A07;
        if (interfaceC44136Krg instanceof KH3) {
            C42011Jtk c42011Jtk = jyo.A0A;
            KH3 kh3 = (KH3) interfaceC44136Krg;
            C28051Cd c28051Cd = C41615JkV.A05;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG c4ggA0p = AbstractC36437HSs.A0p(kh3.A01);
            while (c4ggA0p.hasNext()) {
                arrayListA0t.add(((AbstractC40188J4c) c4ggA0p.next()).A00);
            }
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                c42011Jtk.A07.add(AbstractC93734aB.A0V(it).A0t(964289556));
            }
            c42011Jtk.A06.add(kh3);
            int iA03 = C42011Jtk.A03(c42011Jtk.A03, c42011Jtk);
            c42011Jtk.A00 = iA03;
            c42011Jtk.A03 = iA03 < 0 ? null : (C38017I4k) C42011Jtk.A04(c42011Jtk, iA03).A0L(-1623141468, C38017I4k.class, 1802722879);
            c42011Jtk.A06();
            ImmutableList.copyOf((Collection) ((KH3) jyo.A07).A01).size();
        }
    }

    @Override // p000X.InterfaceC44416KwK
    public void CbY() {
        JYO jyo = this.A00;
        jyo.A07 = jyo.A0A.A06();
    }

    public String toString() {
        return "SurveyBody Phase State";
    }
}
