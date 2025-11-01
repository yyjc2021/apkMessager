package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iyj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC40020Iyj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC40020Iyj[] A01;
    public static final EnumC40020Iyj A02;
    public static final EnumC40020Iyj A03;
    public static final EnumC40020Iyj A04;
    public final int code;
    public final String loggingName;

    static {
        EnumC40020Iyj enumC40020Iyj = new EnumC40020Iyj("INVALID", 0, -1, "");
        A03 = enumC40020Iyj;
        EnumC40020Iyj enumC40020Iyj2 = new EnumC40020Iyj("SMOOTH", 1, 0, "default");
        A04 = enumC40020Iyj2;
        EnumC40020Iyj enumC40020Iyj3 = new EnumC40020Iyj("ERASER", 2, 1, "eraser");
        A02 = enumC40020Iyj3;
        EnumC40020Iyj[] enumC40020IyjArr = {enumC40020Iyj, enumC40020Iyj2, enumC40020Iyj3};
        A01 = enumC40020IyjArr;
        A00 = AbstractC269016z.A00(enumC40020IyjArr);
    }

    public EnumC40020Iyj(String str, int i, int i2, String str2) {
        this.code = i2;
        this.loggingName = str2;
    }

    public static EnumC40020Iyj valueOf(String str) {
        return (EnumC40020Iyj) Enum.valueOf(EnumC40020Iyj.class, str);
    }

    public static EnumC40020Iyj[] values() {
        return (EnumC40020Iyj[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.code);
    }
}
