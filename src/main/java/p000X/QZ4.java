package p000X;

import android.media.CamcorderProfile;
import android.os.SystemClock;
import java.io.FileDescriptor;

/* loaded from: classes10.dex */
public final class QZ4 {
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public C53759QaS A0B;
    public FileDescriptor A0C;
    public Integer A0E;
    public Integer A0F;
    public Integer A0G;
    public String A0H;
    public boolean A0I = true;
    public int A00 = 0;
    public int A05 = 0;
    public long A07 = -1;
    public long A08 = -1;
    public long A09 = -1;
    public long A0A = -1;
    public long A06 = -1;
    public Boolean A0D = false;

    public QZ4(FileDescriptor fileDescriptor, String str, int i, int i2, int i3, int i4) {
        if (str == null && fileDescriptor == null) {
            throw AnonymousClass001.A0L("Both file path or file descriptor must be not be null, one must be set.");
        }
        if (i == 0) {
            throw AnonymousClass001.A0L("Frame width must be greater 0");
        }
        if (i2 == 0) {
            throw AnonymousClass001.A0L("Frame height must be greater 0");
        }
        this.A0H = str;
        this.A0C = fileDescriptor;
        this.A03 = i;
        this.A02 = i2;
        this.A04 = i3;
        this.A01 = i4;
    }

    public static C53759QaS A00(CamcorderProfile camcorderProfile, String str, int i, int i2) {
        QZ4 qz4 = new QZ4(null, str, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, i, i2);
        qz4.A01(C53759QaS.A0N, Integer.valueOf(camcorderProfile.audioCodec));
        qz4.A01(C53759QaS.A0a, Integer.valueOf(camcorderProfile.videoCodec));
        qz4.A01(C53759QaS.A0X, Long.valueOf(SystemClock.elapsedRealtime()));
        return new C53759QaS(qz4);
    }

    public void A01(QFi qFi, Object obj) {
        switch (qFi.A00) {
            case 6:
                this.A0I = AnonymousClass001.A1U(obj);
                break;
            case 7:
                this.A00 = AnonymousClass001.A01(obj);
                break;
            case 8:
                this.A05 = AnonymousClass001.A01(obj);
                break;
            case 9:
                this.A0E = (Integer) obj;
                break;
            case 10:
                this.A0F = (Integer) obj;
                break;
            case 11:
                this.A0G = (Integer) obj;
                break;
            case 12:
                this.A07 = AnonymousClass001.A07(obj);
                break;
            case 13:
                this.A08 = AnonymousClass001.A07(obj);
                break;
            case 14:
                this.A09 = AnonymousClass001.A07(obj);
                break;
            case 15:
                this.A0A = AnonymousClass001.A07(obj);
                break;
            default:
                this.A0B = (C53759QaS) obj;
                break;
        }
    }
}
