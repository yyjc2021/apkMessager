package p000X;

import java.io.Serializable;

/* renamed from: X.5bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115405bn implements Serializable {
    public static final long serialVersionUID = 1663511998052L;
    public final int cell2GValue;
    public final int cell3GValue;
    public final int cell4GValue;
    public final int defaultValue;
    public final int degradedValue;
    public final int excellentValue;
    public final int goodValue;
    public final int moderateValue;
    public final int poorValue;
    public final boolean useMLPrediction;
    public final boolean useNetworkQuality;
    public final boolean useNetworkQualityWifiOnly;
    public final boolean useNetworkType;
    public final boolean useSmartPlayerDecision;
    public final int wifiValue;

    public C115405bn(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5, int i6) {
        this.useNetworkQuality = z;
        this.useNetworkType = false;
        this.useNetworkQualityWifiOnly = false;
        this.useMLPrediction = false;
        this.useSmartPlayerDecision = z2;
        this.excellentValue = i3;
        this.goodValue = i4;
        this.moderateValue = i5;
        this.poorValue = i6;
        this.degradedValue = i2;
        this.wifiValue = 0;
        this.cell4GValue = 0;
        this.cell3GValue = 0;
        this.cell2GValue = 0;
        this.defaultValue = i;
    }

    public C115405bn(C115395bm c115395bm) {
        this.useNetworkQuality = c115395bm.A06;
        this.useNetworkType = false;
        this.useNetworkQualityWifiOnly = false;
        this.useMLPrediction = false;
        this.useSmartPlayerDecision = false;
        this.excellentValue = c115395bm.A02;
        this.goodValue = c115395bm.A03;
        this.moderateValue = c115395bm.A04;
        this.poorValue = c115395bm.A05;
        this.degradedValue = c115395bm.A01;
        this.wifiValue = 0;
        this.cell4GValue = 0;
        this.cell3GValue = 0;
        this.cell2GValue = 0;
        this.defaultValue = c115395bm.A00;
    }
}
