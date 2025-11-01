package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class H6K implements InterfaceC30531Og {
    public EGO A00;
    public final Context A01;
    public final C144046oB A02;
    public final InterfaceC89624Gb A03;
    public final C143536nK A04;

    @NeverInline
    public H6K(Context context, C144046oB c144046oB, InterfaceC89624Gb interfaceC89624Gb, C143536nK c143536nK) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A04 = c143536nK;
        this.A03 = interfaceC89624Gb;
        this.A02 = c144046oB;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        String str2;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        int iHashCode = str.hashCode();
        if (iHashCode == 728810746) {
            if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroyView")) {
                EGO ego = this.A00;
                str2 = "viewDragDismissHelper";
                if (ego != null) {
                    ego.A0C.recycle();
                    ego.A0D.setOnTouchListener(null);
                    EGO ego2 = this.A00;
                    if (ego2 != null) {
                        ego2.A04 = null;
                        ego2.A05 = null;
                        return;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            }
            throw C18P.A0c(str);
        }
        if (iHashCode != 763992870) {
            if (iHashCode == 1691120016 && str.equals(AbstractC93724aA.A00(1051))) {
                EGO ego3 = this.A00;
                if (ego3 == null) {
                    str2 = "viewDragDismissHelper";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                ego3.A09 = false;
                ego3.A0A = zA0Q;
                C113475Ty c113475Ty = ego3.A0F;
                c113475Ty.A06(0.0d);
                c113475Ty.A02();
                return;
            }
        } else if (str.equals(AbstractC93724aA.A00(321))) {
            OnCreateView onCreateView = (OnCreateView) interfaceC872644c;
            C24750yX.A0G(onCreateView, 0);
            ViewGroup viewGroup = onCreateView.A00;
            View viewFindViewById = viewGroup.findViewById(R.id._name_removed__res_0x7f0b0f00);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id._name_removed__res_0x7f0b0eff);
            View view = new View(this.A01);
            viewGroup2.addView(view, new FrameLayout.LayoutParams(-1, -1));
            EGO ego4 = new EGO(viewFindViewById, view, C0RG.A00);
            this.A00 = ego4;
            ego4.A04 = new H5R(this);
            ego4.A05 = new FFM(this);
            ego4.A0D.setOnTouchListener(new EGN(ego4, zA0Q ? 1 : 0));
            return;
        }
        throw C18P.A0c(str);
    }
}
