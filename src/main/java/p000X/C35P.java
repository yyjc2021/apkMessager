package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.35P, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C35P extends C4A7 {
    public static final C35P A00 = new C35P();

    public C35P() {
        super(new C066307b(8190, 262142), 2);
    }

    @Override // p000X.C4A7
    public int A00(long j) {
        int i = ((int) j) & 1073741823 & 262143;
        if (i == 0) {
            return Integer.MAX_VALUE;
        }
        return i - 1;
    }

    @Override // p000X.C4A7
    public int A01(long j) {
        int iA02 = C18N.A02(j) & 1073741823 & 262143;
        if (iA02 == 0) {
            return Integer.MAX_VALUE;
        }
        return iA02 - 1;
    }

    @Override // p000X.C4A7
    public int A02(long j) {
        int i = (((int) j) & Integer.MAX_VALUE) >>> 18;
        if (i != 0) {
            return i - 1;
        }
        return Integer.MAX_VALUE;
    }

    @Override // p000X.C4A7
    public int A03(long j) {
        int iA02 = (C18N.A02(j) & Integer.MAX_VALUE) >>> 18;
        if (iA02 != 0) {
            return iA02 - 1;
        }
        return Integer.MAX_VALUE;
    }

    @Override // p000X.C4A7
    public long A04(int i, int i2) {
        int i3 = i + 1;
        if (i == Integer.MAX_VALUE) {
            i3 = 0;
        }
        return (((i3 & 8191) << 18) | (this.A00 << 30) | (262143 & (i2 != Integer.MAX_VALUE ? i2 + 1 : 0))) & KeyPairVersion.UINT32MAX;
    }
}
