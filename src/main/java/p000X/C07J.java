package p000X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import java.io.PrintWriter;

/* renamed from: X.07J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C07J extends AbstractC11930Wj implements ViewModelStoreOwner, InterfaceC09720Mh, C0NW, AnonymousClass479, C49A, C4FE, C4Dy, InterfaceC09340Ke, InterfaceC09440Ks, C0KA {
    public final /* synthetic */ FragmentActivity A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07J(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.A00 = fragmentActivity;
    }

    @Override // p000X.AbstractC09160Jf
    public View A01(int i) {
        return this.A00.findViewById(i);
    }

    @Override // p000X.AbstractC09160Jf
    public boolean A02() {
        Window window = this.A00.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // p000X.AbstractC11930Wj
    public LayoutInflater A03() {
        FragmentActivity fragmentActivity = this.A00;
        return fragmentActivity.getLayoutInflater().cloneInContext(fragmentActivity);
    }

    @Override // p000X.AbstractC11930Wj
    public /* bridge */ /* synthetic */ Object A04() {
        return this.A00;
    }

    @Override // p000X.AbstractC11930Wj
    public void A05() {
        this.A00.invalidateOptionsMenu();
    }

    @Override // p000X.AbstractC11930Wj
    public void A07(PrintWriter printWriter, String[] strArr) {
        this.A00.dump("  ", null, printWriter, strArr);
    }

    @Override // p000X.AbstractC11930Wj
    public boolean A08(String str) {
        return AbstractC36554HYh.A07(this.A00, str);
    }

    @Override // p000X.InterfaceC09340Ke
    public void A6i(C0KC c0kc) {
        this.A00.A6i(c0kc);
    }

    @Override // p000X.AnonymousClass479
    public void A6t(C0U1 c0u1) {
        this.A00.A6t(c0u1);
    }

    @Override // p000X.C49A
    public void A72(C0U1 c0u1) {
        this.A00.A72(c0u1);
    }

    @Override // p000X.C4FE
    public void A73(C0U1 c0u1) {
        this.A00.A73(c0u1);
    }

    @Override // p000X.C4Dy
    public void A79(C0U1 c0u1) {
        this.A00.A79(c0u1);
    }

    @Override // p000X.C0NW
    public C0RN AXZ() {
        return this.A00.AXZ();
    }

    @Override // p000X.InterfaceC09440Ks
    public C08B B3B() {
        return this.A00.B3B();
    }

    @Override // p000X.C0KA
    public void Bpj(Fragment fragment, C0X0 c0x0) {
        this.A00.A2d(fragment);
    }

    @Override // p000X.InterfaceC09340Ke
    public void Cp5(C0KC c0kc) {
        this.A00.Cp5(c0kc);
    }

    @Override // p000X.AnonymousClass479
    public void Cp9(C0U1 c0u1) {
        this.A00.Cp9(c0u1);
    }

    @Override // p000X.C49A
    public void CpD(C0U1 c0u1) {
        this.A00.CpD(c0u1);
    }

    @Override // p000X.C4FE
    public void CpE(C0U1 c0u1) {
        this.A00.CpE(c0u1);
    }

    @Override // p000X.C4Dy
    public void CpI(C0U1 c0u1) {
        this.A00.CpI(c0u1);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.A00.mFragmentLifecycleRegistry;
    }

    @Override // p000X.InterfaceC09720Mh
    public SavedStateRegistry getSavedStateRegistry() {
        return this.A00.getSavedStateRegistry();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return this.A00.getViewModelStore();
    }
}
