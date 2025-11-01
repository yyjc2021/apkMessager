package p000X;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

/* renamed from: X.K0p, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewGroupOnHierarchyChangeListenerC42258K0p implements ViewGroup.OnHierarchyChangeListener {
    public final List A00 = AnonymousClass001.A0u(1);

    public static final void A00(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener, ViewGroup viewGroup, Queue queue) {
        viewGroup.setOnHierarchyChangeListener(onHierarchyChangeListener);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            queue.offer(viewGroup.getChildAt(i));
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        C24750yX.A0I(view, view2);
        List list = this.A00;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewGroup.OnHierarchyChangeListener) it.next()).onChildViewAdded(view, view2);
        }
        if (view2 instanceof ViewGroup) {
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                A00(this, (ViewGroup) view2, arrayDeque);
                while (!arrayDeque.isEmpty() && (view2 = (View) arrayDeque.poll()) != null) {
                    View viewA0S = AbstractC36438HSt.A0S(view2);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((ViewGroup.OnHierarchyChangeListener) it2.next()).onChildViewAdded(viewA0S, view2);
                    }
                    if (view2 instanceof ViewGroup) {
                        break;
                    }
                }
                return;
            }
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        C24750yX.A0I(view, view2);
        if (view2 instanceof ViewGroup) {
            ArrayDeque arrayDeque = new ArrayDeque();
            A00(null, (ViewGroup) view2, arrayDeque);
            while (!arrayDeque.isEmpty()) {
                View view3 = (View) arrayDeque.poll();
                List list = this.A00;
                C24750yX.A0F(view3);
                View viewA0S = AbstractC36438HSt.A0S(view3);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((ViewGroup.OnHierarchyChangeListener) it.next()).onChildViewRemoved(viewA0S, view3);
                }
                if (view3 instanceof ViewGroup) {
                    A00(null, (ViewGroup) view3, arrayDeque);
                }
            }
        }
        Iterator it2 = this.A00.iterator();
        while (it2.hasNext()) {
            ((ViewGroup.OnHierarchyChangeListener) it2.next()).onChildViewRemoved(view, view2);
        }
    }
}
