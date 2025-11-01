package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.0r8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC21120r8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC21120r8[] A01;
    public static final EnumC21120r8 A02;
    public static final EnumC21120r8 A03;
    public static final EnumC21120r8 A04;

    static {
        EnumC21120r8 enumC21120r8 = new EnumC21120r8("PUBLIC", 0);
        A04 = enumC21120r8;
        EnumC21120r8 enumC21120r82 = new EnumC21120r8("PROTECTED", 1);
        A03 = enumC21120r82;
        EnumC21120r8 enumC21120r83 = new EnumC21120r8("INTERNAL", 2);
        A02 = enumC21120r83;
        EnumC21120r8[] enumC21120r8Arr = {enumC21120r8, enumC21120r82, enumC21120r83, new EnumC21120r8("PRIVATE", 3)};
        A01 = enumC21120r8Arr;
        A00 = AbstractC269016z.A00(enumC21120r8Arr);
    }

    public static EnumC21120r8 valueOf(String str) {
        return (EnumC21120r8) Enum.valueOf(EnumC21120r8.class, str);
    }

    public static EnumC21120r8[] values() {
        return (EnumC21120r8[]) A01.clone();
    }

    public EnumC21120r8(String str, int i) {
    }
}
