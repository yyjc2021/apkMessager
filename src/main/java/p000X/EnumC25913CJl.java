package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25913CJl {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25913CJl[] A01;
    public static final EnumC25913CJl A02;
    public static final EnumC25913CJl A03;
    public static final EnumC25913CJl A04;
    public static final EnumC25913CJl A05;

    static {
        EnumC25913CJl enumC25913CJl = new EnumC25913CJl("NOT_RELEVANT", 0);
        A03 = enumC25913CJl;
        EnumC25913CJl enumC25913CJl2 = new EnumC25913CJl("NOT_ACCURATE", 1);
        A02 = enumC25913CJl2;
        EnumC25913CJl enumC25913CJl3 = new EnumC25913CJl("OFFENSIVE", 2);
        A04 = enumC25913CJl3;
        EnumC25913CJl enumC25913CJl4 = new EnumC25913CJl("OTHER", 3);
        A05 = enumC25913CJl4;
        EnumC25913CJl[] enumC25913CJlArr = {enumC25913CJl, enumC25913CJl2, enumC25913CJl3, enumC25913CJl4, new EnumC25913CJl("NONE", 4)};
        A01 = enumC25913CJlArr;
        A00 = AbstractC269016z.A00(enumC25913CJlArr);
    }

    public EnumC25913CJl(String str, int i) {
    }

    public static EnumC25913CJl valueOf(String str) {
        return (EnumC25913CJl) Enum.valueOf(EnumC25913CJl.class, str);
    }

    public static EnumC25913CJl[] values() {
        return (EnumC25913CJl[]) A01.clone();
    }
}
