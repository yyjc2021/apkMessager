package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iv1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39794Iv1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39794Iv1[] A01;
    public static final EnumC39794Iv1 A02;
    public static final EnumC39794Iv1 A03;
    public static final EnumC39794Iv1 A04;
    public static final EnumC39794Iv1 A05;

    static {
        EnumC39794Iv1 enumC39794Iv1 = new EnumC39794Iv1("AI_SUGGESTED_REPLY", 0);
        A02 = enumC39794Iv1;
        EnumC39794Iv1 enumC39794Iv12 = new EnumC39794Iv1("SUGGESTED_REPLY", 1);
        A05 = enumC39794Iv12;
        EnumC39794Iv1 enumC39794Iv13 = new EnumC39794Iv1("CATALOG", 2);
        A03 = enumC39794Iv13;
        EnumC39794Iv1 enumC39794Iv14 = new EnumC39794Iv1("SAVED_REPLY", 3);
        A04 = enumC39794Iv14;
        EnumC39794Iv1[] enumC39794Iv1Arr = {enumC39794Iv1, enumC39794Iv12, enumC39794Iv13, enumC39794Iv14};
        A01 = enumC39794Iv1Arr;
        A00 = AbstractC269016z.A00(enumC39794Iv1Arr);
    }

    public EnumC39794Iv1(String str, int i) {
    }

    public static EnumC39794Iv1 valueOf(String str) {
        return (EnumC39794Iv1) Enum.valueOf(EnumC39794Iv1.class, str);
    }

    public static EnumC39794Iv1[] values() {
        return (EnumC39794Iv1[]) A01.clone();
    }
}
