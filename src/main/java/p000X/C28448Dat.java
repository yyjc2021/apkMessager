package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.Dat, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28448Dat implements InterfaceC163137jx {
    public final /* synthetic */ C4s A00;

    public C28448Dat(C4s c4s) {
        this.A00 = c4s;
    }

    @Override // p000X.InterfaceC163137jx
    public final LifecycleOwner BjK() {
        C4s c4s = this.A00;
        ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
        Fragment fragment = c4s.A03;
        if (fragment.mView != null) {
            return fragment.getViewLifecycleOwner();
        }
        return null;
    }
}
