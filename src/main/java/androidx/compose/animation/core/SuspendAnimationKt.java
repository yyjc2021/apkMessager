package androidx.compose.animation.core;

import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.runtime.MutableState;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC57330SlU;
import p000X.AbstractC58511TKg;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C58403TDi;
import p000X.C58620TZt;
import p000X.C59819TyB;
import p000X.C59830TyM;
import p000X.C59831TyN;
import p000X.CZV;
import p000X.ECB;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC60042U5c;
import p000X.InterfaceC60150UAu;
import p000X.THY;
import p000X.TYE;
import p000X.TYT;
import p000X.U7F;
import p000X.UE2;

/* loaded from: classes11.dex */
public abstract class SuspendAnimationKt {
    public static final float A00(InterfaceC09530Lf interfaceC09530Lf) {
        UE2 ue2 = (UE2) interfaceC09530Lf.get(UE2.A00);
        if (ue2 == null) {
            return 1.0f;
        }
        float fBBl = ue2.BBl();
        if (fBBl < 0.0f) {
            throw AnonymousClass001.A0P("negative scale factor");
        }
        return fBBl;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00cd A[Catch: CancellationException -> 0x010d, TryCatch #0 {CancellationException -> 0x010d, blocks: (B:14:0x0040, B:22:0x00be, B:24:0x00cd, B:26:0x00f3, B:27:0x0101, B:17:0x005e, B:19:0x007b, B:20:0x008a, B:21:0x0094), top: B:43:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0131  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x010a -> B:22:0x00be). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(InterfaceC60150UAu interfaceC60150UAu, C58620TZt c58620TZt, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, long j) {
        C22712AqD c22712AqD;
        final C03G c03g;
        Object objA00;
        final C58620TZt c58620TZt2 = c58620TZt;
        final InterfaceC60150UAu interfaceC60150UAu2 = interfaceC60150UAu;
        final Function1 function12 = function1;
        if (C22712AqD.A02(0, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(0, interfaceC09350Kg);
            }
        }
        Object obj = c22712AqD.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                final Object objBMi = interfaceC60150UAu2.BMi(0L);
                final AbstractC57330SlU abstractC57330SlUBMx = interfaceC60150UAu2.BMx(0L);
                c03g = new C03G();
                if (j == Long.MIN_VALUE) {
                    final float fA00 = A00(c22712AqD.getContext());
                    Function1 function13 = new Function1() { // from class: X.Tyo
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            C03G c03g2 = c03g;
                            Object obj3 = objBMi;
                            InterfaceC60150UAu interfaceC60150UAu3 = interfaceC60150UAu2;
                            AbstractC57330SlU abstractC57330SlU = abstractC57330SlUBMx;
                            C58620TZt c58620TZt3 = c58620TZt2;
                            float f = fA00;
                            Function1 function14 = function12;
                            long jA07 = AnonymousClass001.A07(obj2);
                            C58403TDi c58403TDi = new C58403TDi(abstractC57330SlU, interfaceC60150UAu3.BLY(), obj3, interfaceC60150UAu3.BI2(), C59819TyB.A00(c58620TZt3, 2), jA07, jA07);
                            SuspendAnimationKt.A03(interfaceC60150UAu3, c58403TDi, c58620TZt3, function14, f, jA07);
                            c03g2.element = c58403TDi;
                            return C0Es.A00;
                        }
                    };
                    c22712AqD.A01 = c58620TZt2;
                    c22712AqD.A02 = interfaceC60150UAu2;
                    c22712AqD.A03 = function12;
                    c22712AqD.A04 = c03g;
                    c22712AqD.A00 = 1;
                    if (interfaceC60150UAu2.BYJ()) {
                        c22712AqD.getContext().get(ECB.A00);
                        objA00 = CZV.A00(c22712AqD, function13);
                    } else {
                        objA00 = CZV.A00(c22712AqD, new C59831TyN(function13, 0));
                    }
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                } else {
                    C58403TDi c58403TDi = new C58403TDi(abstractC57330SlUBMx, interfaceC60150UAu2.BLY(), objBMi, interfaceC60150UAu2.BI2(), C59819TyB.A00(c58620TZt2, 1), j, j);
                    A03(interfaceC60150UAu2, c58403TDi, c58620TZt, function12, A00(c22712AqD.getContext()), j);
                    c03g.element = c58403TDi;
                }
            } else {
                if (i2 != 1 && i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                c03g = (C03G) c22712AqD.A04;
                function12 = (Function1) c22712AqD.A03;
                interfaceC60150UAu2 = (InterfaceC60150UAu) c22712AqD.A02;
                c58620TZt2 = (C58620TZt) c22712AqD.A01;
                C0AX.A01(obj);
            }
            Object obj2 = c03g.element;
            C24750yX.A0F(obj2);
            if (!MutableState.A02(((C58403TDi) obj2).A05)) {
                final float fA002 = A00(c22712AqD.getContext());
                final InterfaceC60150UAu interfaceC60150UAu3 = interfaceC60150UAu2;
                final C58620TZt c58620TZt3 = c58620TZt2;
                final Function1 function14 = function12;
                final C03G c03g2 = c03g;
                Function1 function15 = new Function1() { // from class: X.Tyl
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        C03G c03g3 = c03g2;
                        float f = fA002;
                        InterfaceC60150UAu interfaceC60150UAu4 = interfaceC60150UAu3;
                        C58620TZt c58620TZt4 = c58620TZt3;
                        Function1 function16 = function14;
                        long jA07 = AnonymousClass001.A07(obj3);
                        Object obj4 = c03g3.element;
                        C24750yX.A0F(obj4);
                        SuspendAnimationKt.A03(interfaceC60150UAu4, (C58403TDi) obj4, c58620TZt4, function16, f, jA07);
                        return C0Es.A00;
                    }
                };
                c22712AqD.A01 = c58620TZt2;
                c22712AqD.A02 = interfaceC60150UAu2;
                c22712AqD.A03 = function12;
                c22712AqD.A04 = c03g;
                c22712AqD.A00 = 2;
                if (interfaceC60150UAu2.BYJ()) {
                    c22712AqD.getContext().get(ECB.A00);
                    objA00 = CZV.A00(c22712AqD, function15);
                } else {
                    objA00 = CZV.A00(c22712AqD, new C59831TyN(function15, 0));
                }
                if (objA00 == c0ay) {
                }
                Object obj22 = c03g.element;
                C24750yX.A0F(obj22);
                if (!MutableState.A02(((C58403TDi) obj22).A05)) {
                    return C0Es.A00;
                }
            }
        } catch (CancellationException e) {
            C58403TDi c58403TDi2 = (C58403TDi) c03g.element;
            if (c58403TDi2 != null) {
                MutableState.A01(c58403TDi2.A05, false);
            }
            C58403TDi c58403TDi3 = (C58403TDi) c03g.element;
            if (c58403TDi3 == null || c58403TDi3.A01 != c58620TZt2.A01) {
                throw e;
            }
            c58620TZt2.A03 = false;
            throw e;
        }
    }

    public static final Object A02(U7F u7f, InterfaceC09350Kg interfaceC09350Kg, Function2 function2, float f, float f2, float f3) {
        InterfaceC60042U5c interfaceC60042U5c = AbstractC58511TKg.A02;
        Float f4 = new Float(f);
        Float f5 = new Float(f2);
        Float f6 = new Float(f3);
        Function1 function1 = ((TYT) interfaceC60042U5c).A01;
        AbstractC57330SlU abstractC57330SlUA01 = (AbstractC57330SlU) function1.invoke(f6);
        if (abstractC57330SlUA01 == null) {
            abstractC57330SlUA01 = THY.A01((AbstractC57330SlU) function1.invoke(f4));
        }
        Object objA01 = A01(new TYE(u7f, abstractC57330SlUA01, interfaceC60042U5c, f4, f5), new C58620TZt(abstractC57330SlUA01, interfaceC60042U5c, f4, Long.MIN_VALUE, Long.MIN_VALUE, false), interfaceC09350Kg, new C59830TyM(function2, interfaceC60042U5c, 1), Long.MIN_VALUE);
        C0AY c0ay = C0AY.A02;
        if (objA01 != c0ay) {
            objA01 = C0Es.A00;
        }
        return objA01 != c0ay ? C0Es.A00 : objA01;
    }

    public static final void A03(InterfaceC60150UAu interfaceC60150UAu, C58403TDi c58403TDi, C58620TZt c58620TZt, Function1 function1, float f, long j) {
        long jAkn = f == 0.0f ? interfaceC60150UAu.Akn() : (long) ((j - c58403TDi.A03) / f);
        c58403TDi.A01 = j;
        c58403TDi.A06.D60(interfaceC60150UAu.BMi(jAkn));
        c58403TDi.A02 = interfaceC60150UAu.BMx(jAkn);
        if (interfaceC60150UAu.BXd(jAkn)) {
            c58403TDi.A00 = c58403TDi.A01;
            MutableState.A01(c58403TDi.A05, false);
        }
        A04(c58403TDi, c58620TZt);
        function1.invoke(c58403TDi);
    }

    public static final void A04(C58403TDi c58403TDi, C58620TZt c58620TZt) {
        c58620TZt.A05.D60(c58403TDi.A06.getValue());
        AbstractC57330SlU abstractC57330SlU = c58620TZt.A02;
        AbstractC57330SlU abstractC57330SlU2 = c58403TDi.A02;
        int iA02 = abstractC57330SlU.A02();
        for (int i = 0; i < iA02; i++) {
            abstractC57330SlU.A04(i, abstractC57330SlU2.A01(i));
        }
        c58620TZt.A00 = c58403TDi.A00;
        c58620TZt.A01 = c58403TDi.A01;
        c58620TZt.A03 = MutableState.A02(c58403TDi.A05);
    }
}
