package p000X;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* renamed from: X.2pZ */
/* loaded from: classes2.dex */
public final class C60952pZ {
    public InterfaceC75983eJ A00;
    public WeakReference A01;
    public final Object A02;
    public final Executor A03;

    public C60952pZ(InterfaceC75983eJ interfaceC75983eJ, Executor executor) {
        this.A02 = new Object();
        this.A03 = executor;
        this.A00 = interfaceC75983eJ;
    }

    public C60952pZ(WeakReference weakReference, Executor executor) {
        this.A02 = AnonymousClass001.A0S();
        this.A03 = executor;
        this.A01 = weakReference;
    }
}
