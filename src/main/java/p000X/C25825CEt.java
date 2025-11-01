package p000X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.CEt */
/* loaded from: classes6.dex */
public final class C25825CEt extends HU3 {
    public final LinkedList A00 = new LinkedList();

    private final void A00(View view, float f) {
        if (!(view instanceof ViewGroup)) {
            view.setRotation(f);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            C24750yX.A0C(childAt);
            A00(childAt, f);
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        float f = (float) c113475Ty.A09.A00;
        Iterator itA0z = C18N.A0z(this.A00);
        while (itA0z.hasNext()) {
            A00((View) C18N.A0o(itA0z), f);
        }
    }
}
