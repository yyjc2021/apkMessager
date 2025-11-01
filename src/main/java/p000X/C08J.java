package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.08J */
/* loaded from: classes.dex */
public final class C08J implements C0LT, LifecycleEventObserver {
    public C0LT A00;
    public final C0RY A01;
    public final Lifecycle A02;
    public final /* synthetic */ C08B A03;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C24750yX.A0G(event, 1);
        if (event == Lifecycle.Event.ON_START) {
            C08B c08b = this.A03;
            C0RY c0ry = this.A01;
            c08b.A05.add(c0ry);
            C07640Br c07640Br = new C07640Br(c0ry, c08b);
            c0ry.A02.add(c07640Br);
            C08B.A01(c08b);
            c0ry.A00 = new C11220Tk(c08b, 1);
            this.A00 = c07640Br;
            return;
        }
        if (event != Lifecycle.Event.ON_STOP) {
            if (event == Lifecycle.Event.ON_DESTROY) {
                cancel();
            }
        } else {
            C0LT c0lt = this.A00;
            if (c0lt != null) {
                c0lt.cancel();
            }
        }
    }

    public C08J(C0RY c0ry, C08B c08b, Lifecycle lifecycle) {
        this.A03 = c08b;
        this.A02 = lifecycle;
        this.A01 = c0ry;
        lifecycle.addObserver(this);
    }

    @Override // p000X.C0LT
    @NeverInline
    public void cancel() {
        this.A02.removeObserver(this);
        this.A01.A02.remove(this);
        C0LT c0lt = this.A00;
        if (c0lt != null) {
            c0lt.cancel();
        }
        this.A00 = null;
    }
}
