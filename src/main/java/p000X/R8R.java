package p000X;

import android.media.CamcorderProfile;
import android.view.Surface;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes10.dex */
public final class R8R implements InterfaceC55867RrL {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Surface A04;
    public OYO A05;
    public N2I A06;
    public InterfaceC55809Rq3 A07;
    public RandomAccessFile A08;

    @Override // p000X.InterfaceC55867RrL
    public /* synthetic */ C53759QaS DCu(CamcorderProfile camcorderProfile, FileDescriptor fileDescriptor, int i, int i2, boolean z, boolean z2, boolean z3) {
        throw AnonymousClass001.A0q("Recording to a FileDescriptor not supported");
    }

    @Override // p000X.InterfaceC55867RrL
    public C53759QaS DCv(CamcorderProfile camcorderProfile, String str, long[] jArr, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) throws IllegalStateException, IOException {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z5 = true;
        if (i2 == 90 || i2 == 270) {
            i3 = camcorderProfile.videoFrameHeight;
            i4 = camcorderProfile.videoFrameWidth;
        } else {
            i3 = camcorderProfile.videoFrameWidth;
            i4 = camcorderProfile.videoFrameHeight;
        }
        int i7 = this.A02 + this.A00;
        if (i7 % 180 != 0) {
            i5 = this.A01;
            i6 = this.A03;
        } else {
            i5 = this.A03;
            i6 = this.A01;
        }
        float f = i3;
        float f2 = i4;
        float f3 = i5 / i6;
        if (f / f2 > f3) {
            i3 = (int) (f2 * f3);
        } else {
            i4 = (int) (f / f3);
        }
        int i8 = i3 - (i3 % 16);
        int i9 = i4 - (i4 % 16);
        int i10 = i7 % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        int i11 = i9;
        if (i10 % 180 == 0) {
            z5 = false;
            i11 = i8;
        }
        camcorderProfile.videoFrameWidth = i11;
        if (!z5) {
            i8 = i9;
        }
        camcorderProfile.videoFrameHeight = i8;
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "rws");
        this.A08 = randomAccessFile;
        this.A06.A01(camcorderProfile, randomAccessFile.getFD(), i10, z3, z2);
        return QZ4.A00(camcorderProfile, str, i10, i);
    }

    @Override // p000X.InterfaceC55867RrL
    public void DDR(String str) throws IOException {
        try {
            try {
                this.A06.A00();
                this.A07.AO5();
            } catch (RuntimeException e) {
                throw AnonymousClass001.A0U(e);
            }
        } finally {
            Surface surface = this.A04;
            if (surface != null) {
                surface.release();
                this.A04 = null;
            }
            RandomAccessFile randomAccessFile = this.A08;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException unused) {
                }
                this.A08 = null;
            }
        }
    }
}
