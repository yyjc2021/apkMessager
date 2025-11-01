package p000X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import java.io.IOException;

/* renamed from: X.Haj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36634Haj implements InterfaceC89214Ea {
    public final C118825ig A00;

    public AbstractC36634Haj(C118825ig c118825ig) {
        this.A00 = c118825ig;
    }

    public Object A05(View view, Object obj, Object obj2) {
        if (!(this instanceof C36659Hb8)) {
            HTZ htz = (HTZ) obj;
            view.setScaleX(htz.Ap7(136, 1.0f));
            view.setScaleY(htz.Ap7(137, 1.0f));
            view.setTranslationX(htz.Ap7(144, 0.0f));
            view.setTranslationY(htz.Ap7(145, 0.0f));
            view.setRotation(htz.Ap7(138, 0.0f));
            view.setAlpha(htz.Ap7(141, 1.0f));
            return null;
        }
        C36659Hb8 c36659Hb8 = (C36659Hb8) this;
        C36585HZv c36585HZv = (C36585HZv) view;
        HTZ htz2 = (HTZ) obj;
        try {
            HZy hZy = c36659Hb8.A01;
            C36659Hb8.A01(c36659Hb8.A00, htz2, (C36584HZu) c36585HZv, hZy);
            Object obj3 = hZy.A03;
            Object obj4 = hZy.A02;
            if (obj3 instanceof Animatable) {
                ((Animatable) obj3).start();
            }
            if (!(obj4 instanceof Animatable)) {
                return null;
            }
            ((Animatable) obj4).start();
            return null;
        } catch (IOException e) {
            AbstractC36971HgL.A00(null, "HostWithDecoratorRenderUnit", "Parse exception while binding Box Decoration", e);
            return null;
        }
    }

    public boolean A06(Object obj, Object obj2, Object obj3, Object obj4) {
        return this instanceof C36659Hb8 ? ((C36659Hb8) this).A02 : ((C36984HgY) this).A00;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(view, 1);
        long[] jArr = null;
        HYP hypA04 = HYL.A04(this.A00);
        C2IO.A02("Evaluation Context can only be gotten from the UI Thread");
        if (hypA04.A07 == null) {
            return A05(view, obj2, obj3);
        }
        C40886JWp c40886JWp = (C40886JWp) HYU.A03.A01();
        if (c40886JWp != null) {
            C2Fv c2FvA00 = C2GW.A00(this);
            C42121sv c42121sv = c40886JWp.A02;
            jArr = c42121sv != null ? (long[]) c42121sv.A04(c2FvA00) : null;
        }
        C40917JXu c40917JXu = new C40917JXu(jArr);
        Object obj4 = AbstractC41189Jdd.A00()[1];
        AbstractC36435HSq.A1X(c40917JXu, 1);
        try {
            Object objA05 = A05(view, obj2, obj3);
            if (c40886JWp == null) {
                return objA05;
            }
            c40886JWp.A00(C2GW.A00(this), c40917JXu.A01());
            return objA05;
        } finally {
            AbstractC36435HSq.A1X(obj4, 1);
        }
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public /* synthetic */ String Ajd() {
        return C2GW.A01(this);
    }

    @Override // p000X.C4H0
    public /* synthetic */ InterfaceC90814Lr Aux() {
        return C2GW.A00(this);
    }

    @Override // p000X.C4H0
    public final boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        C40886JWp c40886JWp;
        long[] jArr;
        HYP hypA04 = HYL.A04(this.A00);
        C2IO.A02("Evaluation Context can only be gotten from the UI Thread");
        C41973Jsq c41973Jsq = hypA04.A07;
        if (c41973Jsq == null || obj == obj2) {
            C36538HXr c36538HXr = HYU.A01;
            Object objA01 = c36538HXr.A01();
            c36538HXr.A02(1);
            try {
                if (!A06(obj, obj2, obj3, obj4)) {
                    if (c41973Jsq != null && (c40886JWp = (C40886JWp) HYU.A03.A01()) != null) {
                        C2Fv c2FvA00 = C2GW.A00(this);
                        C42121sv c42121sv = c40886JWp.A02;
                        if (c42121sv != null && (jArr = (long[]) c42121sv.A04(c2FvA00)) != null) {
                            if (c40886JWp.A00 == c41973Jsq.A00 || JGF.A00(c41973Jsq, jArr)) {
                                c40886JWp.A00(C2GW.A00(this), jArr);
                            }
                        }
                    }
                    return false;
                }
            } finally {
                c36538HXr.A02(objA01);
            }
        }
        return true;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }
}
