package com.facebook.quicklog;

import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import p000X.AbstractC10760Rg;

/* loaded from: classes2.dex */
public class JNIMethodsBridge {
    public static void markerPoint(int i, int i2, String str, String[] strArr, int i3, long j, boolean z, QuickPerformanceLogger quickPerformanceLogger) {
        if (quickPerformanceLogger != null) {
            int length = strArr.length;
            if (length % 3 == 0) {
                MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(i, i2);
                markerEditorWithMarker.withLevel(i3);
                PointEditor pointEditorPointShouldIncludeMetadata = markerEditorWithMarker.pointEditor(str).pointCustomTimestamp(j).pointShouldIncludeMetadata(z);
                for (int i4 = 0; i4 < length; i4 += 3) {
                    String str2 = strArr[i4];
                    String str3 = strArr[i4 + 1];
                    String str4 = strArr[i4 + 2];
                    switch (str4.hashCode()) {
                        case 49:
                            if (!str4.equals(ConstantsKt.CAMERA_ID_BACK)) {
                                throw AbstractC10760Rg.A04("Type entry is not supported: ", str4);
                            }
                            pointEditorPointShouldIncludeMetadata.addPointData(str2, str3);
                            break;
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            if (!str4.equals("2")) {
                                throw AbstractC10760Rg.A04("Type entry is not supported: ", str4);
                            }
                            pointEditorPointShouldIncludeMetadata.addPointData(str2, Long.parseLong(str3));
                            break;
                        case 51:
                            if (!str4.equals("3")) {
                                throw AbstractC10760Rg.A04("Type entry is not supported: ", str4);
                            }
                            pointEditorPointShouldIncludeMetadata.addPointData(str2, Double.parseDouble(str3));
                            break;
                        case 52:
                            if (!str4.equals("4")) {
                                throw AbstractC10760Rg.A04("Type entry is not supported: ", str4);
                            }
                            pointEditorPointShouldIncludeMetadata.addPointData(str2, !ConstantsKt.CAMERA_ID_FRONT.equals(str3));
                            break;
                        case 53:
                            if (!str4.equals("5")) {
                                throw AbstractC10760Rg.A04("Type entry is not supported: ", str4);
                            }
                            pointEditorPointShouldIncludeMetadata.addPointData(str2, str3.split(",,,"));
                            break;
                        case 54:
                            if (!str4.equals("6")) {
                                throw AbstractC10760Rg.A04("Type entry is not supported: ", str4);
                            }
                            String[] strArrSplit = str3.split(",,,");
                            int length2 = strArrSplit.length;
                            long[] jArr = new long[length2];
                            for (int i5 = 0; i5 < length2; i5++) {
                                jArr[i5] = Long.parseLong(strArrSplit[i5]);
                            }
                            pointEditorPointShouldIncludeMetadata.addPointData(str2, jArr);
                            break;
                        case 55:
                            if (!str4.equals("7")) {
                                throw AbstractC10760Rg.A04("Type entry is not supported: ", str4);
                            }
                            String[] strArrSplit2 = str3.split(",,,");
                            int length3 = strArrSplit2.length;
                            double[] dArr = new double[length3];
                            for (int i6 = 0; i6 < length3; i6++) {
                                dArr[i6] = Double.parseDouble(strArrSplit2[i6]);
                            }
                            pointEditorPointShouldIncludeMetadata.addPointData(str2, dArr);
                            break;
                        case C0251MC.android_payment.__CONFIG__ /* 56 */:
                            if (!str4.equals("8")) {
                                throw AbstractC10760Rg.A04("Type entry is not supported: ", str4);
                            }
                            String[] strArrSplit3 = str3.split(",,,");
                            int length4 = strArrSplit3.length;
                            boolean[] zArr = new boolean[length4];
                            for (int i7 = 0; i7 < length4; i7++) {
                                zArr[i7] = ConstantsKt.CAMERA_ID_BACK.equals(strArrSplit3[i7]);
                            }
                            pointEditorPointShouldIncludeMetadata.addPointData(str2, zArr);
                            break;
                        default:
                            throw AbstractC10760Rg.A04("Type entry is not supported: ", str4);
                    }
                }
                pointEditorPointShouldIncludeMetadata.pointEditingCompleted().markerEditingCompleted();
            }
        }
    }

    public static void markerPoint(int i, int i2, String str, String str2, int i3, long j, QuickPerformanceLogger quickPerformanceLogger) {
        if (quickPerformanceLogger != null) {
            MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(i, i2);
            markerEditorWithMarker.withLevel(i3);
            markerEditorWithMarker.pointEditor(str).addPointData("__key", str2).pointCustomTimestamp(j).pointEditingCompleted().markerEditingCompleted();
        }
    }

    public static void markerPoint(int i, int i2, String str, int i3, long j, QuickPerformanceLogger quickPerformanceLogger) {
        if (quickPerformanceLogger != null) {
            MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(i, i2);
            markerEditorWithMarker.withLevel(i3);
            markerEditorWithMarker.pointEditor(str).pointCustomTimestamp(j).pointEditingCompleted().markerEditingCompleted();
        }
    }
}
