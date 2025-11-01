package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2Gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC49722Gy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC49722Gy[] A01;
    public static final EnumC49722Gy A02;
    public static final EnumC49722Gy A03;
    public static final EnumC49722Gy A04;

    static {
        EnumC49722Gy enumC49722Gy = new EnumC49722Gy("TOP", 0);
        A04 = enumC49722Gy;
        EnumC49722Gy enumC49722Gy2 = new EnumC49722Gy("CENTER", 1);
        A03 = enumC49722Gy2;
        EnumC49722Gy enumC49722Gy3 = new EnumC49722Gy("BOTTOM", 2);
        A02 = enumC49722Gy3;
        EnumC49722Gy[] enumC49722GyArr = {enumC49722Gy, enumC49722Gy2, enumC49722Gy3};
        A01 = enumC49722GyArr;
        A00 = AbstractC269016z.A00(enumC49722GyArr);
    }

    public EnumC49722Gy(String str, int i) {
    }

    public static EnumC49722Gy valueOf(String str) {
        return (EnumC49722Gy) Enum.valueOf(EnumC49722Gy.class, str);
    }

    public static EnumC49722Gy[] values() {
        return (EnumC49722Gy[]) A01.clone();
    }
}
