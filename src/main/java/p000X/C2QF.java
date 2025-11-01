package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: X.2QF */
/* loaded from: classes2.dex */
public abstract class C2QF {
    public static final Comparator A00 = new C62702se(0);

    /* JADX WARN: Code restructure failed: missing block: B:170:0x00f6, code lost:
    
        r12 = (r1.A02 - r1.A03) - (r1.A00 - r1.A01);
        r16 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0105, code lost:
    
        if ((r12 % 2) != 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0107, code lost:
    
        r16 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0109, code lost:
    
        r11 = -r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x010c, code lost:
    
        if (r11 > r7) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0110, code lost:
    
        if (r11 == r11) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0112, code lost:
    
        if (r11 == r7) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x011e, code lost:
    
        if (r2[(r11 + 1) + r4] >= r2[(r11 - 1) + r4]) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0120, code lost:
    
        r13 = r2[(r11 + 1) + r4];
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0126, code lost:
    
        r8 = r1.A00 - ((r1.A02 - r9) - r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x012d, code lost:
    
        if (r7 == 0) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x012f, code lost:
    
        r6 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0131, code lost:
    
        if (r9 == r13) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0133, code lost:
    
        r6 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0136, code lost:
    
        if (r9 <= r1.A03) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x013a, code lost:
    
        if (r8 <= r1.A01) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0146, code lost:
    
        if (r21.A05(r9 - 1, r8 - 1) == false) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0148, code lost:
    
        r9 = r9 - 1;
        r8 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x014d, code lost:
    
        r2[r11 + r4] = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0151, code lost:
    
        if (r16 == false) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0153, code lost:
    
        r14 = r12 - r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0157, code lost:
    
        if (r14 < r11) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0159, code lost:
    
        if (r14 > r7) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x015e, code lost:
    
        if (r3[r14 + r4] < r9) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0160, code lost:
    
        r7 = new p000X.C82793si();
        r7.A02 = r9;
        r7.A03 = r8;
        r7.A00 = r13;
        r7.A01 = r6;
        r7.A04 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x01dd, code lost:
    
        r11 = r11 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x01e1, code lost:
    
        r13 = r2[(r11 - 1) + r4];
        r9 = r13 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x01ea, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2QH A00(C45T c45t, boolean z) {
        int i;
        C82793si c82793si;
        int i2;
        int i3;
        int i4;
        int i5;
        int iA03 = c45t.A03();
        int iA02 = c45t.A02();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C2QG c2qg = new C2QG();
        c2qg.A03 = 0;
        c2qg.A02 = iA03;
        c2qg.A01 = 0;
        c2qg.A00 = iA02;
        arrayList2.add(c2qg);
        int i6 = ((((iA03 + iA02) + 1) / 2) * 2) + 1;
        int[] iArr = new int[i6];
        int i7 = i6 / 2;
        int[] iArr2 = new int[i6];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C2QG c2qg2 = (C2QG) arrayList2.remove(arrayList2.size() - 1);
            int i8 = c2qg2.A02;
            int i9 = c2qg2.A03;
            int i10 = i8 - i9;
            if (i10 >= 1 && (i = c2qg2.A00 - c2qg2.A01) >= 1) {
                int i11 = ((i10 + i) + 1) / 2;
                int i12 = i7 + 1;
                iArr[i12] = i9;
                iArr2[i12] = i8;
                int i13 = 0;
                while (i13 < i11) {
                    int i14 = (c2qg2.A02 - c2qg2.A03) - (c2qg2.A00 - c2qg2.A01);
                    boolean z2 = Math.abs(i14) % 2 == 1;
                    int i15 = -i13;
                    while (true) {
                        if (i15 > i13) {
                            break;
                        }
                        if (i15 == i15 || (i15 != i13 && iArr[i15 + 1 + i7] > iArr[(i15 - 1) + i7])) {
                            i3 = iArr[i15 + 1 + i7];
                            i4 = i3;
                        } else {
                            i3 = iArr[(i15 - 1) + i7];
                            i4 = i3 + 1;
                        }
                        int i16 = (c2qg2.A01 + (i4 - c2qg2.A03)) - i15;
                        if (i13 != 0) {
                            int i17 = i16 - 1;
                            if (i4 != i3) {
                                i17 = i16;
                            }
                            while (i4 < c2qg2.A02 && i16 < c2qg2.A00 && c45t.A05(i4, i16)) {
                                i4++;
                                i16++;
                            }
                            iArr[i15 + i7] = i4;
                            if (z2 && (i5 = i14 - i15) >= i15 + 1 && i5 <= i13 - 1 && iArr2[i5 + i7] <= i4) {
                                c82793si = new C82793si();
                                c82793si.A02 = i3;
                                c82793si.A03 = i17;
                                c82793si.A00 = i4;
                                c82793si.A01 = i16;
                                c82793si.A04 = false;
                                break;
                            }
                            i15 += 2;
                        }
                    }
                    int i18 = c82793si.A00;
                    int i19 = c82793si.A02;
                    int i20 = i18 - i19;
                    int i21 = c82793si.A01;
                    int i22 = c82793si.A03;
                    int i23 = i21 - i22;
                    int iMin = Math.min(i20, i23);
                    if (iMin > 0) {
                        if (i23 == i20) {
                            i2 = i19;
                            iMin = i20;
                        } else if (c82793si.A04) {
                            i2 = i19;
                        } else {
                            i2 = i19 + 1;
                            if (i23 > i20) {
                                i2 = i19;
                                i22++;
                            }
                        }
                        arrayList.add(new C2QI(i2, i22, iMin));
                    }
                    C2QG c2qg3 = arrayList3.isEmpty() ? new C2QG() : (C2QG) arrayList3.remove(arrayList3.size() - 1);
                    c2qg3.A03 = c2qg2.A03;
                    c2qg3.A01 = c2qg2.A01;
                    c2qg3.A02 = c82793si.A02;
                    c2qg3.A00 = c82793si.A03;
                    arrayList2.add(c2qg3);
                    c2qg2.A02 = c2qg2.A02;
                    c2qg2.A00 = c2qg2.A00;
                    c2qg2.A03 = c82793si.A00;
                    c2qg2.A01 = c82793si.A01;
                    arrayList2.add(c2qg2);
                }
            }
            arrayList3.add(c2qg2);
        }
        Collections.sort(arrayList, A00);
        return new C2QH(c45t, arrayList, iArr, iArr2, z);
    }
}
