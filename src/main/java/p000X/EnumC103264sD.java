package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4sD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC103264sD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC103264sD[] A01;
    public static final EnumC103264sD A02;
    public static final EnumC103264sD A03;

    static {
        EnumC103264sD enumC103264sD = new EnumC103264sD("DEFERRED", 0);
        A02 = enumC103264sD;
        EnumC103264sD enumC103264sD2 = new EnumC103264sD("IMMEDIATE", 1);
        A03 = enumC103264sD2;
        EnumC103264sD[] enumC103264sDArr = {enumC103264sD, enumC103264sD2, new EnumC103264sD("EXCLUSIVE", 2)};
        A01 = enumC103264sDArr;
        A00 = AbstractC269016z.A00(enumC103264sDArr);
    }

    public EnumC103264sD(String str, int i) {
    }

    public static EnumC103264sD valueOf(String str) {
        return (EnumC103264sD) Enum.valueOf(EnumC103264sD.class, str);
    }

    public static EnumC103264sD[] values() {
        return (EnumC103264sD[]) A01.clone();
    }
}
