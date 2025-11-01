package p000X;

import android.content.res.Resources;
import com.facebook.graphql.querybuilder.common.ScaleInputPixelRatio;

/* renamed from: X.3wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC84813wv {
    public static int A00() {
        if (Resources.getSystem() == null || Resources.getSystem().getDisplayMetrics() == null) {
            return 0;
        }
        return Resources.getSystem().getDisplayMetrics().densityDpi;
    }

    public static ScaleInputPixelRatio A01() {
        int iA00 = A00();
        return iA00 > 480 ? ScaleInputPixelRatio.NUMBER_4 : iA00 > 320 ? ScaleInputPixelRatio.NUMBER_3 : iA00 > 240 ? ScaleInputPixelRatio.NUMBER_2 : iA00 > 160 ? ScaleInputPixelRatio.NUMBER_1_5 : ScaleInputPixelRatio.NUMBER_1;
    }
}
