package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6l2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC142216l2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC142216l2[] A01;
    public static final EnumC142216l2 A02;

    static {
        EnumC142216l2 enumC142216l2 = new EnumC142216l2("APP", 0);
        A02 = enumC142216l2;
        EnumC142216l2[] enumC142216l2Arr = {enumC142216l2, new EnumC142216l2("FOA", 1)};
        A01 = enumC142216l2Arr;
        A00 = AbstractC269016z.A00(enumC142216l2Arr);
    }

    public EnumC142216l2(String str, int i) {
    }

    public static EnumC142216l2 valueOf(String str) {
        return (EnumC142216l2) Enum.valueOf(EnumC142216l2.class, str);
    }

    public static EnumC142216l2[] values() {
        return (EnumC142216l2[]) A01.clone();
    }
}
