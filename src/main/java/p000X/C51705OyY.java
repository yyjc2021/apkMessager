package p000X;

import android.os.Looper;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioRenderCallback;

/* renamed from: X.OyY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51705OyY extends AudioRenderCallback {
    public final RJS A00;
    public final /* synthetic */ C54340R1n A01;

    public C51705OyY(RJS rjs, C54340R1n c54340R1n) {
        this.A01 = c54340R1n;
        this.A00 = rjs;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioRenderCallback
    public void onSamplesReady(byte[] bArr, int i, int i2, int i3, int i4) {
        C54340R1n c54340R1n = this.A01;
        if (c54340R1n.A0G == null || Looper.myLooper() == c54340R1n.A0G.getLooper()) {
            C209519xh c209519xh = c54340R1n.A0H;
            if (c209519xh != null) {
                c209519xh.A0K = true;
            }
            C54340R1n.A02(c54340R1n);
            C54340R1n.A03(c54340R1n, c54340R1n.A02, c54340R1n.A00);
            RJS rjs = this.A00;
            long j = c54340R1n.A00;
            long j2 = c54340R1n.A02;
            C8EK c8ek = c54340R1n.A0K;
            if (c8ek != null) {
                c8ek.A02(rjs, i4, j, j2);
            }
            c54340R1n.A00 += C54340R1n.A00(i, i2, i3, i4);
        }
    }
}
