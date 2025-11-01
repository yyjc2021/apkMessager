package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.OiV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC51011OiV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC51011OiV[] A01;
    public static final EnumC51011OiV A02;
    public static final EnumC51011OiV A03;
    public final String value;

    static {
        EnumC51011OiV enumC51011OiV = new EnumC51011OiV("TABLET", 0, "tablet");
        A03 = enumC51011OiV;
        EnumC51011OiV enumC51011OiV2 = new EnumC51011OiV("MOBILE", 1, "mobile");
        A02 = enumC51011OiV2;
        EnumC51011OiV[] enumC51011OiVArr = {enumC51011OiV, enumC51011OiV2};
        A01 = enumC51011OiVArr;
        A00 = AbstractC269016z.A00(enumC51011OiVArr);
    }

    public EnumC51011OiV(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC51011OiV valueOf(String str) {
        return (EnumC51011OiV) Enum.valueOf(EnumC51011OiV.class, str);
    }

    public static EnumC51011OiV[] values() {
        return (EnumC51011OiV[]) A01.clone();
    }
}
