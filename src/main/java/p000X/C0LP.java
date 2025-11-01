package p000X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;

/* renamed from: X.0LP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0LP implements InterfaceC11980Wo {
    public final Lifecycle A00;
    public final LifecycleEventObserver A01;
    public final InterfaceC11980Wo A02;

    @Override // p000X.InterfaceC11980Wo
    public void C6n(String str, Bundle bundle) {
        this.A02.C6n(str, bundle);
    }

    public C0LP(InterfaceC11980Wo interfaceC11980Wo, Lifecycle lifecycle, LifecycleEventObserver lifecycleEventObserver) {
        this.A00 = lifecycle;
        this.A02 = interfaceC11980Wo;
        this.A01 = lifecycleEventObserver;
    }
}
