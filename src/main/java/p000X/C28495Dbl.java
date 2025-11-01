package p000X;

import androidx.fragment.app.Fragment;

/* renamed from: X.Dbl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28495Dbl implements InterfaceC90084Ig {

    /* renamed from: $t */
    public final int f1380$t;
    public final Object A00;

    public C28495Dbl(Object obj, int i) {
        this.f1380$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC90084Ig
    public C0X0 BjJ() {
        Fragment fragment = this.f1380$t != 0 ? ((DXI) this.A00).A01 : ((C23341B4m) this.A00).A0d;
        if (fragment.isAdded()) {
            return fragment.getChildFragmentManager();
        }
        return null;
    }
}
