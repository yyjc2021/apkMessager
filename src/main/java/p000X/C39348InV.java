package p000X;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.InV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39348InV extends AbstractC22836AsU {
    public C39348InV(C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
    }

    @Override // p000X.AbstractC22836AsU
    public View A0O(Context context) {
        C24750yX.A0G(context, 0);
        C37235Hl1 c37235Hl1 = new C37235Hl1(context, null);
        c37235Hl1.A06 = new Path(AbstractC40578JJu.A00);
        c37235Hl1.A08 = AbstractC36435HSq.A0a();
        c37235Hl1.A03 = AbstractC36435HSq.A0T();
        c37235Hl1.A07 = new PointF();
        c37235Hl1.A00 = 1.0f;
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        Paint.Style style = Paint.Style.FILL;
        paintA0V.setStyle(style);
        AbstractC36437HSs.A1E(paintA0V, PorterDuff.Mode.SRC_ATOP);
        c37235Hl1.A04 = paintA0V;
        Paint paintA0V2 = AbstractC36435HSq.A0V(1);
        paintA0V2.setStyle(style);
        AbstractC36437HSs.A1E(paintA0V2, PorterDuff.Mode.SRC_IN);
        c37235Hl1.A05 = paintA0V2;
        List list = C37235Hl1.A0C;
        int size = list.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        for (int i = 0; i < size; i++) {
            arrayListA0u.add(Float.valueOf(0.5f));
        }
        c37235Hl1.A0A = arrayListA0u;
        int size2 = list.size();
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(size2);
        for (int i2 = 0; i2 < size2; i2++) {
            arrayListA0u2.add(Float.valueOf(0.0f));
        }
        c37235Hl1.A0B = arrayListA0u2;
        int size3 = list.size();
        ArrayList arrayListA0u3 = AnonymousClass001.A0u(size3);
        for (int i3 = 0; i3 < size3; i3++) {
            arrayListA0u3.add(Float.valueOf(0.0f));
        }
        c37235Hl1.A09 = arrayListA0u3;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(2500L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.addUpdateListener(new C42061Jum(new ArgbEvaluator(), c37235Hl1, 4));
        c37235Hl1.A01 = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 6.2831855f);
        valueAnimatorOfFloat2.setDuration(1500L);
        valueAnimatorOfFloat2.setRepeatCount(-1);
        valueAnimatorOfFloat2.setRepeatMode(1);
        AbstractC36437HSs.A19(valueAnimatorOfFloat2);
        C36458HTw.A03(valueAnimatorOfFloat2, c37235Hl1, 67);
        c37235Hl1.A02 = valueAnimatorOfFloat2;
        C0ID.A00(valueAnimatorOfFloat);
        C0ID.A00(valueAnimatorOfFloat2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37235Hl1;
    }

    @Override // p000X.AbstractC22836AsU
    public Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        return A0O(context);
    }
}
