package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.ENm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30447ENm implements HOW, LifecycleEventObserver {
    public HOW A00;
    public InterfaceC163977lN A01;

    @Override // p000X.HOW
    public void CHP(Object obj) {
        this.A00.CHP(obj);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C24750yX.A0G(event, 1);
        int iOrdinal = event.ordinal();
        if (iOrdinal == 1) {
            this.A01.A6p(this);
        } else if (iOrdinal == 4) {
            this.A01.Cp8(this);
        }
    }
}
