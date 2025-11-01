package p000X;

import java.util.List;

/* renamed from: X.Slz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57359Slz {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC60141UAh A00(UAe uAe, UCG ucg, List list, TUX[] tuxArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        long j = i5;
        int[] iArr = new int[i6];
        int iMin = 0;
        int iMax = 0;
        int i9 = 0;
        int i10 = 0;
        float f = 0.0f;
        for (int i11 = 0; i11 < i6; i11++) {
            UCI uci = (UCI) list.get(i11);
            C58448TGh c58448TGhA00 = AbstractC57358Sly.A00(uci);
            if (c58448TGhA00 != null) {
                float f2 = c58448TGhA00.A00;
                if (c58448TGhA00.A01 != null) {
                    QMI qmi = QMI.A02;
                }
                if (f2 > 0.0f) {
                    f += f2;
                    i9++;
                } else {
                    int i12 = i3 - i10;
                    TUX tuxBju = tuxArr[i11];
                    if (tuxBju == null) {
                        if (i3 == Integer.MAX_VALUE) {
                            i8 = Integer.MAX_VALUE;
                        } else {
                            i8 = i12;
                            if (i12 < 0) {
                                i8 = 0;
                            }
                        }
                        tuxBju = uci.Bju(uAe.AJn(0, i8, i4, false));
                    }
                    int iBi0 = uAe.Bi0(tuxBju);
                    int iAMJ = uAe.AMJ(tuxBju);
                    iArr[i11] = iBi0;
                    int i13 = i12 - iBi0;
                    if (i13 < 0) {
                        i13 = 0;
                    }
                    iMin = Math.min(i5, i13);
                    i10 += iBi0 + iMin;
                    iMax = Math.max(iMax, iAMJ);
                    tuxArr[i11] = tuxBju;
                }
            }
        }
        if (i9 == 0) {
            i10 -= iMin;
            i7 = 0;
        } else {
            int i14 = i;
            if (i3 != Integer.MAX_VALUE) {
                i14 = i3;
            }
            long j2 = j * (i9 - 1);
            long jA0A = (i14 - i10) - j2;
            if (jA0A < 0) {
                jA0A = 0;
            }
            float f3 = jA0A / f;
            for (int i15 = 0; i15 < i6; i15++) {
                jA0A -= AbstractC36435HSq.A0A(AbstractC57358Sly.A00(AbstractC56225RyY.A0Z(list, i15)) != null ? r0.A00 : 0.0f, f3);
            }
            int i16 = 0;
            for (int i17 = 0; i17 < i6; i17++) {
                if (tuxArr[i17] == null) {
                    UCI uci2 = (UCI) list.get(i17);
                    C58448TGh c58448TGhA002 = AbstractC57358Sly.A00(uci2);
                    if (c58448TGhA002 != null) {
                        float f4 = c58448TGhA002.A00;
                        if (f4 > 0.0f) {
                            int iSignum = Long.signum(jA0A);
                            jA0A -= iSignum;
                            int iMax2 = Math.max(0, AbstractC36435HSq.A0A(f4, f3) + iSignum);
                            if (c58448TGhA002.A02) {
                                int i18 = iMax2;
                                if (iMax2 == Integer.MAX_VALUE) {
                                    i18 = 0;
                                }
                                TUX tuxBju2 = uci2.Bju(uAe.AJn(i18, iMax2, i4, true));
                                int iBi02 = uAe.Bi0(tuxBju2);
                                int iAMJ2 = uAe.AMJ(tuxBju2);
                                iArr[i17] = iBi02;
                                i16 += iBi02;
                                iMax = Math.max(iMax, iAMJ2);
                                tuxArr[i17] = tuxBju2;
                            }
                        }
                    }
                    throw AnonymousClass001.A0P("All weights <= 0 should have placeables");
                }
            }
            i7 = (int) (i16 + j2);
            int i19 = i3 - i10;
            if (i7 < 0) {
                i7 = 0;
            }
            if (i7 > i19) {
                i7 = i19;
            }
        }
        int i20 = i10 + i7;
        if (i20 < 0) {
            i20 = 0;
        }
        int iMax3 = Math.max(i20, i);
        int iMax4 = Math.max(iMax, Math.max(i2, 0));
        int[] iArr2 = new int[i6];
        uAe.Chj(ucg, iArr, iArr2, iMax3);
        return uAe.ChH(ucg, iArr2, tuxArr, iMax3, iMax4);
    }
}
