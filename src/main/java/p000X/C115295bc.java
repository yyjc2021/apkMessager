package p000X;

import java.io.Serializable;

/* renamed from: X.5bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115295bc implements Serializable {
    public static final long serialVersionUID = 8153954923060974396L;
    public final float cellExcellentHighWaterMarkMultiplier;
    public final float cellExcellentLowWaterMarkMultiplier;
    public final int cellExcellentMaxHighWaterMarkMs;
    public final int cellExcellentMaxLowWaterMarkMs;
    public final int cellExcellentMinHighWaterMarkMs;
    public final int cellExcellentMinLowWaterMarkMs;
    public final int cellHighWaterMarkDeltaMs;
    public final float cellLowWaterMarkMultiplier;
    public final int cellMaxLowWaterMarkMs;
    public final int cellMinLowWaterMarkMs;
    public final boolean enableTuningOnCellExcellent;
    public final float waterMarkHighMultiplier;
    public final float waterMarkLowMultiplier;
    public final int wifiHighWaterMarkDeltaMs;
    public final float wifiLowWaterMarkMultiplier;
    public final int wifiMaxLowWaterMarkMs;
    public final int wifiMinLowWaterMarkMs;

    public C115295bc(float f, float f2, float f3, float f4, float f5, float f6, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z) {
        this.wifiMinLowWaterMarkMs = i;
        this.wifiMaxLowWaterMarkMs = i2;
        this.wifiLowWaterMarkMultiplier = f;
        this.wifiHighWaterMarkDeltaMs = i3;
        this.cellMinLowWaterMarkMs = i4;
        this.cellMaxLowWaterMarkMs = i5;
        this.cellLowWaterMarkMultiplier = f2;
        this.cellHighWaterMarkDeltaMs = i6;
        this.waterMarkLowMultiplier = f3;
        this.waterMarkHighMultiplier = f4;
        this.enableTuningOnCellExcellent = z;
        this.cellExcellentMinLowWaterMarkMs = i7;
        this.cellExcellentMaxLowWaterMarkMs = i8;
        this.cellExcellentLowWaterMarkMultiplier = f5;
        this.cellExcellentMinHighWaterMarkMs = i9;
        this.cellExcellentMaxHighWaterMarkMs = i10;
        this.cellExcellentHighWaterMarkMultiplier = f6;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WifiMinLowWaterMarkMs=");
        sbA0k.append(this.wifiMinLowWaterMarkMs);
        sbA0k.append(",WifiMaxLowWaterMarkMs=");
        sbA0k.append(this.wifiMaxLowWaterMarkMs);
        sbA0k.append(",WifiLowWaterMarkMultiplier=");
        sbA0k.append(this.wifiLowWaterMarkMultiplier);
        sbA0k.append(",WifiHighWaterMarkDeltaMs=");
        sbA0k.append(this.wifiHighWaterMarkDeltaMs);
        sbA0k.append(",CellMinLowWaterMarkMs=");
        sbA0k.append(this.cellMinLowWaterMarkMs);
        sbA0k.append(",CellMaxLowWaterMarkMs=");
        sbA0k.append(this.cellMaxLowWaterMarkMs);
        sbA0k.append(",CellLowWaterMarkMultiplier=");
        sbA0k.append(this.cellLowWaterMarkMultiplier);
        sbA0k.append(",CellHighWaterMarkDeltaMs=");
        sbA0k.append(this.cellHighWaterMarkDeltaMs);
        sbA0k.append(",WaterMarkLowMultipler=");
        sbA0k.append(this.waterMarkLowMultiplier);
        sbA0k.append(",WaterMarkHighMultipler=");
        sbA0k.append(this.waterMarkHighMultiplier);
        return sbA0k.toString();
    }
}
