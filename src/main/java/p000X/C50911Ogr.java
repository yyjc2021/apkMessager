package p000X;

/* renamed from: X.Ogr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50911Ogr {
    public long A00;
    public InterfaceC55951Rt7 A01;

    public int A00(long j) {
        long jA01 = A01();
        long j2 = 0;
        if (jA01 != 0) {
            if (this.A01.getLoopCount() != 0 && j / jA01 >= this.A01.getLoopCount()) {
                return -1;
            }
            j2 = j % jA01;
        }
        int i = 0;
        long jApt = 0;
        do {
            jApt += this.A01.Apt(i);
            i++;
        } while (j2 >= jApt);
        return i - 1;
    }

    public long A01() {
        long j = this.A00;
        if (j != -1) {
            return j;
        }
        this.A00 = 0L;
        int frameCount = this.A01.getFrameCount();
        for (int i = 0; i < frameCount; i++) {
            this.A00 += r6.Apt(i);
        }
        return this.A00;
    }

    public long A02(long j) {
        long jA01 = A01();
        long jApt = 0;
        if (jA01 == 0 || (this.A01.getLoopCount() != 0 && j / jA01 >= this.A01.getLoopCount())) {
            return -1L;
        }
        long j2 = j % jA01;
        int frameCount = this.A01.getFrameCount();
        for (int i = 0; i < frameCount && jApt <= j2; i++) {
            jApt += r4.Apt(i);
        }
        return j + (jApt - j2);
    }
}
