package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Atw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC22924Atw {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC22924Atw[] A01;
    public static final EnumC22924Atw A02;
    public static final EnumC22924Atw A03;
    public static final EnumC22924Atw A04;
    public static final EnumC22924Atw A05;
    public static final EnumC22924Atw A06;

    static {
        EnumC22924Atw enumC22924Atw = new EnumC22924Atw("DONE", 0);
        A02 = enumC22924Atw;
        EnumC22924Atw enumC22924Atw2 = new EnumC22924Atw("GO", 1);
        A03 = enumC22924Atw2;
        EnumC22924Atw enumC22924Atw3 = new EnumC22924Atw("NEXT", 2);
        A04 = enumC22924Atw3;
        EnumC22924Atw enumC22924Atw4 = new EnumC22924Atw("SEARCH", 3);
        A05 = enumC22924Atw4;
        EnumC22924Atw enumC22924Atw5 = new EnumC22924Atw("SEND", 4);
        A06 = enumC22924Atw5;
        EnumC22924Atw[] enumC22924AtwArr = {enumC22924Atw, enumC22924Atw2, enumC22924Atw3, enumC22924Atw4, enumC22924Atw5};
        A01 = enumC22924AtwArr;
        A00 = AbstractC269016z.A00(enumC22924AtwArr);
    }

    public EnumC22924Atw(String str, int i) {
    }

    public static EnumC22924Atw valueOf(String str) {
        return (EnumC22924Atw) Enum.valueOf(EnumC22924Atw.class, str);
    }

    public static EnumC22924Atw[] values() {
        return (EnumC22924Atw[]) A01.clone();
    }
}
