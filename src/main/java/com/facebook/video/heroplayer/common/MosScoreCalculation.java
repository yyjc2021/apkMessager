package com.facebook.video.heroplayer.common;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Map;
import java.util.TreeMap;
import p000X.AbstractC103564sq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C132756Mc;
import p000X.C18N;
import p000X.C6PB;

/* loaded from: classes4.dex */
public abstract class MosScoreCalculation {
    public static float A00(C132756Mc c132756Mc, int i, boolean z) {
        C6PB c6pbA00 = C6PB.A00(c132756Mc);
        String str = c6pbA00.A04;
        String str2 = str != null ? str : "";
        String str3 = c6pbA00.A05;
        String str4 = str3 != null ? str3 : "";
        if (!z || str2.isEmpty()) {
            str2 = str4;
        }
        return A02(A03(str2), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0044  */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [float] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float A01(String str, int i, int i2) throws NumberFormatException {
        Integer numValueOf;
        int iIntValue;
        int iA01;
        int i3 = i;
        if (str != null && !str.equals("")) {
            int i4 = i2;
            int i5 = 0;
            AbstractC103564sq.A02("com.facebook.video.heroplayer.common.MosScoreCalculation", "Called getResolutionPLabelExact with width %d, height %d", AnonymousClass001.A1a(Integer.valueOf(i3), i2));
            if (i3 == 0 || i2 == 0) {
                numValueOf = Integer.valueOf(i5);
                iIntValue = numValueOf.intValue();
                if (iIntValue > 0) {
                    String[] strArrSplit = str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    int length = strArrSplit.length;
                    int i6 = 0;
                    int i7 = -1;
                    float f = -1.0f;
                    float f2 = strArrSplit;
                    while (true) {
                        if (i6 >= length) {
                            f2 = -1082130432;
                            iA01 = -1;
                            break;
                        }
                        String str2 = f2[i6];
                        String[] strArrSplit2 = str2.split(":");
                        if (strArrSplit2.length != 2) {
                            AbstractC103564sq.A02("com.facebook.video.heroplayer.common.MosScoreCalculation", "Skipped unsupported most score format %s", str2);
                        } else {
                            try {
                                iA01 = AbstractC93734aB.A01(0, strArrSplit2);
                                if (iA01 > iIntValue) {
                                    f2 = Float.parseFloat(strArrSplit2[1]);
                                    break;
                                }
                                f = Float.parseFloat(strArrSplit2[1]);
                                i7 = iA01;
                            } catch (NumberFormatException unused) {
                                AbstractC103564sq.A02("com.facebook.video.heroplayer.common.MosScoreCalculation", "Skipped unsupported most score format %s", str2);
                            }
                        }
                        i6++;
                        f2 = f2;
                    }
                    if (i7 == -1 && iA01 == -1) {
                        return -1.0f;
                    }
                    AbstractC103564sq.A02("com.facebook.video.heroplayer.common.MosScoreCalculation", "pLabel %s, lowerQualityLabel %s, lowerMosScore %s, upperQualityLabel %s, upperMosScore %s ", Integer.valueOf(iIntValue), Integer.valueOf(i7), Float.valueOf(f), Integer.valueOf(iA01), Float.valueOf(f2));
                    float f3 = 0.0f;
                    if (i7 != -1) {
                        if (iA01 != -1 && i7 != iA01) {
                            f += ((iIntValue - i7) * (f2 - f)) / (iA01 - i7);
                            if (f > 0.0f) {
                                f3 = 100.0f;
                                if (f >= 100.0f) {
                                }
                            }
                        }
                        return f;
                    }
                    if (iA01 != -1) {
                        return f2;
                    }
                    return f3;
                }
            } else {
                if (i3 < i2) {
                    i4 = i3;
                    i3 = i2;
                }
                float f4 = i3;
                if (f4 / i4 > 1.7777778f) {
                    i5 = (int) (f4 / 1.7777778f);
                    numValueOf = Integer.valueOf(i5);
                    iIntValue = numValueOf.intValue();
                    if (iIntValue > 0) {
                    }
                } else {
                    numValueOf = Integer.valueOf(i4);
                    iIntValue = numValueOf.intValue();
                    if (iIntValue > 0) {
                    }
                }
            }
        }
        return -1.0f;
    }

    public static float A02(TreeMap treeMap, int i) {
        Object value;
        if (treeMap.isEmpty()) {
            return 0.0f;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (treeMap.containsKey(numValueOf)) {
            value = treeMap.get(numValueOf);
        } else {
            Map.Entry entryLowerEntry = treeMap.lowerEntry(numValueOf);
            Map.Entry entryHigherEntry = treeMap.higherEntry(numValueOf);
            if (entryLowerEntry == null) {
                value = entryHigherEntry.getValue();
            } else {
                if (entryHigherEntry != null) {
                    return C18N.A00(entryHigherEntry.getValue()) + (((AnonymousClass001.A01(entryHigherEntry.getKey()) - i) * (C18N.A00(entryLowerEntry.getValue()) - C18N.A00(entryHigherEntry.getValue()))) / (AnonymousClass001.A01(entryHigherEntry.getKey()) - AnonymousClass001.A01(entryLowerEntry.getKey())));
                }
                value = entryLowerEntry.getValue();
            }
        }
        return C18N.A00(value);
    }

    public static TreeMap A03(String str) {
        TreeMap treeMap = new TreeMap();
        try {
            for (String str2 : str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)) {
                String[] strArrSplit = str2.split(":");
                if (strArrSplit.length != 2) {
                    throw AbstractC10760Rg.A04("Ill formatted string:", str2);
                }
                treeMap.put(Integer.valueOf(AbstractC93734aB.A01(0, strArrSplit)), Float.valueOf(Float.parseFloat(strArrSplit[1])));
            }
            return treeMap;
        } catch (NumberFormatException | IllegalArgumentException unused) {
            treeMap.clear();
            return treeMap;
        }
    }
}
