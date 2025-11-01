package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class TY3 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public ViewGroup A00;
    public AbstractC59561TsQ A01;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ViewGroup viewGroup = this.A00;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = C56343S1r.A03;
        ViewGroup viewGroup2 = this.A00;
        if (arrayList.remove(viewGroup2)) {
            C06A c06aA00 = C56343S1r.A00();
            AbstractCollection abstractCollectionA0t = (AbstractCollection) c06aA00.get(viewGroup2);
            ArrayList arrayListA0v = null;
            if (abstractCollectionA0t == null) {
                abstractCollectionA0t = AnonymousClass001.A0t();
                c06aA00.put(viewGroup2, abstractCollectionA0t);
            } else if (abstractCollectionA0t.size() > 0) {
                arrayListA0v = AnonymousClass001.A0v(abstractCollectionA0t);
            }
            AbstractC59561TsQ abstractC59561TsQ = this.A01;
            abstractCollectionA0t.add(abstractC59561TsQ);
            abstractC59561TsQ.A0c(new S8t(c06aA00, this, 0));
            abstractC59561TsQ.A0Z(viewGroup2, false);
            if (arrayListA0v != null) {
                Iterator it = arrayListA0v.iterator();
                while (it.hasNext()) {
                    ((AbstractC59561TsQ) it.next()).A0V(viewGroup2);
                }
            }
            abstractC59561TsQ.A0X(viewGroup2);
        }
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.A00;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = C56343S1r.A03;
        ViewGroup viewGroup2 = this.A00;
        arrayList.remove(viewGroup2);
        AbstractCollection abstractCollection = (AbstractCollection) C56343S1r.A00().get(viewGroup2);
        if (abstractCollection != null && abstractCollection.size() > 0) {
            Iterator it = abstractCollection.iterator();
            while (it.hasNext()) {
                ((AbstractC59561TsQ) it.next()).A0V(viewGroup2);
            }
        }
        AbstractC59561TsQ abstractC59561TsQ = this.A01;
        C58392TCt c58392TCt = abstractC59561TsQ.A0D;
        c58392TCt.A02.clear();
        c58392TCt.A00.clear();
        abstractC59561TsQ.A0D.A03.A08();
    }
}
