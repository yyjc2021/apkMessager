package p000X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.animation.Interpolator;
import com.meta.foa.widgets.AnimatableView;

/* renamed from: X.Hgf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36991Hgf extends AbstractC22836AsU {
    public C36991Hgf(C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        C24750yX.A0G(context, 0);
        return new AnimatableView(context);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        int iA00;
        AnimatableView animatableView = (AnimatableView) view;
        C24750yX.A0G(animatableView, 0);
        C18P.A1I(c118825ig, htz);
        int iA002 = -16777216;
        HTZ htzA08 = htz.A08();
        if (htzA08 != null) {
            iA00 = (int) AbstractC36540HXt.A00(htzA08, 24.0f, 36);
            HTZ htzA082 = htzA08.A08();
            if (htzA082 != null) {
                iA002 = AbstractC36660Hb9.A00(c118825ig, htzA082, 0);
            }
        } else {
            iA00 = 24;
        }
        Interpolator interpolator = C36974HgO.A09;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        animatableView.A01(new C36974HgO(context, iA002, iA00));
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
