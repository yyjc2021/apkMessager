package p000X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import com.meta.foa.widgets.AnimatableView;

/* renamed from: X.HeE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36844HeE extends AbstractC22836AsU {
    public C36844HeE(C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        C24750yX.A0G(context, 0);
        return new AnimatableView(context);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        C40179J3t c40179J3t;
        C40179J3t c40179J3t2;
        AnimatableView animatableView = (AnimatableView) view;
        C24750yX.A0G(animatableView, 0);
        C18P.A1I(c118825ig, htz);
        int i = htz.getInt(40, 0);
        HTZ htzB0l = htz.B0l(35);
        HTZ htzB0l2 = htz.B0l(41);
        HTZ htzB0l3 = htz.B0l(38);
        String strA11 = AbstractC22357AkI.A11(htz, "rectangle", 42);
        int iA00 = htzB0l != null ? AbstractC36660Hb9.A00(c118825ig, htzB0l, 0) : -1;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        float fA00 = AbstractC36540HXt.A00(htz, AbstractC36836He5.A00(context, 4.0f), 36);
        if (htzB0l2 != null) {
            float fAp7 = htzB0l2.Ap7(36, 0.3f);
            float fAp72 = htzB0l2.Ap7(35, 0.5f);
            c40179J3t = new C40179J3t();
            c40179J3t.A01 = fAp7;
            c40179J3t.A00 = fAp72;
        } else {
            c40179J3t = new C40179J3t();
            c40179J3t.A01 = 0.3f;
            c40179J3t.A00 = 0.5f;
        }
        if (htzB0l3 != null) {
            float fAp73 = htzB0l3.Ap7(36, 0.066f);
            float fAp74 = htzB0l3.Ap7(35, 0.11f);
            c40179J3t2 = new C40179J3t();
            c40179J3t2.A01 = fAp73;
            c40179J3t2.A00 = fAp74;
        } else {
            c40179J3t2 = new C40179J3t();
            c40179J3t2.A01 = 0.066f;
            c40179J3t2.A00 = 0.11f;
        }
        animatableView.A01(new C36854HeP(c40179J3t, c40179J3t2, "circle".equalsIgnoreCase(strA11) ? EnumC36870Hef.A02 : EnumC36870Hef.A03, null, fA00, i, iA00, c118825ig.A05));
        animatableView.A00();
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        AnimatableView animatableView = (AnimatableView) view;
        C24750yX.A0G(animatableView, 0);
        Animatable animatable = animatableView.A00;
        if (animatable != null) {
            animatable.stop();
        }
        animatableView.A01 = false;
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        C24750yX.A0G(context, 0);
        return new AnimatableView(context);
    }
}
