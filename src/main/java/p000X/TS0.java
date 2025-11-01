package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TS0 {
    public C59559TsO A00;

    public static float A00(TGa tGa, TGa tGa2, TS0 ts0) {
        int i = (int) tGa.A00;
        int i2 = (int) tGa.A01;
        int i3 = (int) tGa2.A00;
        int i4 = (int) tGa2.A01;
        float fA02 = A02(ts0, i, i2, i3, i4);
        float fA022 = A02(ts0, i3, i4, i, i2);
        return Float.isNaN(fA02) ? fA022 / 7.0f : Float.isNaN(fA022) ? fA02 / 7.0f : (fA02 + fA022) / 14.0f;
    }

    public static float A01(TS0 ts0, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3;
        int i8 = i;
        boolean z = false;
        int i9 = i2;
        int i10 = i4;
        if (AbstractC36435HSq.A0D(i4, i2) > AbstractC36435HSq.A0D(i7, i8)) {
            z = true;
            i9 = i8;
            i8 = i2;
            i10 = i7;
            i7 = i4;
        }
        int iA0D = AbstractC36435HSq.A0D(i7, i8);
        int i11 = i10 - i9;
        int iAbs = Math.abs(i11);
        int i12 = (-iA0D) / 2;
        int i13 = i8 < i7 ? 1 : -1;
        int i14 = i9 < i10 ? 1 : -1;
        int i15 = i7 + i13;
        int i16 = i9;
        int i17 = 0;
        for (int i18 = i8; i18 != i15; i18 += i13) {
            int i19 = i18;
            int i20 = i16;
            if (z) {
                i19 = i16;
                i20 = i18;
            }
            if (AnonymousClass001.A1P(i17, 1) == ts0.A00.A03(i19, i20)) {
                if (i17 == 2) {
                    int i21 = i18 - i8;
                    int i22 = i16 - i9;
                    i5 = i21 * i21;
                    i6 = i22 * i22;
                    break;
                }
                i17++;
            }
            i12 += iAbs;
            if (i12 > 0) {
                if (i16 == i10) {
                    break;
                }
                i16 += i14;
                i12 -= iA0D;
            }
        }
        if (i17 != 2) {
            return Float.NaN;
        }
        int i23 = i15 - i8;
        i5 = i23 * i23;
        i6 = i11 * i11;
        return (float) Math.sqrt(i5 + i6);
    }

    public static float A02(TS0 ts0, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float fA01 = A01(ts0, i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = ts0.A00.A02;
            if (i5 >= i7) {
                f = (r1 - i) / (i5 - i);
                i5 = i7 - 1;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i8 = (int) (f4 - ((i4 - i2) * f));
        if (i8 < 0) {
            f3 = i2 - i8;
        } else {
            int i9 = ts0.A00.A00;
            if (i8 < i9) {
                i6 = i8;
                f2 = 1.0f;
                return (fA01 + A01(ts0, i, i2, (int) (i + ((i5 - i) * f2)), i6)) - 1.0f;
            }
            i6 = i9 - 1;
            f4 = i6 - i2;
            f3 = i8 - i2;
        }
        f2 = f4 / f3;
        return (fA01 + A01(ts0, i, i2, (int) (i + ((i5 - i) * f2)), i6)) - 1.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:216:0x044c, code lost:
    
        r23 = 2.0f;
        r16 = r7 / 2.0f;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0457, code lost:
    
        if (p000X.AbstractC56225RyY.A02(r9, r7, r1) >= r16) goto L403;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0459, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x045b, code lost:
    
        if (r1 < 3) goto L455;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x045d, code lost:
    
        r14 = r9[0];
        r1 = r9[1];
        r14 = (r14 + r1) + r9[2];
        r8 = (r11 - r0) - (r1 / 2.0f);
        r2 = (int) r8;
        r1 = r1 * 2;
        r10[0] = 0;
        r10[1] = 0;
        r10[2] = 0;
        r15 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0476, code lost:
    
        if (r15 < 0) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x047c, code lost:
    
        if (r12.A03(r2, r15) == false) goto L456;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x047e, code lost:
    
        r0 = r10[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0480, code lost:
    
        if (r0 > r1) goto L457;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0482, code lost:
    
        r10[1] = r0 + 1;
        r15 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x048b, code lost:
    
        if (r10[1] <= r1) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0492, code lost:
    
        if (r12.A03(r2, r15) != false) goto L461;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0494, code lost:
    
        r0 = r10[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0496, code lost:
    
        if (r0 > r1) goto L462;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0498, code lost:
    
        r10[0] = r0 + 1;
        r15 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x049e, code lost:
    
        if (r15 < 0) goto L463;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x04a3, code lost:
    
        if (r10[0] <= r1) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x04a6, code lost:
    
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x04aa, code lost:
    
        if (r13 >= r0) goto L464;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x04b0, code lost:
    
        if (r12.A03(r2, r13) == false) goto L465;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x04b2, code lost:
    
        r0 = r10[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x04b4, code lost:
    
        if (r0 > r1) goto L466;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x04b6, code lost:
    
        r10[1] = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x04bd, code lost:
    
        if (r13 == r0) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x04c1, code lost:
    
        if (r10[1] <= r1) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x04c6, code lost:
    
        if (r13 >= r0) goto L469;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x04cc, code lost:
    
        if (r12.A03(r2, r13) != false) goto L467;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x04ce, code lost:
    
        r0 = r10[2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x04d0, code lost:
    
        if (r0 > r1) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x04d2, code lost:
    
        r10[2] = r0 + 1;
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x04d9, code lost:
    
        r2 = r10[2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x04db, code lost:
    
        if (r2 > r1) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x04dd, code lost:
    
        r0 = r10[0];
        r1 = r10[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x04eb, code lost:
    
        if ((p000X.AbstractC36435HSq.A0D((r0 + r1) + r2, r14) * 5) >= (r14 * 2)) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x04ed, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x04f4, code lost:
    
        if (p000X.AbstractC56225RyY.A02(r10, r7, r0) >= r16) goto L470;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x04f6, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x04f8, code lost:
    
        if (r0 < 3) goto L472;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x04fa, code lost:
    
        r13 = (r13 - r2) - (r1 / 2.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0501, code lost:
    
        r13 = Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0507, code lost:
    
        if (java.lang.Float.isNaN(r13) != false) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0509, code lost:
    
        r2 = ((r9[0] + r9[1]) + r9[2]) / 3.0f;
        r14 = r26.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x051c, code lost:
    
        if (r14.hasNext() == false) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x051e, code lost:
    
        r0 = (p000X.SSb) r14.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0528, code lost:
    
        if (r0.A00(r2, r13, r8) == false) goto L460;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x052a, code lost:
    
        r9 = (((p000X.TGa) r0).A00 + r8) / 2.0f;
        r1 = (r0.A01 + r13) / 2.0f;
        r8 = r0.A00 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x053f, code lost:
    
        r26.add(new p000X.SSb(r8, r13, r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0549, code lost:
    
        r24 = r24 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x0549, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03fa A[Catch: SSY -> 0x055f, TryCatch #1 {SSY -> 0x055f, blocks: (B:123:0x02aa, B:125:0x02c9, B:127:0x02e4, B:130:0x02fa, B:133:0x0302, B:135:0x030e, B:137:0x0314, B:140:0x031a, B:143:0x0322, B:215:0x0448, B:145:0x0329, B:146:0x032e, B:148:0x0336, B:150:0x033a, B:152:0x035a, B:154:0x0362, B:156:0x0366, B:157:0x036d, B:160:0x0373, B:162:0x037b, B:164:0x037f, B:167:0x0388, B:170:0x038d, B:172:0x0393, B:174:0x039b, B:176:0x039f, B:179:0x03a8, B:184:0x03b1, B:186:0x03b9, B:188:0x03bd, B:189:0x03c4, B:191:0x03ca, B:194:0x03de, B:196:0x03e6, B:198:0x03ea, B:200:0x03f4, B:202:0x03fa, B:203:0x0409, B:205:0x040f, B:207:0x041b, B:279:0x0537, B:208:0x042a, B:209:0x0434, B:210:0x043d, B:213:0x0443, B:216:0x044c, B:217:0x0451, B:219:0x0459, B:221:0x045d, B:223:0x0478, B:225:0x047e, B:227:0x0482, B:228:0x0489, B:231:0x048e, B:233:0x0494, B:235:0x0498, B:238:0x04a1, B:241:0x04a6, B:243:0x04ac, B:245:0x04b2, B:247:0x04b6, B:250:0x04bf, B:255:0x04c8, B:257:0x04ce, B:259:0x04d2, B:260:0x04d9, B:262:0x04dd, B:265:0x04ee, B:267:0x04f6, B:269:0x04fa, B:271:0x0503, B:273:0x0509, B:274:0x0518, B:276:0x051e, B:278:0x052a, B:280:0x053f, B:281:0x0549, B:282:0x054d, B:284:0x0553, B:285:0x055c, B:286:0x055e), top: B:368:0x02aa }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Sfv A03(Map map) throws SSZ, SSY {
        boolean z;
        SSa sSa;
        TGa sSb;
        float f;
        float f2;
        float f3;
        int i;
        int iMax;
        C59559TsO c59559TsO;
        int iMin;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        int i2;
        int i3;
        int i4;
        int i5;
        if (map != null) {
            map.get(EnumC56743SUb.A02);
        }
        C59559TsO c59559TsO2 = this.A00;
        TRo tRo = new TRo();
        tRo.A00 = c59559TsO2;
        tRo.A01 = AnonymousClass001.A0t();
        tRo.A03 = new int[5];
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (map != null) {
            z = map.containsKey(EnumC56743SUb.A04);
        }
        C59559TsO c59559TsO3 = tRo.A00;
        int i6 = c59559TsO3.A00;
        int i7 = c59559TsO3.A02;
        int i8 = (i6 * 3) / 388;
        if (i8 < 3 || z) {
            i8 = 3;
        }
        int[] iArr = new int[5];
        int i9 = i8 - 1;
        boolean zA00 = false;
        while (i9 < i6 && !zA00) {
            int iA01 = 0;
            int i10 = 0;
            do {
                iArr[i10] = 0;
                i10++;
            } while (i10 < 5);
            int i11 = 0;
            int i12 = 0;
            while (i11 < i7) {
                int i13 = i12 & 1;
                if (c59559TsO3.A03(i11, i9)) {
                    if (i13 == 1) {
                        i12++;
                    }
                    AbstractC56224RyX.A1N(iArr, i12);
                } else if (i13 != 0) {
                    AbstractC56224RyX.A1N(iArr, i12);
                } else {
                    if (i12 == 4) {
                        if (TRo.A02(iArr) && TRo.A01(tRo, iArr, i9, i11)) {
                            if (tRo.A02) {
                                zA00 = TRo.A00(tRo);
                            } else {
                                List list = tRo.A01;
                                if (list.size() > 1) {
                                    Iterator it = list.iterator();
                                    SSa sSa2 = null;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        SSa sSa3 = (SSa) it.next();
                                        if (sSa3.A01 >= 2) {
                                            if (sSa2 != null) {
                                                tRo.A02 = true;
                                                iA01 = ((int) (AbstractC165607oQ.A01(((TGa) sSa2).A00, ((TGa) sSa3).A00) - AbstractC165607oQ.A01(((TGa) sSa2).A01, ((TGa) sSa3).A01))) / 2;
                                                break;
                                            }
                                            sSa2 = sSa3;
                                        }
                                    }
                                }
                                int i14 = iArr[2];
                                if (iA01 > i14) {
                                    i9 += (iA01 - i14) - 2;
                                    i11 = i7 - 1;
                                }
                            }
                            iA01 = 0;
                            int i15 = 0;
                            do {
                                iArr[i15] = 0;
                                i15++;
                            } while (i15 < 5);
                            i8 = 2;
                            i12 = 0;
                        } else {
                            iArr[0] = iArr[2];
                            iArr[1] = iArr[3];
                            iArr[2] = iArr[4];
                            iArr[3] = 1;
                            iArr[4] = 0;
                            i12 = 3;
                        }
                    }
                    i12++;
                    AbstractC56224RyX.A1N(iArr, i12);
                }
                i11++;
            }
            if (TRo.A02(iArr) && TRo.A01(tRo, iArr, i9, i7)) {
                i8 = iArr[0];
                if (tRo.A02) {
                    zA00 = TRo.A00(tRo);
                }
            }
            i9 += i8;
        }
        List list2 = tRo.A01;
        int size = list2.size();
        if (size >= 3) {
            float f10 = 0.0f;
            if (size > 3) {
                Iterator it2 = list2.iterator();
                float f11 = 0.0f;
                float f12 = 0.0f;
                while (it2.hasNext()) {
                    float f13 = ((SSa) it2.next()).A00;
                    f11 += f13;
                    f12 += f13 * f13;
                }
                float f14 = f11 / size;
                float fSqrt = (float) Math.sqrt((f12 / r0) - (f14 * f14));
                C59760Twv c59760Twv = new C59760Twv();
                c59760Twv.average = f14;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Collections.sort(list2, c59760Twv);
                float fMax = Math.max(0.2f * f14, fSqrt);
                int i16 = 0;
                while (i16 < list2.size() && list2.size() > 3) {
                    if (AbstractC165607oQ.A01(((SSa) list2.get(i16)).A00, f14) > fMax) {
                        list2.remove(i16);
                        i16--;
                    }
                    i16++;
                }
            }
            if (list2.size() > 3) {
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    f10 += ((SSa) it3.next()).A00;
                }
                C59759Twu c59759Twu = new C59759Twu();
                c59759Twu.average = f10 / list2.size();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Collections.sort(list2, c59759Twu);
                list2.subList(3, list2.size()).clear();
            }
            SSa[] sSaArr = {(SSa) list2.get(0), (SSa) list2.get(1), (SSa) list2.get(2)};
            SSa sSa4 = sSaArr[0];
            SSa sSa5 = sSaArr[1];
            float fA00 = TGa.A00(sSa4, sSa5);
            SSa sSa6 = sSaArr[2];
            float fA002 = TGa.A00(sSa5, sSa6);
            float fA003 = TGa.A00(sSa4, sSa6);
            if (fA002 >= fA00 && fA002 >= fA003) {
                sSa = sSa4;
                sSa4 = sSa5;
            } else if (fA003 >= fA002) {
                sSa = sSa5;
                if (fA003 < fA00) {
                    sSa = sSa6;
                    sSa6 = sSa5;
                }
            }
            SSa sSa7 = sSa6;
            float f15 = ((TGa) sSa).A00;
            float f16 = ((TGa) sSa).A01;
            if (((((TGa) sSa6).A00 - f15) * (((TGa) sSa4).A01 - f16)) - ((((TGa) sSa6).A01 - f16) * (((TGa) sSa4).A00 - f15)) < 0.0f) {
                sSa6 = sSa4;
                sSa4 = sSa7;
            }
            sSaArr[0] = sSa4;
            sSaArr[1] = sSa;
            sSaArr[2] = sSa6;
            SSa sSa8 = sSaArr[0];
            SSa sSa9 = sSaArr[1];
            SSa sSa10 = sSaArr[2];
            float fA004 = (A00(sSa9, sSa10, this) + A00(sSa9, sSa8, this)) / 2.0f;
            if (fA004 >= 1.0f) {
                float fA005 = TGa.A00(sSa9, sSa10) / fA004;
                int i17 = (int) (fA005 + (fA005 < 0.0f ? -0.5f : 0.5f));
                float fA006 = TGa.A00(sSa9, sSa8) / fA004;
                int i18 = ((i17 + ((int) (fA006 + (fA006 < 0.0f ? -0.5f : 0.5f)))) / 2) + 7;
                int i19 = i18 & 3;
                if (i19 == 0) {
                    i18++;
                } else if (i19 == 2) {
                    i18--;
                } else if (i19 != 3) {
                }
                if (i18 % 4 != 1) {
                    throw SSZ.A00();
                }
                try {
                    TWD twdA0B = TWD.A0B((i18 - 17) / 4);
                    int i20 = ((twdA0B.A01 * 4) + 17) - 7;
                    if (twdA0B.A02.length > 0) {
                        float f17 = ((TGa) sSa10).A00;
                        float f18 = ((TGa) sSa9).A00;
                        float f19 = (f17 - f18) + ((TGa) sSa8).A00;
                        float f20 = ((TGa) sSa10).A01;
                        float f21 = ((TGa) sSa9).A01;
                        float f22 = 1.0f - (3.0f / i20);
                        int i21 = (int) (f18 + ((f19 - f18) * f22));
                        int i22 = (int) (f21 + (f22 * (((f20 - f21) + ((TGa) sSa8).A01) - f21)));
                        int i23 = 4;
                        do {
                            try {
                                i = (int) (i23 * fA004);
                                iMax = Math.max(0, i21 - i);
                                c59559TsO = this.A00;
                                iMin = Math.min(c59559TsO.A02 - 1, i21 + i) - iMax;
                                f4 = fA004 * 3.0f;
                            } catch (SSY unused) {
                                i23 <<= 1;
                            }
                            if (iMin >= f4) {
                                int iMax2 = Math.max(0, i22 - i);
                                int i24 = c59559TsO.A00;
                                int iMin2 = Math.min(i24 - 1, i22 + i) - iMax2;
                                if (iMin2 >= f4) {
                                    ArrayList arrayListA0u = AnonymousClass001.A0u(5);
                                    int[] iArr2 = new int[3];
                                    int i25 = iMin + iMax;
                                    int i26 = iMax2 + (iMin2 / 2);
                                    int[] iArr3 = new int[3];
                                    int i27 = 0;
                                    loop9: while (i27 < iMin2) {
                                        int i28 = (i27 + 1) / 2;
                                        if ((i27 & 1) != 0) {
                                            i28 = -i28;
                                        }
                                        int i29 = i28 + i26;
                                        iArr3[0] = 0;
                                        iArr3[1] = 0;
                                        iArr3[2] = 0;
                                        int i30 = iMax;
                                        while (i30 < i25 && !c59559TsO.A03(i30, i29)) {
                                            i30++;
                                        }
                                        int i31 = 0;
                                        while (true) {
                                            if (i30 >= i25) {
                                                break;
                                            }
                                            if (c59559TsO.A03(i30, i29)) {
                                                if (i31 == 1) {
                                                    AbstractC56224RyX.A1N(iArr3, 1);
                                                } else if (i31 == 2) {
                                                    f5 = 2.0f;
                                                    float f23 = fA004 / 2.0f;
                                                    int i32 = 0;
                                                    while (true) {
                                                        if (AbstractC56225RyY.A02(iArr3, fA004, i32) >= f23) {
                                                            break;
                                                        }
                                                        i32++;
                                                        if (i32 >= 3) {
                                                            int i33 = iArr3[0];
                                                            int i34 = iArr3[1];
                                                            int i35 = i33 + i34 + iArr3[2];
                                                            float f24 = (i30 - r0) - (i34 / 2.0f);
                                                            int i36 = (int) f24;
                                                            int i37 = i34 * 2;
                                                            int i38 = i29;
                                                            iArr2[0] = 0;
                                                            iArr2[1] = 0;
                                                            iArr2[2] = 0;
                                                            int i39 = i29;
                                                            while (i39 >= 0) {
                                                                if (!c59559TsO.A03(i36, i39) || (i5 = iArr2[1]) > i37) {
                                                                    if (iArr2[1] <= i37) {
                                                                        while (!c59559TsO.A03(i36, i39) && (i4 = iArr2[0]) <= i37) {
                                                                            iArr2[0] = i4 + 1;
                                                                            i39--;
                                                                            if (i39 < 0) {
                                                                                break;
                                                                            }
                                                                        }
                                                                        if (iArr2[0] <= i37) {
                                                                            while (true) {
                                                                                i38++;
                                                                                if (i38 >= i24 || !c59559TsO.A03(i36, i38) || (i3 = iArr2[1]) > i37) {
                                                                                    break;
                                                                                }
                                                                                iArr2[1] = i3 + 1;
                                                                            }
                                                                            if (i38 != i24 && iArr2[1] <= i37) {
                                                                                while (i38 < i24 && !c59559TsO.A03(i36, i38) && (i2 = iArr2[2]) <= i37) {
                                                                                    iArr2[2] = i2 + 1;
                                                                                    i38++;
                                                                                }
                                                                                int i40 = iArr2[2];
                                                                                if (i40 <= i37) {
                                                                                    int i41 = iArr2[0];
                                                                                    int i42 = iArr2[1];
                                                                                    if (AbstractC36435HSq.A0D(i41 + i42 + i40, i35) * 5 < i35 * 2) {
                                                                                        int i43 = 0;
                                                                                        while (AbstractC56225RyY.A02(iArr2, fA004, i43) < f23) {
                                                                                            i43++;
                                                                                            if (i43 >= 3) {
                                                                                                f9 = (i38 - i40) - (i42 / 2.0f);
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    f9 = Float.NaN;
                                                                    if (!Float.isNaN(f9)) {
                                                                        float f25 = ((iArr3[0] + iArr3[1]) + iArr3[2]) / 3.0f;
                                                                        Iterator it4 = arrayListA0u.iterator();
                                                                        while (it4.hasNext()) {
                                                                            SSb sSb2 = (SSb) it4.next();
                                                                            if (sSb2.A00(f25, f9, f24)) {
                                                                                f6 = (((TGa) sSb2).A00 + f24) / 2.0f;
                                                                                f7 = (sSb2.A01 + f9) / 2.0f;
                                                                                f8 = sSb2.A00 + f25;
                                                                                break loop9;
                                                                            }
                                                                        }
                                                                        arrayListA0u.add(new SSb(f24, f9, f25));
                                                                    }
                                                                } else {
                                                                    iArr2[1] = i5 + 1;
                                                                    i39--;
                                                                }
                                                            }
                                                            f9 = Float.NaN;
                                                            if (!Float.isNaN(f9)) {
                                                            }
                                                        }
                                                    }
                                                    iArr3[0] = iArr3[2];
                                                    iArr3[1] = 1;
                                                    iArr3[2] = 0;
                                                    i31 = 1;
                                                } else {
                                                    i31++;
                                                }
                                                i30++;
                                            } else if (i31 == 1) {
                                                i31 = 2;
                                            }
                                            AbstractC56224RyX.A1N(iArr3, i31);
                                            i30++;
                                        }
                                        sSb = new SSb(f6, f7, f8 / f5);
                                    }
                                    if (!arrayListA0u.isEmpty()) {
                                        sSb = (TGa) arrayListA0u.get(0);
                                        float f26 = i18 - 3.5f;
                                        if (sSb != null) {
                                            f = sSb.A00;
                                            f2 = sSb.A01;
                                            f3 = f26 - 3.0f;
                                        } else {
                                            f = (((TGa) sSa10).A00 - ((TGa) sSa9).A00) + ((TGa) sSa8).A00;
                                            f2 = (((TGa) sSa10).A01 - ((TGa) sSa9).A01) + ((TGa) sSa8).A01;
                                            f3 = f26;
                                        }
                                        float f27 = ((TGa) sSa9).A00;
                                        float f28 = ((TGa) sSa9).A01;
                                        float f29 = ((TGa) sSa10).A00;
                                        float f30 = ((TGa) sSa10).A01;
                                        float f31 = ((TGa) sSa8).A00;
                                        float f32 = ((TGa) sSa8).A01;
                                        TLJ tljA00 = TLJ.A00(3.5f, 3.5f, f26, 3.5f, f3, f3, 3.5f, f26);
                                        float f33 = tljA00.A04;
                                        float f34 = tljA00.A05;
                                        float f35 = tljA00.A07;
                                        float f36 = tljA00.A06;
                                        float f37 = tljA00.A03;
                                        float fA02 = AbstractC56224RyX.A02(f37, f35, f33, f36);
                                        float f38 = tljA00.A02;
                                        float f39 = tljA00.A01;
                                        float f40 = tljA00.A00;
                                        TLJ tlj = new TLJ((f33 * 1.0f) - (f34 * f35), (f34 * f36) - (f37 * 1.0f), fA02, (f38 * f35) - (f39 * 1.0f), AbstractC56224RyX.A02(1.0f, f40, f38, f36), AbstractC56224RyX.A02(f36, f39, f35, f40), AbstractC56224RyX.A02(f39, f34, f38, f33), AbstractC56224RyX.A02(f38, f37, f34, f40), AbstractC56224RyX.A02(f40, f33, f39, f37));
                                        TLJ tljA002 = TLJ.A00(f27, f28, f29, f30, f, f2, f31, f32);
                                        float f41 = tljA002.A00;
                                        float f42 = tlj.A00;
                                        float f43 = tljA002.A03;
                                        float f44 = tlj.A01;
                                        float f45 = tljA002.A06;
                                        float f46 = tlj.A02;
                                        float f47 = (f41 * f42) + (f43 * f44) + (f45 * f46);
                                        float f48 = tlj.A03;
                                        float f49 = tlj.A04;
                                        float f50 = tlj.A05;
                                        float f51 = (f41 * f48) + (f43 * f49) + (f45 * f50);
                                        float f52 = tlj.A06;
                                        float f53 = tlj.A07;
                                        float f54 = tlj.A08;
                                        float f55 = (f41 * f52) + (f43 * f53) + (f45 * f54);
                                        float f56 = tljA002.A01;
                                        float f57 = tljA002.A04;
                                        float f58 = tljA002.A07;
                                        float f59 = (f56 * f42) + (f57 * f44) + (f58 * f46);
                                        float fA01 = AbstractC56224RyX.A01(f56, f48, f57, f49) + (f58 * f50);
                                        float fA012 = (f58 * f54) + AbstractC56224RyX.A01(f56, f52, f57, f53);
                                        float f60 = tljA002.A02;
                                        float f61 = tljA002.A05;
                                        TLJ tlj2 = new TLJ(f47, f51, f55, f59, fA01, fA012, (f46 * 1.0f) + (f42 * f60) + (f44 * f61), AbstractC56224RyX.A01(f48, f60, f49, f61) + (f50 * 1.0f), AbstractC56224RyX.A01(f60, f52, f61, f53) + (1.0f * f54));
                                        if (i18 > 0) {
                                            int i44 = i18;
                                            C59559TsO c59559TsO4 = new C59559TsO(i44, i44);
                                            int i45 = i18 * 2;
                                            float[] fArr = new float[i45];
                                            int i46 = 0;
                                            loop15: do {
                                                float f62 = i46 + 0.5f;
                                                for (int i47 = 0; i47 < i45; i47 += 2) {
                                                    fArr[i47] = (i47 / 2) + 0.5f;
                                                    fArr[i47 + 1] = f62;
                                                }
                                                float f63 = tlj2.A00;
                                                float f64 = tlj2.A01;
                                                float f65 = tlj2.A02;
                                                float f66 = tlj2.A03;
                                                float f67 = tlj2.A04;
                                                float f68 = tlj2.A05;
                                                float f69 = tlj2.A06;
                                                float f70 = tlj2.A07;
                                                float f71 = tlj2.A08;
                                                for (int i48 = 0; i48 < i45; i48 += 2) {
                                                    float f72 = fArr[i48];
                                                    int i49 = i48 + 1;
                                                    float f73 = fArr[i49];
                                                    float fA013 = AbstractC56224RyX.A01(f65, f72, f68, f73) + f71;
                                                    fArr[i48] = (AbstractC56224RyX.A01(f63, f72, f66, f73) + f69) / fA013;
                                                    fArr[i49] = (AbstractC56224RyX.A01(f72, f64, f73, f67) + f70) / fA013;
                                                }
                                                int i50 = c59559TsO2.A02;
                                                int i51 = c59559TsO2.A00;
                                                boolean z2 = true;
                                                for (int i52 = 0; i52 < i45 && z2; i52 += 2) {
                                                    int i53 = (int) fArr[i52];
                                                    int i54 = (int) fArr[i52 + 1];
                                                    if (i53 < -1 || i53 > i50 || i54 < -1 || i54 > i51) {
                                                        break loop15;
                                                    }
                                                    if (i53 == -1) {
                                                        fArr[i52] = 0.0f;
                                                    } else if (i53 == i50) {
                                                        fArr[i52] = i50 - 1;
                                                    } else {
                                                        z2 = false;
                                                        if (i54 != -1) {
                                                            fArr[i52 + 1] = 0.0f;
                                                        } else if (i54 == i51) {
                                                            fArr[i52 + 1] = i51 - 1;
                                                        }
                                                        z2 = true;
                                                    }
                                                    z2 = true;
                                                    if (i54 != -1) {
                                                    }
                                                    z2 = true;
                                                }
                                                boolean z3 = true;
                                                for (int i55 = i45 - 2; i55 >= 0 && z3; i55 -= 2) {
                                                    int i56 = (int) fArr[i55];
                                                    int i57 = (int) fArr[i55 + 1];
                                                    if (i56 >= -1 && i56 <= i50 && i57 >= -1 && i57 <= i51) {
                                                        if (i56 == -1) {
                                                            fArr[i55] = 0.0f;
                                                        } else if (i56 == i50) {
                                                            fArr[i55] = i50 - 1;
                                                        } else {
                                                            z3 = false;
                                                            if (i57 != -1) {
                                                                fArr[i55 + 1] = 0.0f;
                                                            } else if (i57 == i51) {
                                                                fArr[i55 + 1] = i51 - 1;
                                                            }
                                                            z3 = true;
                                                        }
                                                        z3 = true;
                                                        if (i57 != -1) {
                                                        }
                                                        z3 = true;
                                                    }
                                                }
                                                for (int i58 = 0; i58 < i45; i58 += 2) {
                                                    try {
                                                        if (c59559TsO2.A03((int) fArr[i58], (int) fArr[i58 + 1])) {
                                                            c59559TsO4.A01(i58 / 2, i46);
                                                        }
                                                    } catch (ArrayIndexOutOfBoundsException unused2) {
                                                        throw SSY.A00;
                                                    }
                                                }
                                                i46++;
                                            } while (i46 < i18);
                                            TGa[] tGaArr = sSb == null ? new TGa[]{sSa8, sSa9, sSa10} : new TGa[]{sSa8, sSa9, sSa10, sSb};
                                            Sfv sfv = new Sfv();
                                            sfv.A00 = c59559TsO4;
                                            sfv.A01 = tGaArr;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            return sfv;
                                        }
                                    }
                                }
                            }
                            throw SSY.A00;
                        } while (i23 <= 16);
                        sSb = null;
                        float f262 = i18 - 3.5f;
                        if (sSb != null) {
                        }
                        float f272 = ((TGa) sSa9).A00;
                        float f282 = ((TGa) sSa9).A01;
                        float f292 = ((TGa) sSa10).A00;
                        float f302 = ((TGa) sSa10).A01;
                        float f312 = ((TGa) sSa8).A00;
                        float f322 = ((TGa) sSa8).A01;
                        TLJ tljA003 = TLJ.A00(3.5f, 3.5f, f262, 3.5f, f3, f3, 3.5f, f262);
                        float f332 = tljA003.A04;
                        float f342 = tljA003.A05;
                        float f352 = tljA003.A07;
                        float f362 = tljA003.A06;
                        float f372 = tljA003.A03;
                        float fA022 = AbstractC56224RyX.A02(f372, f352, f332, f362);
                        float f382 = tljA003.A02;
                        float f392 = tljA003.A01;
                        float f402 = tljA003.A00;
                        TLJ tlj3 = new TLJ((f332 * 1.0f) - (f342 * f352), (f342 * f362) - (f372 * 1.0f), fA022, (f382 * f352) - (f392 * 1.0f), AbstractC56224RyX.A02(1.0f, f402, f382, f362), AbstractC56224RyX.A02(f362, f392, f352, f402), AbstractC56224RyX.A02(f392, f342, f382, f332), AbstractC56224RyX.A02(f382, f372, f342, f402), AbstractC56224RyX.A02(f402, f332, f392, f372));
                        TLJ tljA0022 = TLJ.A00(f272, f282, f292, f302, f, f2, f312, f322);
                        float f412 = tljA0022.A00;
                        float f422 = tlj3.A00;
                        float f432 = tljA0022.A03;
                        float f442 = tlj3.A01;
                        float f452 = tljA0022.A06;
                        float f462 = tlj3.A02;
                        float f472 = (f412 * f422) + (f432 * f442) + (f452 * f462);
                        float f482 = tlj3.A03;
                        float f492 = tlj3.A04;
                        float f502 = tlj3.A05;
                        float f512 = (f412 * f482) + (f432 * f492) + (f452 * f502);
                        float f522 = tlj3.A06;
                        float f532 = tlj3.A07;
                        float f542 = tlj3.A08;
                        float f552 = (f412 * f522) + (f432 * f532) + (f452 * f542);
                        float f562 = tljA0022.A01;
                        float f572 = tljA0022.A04;
                        float f582 = tljA0022.A07;
                        float f592 = (f562 * f422) + (f572 * f442) + (f582 * f462);
                        float fA014 = AbstractC56224RyX.A01(f562, f482, f572, f492) + (f582 * f502);
                        float fA0122 = (f582 * f542) + AbstractC56224RyX.A01(f562, f522, f572, f532);
                        float f602 = tljA0022.A02;
                        float f612 = tljA0022.A05;
                        TLJ tlj22 = new TLJ(f472, f512, f552, f592, fA014, fA0122, (f462 * 1.0f) + (f422 * f602) + (f442 * f612), AbstractC56224RyX.A01(f482, f602, f492, f612) + (f502 * 1.0f), AbstractC56224RyX.A01(f602, f522, f612, f532) + (1.0f * f542));
                        if (i18 > 0) {
                        }
                    } else {
                        sSb = null;
                        float f2622 = i18 - 3.5f;
                        if (sSb != null) {
                        }
                        float f2722 = ((TGa) sSa9).A00;
                        float f2822 = ((TGa) sSa9).A01;
                        float f2922 = ((TGa) sSa10).A00;
                        float f3022 = ((TGa) sSa10).A01;
                        float f3122 = ((TGa) sSa8).A00;
                        float f3222 = ((TGa) sSa8).A01;
                        TLJ tljA0032 = TLJ.A00(3.5f, 3.5f, f2622, 3.5f, f3, f3, 3.5f, f2622);
                        float f3322 = tljA0032.A04;
                        float f3422 = tljA0032.A05;
                        float f3522 = tljA0032.A07;
                        float f3622 = tljA0032.A06;
                        float f3722 = tljA0032.A03;
                        float fA0222 = AbstractC56224RyX.A02(f3722, f3522, f3322, f3622);
                        float f3822 = tljA0032.A02;
                        float f3922 = tljA0032.A01;
                        float f4022 = tljA0032.A00;
                        TLJ tlj32 = new TLJ((f3322 * 1.0f) - (f3422 * f3522), (f3422 * f3622) - (f3722 * 1.0f), fA0222, (f3822 * f3522) - (f3922 * 1.0f), AbstractC56224RyX.A02(1.0f, f4022, f3822, f3622), AbstractC56224RyX.A02(f3622, f3922, f3522, f4022), AbstractC56224RyX.A02(f3922, f3422, f3822, f3322), AbstractC56224RyX.A02(f3822, f3722, f3422, f4022), AbstractC56224RyX.A02(f4022, f3322, f3922, f3722));
                        TLJ tljA00222 = TLJ.A00(f2722, f2822, f2922, f3022, f, f2, f3122, f3222);
                        float f4122 = tljA00222.A00;
                        float f4222 = tlj32.A00;
                        float f4322 = tljA00222.A03;
                        float f4422 = tlj32.A01;
                        float f4522 = tljA00222.A06;
                        float f4622 = tlj32.A02;
                        float f4722 = (f4122 * f4222) + (f4322 * f4422) + (f4522 * f4622);
                        float f4822 = tlj32.A03;
                        float f4922 = tlj32.A04;
                        float f5022 = tlj32.A05;
                        float f5122 = (f4122 * f4822) + (f4322 * f4922) + (f4522 * f5022);
                        float f5222 = tlj32.A06;
                        float f5322 = tlj32.A07;
                        float f5422 = tlj32.A08;
                        float f5522 = (f4122 * f5222) + (f4322 * f5322) + (f4522 * f5422);
                        float f5622 = tljA00222.A01;
                        float f5722 = tljA00222.A04;
                        float f5822 = tljA00222.A07;
                        float f5922 = (f5622 * f4222) + (f5722 * f4422) + (f5822 * f4622);
                        float fA0142 = AbstractC56224RyX.A01(f5622, f4822, f5722, f4922) + (f5822 * f5022);
                        float fA01222 = (f5822 * f5422) + AbstractC56224RyX.A01(f5622, f5222, f5722, f5322);
                        float f6022 = tljA00222.A02;
                        float f6122 = tljA00222.A05;
                        TLJ tlj222 = new TLJ(f4722, f5122, f5522, f5922, fA0142, fA01222, (f4622 * 1.0f) + (f4222 * f6022) + (f4422 * f6122), AbstractC56224RyX.A01(f4822, f6022, f4922, f6122) + (f5022 * 1.0f), AbstractC56224RyX.A01(f6022, f5222, f6122, f5322) + (1.0f * f5422));
                        if (i18 > 0) {
                        }
                    }
                } catch (IllegalArgumentException unused3) {
                    throw SSZ.A00();
                }
            }
        }
        throw SSY.A00;
    }
}
