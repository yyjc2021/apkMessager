package p000X;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.IQr */
/* loaded from: classes8.dex */
public final class C38575IQr extends C1H4 {
    public final C1GB A00;
    public final Function0 A01;
    public final Function0 A02;
    public final C29X A03;
    public final InterfaceC44797L6b A04;

    public C38575IQr(C1GB c1gb, C29X c29x, InterfaceC44797L6b interfaceC44797L6b, Function0 function0, Function0 function02) {
        C18Q.A0W(c1gb, interfaceC44797L6b, function0);
        C24750yX.A0G(c29x, 5);
        this.A00 = c1gb;
        this.A04 = interfaceC44797L6b;
        this.A01 = function0;
        this.A02 = function02;
        this.A03 = c29x;
    }

    public static final KA3 A05(C45441zC c45441zC, C45441zC c45441zC2, C45441zC c45441zC3, C45441zC c45441zC4, Integer num, List list) {
        float f;
        int i;
        Object objValueOf;
        float fA00;
        long j;
        InterfaceC44257Kte interfaceC44257Kte;
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator;
        C45441zC c45441zC5;
        KA2 ka2A01;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC40093J0h abstractC40093J0h = (AbstractC40093J0h) it.next();
            boolean z = abstractC40093J0h instanceof C39395IoL;
            if (num.intValue() != 0) {
                if (z) {
                    f = ((C39395IoL) abstractC40093J0h).A01;
                } else if (abstractC40093J0h instanceof C39396IoM) {
                    i = 0;
                    objValueOf = Integer.valueOf(i);
                } else if (abstractC40093J0h instanceof C39397IoN) {
                    f = ((C39397IoN) abstractC40093J0h).A01;
                } else {
                    if (!(abstractC40093J0h instanceof C39398IoO)) {
                        throw C18N.A16();
                    }
                    f = ((C39398IoO) abstractC40093J0h).A01;
                }
                objValueOf = Float.valueOf(f);
            } else {
                if (z) {
                    f = ((C39395IoL) abstractC40093J0h).A00;
                } else if (abstractC40093J0h instanceof C39396IoM) {
                    i = ((C39396IoM) abstractC40093J0h).A00;
                    objValueOf = Integer.valueOf(i);
                } else if (abstractC40093J0h instanceof C39397IoN) {
                    f = ((C39397IoN) abstractC40093J0h).A00;
                } else {
                    if (!(abstractC40093J0h instanceof C39398IoO)) {
                        throw C18N.A16();
                    }
                    f = ((C39398IoO) abstractC40093J0h).A00;
                }
                objValueOf = Float.valueOf(f);
            }
            if (z) {
                C24750yX.A0K(objValueOf, "null cannot be cast to non-null type kotlin.Float");
                ka2A01 = C27842D9h.A01(new AccelerateDecelerateInterpolator(), c45441zC, null, C18N.A00(objValueOf), ((C39395IoL) abstractC40093J0h).A02);
            } else if (abstractC40093J0h instanceof C39396IoM) {
                C24750yX.A0K(objValueOf, "null cannot be cast to non-null type kotlin.Int");
                int iA01 = AnonymousClass001.A01(objValueOf);
                long j2 = ((C39396IoM) abstractC40093J0h).A01;
                AccelerateDecelerateInterpolator accelerateDecelerateInterpolator2 = new AccelerateDecelerateInterpolator();
                C24750yX.A0G(c45441zC2, 0);
                float[] fArrA1Y = AbstractC36435HSq.A1Y();
                // fill-array-data instruction
                fArrA1Y[0] = 0.0f;
                fArrA1Y[1] = 1.0f;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
                valueAnimatorOfFloat.setDuration(j2);
                valueAnimatorOfFloat.setInterpolator(accelerateDecelerateInterpolator2);
                valueAnimatorOfFloat.addUpdateListener(new C42063Juo(iA01, 0, new ArgbEvaluator(), c45441zC2));
                ka2A01 = new KA2();
                ka2A01.A00 = valueAnimatorOfFloat;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                if (abstractC40093J0h instanceof C39397IoN) {
                    C24750yX.A0K(objValueOf, "null cannot be cast to non-null type kotlin.Float");
                    fA00 = C18N.A00(objValueOf);
                    j = ((C39397IoN) abstractC40093J0h).A02;
                    interfaceC44257Kte = null;
                    accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
                    c45441zC5 = c45441zC3;
                } else {
                    if (!(abstractC40093J0h instanceof C39398IoO)) {
                        throw C18N.A16();
                    }
                    C24750yX.A0K(objValueOf, "null cannot be cast to non-null type kotlin.Float");
                    fA00 = C18N.A00(objValueOf);
                    j = ((C39398IoO) abstractC40093J0h).A02;
                    interfaceC44257Kte = null;
                    accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
                    c45441zC5 = c45441zC4;
                }
                ka2A01 = C27842D9h.A01(accelerateDecelerateInterpolator, c45441zC5, interfaceC44257Kte, fA00, j);
            }
            arrayListA1R.add(ka2A01);
        }
        InterfaceC44551KyX[] interfaceC44551KyXArr = (InterfaceC44551KyX[]) arrayListA1R.toArray(new InterfaceC44551KyX[0]);
        InterfaceC44551KyX[] interfaceC44551KyXArr2 = (InterfaceC44551KyX[]) Arrays.copyOf(interfaceC44551KyXArr, interfaceC44551KyXArr.length);
        C24750yX.A0G(interfaceC44551KyXArr2, 0);
        KA3 ka3 = new KA3();
        ka3.A03 = interfaceC44551KyXArr2;
        ka3.A01 = AnonymousClass001.A0t();
        for (InterfaceC44551KyX interfaceC44551KyX : interfaceC44551KyXArr2) {
            interfaceC44551KyX.A6I(new KA6(ka3, 1));
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ka3;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00ae  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C39396IoM c39396IoM;
        boolean z;
        Object objA0H;
        C29X c29xA00;
        C24750yX.A0G(c479229a, 0);
        List list = ((C40299J8u) AbstractC41986JtH.A04(c479229a, this.A04)).A00;
        Float fValueOf = Float.valueOf(1.0f);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, fValueOf);
        C45441zC c45441zCA012 = AbstractC120625mK.A01(c479229a, fValueOf);
        C45441zC c45441zCA013 = AbstractC120625mK.A01(c479229a, fValueOf);
        C45441zC c45441zCA014 = AbstractC120625mK.A01(c479229a, 0);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                c39396IoM = null;
                break;
            }
            AbstractC40093J0h abstractC40093J0h = (AbstractC40093J0h) it.next();
            if (abstractC40093J0h instanceof C39396IoM) {
                c39396IoM = (C39396IoM) abstractC40093J0h;
                z = c39396IoM != null ? c39396IoM.A02 : false;
            }
        }
        JR3 jr3 = (JR3) C2J4.A00(c479229a, new C22552AnX(18, c45441zCA014, c45441zCA012, c45441zCA013, this, c45441zCA01, list), new Object[]{list});
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C120675mV(c45441zCA01, C0RG.A00));
        Integer num = C0RG.A1G;
        C29X c29xA0O = AbstractC22359AkK.A0O(c45441zCA013, AbstractC22359AkK.A0O(c45441zCA012, c29xA0d, num), C0RG.A1O);
        if (c39396IoM == null || !z) {
            objA0H = this.A00;
            if (c39396IoM == null) {
                c29xA00 = this.A03.A00(c29xA0O);
            } else if (!z) {
                C29X c29x = this.A03;
                C120675mV c120675mV = new C120675mV(c45441zCA014, C0RG.A01);
                if (c29x == c29y) {
                    c29x = null;
                }
                c29xA00 = AbstractC165607oQ.A0d(c29x, c120675mV).A00(c29xA0O);
            }
            C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num, new C36872Heh(this, 44), 2);
            if (c29xA00 == c29y) {
                c29xA00 = null;
            }
            C29X c29xA01 = C61692qy.A01(AbstractC165607oQ.A0d(c29xA00, c61692qyA0t), C0RG.A03, new C36872Heh(this, 45), 2);
            C50368OOe c50368OOe = new C50368OOe(objA0H, 49);
            C24750yX.A0G(jr3, 2);
            C38435ILg c38435ILg = new C38435ILg();
            c38435ILg.A00 = c29xA01;
            c38435ILg.A01 = jr3;
            c38435ILg.A02 = c50368OOe;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c38435ILg;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2GO c2goA00 = C2GL.A00(c2h4A0V.A00);
        c2goA00.A2P(this.A00);
        AbstractC49322Fi.A00(c2goA00, c29xA0O);
        objA0H = AbstractC165617oR.A0H(c2goA00.A2N(), c41681s6, c2h4A0V);
        C29X c29x2 = this.A03;
        C120675mV c120675mV2 = new C120675mV(c45441zCA014, C0RG.A01);
        if (c29x2 == c29y) {
            c29x2 = null;
        }
        c29xA00 = AbstractC165607oQ.A0d(c29x2, c120675mV2);
        C61692qy c61692qyA0t2 = AbstractC165607oQ.A0t(num, new C36872Heh(this, 44), 2);
        if (c29xA00 == c29y) {
        }
        C29X c29xA012 = C61692qy.A01(AbstractC165607oQ.A0d(c29xA00, c61692qyA0t2), C0RG.A03, new C36872Heh(this, 45), 2);
        C50368OOe c50368OOe2 = new C50368OOe(objA0H, 49);
        C24750yX.A0G(jr3, 2);
        C38435ILg c38435ILg2 = new C38435ILg();
        c38435ILg2.A00 = c29xA012;
        c38435ILg2.A01 = jr3;
        c38435ILg2.A02 = c50368OOe2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38435ILg2;
    }
}
