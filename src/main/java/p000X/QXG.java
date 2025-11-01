package p000X;

/* loaded from: classes10.dex */
public final class QXG {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public final boolean A08;

    public QXG(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        this.A08 = z;
        this.A03 = i;
        this.A02 = i2;
        this.A00 = i3;
        this.A01 = i4;
        this.A07 = i5;
        this.A06 = i6;
        this.A04 = i7;
        this.A05 = i8;
        if (i <= 1) {
            this.A03 = 720;
        }
        if (i2 <= 1) {
            this.A02 = 1280;
        }
        if (i3 <= 1) {
            this.A00 = 1000000;
        }
        if (i4 <= 1) {
            this.A01 = 30;
        }
        if (i5 <= 1) {
            this.A07 = 720;
        }
        if (i6 <= 1) {
            this.A06 = 1280;
        }
        if (i7 <= 1) {
            this.A04 = 1000000;
        }
        if (i8 <= 1) {
            this.A05 = 30;
        }
    }

    public QXG() {
        this(720, 1280, 1000000, 30, 720, 1280, 1000000, 30, false);
    }
}
