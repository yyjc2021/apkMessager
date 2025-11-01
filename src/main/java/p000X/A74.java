package p000X;

import android.hardware.Camera;
import android.os.SystemClock;

/* loaded from: classes5.dex */
public final class A74 implements Camera.PreviewCallback {
    public final /* synthetic */ C175088Ff A00;
    public final /* synthetic */ InterfaceC55692Rmt A01;

    public A74(C175088Ff c175088Ff, InterfaceC55692Rmt interfaceC55692Rmt) {
        this.A00 = c175088Ff;
        this.A01 = interfaceC55692Rmt;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        C175088Ff c175088Ff = this.A00;
        if (c175088Ff.A0J != camera || bArr == null) {
            return;
        }
        C53726QZp c53726QZp = new C53726QZp();
        int i = c175088Ff.A03;
        int i2 = c175088Ff.A02;
        c53726QZp.A09 = bArr;
        c53726QZp.A01 = 17;
        c53726QZp.A02 = i;
        c53726QZp.A00 = i2;
        c53726QZp.A03 = SystemClock.elapsedRealtimeNanos();
        this.A01.CMA(c53726QZp);
        camera.addCallbackBuffer(bArr);
    }
}
