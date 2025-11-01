package p000X;

import com.facebook.common.dextricks.Constants;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6Oy */
/* loaded from: classes4.dex */
public final class C133476Oy extends C7B0 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final C6LA A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:148:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C133476Oy(C6M3 c6m3, C6LA c6la, String str, int i, int i2, int i3, int i4, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i5;
        int iA00;
        boolean z5;
        int i6;
        boolean z6;
        boolean zEquals;
        int i7;
        C132756Mc c132756Mc;
        int i8;
        int i9;
        int i10;
        C132756Mc c132756Mc2;
        int i11;
        int i12;
        int i13;
        super(c6m3, i, i2);
        this.A09 = c6la;
        int i14 = c6la.A09 ? 24 : 16;
        if (c6la.A08) {
            z2 = (i4 & i14) != 0;
        }
        this.A0A = z2;
        if (!z || (((i11 = (c132756Mc2 = super.A02).A0Q) != -1 && i11 > ((S0Q) c6la).A06) || ((i12 = c132756Mc2.A0D) != -1 && i12 > ((S0Q) c6la).A05))) {
            z3 = false;
        } else {
            float f = c132756Mc2.A01;
            if ((f == -1.0f || f <= ((S0Q) c6la).A04) && ((i13 = c132756Mc2.A05) == -1 || i13 <= ((S0Q) c6la).A03)) {
                z3 = true;
            }
        }
        this.A0C = z3;
        if (!z || (((i8 = (c132756Mc = super.A02).A0Q) != -1 && i8 < ((S0Q) c6la).A0A) || ((i9 = c132756Mc.A0D) != -1 && i9 < ((S0Q) c6la).A09))) {
            z4 = false;
        } else {
            float f2 = c132756Mc.A01;
            if ((f2 == -1.0f || f2 >= ((S0Q) c6la).A08) && ((i10 = c132756Mc.A05) == -1 || i10 >= ((S0Q) c6la).A07)) {
                z4 = true;
            }
        }
        this.A0D = z4;
        AbstractC40221pF abstractC40221pF = C6LD.A08;
        int i15 = i3 & 7;
        this.A0E = i15 == 4;
        int i16 = 0;
        while (true) {
            ImmutableList immutableList = c6la.A0K;
            i5 = Integer.MAX_VALUE;
            if (i16 >= immutableList.size()) {
                i16 = Integer.MAX_VALUE;
                iA00 = 0;
                break;
            } else {
                iA00 = C6LD.A00(super.A02, C18N.A0w(immutableList, i16), false);
                if (iA00 > 0) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        this.A03 = i16;
        this.A04 = iA00;
        C132756Mc c132756Mc3 = super.A02;
        int i17 = c132756Mc3.A05;
        this.A00 = i17;
        int i18 = c132756Mc3.A0Q;
        int i19 = -1;
        if (i18 != -1 && (i7 = c132756Mc3.A0D) != -1) {
            i19 = i18 * i7;
        }
        this.A02 = i19;
        int i20 = c132756Mc3.A0J;
        int i21 = ((S0Q) c6la).A0D;
        this.A06 = (i20 == 0 || i20 != i21) ? Integer.bitCount(i21 & i20) : Integer.MAX_VALUE;
        if (i20 != 0) {
            z5 = (i20 & 1) != 0;
        }
        this.A0B = z5;
        this.A07 = C6LD.A00(c132756Mc3, str, C6LD.A01(str) == null);
        int i22 = 0;
        while (true) {
            ImmutableList immutableList2 = c6la.A0L;
            if (i22 < immutableList2.size()) {
                String str2 = c132756Mc3.A0b;
                if (str2 != null && str2.equals(immutableList2.get(i22))) {
                    i5 = i22;
                    break;
                }
                i22++;
            } else {
                break;
            }
        }
        this.A05 = i5;
        this.A0G = (i3 & 384) == 128;
        this.A0F = (i3 & 64) == 64;
        String str3 = c132756Mc3.A0b;
        if (str3 != null) {
            i6 = 4;
            switch (str3.hashCode()) {
                case -1851077871:
                    if (!str3.equals("video/dolby-vision")) {
                        i6 = 0;
                        break;
                    } else {
                        i6 = 5;
                        break;
                    }
                case -1662735862:
                    zEquals = str3.equals("video/av01");
                    if (!zEquals) {
                    }
                    break;
                case -1662541442:
                    zEquals = str3.equals("video/hevc");
                    i6 = 3;
                    if (!zEquals) {
                    }
                    break;
                case 1331836730:
                    zEquals = str3.equals("video/avc");
                    i6 = 1;
                    if (!zEquals) {
                    }
                    break;
                case 1599127257:
                    zEquals = str3.equals("video/x-vnd.on2.vp9");
                    i6 = 2;
                    if (!zEquals) {
                    }
                    break;
            }
        }
        this.A01 = i6;
        int i23 = 0;
        if ((i20 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) == 0) {
            C6LA c6la2 = this.A09;
            boolean z7 = c6la2.A0D;
            if ((i15 == 4 || (z7 && i15 == 3)) && ((z6 = this.A0C) || c6la2.A0E)) {
                if (i15 != 4 || !this.A0D || !z6 || i17 == -1 || c6la2.A0O || c6la2.A0P) {
                    i23 = 1;
                } else {
                    i23 = 2;
                    if ((i3 & i14) == 0) {
                    }
                }
            }
        }
        this.A08 = i23;
    }
}
