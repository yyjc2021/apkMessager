package p000X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.CZa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26218CZa {
    public static final void A00(FrameLayout frameLayout, C27297CsC c27297CsC, C1GB c1gb, C118825ig c118825ig, HTZ htz) {
        Context context = c118825ig.A00;
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(context);
        AbstractC22364AkP.A11(ComponentTree.A01(c1gb, AbstractC22352AkD.A0L(context)), lithoViewA0N, AnonymousClass051.A00(AnonymousClass050.defaultInstance));
        frameLayout.addView(lithoViewA0N);
        C24750yX.A0C(context);
        View view = new View(context);
        AbstractC165617oR.A11(view, 0);
        view.setClickable(true);
        ThreadSummary threadSummary = c27297CsC.A02;
        if (threadSummary == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = c27297CsC.A04;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Long l = c27297CsC.A03;
        if (l == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        view.setOnClickListener(new ViewOnClickListenerC48804NbH(context, threadSummary, str, 0, l.longValue()));
        frameLayout.addView(view);
        if (c27297CsC.A01 == null) {
            c27297CsC.A01 = c1gb;
            float fAp7 = htz.Ap7(40, 0.0f);
            float height = fAp7 == 0.0f ? 1.0f : fAp7 / frameLayout.getHeight();
            Object parent = frameLayout.getParent();
            C24750yX.A0K(parent, C18M.A00(0));
            c1gb.measure(AbstractC22352AkD.A0L(context), AbstractC22355AkG.A00(((View) parent).getWidth()), View.MeasureSpec.makeMeasureSpec(0, 0), new C44301x5(), false);
            float f = r15.A00 * height;
            InterfaceC44543KyP interfaceC44543KyPA0C = htz.A0C();
            C36443HSz c36443HSz = new C36443HSz();
            c36443HSz.A04(Float.valueOf(f), 0);
            AbstractC22353AkE.A1S(htz, c118825ig, c36443HSz, interfaceC44543KyPA0C);
        }
    }
}
