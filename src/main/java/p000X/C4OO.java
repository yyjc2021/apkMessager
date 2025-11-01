package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import java.util.Iterator;

/* renamed from: X.4OO, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4OO extends C0XY {
    public static final String __redex_internal_original_name = "CustomListFragment";

    private void A07() {
        C4ON c4on = (C4ON) this;
        C0M4 c0m4 = c4on.A02;
        if (c0m4.get() != null) {
            Iterator it = ((C92364Tn) c0m4.get()).A00.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("onResume");
            }
        }
        C40091ox c40091ox = c4on.A00;
        if (c40091ox != null) {
            c40091ox.A00();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj == null) {
            throw AnonymousClass001.A0P("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterCloneInContext = abstractC11930Wj.A03().cloneInContext(this.mHost.A01);
        getChildFragmentManager();
        layoutInflaterCloneInContext.setFactory2(this.mChildFragmentManager.A0S);
        return layoutInflaterCloneInContext;
    }

    @Override // androidx.fragment.app.Fragment
    public void performActivityCreated(Bundle bundle) {
        super.performActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void performCreate(Bundle bundle) {
        super.performCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            super.performCreateView(layoutInflater, viewGroup, bundle);
        } finally {
            C4ON c4on = (C4ON) this;
            c4on.A01.A01(c4on);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performDestroy() {
        super.performDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void performDestroyView() {
        super.performDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void performPause() {
        try {
            super.performPause();
        } finally {
            C40091ox c40091ox = ((C4ON) this).A00;
            if (c40091ox != null) {
                c40091ox.A00();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performResume() {
        try {
            super.performResume();
        } finally {
            A07();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performStart() {
        super.performStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void performStop() {
        super.performStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void performViewCreated() {
        super.performViewCreated();
    }

    @Override // androidx.fragment.app.Fragment
    public void setHasOptionsMenu(boolean z) {
        if (this.mHasMenu == z || !isMenuVisible()) {
            return;
        }
        super.setHasOptionsMenu(z);
    }

    @Override // androidx.fragment.app.Fragment
    public final void setUserVisibleHint(boolean z) {
        C42331tW c42331tW;
        C0X0 c0x0;
        if (!this.mUserVisibleHint && z && this.mState < 5 && (c0x0 = this.mFragmentManager) != null) {
            c0x0.A1N(c0x0.A0f(this));
        }
        super.setUserVisibleHint(z);
        C4ON c4on = (C4ON) this;
        if (z && (c42331tW = c4on.A01) != null) {
            c42331tW.A02(c4on);
        }
        C0M4 c0m4 = c4on.A02;
        if (c0m4.get() != null) {
            Iterator it = ((C92364Tn) c0m4.get()).A00.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("onSetUserVisibleHint");
            }
        }
        C40091ox c40091ox = c4on.A00;
        if (c40091ox != null) {
            c40091ox.A00();
        }
    }
}
