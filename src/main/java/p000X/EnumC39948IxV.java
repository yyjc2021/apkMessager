package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39948IxV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39948IxV[] A01;
    public static final EnumC39948IxV A02;
    public static final EnumC39948IxV A03;
    public final IF4 ambientShadow;
    public final EnumC41571rt borderColor;
    public final IF4 keyShadow;
    public final float pressedElevationDip;
    public final float releasedElevationDip;

    static {
        EnumC41571rt enumC41571rt = EnumC41571rt.A0E;
        EnumC41571rt enumC41571rt2 = EnumC41571rt.A27;
        EnumC39948IxV enumC39948IxV = new EnumC39948IxV(enumC41571rt, new IF4(enumC41571rt2, 1.0f, 1.0f), new IF4(enumC41571rt2, 2.0f, 1.0f), "ELEVATION_1", 3.0f, 4.0f, 0);
        A02 = enumC39948IxV;
        EnumC41571rt enumC41571rt3 = EnumC41571rt.A0C;
        EnumC41571rt enumC41571rt4 = EnumC41571rt.A23;
        EnumC39948IxV enumC39948IxV2 = new EnumC39948IxV(enumC41571rt3, new IF4(enumC41571rt4, 2.0f, 2.0f), new IF4(enumC41571rt4, 3.0f, 1.0f), "ELEVATION_2", 5.0f, 5.0f, 1);
        A03 = enumC39948IxV2;
        EnumC41571rt enumC41571rt5 = EnumC41571rt.A0D;
        EnumC41571rt enumC41571rt6 = EnumC41571rt.A24;
        EnumC39948IxV[] enumC39948IxVArr = {enumC39948IxV, enumC39948IxV2, new EnumC39948IxV(enumC41571rt5, new IF4(enumC41571rt6, 4.0f, 5.0f), new IF4(enumC41571rt6, 1.0f, 10.0f), "ELEVATION_3", 6.0f, 6.0f, 2)};
        A01 = enumC39948IxVArr;
        A00 = AbstractC269016z.A00(enumC39948IxVArr);
    }

    public EnumC39948IxV(EnumC41571rt enumC41571rt, IF4 if4, IF4 if42, String str, float f, float f2, int i) {
        this.pressedElevationDip = f;
        this.releasedElevationDip = f2;
        this.borderColor = enumC41571rt;
        this.keyShadow = if4;
        this.ambientShadow = if42;
    }

    public static EnumC39948IxV valueOf(String str) {
        return (EnumC39948IxV) Enum.valueOf(EnumC39948IxV.class, str);
    }

    public static EnumC39948IxV[] values() {
        return (EnumC39948IxV[]) A01.clone();
    }
}
