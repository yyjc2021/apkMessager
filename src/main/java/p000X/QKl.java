package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;

/* loaded from: classes10.dex */
public final class QKl {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public long A04;
    public long A05;
    public FilterModel A06;
    public boolean A07;
    public boolean A08;

    public static final float A00(QKl qKl, long j) {
        if (!qKl.A08) {
            return 0.0f;
        }
        if (qKl.A07) {
            return 0.5f;
        }
        return j < qKl.A05 ? qKl.A01 : j > qKl.A04 ? qKl.A03 : qKl.A01 + (((j - r3) * qKl.A02) / qKl.A00);
    }
}
