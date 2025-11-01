package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5eC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC116765eC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC116765eC[] A01;
    public static final EnumC116765eC A02;
    public static final EnumC116765eC A03;
    public final String value;

    static {
        EnumC116765eC enumC116765eC = new EnumC116765eC("NONE", 0, "none");
        A03 = enumC116765eC;
        EnumC116765eC enumC116765eC2 = new EnumC116765eC("FULL_SCREEN_PLAYER", 1, "full_screen");
        A02 = enumC116765eC2;
        EnumC116765eC[] enumC116765eCArr = {enumC116765eC, enumC116765eC2, new EnumC116765eC("INLINE_PLAYER", 2, "inline")};
        A01 = enumC116765eCArr;
        A00 = AbstractC269016z.A00(enumC116765eCArr);
    }

    public EnumC116765eC(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC116765eC valueOf(String str) {
        return (EnumC116765eC) Enum.valueOf(EnumC116765eC.class, str);
    }

    public static EnumC116765eC[] values() {
        return (EnumC116765eC[]) A01.clone();
    }
}
