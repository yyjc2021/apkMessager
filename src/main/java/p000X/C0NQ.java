package p000X;

import java.util.Random;

/* renamed from: X.0NQ, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0NQ extends AbstractC08010Dg {
    public abstract Random A0C();

    @Override // p000X.AbstractC08010Dg
    public double A00() {
        return A0C().nextDouble();
    }

    @Override // p000X.AbstractC08010Dg
    public float A02() {
        return A0C().nextFloat();
    }

    @Override // p000X.AbstractC08010Dg
    public int A03() {
        return A0C().nextInt();
    }

    @Override // p000X.AbstractC08010Dg
    public int A04(int i) {
        return (A0C().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // p000X.AbstractC08010Dg
    public int A05(int i) {
        return A0C().nextInt(i);
    }

    @Override // p000X.AbstractC08010Dg
    public long A08() {
        return A0C().nextLong();
    }

    @Override // p000X.AbstractC08010Dg
    public boolean A0A() {
        return A0C().nextBoolean();
    }

    @Override // p000X.AbstractC08010Dg
    public byte[] A0B(byte[] bArr) {
        A0C().nextBytes(bArr);
        return bArr;
    }
}
