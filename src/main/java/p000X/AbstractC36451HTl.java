package p000X;

import android.graphics.drawable.Drawable;
import redex.C$StoreFenceHelper;

/* renamed from: X.HTl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36451HTl implements InterfaceC162177iJ {
    public final InterfaceC90384Js A00;

    public AbstractC36451HTl(InterfaceC90384Js interfaceC90384Js) {
        this.A00 = interfaceC90384Js;
    }

    public static final C37100HiX A00(AbstractC36450HTk abstractC36450HTk) {
        Drawable drawableA02 = abstractC36450HTk.A02(3);
        if (drawableA02 instanceof C37100HiX) {
            return (C37100HiX) drawableA02;
        }
        if (drawableA02 instanceof C37135Hj6) {
            return ((C37135Hj6) drawableA02).A00;
        }
        C37100HiX c37100HiX = new C37100HiX("v2");
        if (drawableA02 == null) {
            abstractC36450HTk.D2R(c37100HiX);
            return c37100HiX;
        }
        C37135Hj6 c37135Hj6 = new C37135Hj6(new Drawable[]{drawableA02, c37100HiX});
        c37135Hj6.A00 = c37100HiX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractC36450HTk.D2R(c37135Hj6);
        return c37100HiX;
    }

    public abstract void A01(C111725Lp c111725Lp, C7n7 c7n7, C37100HiX c37100HiX);

    @Override // p000X.InterfaceC162177iJ
    public void DHT(C111725Lp c111725Lp, AbstractC36450HTk abstractC36450HTk) {
        C24750yX.A0G(abstractC36450HTk, 0);
        if (((Boolean) this.A00.get()).booleanValue()) {
            C37100HiX c37100HiXA00 = A00(abstractC36450HTk);
            c37100HiXA00.A01 = new C29972E3n(25, c111725Lp, abstractC36450HTk, this);
            c37100HiXA00.A09.clear();
            c37100HiXA00.A00 = 4;
            c37100HiXA00.A01 = null;
            c37100HiXA00.invalidateSelf();
            A01(c111725Lp, abstractC36450HTk, c37100HiXA00);
            c37100HiXA00.invalidateSelf();
        }
    }
}
