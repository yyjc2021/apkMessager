package p000X;

import androidx.lifecycle.Lifecycle;

/* renamed from: X.6SZ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6SZ {
    public static final C134266Sa A00(Lifecycle lifecycle, InterfaceC163687kr interfaceC163687kr) {
        C24750yX.A0G(lifecycle, 0);
        C134266Sa c134266Sa = new C134266Sa(interfaceC163687kr);
        lifecycle.addObserver(new C63932v1(c134266Sa, 1));
        Lifecycle.State currentState = lifecycle.getCurrentState();
        Lifecycle.State state = Lifecycle.State.CREATED;
        if (currentState.isAtLeast(state)) {
            c134266Sa.A03.setCurrentState(state);
        }
        return c134266Sa;
    }
}
