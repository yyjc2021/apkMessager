package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32441FKi {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32441FKi[] A01;
    public static final EnumC32441FKi A02;
    public static final EnumC32441FKi A03;
    public static final EnumC32441FKi A04;

    static {
        EnumC32441FKi enumC32441FKi = new EnumC32441FKi("NOT_CREATED", 0);
        A02 = enumC32441FKi;
        EnumC32441FKi enumC32441FKi2 = new EnumC32441FKi("NULL_STATE", 1);
        A03 = enumC32441FKi2;
        EnumC32441FKi enumC32441FKi3 = new EnumC32441FKi("SERP", 2);
        A04 = enumC32441FKi3;
        EnumC32441FKi[] enumC32441FKiArr = {enumC32441FKi, enumC32441FKi2, enumC32441FKi3};
        A01 = enumC32441FKiArr;
        A00 = AbstractC269016z.A00(enumC32441FKiArr);
    }

    public EnumC32441FKi(String str, int i) {
    }

    public static EnumC32441FKi valueOf(String str) {
        return (EnumC32441FKi) Enum.valueOf(EnumC32441FKi.class, str);
    }

    public static EnumC32441FKi[] values() {
        return (EnumC32441FKi[]) A01.clone();
    }
}
