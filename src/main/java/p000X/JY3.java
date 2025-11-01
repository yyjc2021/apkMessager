package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import java.util.Set;

/* loaded from: classes8.dex */
public final class JY3 {
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final Set A04 = AbstractC93744aC.A0A();
    public PeY A00 = PeY.A03;

    public final void A00(boolean z) {
        this.A01 = z;
        for (InterfaceC44105KrB interfaceC44105KrB : this.A04) {
            if (interfaceC44105KrB instanceof C38780IZa) {
                IYw iYw = ((C38780IZa) interfaceC44105KrB).A00;
                J8Q j8q = ((AbstractC37789HxV) iYw).A01;
                if (j8q != null && j8q.A01() != ((AbstractC37789HxV) iYw).A0A.A01 && iYw.A1a()) {
                    J3K j3k = iYw.A02;
                    if (j3k == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (iYw.A00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C41793Jng c41793Jng = j3k.A00;
                    if (c41793Jng.A0m.get()) {
                        c41793Jng.A0n = false;
                        c41793Jng.A07.A06();
                    }
                }
            } else if (interfaceC44105KrB instanceof IZV) {
                IZK izk = ((IZV) interfaceC44105KrB).A00;
                IZK.A00(izk, izk.A06(), KD2.A00(((AbstractC41979JtA) izk).A05));
            }
        }
    }

    public final void A01(boolean z) {
        JY3 jy3;
        this.A03 = z;
        for (InterfaceC44105KrB interfaceC44105KrB : this.A04) {
            if (interfaceC44105KrB instanceof IZW) {
                IZP izp = ((IZW) interfaceC44105KrB).A00;
                C42026Ju5 c42026Ju5 = izp.A04;
                if (c42026Ju5 != null && (jy3 = izp.A08) != null) {
                    boolean z2 = jy3.A03;
                    EditorToolsIcon editorToolsIcon = c42026Ju5.A0b;
                    AbstractC36436HSr.A1K(z2 ? EnumC34131dQ.A0o : EnumC34131dQ.A0p, AbstractC36435HSq.A0q(c42026Ju5.A0A), editorToolsIcon);
                    editorToolsIcon.A0J(-1);
                }
            } else if (interfaceC44105KrB instanceof IZY) {
                C42349K4c c42349K4c = ((IZY) interfaceC44105KrB).A00;
                CallerContext callerContext = C42349K4c.A1j;
                KDA kda = c42349K4c.A1L;
                boolean z3 = c42349K4c.A1O.A03;
                KD9 kd9 = kda.A0Q;
                kd9.A0Y = z3;
                if (kd9.BYn()) {
                    kda.DCP(c42349K4c.A06);
                    c42349K4c.A0T();
                }
            } else if (interfaceC44105KrB instanceof IZX) {
                IZD.A00(((IZX) interfaceC44105KrB).A00);
            }
        }
    }
}
