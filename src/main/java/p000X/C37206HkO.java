package p000X;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* renamed from: X.HkO */
/* loaded from: classes8.dex */
public final class C37206HkO extends ActionMode {
    public Context A00;
    public J85 A01;

    @Override // android.view.ActionMode
    public void finish() {
        this.A01.A00();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        J85 j85 = this.A01;
        if (j85 instanceof C37363Hom) {
            WeakReference weakReference = ((C37363Hom) j85).A04;
            if (weakReference != null) {
                return AbstractC36435HSq.A0h(weakReference);
            }
            return null;
        }
        WeakReference weakReference2 = ((C37364Hon) j85).A01;
        if (weakReference2 != null) {
            return AbstractC36435HSq.A0h(weakReference2);
        }
        return null;
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        Context context = this.A00;
        J85 j85 = this.A01;
        return new MenuC37366Hop(context, j85 instanceof C37363Hom ? ((C37363Hom) j85).A02 : ((C37364Hon) j85).A03);
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        J85 j85 = this.A01;
        return new C37222Hke(j85 instanceof C37363Hom ? ((C37363Hom) j85).A03.getContext() : ((C37364Hon) j85).A02);
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        J85 j85 = this.A01;
        return (j85 instanceof C37363Hom ? ((C37363Hom) j85).A03 : ((C37364Hon) j85).A04.A09).A06;
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.A01.A00;
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        J85 j85 = this.A01;
        return (j85 instanceof C37363Hom ? ((C37363Hom) j85).A03 : ((C37364Hon) j85).A04.A09).A07;
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.A01.A01;
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.A01.A01();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        J85 j85 = this.A01;
        return (j85 instanceof C37363Hom ? ((C37363Hom) j85).A03 : ((C37364Hon) j85).A04.A09).A09;
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        J85 j85 = this.A01;
        if (j85 instanceof C37363Hom) {
            C37363Hom c37363Hom = (C37363Hom) j85;
            ActionBarContextView actionBarContextView = c37363Hom.A03;
            View view2 = actionBarContextView.A02;
            if (view2 != null) {
                actionBarContextView.removeView(view2);
            }
            actionBarContextView.A02 = view;
            if (view != null) {
                LinearLayout linearLayout = actionBarContextView.A03;
                if (linearLayout != null) {
                    actionBarContextView.removeView(linearLayout);
                    actionBarContextView.A03 = null;
                }
                actionBarContextView.addView(view);
            }
            actionBarContextView.requestLayout();
            c37363Hom.A04 = view != null ? AbstractC93734aB.A1C(view) : null;
            return;
        }
        C37364Hon c37364Hon = (C37364Hon) j85;
        ActionBarContextView actionBarContextView2 = c37364Hon.A04.A09;
        View view3 = actionBarContextView2.A02;
        if (view3 != null) {
            actionBarContextView2.removeView(view3);
        }
        actionBarContextView2.A02 = view;
        if (view != null) {
            LinearLayout linearLayout2 = actionBarContextView2.A03;
            if (linearLayout2 != null) {
                actionBarContextView2.removeView(linearLayout2);
                actionBarContextView2.A03 = null;
            }
            actionBarContextView2.addView(view);
        }
        actionBarContextView2.requestLayout();
        c37364Hon.A01 = AbstractC93734aB.A1C(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        String strA0v;
        Object obj;
        J85 j85 = this.A01;
        if (j85 instanceof C37363Hom) {
            C37363Hom c37363Hom = (C37363Hom) j85;
            strA0v = c37363Hom.A00.getString(i);
            obj = c37363Hom;
        } else {
            C37364Hon c37364Hon = (C37364Hon) j85;
            strA0v = ECG.A0v(c37364Hon.A04.A01, i);
            obj = c37364Hon;
        }
        ActionBarContextView actionBarContextView = obj instanceof C37363Hom ? ((C37363Hom) obj).A03 : ((C37364Hon) obj).A04.A09;
        actionBarContextView.A06 = strA0v;
        ActionBarContextView.A01(actionBarContextView);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.A01.A00 = obj;
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        String strA0v;
        Object obj;
        J85 j85 = this.A01;
        if (j85 instanceof C37363Hom) {
            C37363Hom c37363Hom = (C37363Hom) j85;
            strA0v = c37363Hom.A00.getString(i);
            obj = c37363Hom;
        } else {
            C37364Hon c37364Hon = (C37364Hon) j85;
            strA0v = ECG.A0v(c37364Hon.A04.A01, i);
            obj = c37364Hon;
        }
        ActionBarContextView actionBarContextView = obj instanceof C37363Hom ? ((C37363Hom) obj).A03 : ((C37364Hon) obj).A04.A09;
        actionBarContextView.A07 = strA0v;
        ActionBarContextView.A01(actionBarContextView);
        C0AH.A0F(actionBarContextView, strA0v);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        ActionBarContextView actionBarContextView;
        J85 j85 = this.A01;
        if (j85 instanceof C37363Hom) {
            C37363Hom c37363Hom = (C37363Hom) j85;
            ((J85) c37363Hom).A01 = z;
            actionBarContextView = c37363Hom.A03;
        } else {
            C37364Hon c37364Hon = (C37364Hon) j85;
            ((J85) c37364Hon).A01 = z;
            actionBarContextView = c37364Hon.A04.A09;
        }
        if (z != actionBarContextView.A09) {
            actionBarContextView.requestLayout();
        }
        actionBarContextView.A09 = z;
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        ActionBarContextView actionBarContextView;
        J85 j85 = this.A01;
        if (j85 instanceof C37363Hom) {
            actionBarContextView = ((C37363Hom) j85).A03;
        } else {
            actionBarContextView = ((C37364Hon) j85).A04.A09;
        }
        actionBarContextView.A06 = charSequence;
        ActionBarContextView.A01(actionBarContextView);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        ActionBarContextView actionBarContextView;
        J85 j85 = this.A01;
        if (j85 instanceof C37363Hom) {
            actionBarContextView = ((C37363Hom) j85).A03;
        } else {
            actionBarContextView = ((C37364Hon) j85).A04.A09;
        }
        actionBarContextView.A07 = charSequence;
        ActionBarContextView.A01(actionBarContextView);
        C0AH.A0F(actionBarContextView, charSequence);
    }
}
