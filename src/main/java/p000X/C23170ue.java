package p000X;

import java.util.Random;

/* renamed from: X.0ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23170ue extends Random {
    public static final long serialVersionUID = 0;
    public AbstractC08010Dg impl;
    public boolean seedInitialized;

    @Override // java.util.Random
    public void nextBytes(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        this.impl.A0B(bArr);
    }

    @Override // java.util.Random
    public int next(int i) {
        return this.impl.A04(i);
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return this.impl.A0A();
    }

    @Override // java.util.Random
    public double nextDouble() {
        return this.impl.A00();
    }

    @Override // java.util.Random
    public float nextFloat() {
        return this.impl.A02();
    }

    @Override // java.util.Random
    public int nextInt(int i) {
        return this.impl.A05(i);
    }

    @Override // java.util.Random
    public long nextLong() {
        return this.impl.A08();
    }

    @Override // java.util.Random
    public void setSeed(long j) {
        if (this.seedInitialized) {
            throw AnonymousClass001.A0q("Setting seed is not supported.");
        }
        this.seedInitialized = true;
    }

    @Override // java.util.Random
    public int nextInt() {
        return this.impl.A03();
    }
}
