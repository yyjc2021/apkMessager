package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.4h2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C97314h2 implements InterfaceC90414Jv {
    public Context A00;
    public final C0M4 A03;
    public final Object A04 = new Object();
    public boolean A01 = false;
    public final C0M4 A02 = C271818c.A00(16750);

    public C97314h2() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A03 = new C27801Bb(contextA00, 65619);
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppActive() {
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppPaused() {
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppStopped() {
    }

    @Override // p000X.InterfaceC90414Jv
    public void onDeviceActive() {
    }

    @Override // p000X.InterfaceC90414Jv
    public void onDeviceStopped() {
    }
}
