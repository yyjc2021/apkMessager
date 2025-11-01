package p000X;

import android.media.CamcorderProfile;
import android.os.SystemClock;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes10.dex */
public final class R8Q implements InterfaceC55867RrL {
    public N2I A00;

    @Override // p000X.InterfaceC55867RrL
    public C53759QaS DCu(CamcorderProfile camcorderProfile, FileDescriptor fileDescriptor, int i, int i2, boolean z, boolean z2, boolean z3) throws IllegalStateException, IOException {
        this.A00.A01(camcorderProfile, fileDescriptor, z ? i2 : 0, z3, z2);
        QZ4 qz4 = new QZ4(fileDescriptor, null, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, i2, i);
        qz4.A01(C53759QaS.A0X, Long.valueOf(SystemClock.elapsedRealtime()));
        return new C53759QaS(qz4);
    }

    @Override // p000X.InterfaceC55867RrL
    public C53759QaS DCv(CamcorderProfile camcorderProfile, String str, long[] jArr, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) throws IllegalStateException, IOException {
        this.A00.A01(camcorderProfile, new RandomAccessFile(str, "rws").getFD(), z ? i2 : 0, z3, z2);
        return QZ4.A00(camcorderProfile, str, i2, i);
    }

    @Override // p000X.InterfaceC55867RrL
    public void DDR(String str) {
        this.A00.A00();
    }
}
