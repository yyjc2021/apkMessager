package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC105334x5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC105334x5[] A01;
    public static final EnumC105334x5 A02;
    public static final EnumC105334x5 A03;
    public static final EnumC105334x5 A04;
    public static final EnumC105334x5 A05;
    public static final EnumC105334x5 A06;
    public final String value;

    static {
        EnumC105334x5 enumC105334x5 = new EnumC105334x5("PENDING", 0, "PENDING");
        A04 = enumC105334x5;
        EnumC105334x5 enumC105334x52 = new EnumC105334x5("PROCESSING", 1, "PROCESSING");
        A05 = enumC105334x52;
        EnumC105334x5 enumC105334x53 = new EnumC105334x5("COMPLETED", 2, "COMPLETED");
        A02 = enumC105334x53;
        EnumC105334x5 enumC105334x54 = new EnumC105334x5("SOFT_FAILURE", 3, "SOFT_FAILURE");
        A06 = enumC105334x54;
        EnumC105334x5 enumC105334x55 = new EnumC105334x5("FAILED", 4, "FAILED");
        A03 = enumC105334x55;
        EnumC105334x5[] enumC105334x5Arr = {enumC105334x5, enumC105334x52, enumC105334x53, enumC105334x54, enumC105334x55, new EnumC105334x5("CANCELED", 5, "CANCELED")};
        A01 = enumC105334x5Arr;
        A00 = AbstractC269016z.A00(enumC105334x5Arr);
    }

    public EnumC105334x5(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC105334x5 valueOf(String str) {
        return (EnumC105334x5) Enum.valueOf(EnumC105334x5.class, str);
    }

    public static EnumC105334x5[] values() {
        return (EnumC105334x5[]) A01.clone();
    }
}
