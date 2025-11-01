package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39824IvV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39824IvV[] A01;
    public static final EnumC39824IvV A02;
    public static final EnumC39824IvV A03;
    public static final EnumC39824IvV A04;
    public static final EnumC39824IvV A05;
    public static final EnumC39824IvV A06;
    public static final EnumC39824IvV A07;

    static {
        EnumC39824IvV enumC39824IvV = new EnumC39824IvV("ON_SURFACE", 0);
        A07 = enumC39824IvV;
        EnumC39824IvV enumC39824IvV2 = new EnumC39824IvV("ON_COLOR", 1);
        A02 = enumC39824IvV2;
        EnumC39824IvV enumC39824IvV3 = new EnumC39824IvV("ON_MEDIA", 2);
        A03 = enumC39824IvV3;
        EnumC39824IvV enumC39824IvV4 = new EnumC39824IvV("ON_OVERLAY", 3);
        A04 = enumC39824IvV4;
        EnumC39824IvV enumC39824IvV5 = new EnumC39824IvV("ON_OVERLAY_LIGHT", 4);
        A06 = enumC39824IvV5;
        EnumC39824IvV enumC39824IvV6 = new EnumC39824IvV("ON_OVERLAY_EXTRA_LIGHT", 5);
        A05 = enumC39824IvV6;
        EnumC39824IvV[] enumC39824IvVArr = {enumC39824IvV, enumC39824IvV2, enumC39824IvV3, enumC39824IvV4, enumC39824IvV5, enumC39824IvV6};
        A01 = enumC39824IvVArr;
        A00 = AbstractC269016z.A00(enumC39824IvVArr);
    }

    public EnumC39824IvV(String str, int i) {
    }

    public static EnumC39824IvV valueOf(String str) {
        return (EnumC39824IvV) Enum.valueOf(EnumC39824IvV.class, str);
    }

    public static EnumC39824IvV[] values() {
        return (EnumC39824IvV[]) A01.clone();
    }
}
