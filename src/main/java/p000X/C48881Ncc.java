package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

/* renamed from: X.Ncc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48881Ncc implements LifecycleOwner {
    public final LifecycleRegistry A00 = new LifecycleRegistry(this);

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.A00;
    }
}
