package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.78e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1517478e {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1517478e[] A01;
    public static final EnumC1517478e A02;
    public static final EnumC1517478e A03;
    public static final EnumC1517478e A04;

    static {
        EnumC1517478e enumC1517478e = new EnumC1517478e("BOT_MESSAGE", 0);
        A03 = enumC1517478e;
        EnumC1517478e enumC1517478e2 = new EnumC1517478e("NON_BOT_MESSAGE", 1);
        A04 = enumC1517478e2;
        EnumC1517478e enumC1517478e3 = new EnumC1517478e("ALL_MESSAGE", 2);
        A02 = enumC1517478e3;
        EnumC1517478e[] enumC1517478eArr = {enumC1517478e, enumC1517478e2, enumC1517478e3};
        A01 = enumC1517478eArr;
        A00 = AbstractC269016z.A00(enumC1517478eArr);
    }

    public EnumC1517478e(String str, int i) {
    }

    public static EnumC1517478e valueOf(String str) {
        return (EnumC1517478e) Enum.valueOf(EnumC1517478e.class, str);
    }

    public static EnumC1517478e[] values() {
        return (EnumC1517478e[]) A01.clone();
    }
}
