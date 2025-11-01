package p000X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class K20 implements InterfaceC44602KzM {
    public K2O A00;
    public K2Q A01;
    public final /* synthetic */ Toolbar A02;

    public K20(Toolbar toolbar) {
        this.A02 = toolbar;
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean AGl(K2Q k2q) {
        Toolbar toolbar = this.A02;
        KeyEvent.Callback callback = toolbar.A08;
        if (callback instanceof InterfaceC44404Kw8) {
            ((InterfaceC44404Kw8) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.A08);
        toolbar.removeView(toolbar.A09);
        toolbar.A08 = null;
        ArrayList arrayList = toolbar.A0f;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                arrayList.clear();
                this.A01 = null;
                toolbar.requestLayout();
                k2q.A0M = false;
                k2q.A0G.A0C(false);
                toolbar.A0I();
                return true;
            }
            toolbar.addView((View) arrayList.get(size));
        }
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean ASq(K2Q k2q) {
        Toolbar toolbar = this.A02;
        toolbar.A0H();
        ViewParent parent = toolbar.A09.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.A09);
            }
            toolbar.addView(toolbar.A09);
        }
        View actionView = k2q.getActionView();
        toolbar.A08 = actionView;
        this.A01 = k2q;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.A08);
            }
            C37353Hob c37353Hob = new C37353Hob();
            ((C37244Hle) c37353Hob).A00 = (toolbar.A00 & 112) | 8388611;
            c37353Hob.A00 = 2;
            toolbar.A08.setLayoutParams(c37353Hob);
            toolbar.addView(toolbar.A08);
        }
        int childCount = toolbar.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            View childAt = toolbar.getChildAt(childCount);
            if (((C37353Hob) childAt.getLayoutParams()).A00 != 2 && childAt != toolbar.A0H) {
                toolbar.removeViewAt(childCount);
                toolbar.A0f.add(childAt);
            }
        }
        toolbar.requestLayout();
        k2q.A0M = true;
        K2Q.A00(k2q);
        KeyEvent.Callback callback = toolbar.A08;
        if (callback instanceof InterfaceC44404Kw8) {
            ((InterfaceC44404Kw8) callback).onActionViewExpanded();
        }
        toolbar.A0I();
        return true;
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean AUu() {
        return false;
    }

    @Override // p000X.InterfaceC44602KzM
    public void BTd(Context context, K2O k2o) {
        K2Q k2q;
        K2O k2o2 = this.A00;
        if (k2o2 != null && (k2q = this.A01) != null) {
            k2o2.A0J(k2q);
        }
        this.A00 = k2o;
    }

    @Override // p000X.InterfaceC44602KzM
    public void Bvy(K2O k2o, boolean z) {
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean CXQ(SubMenuC37368Hor subMenuC37368Hor) {
        return false;
    }

    @Override // p000X.InterfaceC44602KzM
    public void Cwo(InterfaceC44406KwA interfaceC44406KwA) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44602KzM
    public void DIW() {
        K2Q k2q = this.A01;
        if (k2q != null) {
            K2O k2o = this.A00;
            if (k2o != null) {
                int size = k2o.size();
                for (int i = 0; i < size; i++) {
                    if (k2o.getItem(i) == k2q) {
                        return;
                    }
                }
            }
            AGl(k2q);
        }
    }
}
