package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8bX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC179158bX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC179158bX[] A01;
    public static final EnumC179158bX A02;
    public static final EnumC179158bX A03;
    public static final EnumC179158bX A04;
    public static final EnumC179158bX A05;
    public static final EnumC179158bX A06;
    public static final EnumC179158bX A07;
    public static final EnumC179158bX A08;
    public final EnumC179168bY xappInformTreatmentCategory;

    static {
        EnumC179158bX enumC179158bX = new EnumC179158bX(EnumC179168bY.A07, "PARTLY_FALSE", 0);
        A07 = enumC179158bX;
        EnumC179158bX enumC179158bX2 = new EnumC179158bX(EnumC179168bY.A06, "MISSING_CONTEXT", 1);
        A06 = enumC179158bX2;
        EnumC179158bX enumC179158bX3 = new EnumC179158bX(EnumC179168bY.A03, "ALTERED_MEDIA", 2);
        A03 = enumC179158bX3;
        EnumC179158bX enumC179158bX4 = new EnumC179158bX(EnumC179168bY.A05, "FALSE_INFORMATION", 3);
        A05 = enumC179158bX4;
        EnumC179158bX enumC179158bX5 = new EnumC179158bX(EnumC179168bY.A08, "SENSITIVE_CONTENT", 4);
        A08 = enumC179158bX5;
        EnumC179158bX enumC179158bX6 = new EnumC179158bX(EnumC179168bY.A02, "AI_GENERATED_CONTENT", 5);
        A02 = enumC179158bX6;
        EnumC179158bX enumC179158bX7 = new EnumC179158bX(EnumC179168bY.A04, "DEFAULT", 6);
        A04 = enumC179158bX7;
        EnumC179158bX[] enumC179158bXArr = {enumC179158bX, enumC179158bX2, enumC179158bX3, enumC179158bX4, enumC179158bX5, enumC179158bX6, enumC179158bX7};
        A01 = enumC179158bXArr;
        A00 = AbstractC269016z.A00(enumC179158bXArr);
    }

    public EnumC179158bX(EnumC179168bY enumC179168bY, String str, int i) {
        this.xappInformTreatmentCategory = enumC179168bY;
    }

    public static EnumC179158bX valueOf(String str) {
        return (EnumC179158bX) Enum.valueOf(EnumC179158bX.class, str);
    }

    public static EnumC179158bX[] values() {
        return (EnumC179158bX[]) A01.clone();
    }
}
