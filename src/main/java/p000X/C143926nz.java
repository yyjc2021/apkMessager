package p000X;

import android.os.Handler;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;

/* renamed from: X.6nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143926nz implements InterfaceC89224Eb {
    public final LifecycleOwner A00;
    public final ViewModelStoreOwner A01;
    public final InterfaceC875145m A02;
    public final InterfaceC89624Gb A03;
    public final C143536nK A04;
    public final InterfaceC90464Kc A05;

    public C143926nz(LifecycleOwner lifecycleOwner, ViewModelStoreOwner viewModelStoreOwner, InterfaceC875145m interfaceC875145m, InterfaceC89624Gb interfaceC89624Gb, C143536nK c143536nK) {
        C24750yX.A0G(lifecycleOwner, 2);
        C24750yX.A0G(interfaceC875145m, 3);
        C24750yX.A0G(interfaceC89624Gb, 4);
        C24750yX.A0G(viewModelStoreOwner, 5);
        C24750yX.A0G(c143536nK, 6);
        this.A00 = lifecycleOwner;
        this.A02 = interfaceC875145m;
        this.A03 = interfaceC89624Gb;
        this.A01 = viewModelStoreOwner;
        this.A04 = c143536nK;
        this.A05 = new C39621o7((Handler) AbstractC272018e.A05(16396));
    }

    @Override // p000X.InterfaceC89224Eb
    public InterfaceC90464Kc AnB() {
        return this.A05;
    }
}
