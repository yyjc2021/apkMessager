package p000X;

import android.os.Looper;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioRenderCallback;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.OyX */
/* loaded from: classes10.dex */
public final class C51704OyX extends AudioRenderCallback {
    public final /* synthetic */ C54340R1n A00;

    public C51704OyX(C54340R1n c54340R1n) {
        this.A00 = c54340R1n;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioRenderCallback
    public void onSamplesReady(byte[] bArr, int i, int i2, int i3, int i4) {
        C54340R1n c54340R1n = this.A00;
        if (c54340R1n.A0G == null || Looper.myLooper() == c54340R1n.A0G.getLooper()) {
            C209519xh c209519xh = c54340R1n.A0H;
            if (c209519xh != null) {
                c209519xh.A0K = true;
            }
            C209319xM c209319xM = c54340R1n.A0I;
            if (c209319xM != null) {
                c209319xM.A01(bArr, i4);
            }
            C54340R1n.A02(c54340R1n);
            byte[] bArr2 = c54340R1n.A0E;
            int length = bArr2.length;
            if (i4 <= length) {
                C54340R1n.A03(c54340R1n, c54340R1n.A02, c54340R1n.A00);
                long j = c54340R1n.A00;
                long j2 = c54340R1n.A02;
                C8EK c8ek = c54340R1n.A0K;
                if (c8ek != null) {
                    c8ek.A03(bArr, i4, j, j2);
                }
                c54340R1n.A00 += C54340R1n.A00(i, i2, i3, i4);
                return;
            }
            ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder()).limit(i4);
            while (byteBuffer.position() < i4) {
                int iMin = Math.min(i4 - byteBuffer.position(), length);
                byteBuffer.get(bArr2, 0, iMin);
                C54340R1n.A03(c54340R1n, c54340R1n.A02, c54340R1n.A00);
                long j3 = c54340R1n.A00;
                long j4 = c54340R1n.A02;
                C8EK c8ek2 = c54340R1n.A0K;
                if (c8ek2 != null) {
                    c8ek2.A03(bArr2, iMin, j3, j4);
                }
                c54340R1n.A00 += C54340R1n.A00(i, i2, i3, iMin);
                c54340R1n.A02 += C54340R1n.A00(i, i2, i3, iMin);
            }
        }
    }
}
