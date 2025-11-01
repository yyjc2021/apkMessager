package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5b1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC114995b1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC114995b1[] A01;
    public static final EnumC114995b1 A02;
    public static final EnumC114995b1 A03;
    public final int value;

    static {
        EnumC114995b1 enumC114995b1 = new EnumC114995b1("M4A", 0, 0);
        A03 = enumC114995b1;
        EnumC114995b1 enumC114995b12 = new EnumC114995b1("FB4A", 1, 1);
        A02 = enumC114995b12;
        EnumC114995b1[] enumC114995b1Arr = {enumC114995b1, enumC114995b12, new EnumC114995b1("IG4A", 2, 2)};
        A01 = enumC114995b1Arr;
        A00 = AbstractC269016z.A00(enumC114995b1Arr);
    }

    public EnumC114995b1(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC114995b1 valueOf(String str) {
        return (EnumC114995b1) Enum.valueOf(EnumC114995b1.class, str);
    }

    public static EnumC114995b1[] values() {
        return (EnumC114995b1[]) A01.clone();
    }
}
