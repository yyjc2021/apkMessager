package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.4C1 */
/* loaded from: classes3.dex */
public abstract class C4C1 extends C09Z {
    public static final String __redex_internal_original_name = "CustomDialogFragment";

    public void A11() {
    }

    public void A12() {
    }

    public void A13() {
    }

    public void A14() {
    }

    public void A15() {
    }

    public void A16() {
    }

    public void A17() {
    }

    public void A18() {
    }

    public void A19() {
    }

    public void A1A() {
    }

    public void A1B() {
    }

    public void A1C() {
    }

    public void A1D(Bundle bundle) {
    }

    public void A1E(Bundle bundle) {
    }

    public void A1F(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
    }

    public void A1G(C0A7 c0a7, String str, boolean z) {
        c0a7.A0R(this, str);
        if (z) {
            c0a7.A02(true, true);
        } else {
            c0a7.A06();
        }
    }

    public void A1H(C0X0 c0x0, String str, boolean z) {
        A1G(new C0A7(c0x0), str, z);
    }

    @Deprecated
    public void A1I(boolean z, boolean z2) {
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        if (this.mShowsDialog) {
            return super.getLayoutInflater(bundle);
        }
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj == null) {
            throw AnonymousClass001.A0P("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterCloneInContext = abstractC11930Wj.A03().cloneInContext(this.mHost.A01);
        if (this.mHost == null) {
            getChildFragmentManager();
        }
        layoutInflaterCloneInContext.setFactory2(this.mChildFragmentManager.A0S);
        return layoutInflaterCloneInContext;
    }

    @Override // androidx.fragment.app.Fragment
    public void performActivityCreated(Bundle bundle) {
        super.performActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void performCreate(Bundle bundle) {
        try {
            A1E(bundle);
            super.performCreate(bundle);
        } finally {
            A1D(bundle);
        }
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            super.performCreateView(layoutInflater, viewGroup, bundle);
        } finally {
            A1F(bundle, layoutInflater, this.mView, viewGroup);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performDestroy() {
        try {
            super.performDestroy();
        } finally {
            A11();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performDestroyView() {
        try {
            A18();
            super.performDestroyView();
        } finally {
            A12();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performPause() {
        try {
            A19();
            super.performPause();
        } finally {
            A13();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performResume() {
        try {
            A1A();
            super.performResume();
        } finally {
            A14();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performStart() {
        try {
            super.performStart();
        } finally {
            A15();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performStop() {
        try {
            A1B();
            super.performStop();
        } finally {
            A16();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performViewCreated() {
        try {
            A1C();
            super.performViewCreated();
        } finally {
            A17();
        }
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
        C0X0 c0x0;
        boolean z2 = this.mUserVisibleHint;
        if (!z2 && z && this.mState < 5 && (c0x0 = this.mFragmentManager) != null) {
            c0x0.A1N(c0x0.A0f(this));
        }
        super.setUserVisibleHint(z);
        A1I(z, z2);
    }
}
