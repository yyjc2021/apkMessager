package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.0m4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC18340m4 implements InterfaceC18870mz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC18340m4[] A01;
    public static final EnumC18340m4 A02;
    public static final EnumC18340m4 A03;
    public static final EnumC18340m4 A04;
    public static final EnumC18340m4 A05;
    public static final EnumC18340m4 A06;
    public static final EnumC18340m4 A07;
    public final int mask;
    public final int value;

    static {
        EnumC18340m4 enumC18340m4 = new EnumC18340m4("IGNORE_CASE", 0, 2, 2);
        A04 = enumC18340m4;
        EnumC18340m4 enumC18340m42 = new EnumC18340m4("MULTILINE", 1, 8, 8);
        A06 = enumC18340m42;
        EnumC18340m4 enumC18340m43 = new EnumC18340m4("LITERAL", 2, 16, 16);
        A05 = enumC18340m43;
        EnumC18340m4 enumC18340m44 = new EnumC18340m4("UNIX_LINES", 3, 1, 1);
        A07 = enumC18340m44;
        EnumC18340m4 enumC18340m45 = new EnumC18340m4("COMMENTS", 4, 4, 4);
        A02 = enumC18340m45;
        EnumC18340m4 enumC18340m46 = new EnumC18340m4("DOT_MATCHES_ALL", 5, 32, 32);
        A03 = enumC18340m46;
        EnumC18340m4[] enumC18340m4Arr = {enumC18340m4, enumC18340m42, enumC18340m43, enumC18340m44, enumC18340m45, enumC18340m46, new EnumC18340m4("CANON_EQ", 6, 128, 128)};
        A01 = enumC18340m4Arr;
        A00 = AbstractC269016z.A00(enumC18340m4Arr);
    }

    public static EnumC18340m4 valueOf(String str) {
        return (EnumC18340m4) Enum.valueOf(EnumC18340m4.class, str);
    }

    public static EnumC18340m4[] values() {
        return (EnumC18340m4[]) A01.clone();
    }

    public EnumC18340m4(String str, int i, int i2, int i3) {
        this.value = i2;
        this.mask = i3;
    }
}
