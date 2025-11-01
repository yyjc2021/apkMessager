package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.widget.ViewStubCompat;

/* loaded from: classes9.dex */
public final class N1I {
    public final Rect A00(View view) {
        C24750yX.A0G(view, 0);
        int[] iArr = AbstractC48709NLw.A0C;
        view.getLocationOnScreen(iArr);
        Rect rect = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.offsetTo(iArr[0], iArr[1]);
        return rect;
    }

    public final void A01(AbstractC48709NLw abstractC48709NLw) {
        AbstractC48709NLw abstractC48709NLwA01;
        ViewGroup viewGroup = (ViewGroup) abstractC48709NLw.A03;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            AbstractC93754aD.A1J(childAt);
            int id = childAt.getId();
            if (id != 16908336 && id != 16908335 && !(childAt instanceof ViewStub) && !(childAt instanceof ViewStubCompat) && (abstractC48709NLwA01 = abstractC48709NLw.A01.A01(childAt, viewGroup, abstractC48709NLw, abstractC48709NLw.A02)) != null) {
                abstractC48709NLw.A04.add(abstractC48709NLwA01);
            }
        }
    }
}
