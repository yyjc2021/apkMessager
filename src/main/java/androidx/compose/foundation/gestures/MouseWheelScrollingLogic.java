package androidx.compose.foundation.gestures;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42851uP;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56226RyZ;
import p000X.AbstractC57344Slk;
import p000X.AbstractC57354Slu;
import p000X.AbstractC879847y;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0KN;
import p000X.C0PY;
import p000X.C23950we;
import p000X.C29008Dky;
import p000X.C29009Dkz;
import p000X.C44832L7p;
import p000X.C57333SlX;
import p000X.C58566TSu;
import p000X.C58586TYi;
import p000X.C59819TyB;
import p000X.C5U2;
import p000X.EnumC56735STs;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC43091uq;
import p000X.InterfaceC60049U5j;
import p000X.InterfaceC60178UCi;
import p000X.InterfaceC880948m;
import p000X.Kq3;
import p000X.L74;
import p000X.TBU;
import p000X.U0L;
import p000X.U0V;
import p000X.U7K;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class MouseWheelScrollingLogic {
    public TBU A00;
    public InterfaceC60049U5j A01;
    public ScrollingLogic A02;
    public InterfaceC60178UCi A03;
    public Function2 A04;
    public InterfaceC880948m A05;
    public InterfaceC43091uq A06;
    public boolean A07;

    public static final float A00(MouseWheelScrollingLogic mouseWheelScrollingLogic, U7K u7k, float f) {
        ScrollingLogic scrollingLogic = mouseWheelScrollingLogic.A02;
        if (scrollingLogic.A0C) {
            f *= -1.0f;
        }
        long jA02 = scrollingLogic.A02(f);
        ScrollingLogic scrollingLogic2 = ((C58586TYi) u7k).A00;
        return scrollingLogic.A01(scrollingLogic.A03(ScrollingLogic.A00(scrollingLogic2.A05, scrollingLogic2, 1, jA02)));
    }

    public static final C57333SlX A01(InterfaceC43091uq interfaceC43091uq) {
        C57333SlX c57333SlXA00 = null;
        C0PY c0pyA0E = C0KN.A0E(new U0V(null, C59819TyB.A00(interfaceC43091uq, 12)));
        while (c0pyA0E.hasNext()) {
            C57333SlX c57333SlX = (C57333SlX) c0pyA0E.next();
            c57333SlXA00 = c57333SlXA00 == null ? c57333SlX : c57333SlXA00.A00(c57333SlX);
        }
        return c57333SlXA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(C57333SlX c57333SlX, MouseWheelScrollingLogic mouseWheelScrollingLogic, ScrollingLogic scrollingLogic, InterfaceC09350Kg interfaceC09350Kg, float f, float f2) {
        U0L u0l;
        C23950we c23950we;
        long jA0Q;
        Function2 function2;
        C58566TSu c58566TSu;
        ScrollingLogic scrollingLogic2 = scrollingLogic;
        if (interfaceC09350Kg instanceof U0L) {
            u0l = (U0L) interfaceC09350Kg;
            if (u0l.f3460$t == 0) {
                int i = u0l.A01;
                if ((i & Integer.MIN_VALUE) != 0) {
                    u0l.A01 = i - Integer.MIN_VALUE;
                } else {
                    u0l = new U0L(mouseWheelScrollingLogic, interfaceC09350Kg, 0);
                }
            }
        }
        Object obj = u0l.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = u0l.A01;
        if (i2 == 0) {
            C0AX.A01(obj);
            C03G c03g = new C03G();
            c03g.element = c57333SlX;
            A05(c57333SlX, mouseWheelScrollingLogic);
            C57333SlX c57333SlXA01 = A01(mouseWheelScrollingLogic.A06);
            if (c57333SlXA01 != null) {
                A05(c57333SlXA01, mouseWheelScrollingLogic);
                c03g.element = ((C57333SlX) c03g.element).A00(c57333SlXA01);
            }
            c23950we = new C23950we();
            float fA01 = scrollingLogic.A01(scrollingLogic.A03(((C57333SlX) c03g.element).A01));
            c23950we.element = fA01;
            if (!AbstractC57354Slu.A00(fA01)) {
                C03G c03g2 = new C03G();
                c03g2.element = AbstractC57344Slk.A00(0.0f);
                MouseWheelScrollingLogic$dispatchMouseWheelScroll$3 mouseWheelScrollingLogic$dispatchMouseWheelScroll$3 = new MouseWheelScrollingLogic$dispatchMouseWheelScroll$3(mouseWheelScrollingLogic, scrollingLogic2, null, c23950we, c03g2, c03g, f, f2);
                u0l.A02 = scrollingLogic2;
                u0l.A03 = c23950we;
                u0l.A00 = f2;
                u0l.A01 = 1;
                if (A03(mouseWheelScrollingLogic, scrollingLogic2, u0l, mouseWheelScrollingLogic$dispatchMouseWheelScroll$3) == c0ay) {
                    return c0ay;
                }
                TBU tbu = mouseWheelScrollingLogic.A00;
                jA0Q = AbstractC56226RyZ.A0Q(tbu.A00.A00(Float.MAX_VALUE), tbu.A01.A00(Float.MAX_VALUE));
                if (jA0Q == 0) {
                }
                function2 = mouseWheelScrollingLogic.A04;
                c58566TSu = new C58566TSu(jA0Q);
                u0l.A02 = null;
                u0l.A03 = null;
                u0l.A01 = 2;
                if (function2.invoke(c58566TSu, u0l) == c0ay) {
                }
            }
        } else if (i2 == 1) {
            f2 = u0l.A00;
            c23950we = (C23950we) u0l.A03;
            scrollingLogic2 = (ScrollingLogic) u0l.A02;
            C0AX.A01(obj);
            TBU tbu2 = mouseWheelScrollingLogic.A00;
            jA0Q = AbstractC56226RyZ.A0Q(tbu2.A00.A00(Float.MAX_VALUE), tbu2.A01.A00(Float.MAX_VALUE));
            if (jA0Q == 0) {
                float f3 = c23950we.element;
                float fMin = Math.min(Math.abs(f3) / 100.0f, f2);
                float fSignum = Math.signum(f3);
                if (scrollingLogic2.A0C) {
                    fSignum *= -1.0f;
                }
                float f4 = fSignum * fMin * 1000.0f;
                jA0Q = f4 == 0.0f ? 0L : scrollingLogic2.A04 == EnumC56735STs.A02 ? AbstractC56226RyZ.A0Q(f4, 0.0f) : AbstractC56226RyZ.A0Q(0.0f, f4);
            }
            function2 = mouseWheelScrollingLogic.A04;
            c58566TSu = new C58566TSu(jA0Q);
            u0l.A02 = null;
            u0l.A03 = null;
            u0l.A01 = 2;
            if (function2.invoke(c58566TSu, u0l) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(MouseWheelScrollingLogic mouseWheelScrollingLogic, ScrollingLogic scrollingLogic, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(2, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(mouseWheelScrollingLogic, interfaceC09350Kg, 2);
            }
        }
        Object obj = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            mouseWheelScrollingLogic.A07 = true;
            L74 l74 = new L74(scrollingLogic, function2, null, 10);
            c29009Dkz.A00 = 1;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC879847y.A00;
            Kq3 kq3 = new Kq3(c29009Dkz, c29009Dkz.getContext());
            if (AbstractC42851uP.A00(kq3, l74, kq3) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        mouseWheelScrollingLogic.A07 = false;
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(MouseWheelScrollingLogic mouseWheelScrollingLogic, ScrollingLogic scrollingLogic, InterfaceC09350Kg interfaceC09350Kg, C23950we c23950we, C03G c03g, C03G c03g2, long j) {
        C29008Dky c29008Dky;
        if (C29008Dky.A02(0, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(interfaceC09350Kg);
            }
        }
        Object objA01 = c29008Dky.A06;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        boolean z = false;
        if (i2 == 0) {
            C0AX.A01(objA01);
            if (j >= 0) {
                C44832L7p c44832L7p = new C44832L7p(mouseWheelScrollingLogic, null, 8);
                c29008Dky.A01 = mouseWheelScrollingLogic;
                c29008Dky.A02 = c03g;
                c29008Dky.A03 = c23950we;
                c29008Dky.A04 = scrollingLogic;
                c29008Dky.A05 = c03g2;
                c29008Dky.A00 = 1;
                objA01 = C5U2.A01(c29008Dky, c44832L7p, j);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        c03g2 = (C03G) c29008Dky.A05;
        scrollingLogic = (ScrollingLogic) c29008Dky.A04;
        c23950we = (C23950we) c29008Dky.A03;
        c03g = (C03G) c29008Dky.A02;
        mouseWheelScrollingLogic = (MouseWheelScrollingLogic) c29008Dky.A01;
        C0AX.A01(objA01);
        C57333SlX c57333SlX = (C57333SlX) objA01;
        if (c57333SlX != null) {
            boolean z2 = ((C57333SlX) c03g.element).A02;
            long j2 = c57333SlX.A01;
            long j3 = c57333SlX.A00;
            C57333SlX c57333SlX2 = new C57333SlX();
            c57333SlX2.A01 = j2;
            c57333SlX2.A00 = j3;
            c57333SlX2.A02 = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c03g.element = c57333SlX2;
            c23950we.element = scrollingLogic.A01(scrollingLogic.A03(j2));
            c03g2.element = AbstractC57344Slk.A00(0.0f);
            A05(c57333SlX, mouseWheelScrollingLogic);
            z = !AbstractC57354Slu.A00(c23950we.element);
        }
        return Boolean.valueOf(z);
    }

    public static final void A05(C57333SlX c57333SlX, MouseWheelScrollingLogic mouseWheelScrollingLogic) {
        TBU tbu = mouseWheelScrollingLogic.A00;
        long j = c57333SlX.A00;
        long j2 = c57333SlX.A01;
        tbu.A00.A01(j, AbstractC36440HSv.A00(j2));
        tbu.A01.A01(j, AbstractC56224RyX.A03(j2));
    }
}
