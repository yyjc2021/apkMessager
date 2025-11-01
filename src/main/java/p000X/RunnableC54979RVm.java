package p000X;

import com.facebook.cameracore.mediapipeline.services.audio.implementation.AudioPlatformComponentHostImpl;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioRenderCallback;

/* renamed from: X.RVm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54979RVm implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineRecorderImpl$2$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ QEB A05;
    public final /* synthetic */ byte[] A06;

    public RunnableC54979RVm(QEB qeb, byte[] bArr, int i, int i2, int i3, int i4, long j) {
        this.A05 = qeb;
        this.A06 = bArr;
        this.A03 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A00 = i4;
        this.A04 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jA00;
        long j;
        Boolean bool;
        C54340R1n c54340R1n = this.A05.A00;
        C209519xh c209519xh = c54340R1n.A0H;
        if (c209519xh != null) {
            c209519xh.A0E++;
        }
        try {
            if (c54340R1n.A0C) {
                C209319xM c209319xM = c54340R1n.A0I;
                if (c209319xM != null) {
                    c209319xM.A01(this.A06, this.A00);
                }
                C54340R1n.A02(c54340R1n);
                long j2 = this.A04;
                C54340R1n.A03(c54340R1n, j2, c54340R1n.A00);
                byte[] bArr = this.A06;
                int i = this.A00;
                long j3 = c54340R1n.A00;
                C8EK c8ek = c54340R1n.A0K;
                if (c8ek != null) {
                    c8ek.A03(bArr, i, j3, j2);
                }
                jA00 = C54340R1n.A00(this.A03, this.A02, this.A01, i);
                j = c54340R1n.A00;
            } else {
                byte[] bArr2 = this.A06;
                int i2 = this.A03;
                int i3 = this.A02;
                int i4 = this.A01;
                int i5 = this.A00;
                long j4 = this.A04;
                InterfaceC55641Rm4 interfaceC55641Rm4 = (InterfaceC55641Rm4) c54340R1n.A0A.get();
                if (interfaceC55641Rm4 != null) {
                    AudioPlatformComponentHost audioPlatformComponentHostAa6 = interfaceC55641Rm4.Aa6();
                    AudioRenderCallback audioRenderCallback = c54340R1n.A0J;
                    if (audioPlatformComponentHostAa6 != null && audioRenderCallback != null && (((bool = (Boolean) c54340R1n.A0B.get(audioPlatformComponentHostAa6)) != null && bool.booleanValue()) || C54340R1n.A04(c54340R1n))) {
                        ((AudioPlatformComponentHostImpl) audioPlatformComponentHostAa6).mRenderCallback = audioRenderCallback;
                        if (audioPlatformComponentHostAa6.onInputDataAvailable(bArr2, i2, i3, i4, i5)) {
                            return;
                        }
                    }
                }
                C209319xM c209319xM2 = c54340R1n.A0I;
                if (c209319xM2 != null) {
                    c209319xM2.A01(bArr2, i5);
                }
                C54340R1n.A02(c54340R1n);
                C54340R1n.A03(c54340R1n, j4, c54340R1n.A00);
                long j5 = c54340R1n.A00;
                C8EK c8ek2 = c54340R1n.A0K;
                if (c8ek2 != null) {
                    c8ek2.A03(bArr2, i5, j5, j4);
                }
                j = c54340R1n.A00;
                jA00 = C54340R1n.A00(i2, i3, i4, i5);
            }
            c54340R1n.A00 = j + jA00;
        } catch (Exception e) {
            C8EK c8ek3 = c54340R1n.A0K;
            if (c8ek3 != null) {
                c8ek3.A01(new C51782P2n(40000, e));
            }
        }
    }
}
