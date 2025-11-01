package p000X;

import android.content.Context;
import android.os.Looper;
import com.facebook.litho.ComponentTree;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.IXr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38754IXr extends J8E {
    public final C42500K9y A00;
    public final Function2 A01;

    public /* synthetic */ C38754IXr(C41681s6 c41681s6, InterfaceC44258Ktf interfaceC44258Ktf, C4Ln c4Ln, Function2 function2, int i) {
        Function2 function22 = function2;
        InterfaceC44258Ktf c3re = interfaceC44258Ktf;
        int andIncrement = C20F.A09.getAndIncrement();
        c3re = (i & 16) != 0 ? new InterfaceC44258Ktf() { // from class: X.3RE
            @Override // p000X.InterfaceC44258Ktf
            public InterfaceC873444p BBV() {
                Looper looperA00 = ComponentTree.A00();
                C24750yX.A0G(looperA00, 1);
                return new HandlerC44511xU(looperA00);
            }
        } : c3re;
        function22 = (i & 32) != 0 ? C44028KpQ.A00 : function22;
        AbstractC22363AkO.A0u(1, c41681s6, c4Ln, c3re, function22);
        super.A00 = andIncrement;
        super.A01 = c4Ln;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = function22;
        Context context = c41681s6.A0C;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C45111yW c45111yW = c41681s6.A07;
        C45111yW c45111yWA00 = c45111yW == null ? null : AbstractC45101yV.A00(c45111yW);
        C45111yW c45111yW2 = c41681s6.A06;
        InterfaceC78153k7 interfaceC78153k7 = c41681s6.A04;
        C24750yX.A0F(context);
        C20G c20g = new C20G(andIncrement);
        C20H c20h = new C20H(null);
        C24750yX.A0G(context, 1);
        C42500K9y c42500K9y = new C42500K9y();
        c42500K9y.A02 = context;
        c42500K9y.A00 = andIncrement;
        c42500K9y.A0E = anonymousClass050;
        c42500K9y.A09 = c20g;
        c42500K9y.A0D = c20h;
        c42500K9y.A0B = c45111yW2;
        c42500K9y.A0C = c45111yWA00;
        c42500K9y.A08 = interfaceC78153k7;
        c42500K9y.A04 = AbstractC41741sC.A00(context, c20g, anonymousClass050);
        C45111yW c45111yW3 = c45111yWA00;
        C45111yW c45111yW4 = c45111yW2 == null ? new C45111yW() : AbstractC45101yV.A00(c45111yW2);
        if (c45111yWA00 != null) {
            c45111yW4.A02(c45111yWA00);
        }
        c42500K9y.A0A = c45111yW4.equals(c45111yWA00) ? c45111yW3 : c45111yW4;
        c42500K9y.A07 = new C20F(c42500K9y, new C3R7(), c42500K9y, c42500K9y, c42500K9y, new KAF(c42500K9y), andIncrement);
        c42500K9y.A0M = new AtomicReference(null);
        c42500K9y.A0G = c3re.BBV();
        c42500K9y.A0P = AbstractC22352AkD.A0P();
        c42500K9y.A0O = 0;
        c42500K9y.A0I = AnonymousClass001.A0S();
        c42500K9y.A0L = AnonymousClass001.A0t();
        c42500K9y.A0H = AnonymousClass001.A0S();
        c42500K9y.A0K = AnonymousClass001.A0t();
        c42500K9y.A0J = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c42500K9y;
    }

    public void A02(C65182xJ c65182xJ) {
        C24750yX.A0G(c65182xJ, 0);
        C42500K9y c42500K9y = this.A00;
        c42500K9y.A0F = null;
        synchronized (c42500K9y) {
            c42500K9y.A0O = 2;
            C2HB c2hb = c42500K9y.A03;
            if (c2hb != null) {
                C20H c20h = c2hb.A0C;
                c20h.A06.BuR();
                c20h.A05();
            }
            c42500K9y.A03 = null;
        }
        c65182xJ.A0y();
    }

    public void A03(C65182xJ c65182xJ, JU9 ju9) {
        C24750yX.A0G(c65182xJ, 1);
        C42500K9y c42500K9y = this.A00;
        c42500K9y.A0F = c65182xJ;
        synchronized (c42500K9y) {
            c42500K9y.A0O = 1;
        }
        C1GB c1gbAfI = super.A01.AfI();
        long jA01 = AbstractC41815Jo8.A01(this, ju9, ju9.A02);
        C24750yX.A0G(c1gbAfI, 0);
        if (c42500K9y.A0S != null) {
            C49502Gb c49502Gb = c42500K9y.A0S;
            C49502Gb c49502Gb2 = C49502Gb.$redex_init_class;
            if (c49502Gb == null || jA01 != c49502Gb.A00) {
                AbstractC82113rT.A00(C1HA.A02, "Collection", new C29714Dx7(0, jA01, c1gbAfI, c42500K9y), -1);
            }
        }
        C42500K9y.A03(c42500K9y.A07(c1gbAfI, jA01), c42500K9y);
        Function2 function2 = this.A01;
        long jA00 = A00();
        C2HK c2hk = new C2HK();
        c2hk.A00 = jA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function2.invoke(this, c2hk);
    }
}
