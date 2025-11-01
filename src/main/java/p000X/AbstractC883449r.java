package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import kotlin.Deprecated;

/* renamed from: X.49r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC883449r extends Fragment {
    public static final String __redex_internal_original_name = "CustomFragment";

    public LayoutInflater A15() {
        return null;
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

    public void A1D() {
    }

    public void A1E() {
    }

    public void A1F() {
    }

    public void A1G() {
    }

    public void A1H() {
    }

    public void A1I() {
    }

    public void A1J() {
    }

    public void A1K(Bundle bundle) {
    }

    public void A1L(Bundle bundle) {
    }

    public void A1M(Bundle bundle) {
    }

    public void A1N(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
    }

    public void A1O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
    }

    @Deprecated(message = "")
    public void A1P(boolean z, boolean z2) {
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        if (this.mHost == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterA15 = A15();
        if (layoutInflaterA15 == null) {
            layoutInflaterA15 = this.mHost.A03().cloneInContext(this.mHost.A01);
        }
        if (this.mHost == null) {
            getChildFragmentManager();
        }
        layoutInflaterA15.setFactory2(this.mChildFragmentManager.A0S);
        return layoutInflaterA15;
    }

    @Override // androidx.fragment.app.Fragment
    public void performActivityCreated(Bundle bundle) {
        try {
            A1D();
            super.performActivityCreated(bundle);
        } finally {
            A1K(bundle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performCreate(Bundle bundle) {
        try {
            this.mLifecycleRegistry.addObserver(new C42298K2d(this));
            A1M(bundle);
            super.performCreate(bundle);
        } finally {
            A1L(bundle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        C24750yX.A0I(menu, menuInflater);
        return super.performCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C24750yX.A0G(layoutInflater, 0);
        try {
            A1O(layoutInflater, viewGroup, bundle);
            super.performCreateView(layoutInflater, viewGroup, bundle);
        } finally {
            A1N(bundle, layoutInflater, this.mView, viewGroup);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performDestroy() {
        try {
            A1E();
            super.performDestroy();
        } finally {
            A17();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performDestroyView() {
        try {
            A1F();
            super.performDestroyView();
        } finally {
            A18();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performPause() {
        try {
            A1G();
            super.performPause();
        } finally {
            A19();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performResume() {
        try {
            A1H();
            super.performResume();
        } finally {
            A1A();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performStart() {
        try {
            A1I();
            super.performStart();
        } finally {
            A1B();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performStop() {
        try {
            A1J();
            super.performStop();
        } finally {
            A1C();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performViewCreated() {
        try {
            super.performViewCreated();
        } finally {
            A16();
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
    public void setUserVisibleHint(boolean z) {
        C0X0 c0x0;
        boolean z2 = this.mUserVisibleHint;
        if (!z2 && z && this.mState < 5 && (c0x0 = this.mFragmentManager) != null) {
            c0x0.A1N(c0x0.A0f(this));
        }
        super.setUserVisibleHint(z);
        A1P(z, z2);
    }
}
