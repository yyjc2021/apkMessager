package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.TZj */
/* loaded from: classes11.dex */
public final class C58610TZj implements U60, U61 {
    public int A00;
    public int A01;
    public C56375S3u A02;
    public C42121sv A03;
    public C57296Skj A04;
    public U98 A05;
    public Function2 A06;

    public C58610TZj(U98 u98) {
        this.A05 = u98;
    }

    public static void A00(Object obj, Function2 function2) {
        ((C58610TZj) obj).A06 = function2;
    }

    public final C57296Skj A01() {
        return this.A04;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C59823TyF A02(int i) {
        C56375S3u c56375S3u = this.A02;
        if (c56375S3u != null && !A0O()) {
            int[] iArr = c56375S3u.A02;
            long[] jArr = c56375S3u.A03;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA06 = 8 - AbstractC56224RyX.A06(i2, length);
                        for (int i3 = 0; i3 < iA06; i3++) {
                            if ((255 & j) < 128 && iArr[(i2 << 3) + i3] != i) {
                                return new C59823TyF(i, 1, c56375S3u, this);
                            }
                            j >>= 8;
                        }
                        if (iA06 != 8) {
                            break;
                        }
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return null;
    }

    public final void A03() {
        U98 u98 = this.A05;
        if (u98 != null) {
            ((C58604TZc) u98).A03 = true;
        }
        this.A05 = null;
        this.A02 = null;
        this.A03 = null;
        this.A06 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04() {
        C56375S3u c56375S3u;
        U98 u98 = this.A05;
        if (u98 == null || (c56375S3u = this.A02) == null) {
            return;
        }
        this.A01 |= 32;
        try {
            Object[] objArr = c56375S3u.A04;
            long[] jArr = c56375S3u.A03;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                        for (int i2 = 0; i2 < iA06; i2++) {
                            if ((255 & j) < 128) {
                                u98.ClX(AbstractC56224RyX.A0g(objArr, i, i2));
                            }
                            j >>= 8;
                        }
                        if (iA06 != 8) {
                            break;
                        } else if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        } finally {
            this.A01 &= -33;
        }
    }

    public final void A05() {
        if (A0N()) {
            return;
        }
        this.A01 |= 16;
    }

    public final void A06() {
        this.A01 |= 2;
    }

    public final void A07() {
        this.A01 &= -65;
    }

    public final void A08() {
        this.A01 = (-257) & this.A01;
    }

    public final void A09() {
        this.A01 = (-129) & this.A01;
    }

    public final void A0A(int i) {
        this.A00 = i;
        this.A01 &= -17;
    }

    public final void A0B(C57296Skj c57296Skj) {
        this.A04 = c57296Skj;
    }

    public final void A0C(InterfaceC10960Sg interfaceC10960Sg) {
        Function2 function2 = this.A06;
        if (function2 == null) {
            throw AnonymousClass001.A0P("Invalid restart scope");
        }
        AbstractC56224RyX.A1L(interfaceC10960Sg, function2, 1);
    }

    public final void A0D(boolean z) {
        int i = this.A01;
        int i2 = i & (-5);
        if (z) {
            i2 = i | 4;
        }
        this.A01 = i2;
    }

    public final void A0E(boolean z) {
        int i = this.A01;
        int i2 = i & (-9);
        if (z) {
            i2 = i | 8;
        }
        this.A01 = i2;
    }

    public final void A0F(boolean z) {
        int i = this.A01;
        int i2 = i | 1024;
        if (!z) {
            i2 = (-1025) & i;
        }
        this.A01 = i2;
    }

    public final void A0G(boolean z) {
        int i = this.A01;
        int i2 = i | 512;
        if (!z) {
            i2 = (-513) & i;
        }
        this.A01 = i2;
    }

    public final boolean A0H() {
        return (this.A01 & 4) != 0;
    }

    public final boolean A0I() {
        return (this.A01 & 64) != 0;
    }

    public final boolean A0J() {
        return (this.A01 & 256) != 0;
    }

    public final boolean A0K() {
        return (this.A01 & 8) != 0;
    }

    public final boolean A0L() {
        return (this.A01 & 1024) != 0;
    }

    public final boolean A0M() {
        return (this.A01 & 512) != 0;
    }

    public final boolean A0N() {
        return (this.A01 & 128) != 0;
    }

    public final boolean A0O() {
        return (this.A01 & 16) != 0;
    }

    public final boolean A0P() {
        return (this.A01 & 1) != 0;
    }
}
