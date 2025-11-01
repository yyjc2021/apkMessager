package p000X;

import android.content.Context;
import android.util.SparseIntArray;

/* renamed from: X.JqD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41833JqD {
    public static final C36538HXr A00 = new C36538HXr(C43499KgS.A00);

    public static final SparseIntArray A00() {
        Object objA01 = A00.A01();
        if (objA01 != null) {
            return (SparseIntArray) objA01;
        }
        throw AnonymousClass001.A0O();
    }

    public static final C36667HbG A01(C36667HbG c36667HbG, C118825ig c118825ig, HTZ htz, C41973Jsq c41973Jsq, long j) {
        InterfaceC44614KzY interfaceC44614KzYA00;
        boolean zBc3;
        C2IB c2ibA00;
        C49662Gr c49662Gr;
        AbstractC93754aD.A1K(htz, c118825ig);
        C36538HXr c36538HXr = HYU.A00;
        Object objA01 = c36538HXr.A01();
        C36653Hb2 c36653Hb2 = C36667HbG.A04;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        C49632Go c49632GoA01 = c36653Hb2.A01(context, c36667HbG, c118825ig, AbstractC36654Hb3.A00(c118825ig), -1);
        InterfaceC44614KzY interfaceC44614KzYA02 = null;
        C41973Jsq c41973JsqA04 = c41973Jsq.A04(c36667HbG != null ? (J7S) c36667HbG.A02 : null);
        try {
            c36538HXr.A02(c41973JsqA04);
            C36704Hbr c36704Hbr = C36704Hbr.A00;
            HY0.A00();
            C24750yX.A0F(c36704Hbr);
            try {
                AbstractC36438HSt.A1V("RC Layout");
                interfaceC44614KzYA00 = JFA.A00(c49632GoA01, htz, j);
                AbstractC36438HSt.A11();
            } catch (Throwable th) {
                th = th;
                if (!AbstractC40851qU.A01.Bc3()) {
                    throw th;
                }
            }
            try {
                if (c36667HbG != null) {
                    c2ibA00 = c36667HbG.A01;
                    if (AbstractC49512Gc.A05(j, c2ibA00.A01, C2HJ.A00(c2ibA00.A01(), c2ibA00.A00()))) {
                        Object objA00 = ((C49592Gk) c49632GoA01.A06.getValue()).A00(htz);
                        if ((objA00 instanceof C49662Gr) && (c49662Gr = (C49662Gr) objA00) != null) {
                            interfaceC44614KzYA02 = c49662Gr.A02();
                        }
                        if (interfaceC44614KzYA02 != interfaceC44614KzYA00) {
                        }
                        C36667HbG c36667HbG2 = new C36667HbG(htz, c2ibA00, c41973JsqA04.A03, ((C49592Gk) c49632GoA01.A06.getValue()).A00);
                        c49632GoA01.A00 = null;
                        return c36667HbG2;
                    }
                }
                AbstractC36438HSt.A1V("RC Reduce");
                c2ibA00 = AbstractC36666HbF.A00(c49632GoA01, interfaceC44614KzYA00, -1, j);
                AbstractC36438HSt.A11();
                C36667HbG c36667HbG22 = new C36667HbG(htz, c2ibA00, c41973JsqA04.A03, ((C49592Gk) c49632GoA01.A06.getValue()).A00);
                c49632GoA01.A00 = null;
                return c36667HbG22;
            } finally {
                th = th;
                if (!zBc3) {
                }
                AbstractC40851qU.A00();
                throw th;
            }
        } finally {
            A00().clear();
            c36538HXr.A02(objA01);
        }
    }
}
