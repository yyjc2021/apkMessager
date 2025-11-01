package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6fD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC139026fD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC139026fD[] A01;
    public static final EnumC139026fD A02;
    public static final EnumC139026fD A03;
    public static final EnumC139026fD A04;
    public static final EnumC139026fD A05;

    static {
        EnumC139026fD enumC139026fD = new EnumC139026fD("NONE", 0);
        A02 = enumC139026fD;
        EnumC139026fD enumC139026fD2 = new EnumC139026fD("RECORDING", 1);
        A05 = enumC139026fD2;
        EnumC139026fD enumC139026fD3 = new EnumC139026fD("PREVIEWING", 2);
        A03 = enumC139026fD3;
        EnumC139026fD enumC139026fD4 = new EnumC139026fD("PREVIEW_PAUSED", 3);
        A04 = enumC139026fD4;
        EnumC139026fD[] enumC139026fDArr = {enumC139026fD, enumC139026fD2, enumC139026fD3, enumC139026fD4};
        A01 = enumC139026fDArr;
        A00 = AbstractC269016z.A00(enumC139026fDArr);
    }

    public EnumC139026fD(String str, int i) {
    }

    public static EnumC139026fD valueOf(String str) {
        return (EnumC139026fD) Enum.valueOf(EnumC139026fD.class, str);
    }

    public static EnumC139026fD[] values() {
        return (EnumC139026fD[]) A01.clone();
    }
}
