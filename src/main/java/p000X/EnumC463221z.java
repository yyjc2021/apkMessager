package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.21z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC463221z {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC463221z[] A01;
    public static final EnumC463221z A02;
    public static final EnumC463221z A03;
    public static final EnumC463221z A04;

    static {
        EnumC463221z enumC463221z = new EnumC463221z("HasBackup", 0);
        A02 = enumC463221z;
        EnumC463221z enumC463221z2 = new EnumC463221z("HasNoBackup", 1);
        A03 = enumC463221z2;
        EnumC463221z enumC463221z3 = new EnumC463221z("Unknown", 2);
        A04 = enumC463221z3;
        EnumC463221z[] enumC463221zArr = {enumC463221z, enumC463221z2, enumC463221z3};
        A01 = enumC463221zArr;
        A00 = AbstractC269016z.A00(enumC463221zArr);
    }

    public EnumC463221z(String str, int i) {
    }

    public static EnumC463221z valueOf(String str) {
        return (EnumC463221z) Enum.valueOf(EnumC463221z.class, str);
    }

    public static EnumC463221z[] values() {
        return (EnumC463221z[]) A01.clone();
    }
}
