package p000X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.HeN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36852HeN extends TouchDelegate {
    public static final Rect A02 = AbstractC36435HSq.A0Y();
    public final List A00;
    public final ViewGroup A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36852HeN(ViewGroup viewGroup, List list) {
        super(A02, viewGroup);
        C24750yX.A0G(viewGroup, 1);
        this.A01 = viewGroup;
        this.A00 = new ArrayList();
        A00(list);
    }

    public final void A00(List list) {
        List list2 = this.A00;
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C36853HeO(this.A01, (C36832He1) it.next()));
        }
        list2.addAll(arrayList);
        C0VB.A02(list2, new C36851HeM((Function2) C36885Heu.A00, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00db  */
    @Override // android.view.TouchDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View view;
        boolean zContains;
        float f;
        C24750yX.A0G(motionEvent, 0);
        List list = this.A00;
        int iA05 = AnonymousClass001.A05(list);
        if (iA05 < 0) {
            return false;
        }
        while (true) {
            int i = iA05 - 1;
            C36853HeO c36853HeO = (C36853HeO) list.get(iA05);
            int iA0K = AbstractC36435HSq.A0K(motionEvent);
            int iA0L = AbstractC36435HSq.A0L(motionEvent);
            if (motionEvent.getAction() == 0) {
                c36853HeO.A01 = null;
                c36853HeO.A00 = null;
                ViewGroup viewGroup = c36853HeO.A03;
                C36853HeO.A00(viewGroup, c36853HeO);
                View view2 = c36853HeO.A01;
                if (view2 != null) {
                    C36832He1 c36832He1 = c36853HeO.A04;
                    Rect rectA0Y = AbstractC36435HSq.A0Y();
                    view2.getHitRect(rectA0Y);
                    float f2 = c36832He1.A04;
                    if (f2 == Float.MIN_VALUE && c36832He1.A01 == Float.MIN_VALUE) {
                        rectA0Y.left = (int) (rectA0Y.left - c36832He1.A02);
                        f = rectA0Y.right;
                        f2 = c36832He1.A03;
                    } else {
                        boolean zA1R = AbstractC93754aD.A1R(AbstractC165617oR.A0A(AbstractC93734aB.A0B(view2)).getLayoutDirection());
                        float f3 = rectA0Y.left;
                        if (zA1R) {
                            rectA0Y.left = (int) (f3 - c36832He1.A01);
                            f = rectA0Y.right;
                        } else {
                            rectA0Y.left = (int) (f3 - f2);
                            f = rectA0Y.right;
                            f2 = c36832He1.A01;
                        }
                    }
                    rectA0Y.right = (int) (f + f2);
                    rectA0Y.top = (int) (rectA0Y.top - c36832He1.A05);
                    rectA0Y.bottom = (int) (rectA0Y.bottom + c36832He1.A00);
                    c36853HeO.A00 = rectA0Y;
                    Object parent = view2.getParent();
                    if (parent != viewGroup && (parent instanceof View)) {
                        viewGroup.offsetDescendantRectToMyCoords((View) parent, c36853HeO.A00);
                    }
                }
            }
            Rect rect = c36853HeO.A00;
            if (rect != null && (view = c36853HeO.A01) != null) {
                int iA08 = AbstractC36437HSs.A08(c36853HeO.A03.getContext());
                Rect rectA0Y2 = AbstractC36435HSq.A0Y();
                rectA0Y2.set(rect);
                int i2 = -iA08;
                rectA0Y2.inset(i2, i2);
                int action = motionEvent.getAction();
                boolean z = true;
                if (action == 0) {
                    zContains = rect.contains(iA0K, iA0L);
                    c36853HeO.A02 = zContains;
                } else if (action == 1 || action == 2) {
                    zContains = c36853HeO.A02;
                    if (zContains) {
                        boolean z2 = rectA0Y2.contains(iA0K, iA0L);
                        if (motionEvent.getAction() == 1) {
                            c36853HeO.A02 = false;
                        }
                        z = z2;
                    }
                } else if (action == 3) {
                    zContains = c36853HeO.A02;
                    c36853HeO.A02 = false;
                }
                if (zContains) {
                    if (z) {
                        motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
                    } else {
                        float f4 = -(iA08 * 2);
                        motionEvent.setLocation(f4, f4);
                    }
                    if (view.dispatchTouchEvent(motionEvent)) {
                        return true;
                    }
                }
            }
            if (i < 0) {
                return false;
            }
            iA05 = i;
        }
    }
}
