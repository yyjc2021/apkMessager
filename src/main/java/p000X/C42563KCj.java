package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.List;

/* renamed from: X.KCj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42563KCj implements InterfaceC44285Ku6 {
    public final /* synthetic */ IZE A00;

    public C42563KCj(IZE ize) {
        this.A00 = ize;
    }

    @Override // p000X.InterfaceC44285Ku6
    public void C6e(List list) {
        List list2;
        IZE ize = this.A00;
        ize.A08 = false;
        ize.A07 = list;
        if (((AbstractC41979JtA) ize).A06 == C6HZ.A06) {
            C0M4 c0m4 = ize.A02;
            ize.A00 = AbstractC36435HSq.A0P(ize.A07, C18N.A0Q(c0m4).Atr(C57782iL.A0C, 0));
            ((C41685Jlm) ize.A03.get()).A00(((J60) ize.A07.get(ize.A00)).A05, C18N.A0Q(c0m4).Atr(C57782iL.A0B, 0));
        } else {
            ize.A00 = 0;
            ize.A00 = AbstractC36435HSq.A0P(ize.A07, C18N.A0Q(ize.A02).Atr(C57782iL.A0c, 0));
        }
        C40641JMj c40641JMj = ize.A06;
        if (c40641JMj != null && (list2 = ize.A07) != null) {
            J60 j60 = (J60) list2.get(ize.A00);
            C42349K4c c42349K4c = c40641JMj.A00.A09.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A1H = j60;
            c42349K4c.A11.A0o(j60);
        }
        if (ize.A0R(ize.A06(), KD2.A00(((AbstractC41979JtA) ize).A05))) {
            ize.A0C();
            IZE.A00(ize);
        }
    }
}
