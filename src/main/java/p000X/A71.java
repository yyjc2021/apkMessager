package p000X;

import android.hardware.Camera;
import com.facebook.tigon.tigonhuc.HucClient;

/* loaded from: classes5.dex */
public final class A71 implements Camera.AutoFocusCallback {

    /* renamed from: $t */
    public final int f718$t;
    public final Object A00;
    public final Object A01;

    public A71(Object obj, Object obj2, int i) {
        this.f718$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z, Camera camera) {
        if (this.f718$t == 0) {
            InterfaceC22084AfR interfaceC22084AfR = (InterfaceC22084AfR) this.A01;
            if (z) {
                interfaceC22084AfR.CYM();
                return;
            } else {
                interfaceC22084AfR.onFailure(new C51784P2p(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, "Failed to lock camera focus."));
                return;
            }
        }
        C175088Ff c175088Ff = (C175088Ff) this.A00;
        c175088Ff.A0C = z;
        ((Camera.AutoFocusCallback) this.A01).onAutoFocus(z, camera);
        InterfaceC22015AeD interfaceC22015AeD = c175088Ff.A08;
        if (interfaceC22015AeD != null) {
            interfaceC22015AeD.C6Q(null, z ? C0RG.A0N : C0RG.A0Y);
        }
    }
}
