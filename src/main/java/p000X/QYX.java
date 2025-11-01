package p000X;

import com.facebook.inspiration.analytics.mediaaccuracy.model.MediaAccuracyOverlayParamsListDetail;
import com.google.common.collect.ImmutableList;

/* loaded from: classes10.dex */
public final class QYX {
    public int A00;
    public ImmutableList A01 = ImmutableList.m410of();
    public String A02 = "";

    public static MediaAccuracyOverlayParamsListDetail A00() {
        QYX qyx = new QYX();
        qyx.A00 = 0;
        qyx.A01(ImmutableList.m410of());
        qyx.A02 = "DUMMY";
        return new MediaAccuracyOverlayParamsListDetail(qyx);
    }

    public void A01(ImmutableList immutableList) {
        this.A01 = immutableList;
        C2N6.A07(immutableList, "overlayParamsList");
    }
}
