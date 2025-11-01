package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.2Gh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49562Gh extends C4A7 {
    public static final C49562Gh A00 = new C49562Gh();

    public C49562Gh() {
        super(new C066307b(1073741822, 1073741822), 0);
    }

    @Override // p000X.C4A7
    public int A00(long j) {
        int i = ((int) j) & 1073741823;
        if (i == 0) {
            return Integer.MAX_VALUE;
        }
        return i - 1;
    }

    @Override // p000X.C4A7
    public int A01(long j) {
        int i = ((int) (j >>> 32)) & 1073741823;
        if (i == 0) {
            return Integer.MAX_VALUE;
        }
        return i - 1;
    }

    @Override // p000X.C4A7
    public int A02(long j) {
        int i = ((int) j) & 1073741823;
        if (i == 0) {
            return Integer.MAX_VALUE;
        }
        return i - 1;
    }

    @Override // p000X.C4A7
    public int A03(long j) {
        int i = ((int) (j >>> 32)) & 1073741823;
        if (i == 0) {
            return Integer.MAX_VALUE;
        }
        return i - 1;
    }

    @Override // p000X.C4A7
    public long A04(int i, int i2) {
        int i3 = i2 + 1;
        if (i2 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        return ((i3 & 1073741823) | (this.A00 << 30)) & KeyPairVersion.UINT32MAX;
    }
}
