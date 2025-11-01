package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final /* synthetic */ class U12 extends C0L1 implements Function2 {
    public U12(Object obj) {
        super(2, obj, S78.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean zBXj;
        S6K s6kA00;
        U7c u7c = (U7c) obj;
        U7c u7c2 = (U7c) obj2;
        S78 s78 = (S78) this.receiver;
        if (s78.A09 && (zBXj = u7c2.BXj()) != u7c.BXj()) {
            Function1 function1 = s78.A05;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(zBXj));
            }
            if (zBXj) {
                AbstractC42681u7.A02(null, null, new C44832L7p(s78, null, 4), s78.A07(), 3);
                C03G c03g = new C03G();
                AbstractC57411Smp.A00(s78, new C59816Ty8(c03g, s78, 2));
                InterfaceC60089U7j interfaceC60089U7j = (InterfaceC60089U7j) c03g.element;
                s78.A04 = interfaceC60089U7j != null ? interfaceC60089U7j.ChE() : null;
                InterfaceC60153UAx interfaceC60153UAx = s78.A03;
                if (interfaceC60153UAx != null && interfaceC60153UAx.BVT() && (s6kA00 = S78.A00(s78)) != null) {
                    s6kA00.A0F(s78.A03);
                }
            } else {
                InterfaceC60088U7i interfaceC60088U7i = s78.A04;
                if (interfaceC60088U7i != null) {
                    interfaceC60088U7i.release();
                }
                s78.A04 = null;
                S6K s6kA002 = S78.A00(s78);
                if (s6kA002 != null) {
                    s6kA002.A0F(null);
                }
            }
            AbstractC57412Smq.A00(s78);
            InterfaceC60160UBq interfaceC60160UBq = s78.A01;
            if (interfaceC60160UBq != null) {
                C58599TYx c58599TYx = null;
                C58599TYx c58599TYx2 = s78.A00;
                if (zBXj) {
                    if (c58599TYx2 != null) {
                        C58596TYu c58596TYu = new C58596TYu();
                        c58596TYu.A00 = c58599TYx2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        S78.A01(s78, c58596TYu, interfaceC60160UBq);
                        s78.A00 = null;
                    }
                    c58599TYx = new C58599TYx();
                    S78.A01(s78, c58599TYx, interfaceC60160UBq);
                } else if (c58599TYx2 != null) {
                    C58596TYu c58596TYu2 = new C58596TYu();
                    c58596TYu2.A00 = c58599TYx2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    S78.A01(s78, c58596TYu2, interfaceC60160UBq);
                }
                s78.A00 = c58599TYx;
            }
        }
        return C0Es.A00;
    }
}
