package p000X;

import android.graphics.Point;
import android.hardware.Camera;

/* loaded from: classes5.dex */
public final class A72 implements Camera.AutoFocusCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C175088Ff A02;
    public final /* synthetic */ C54057QnH A03;

    public A72(C175088Ff c175088Ff, C54057QnH c54057QnH, int i, int i2) {
        this.A02 = c175088Ff;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = c54057QnH;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z, Camera camera) {
        C175088Ff c175088Ff = this.A02;
        InterfaceC22015AeD interfaceC22015AeD = c175088Ff.A08;
        if (interfaceC22015AeD != null) {
            interfaceC22015AeD.C6Q(new Point(this.A00, this.A01), z ? C0RG.A0N : C0RG.A0Y);
        }
        APS aps = new APS(this);
        c175088Ff.A09 = aps;
        C8L6.A01.postDelayed(aps, 2000L);
    }
}
