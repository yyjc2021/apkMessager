package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iuk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39777Iuk {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39777Iuk[] A01;
    public static final EnumC39777Iuk A02;
    public static final EnumC39777Iuk A03;
    public static final EnumC39777Iuk A04;

    static {
        EnumC39777Iuk enumC39777Iuk = new EnumC39777Iuk("EMPTY", 0);
        A03 = enumC39777Iuk;
        EnumC39777Iuk enumC39777Iuk2 = new EnumC39777Iuk("ACTIVE", 1);
        A02 = enumC39777Iuk2;
        EnumC39777Iuk enumC39777Iuk3 = new EnumC39777Iuk("IDLE", 2);
        A04 = enumC39777Iuk3;
        EnumC39777Iuk[] enumC39777IukArr = {enumC39777Iuk, enumC39777Iuk2, enumC39777Iuk3};
        A01 = enumC39777IukArr;
        A00 = AbstractC269016z.A00(enumC39777IukArr);
    }

    public EnumC39777Iuk(String str, int i) {
    }

    public static EnumC39777Iuk valueOf(String str) {
        return (EnumC39777Iuk) Enum.valueOf(EnumC39777Iuk.class, str);
    }

    public static EnumC39777Iuk[] values() {
        return (EnumC39777Iuk[]) A01.clone();
    }
}
