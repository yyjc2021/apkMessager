package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39840Ivl {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39840Ivl[] A01;
    public static final EnumC39840Ivl A02;
    public static final EnumC39840Ivl A03;
    public static final EnumC39840Ivl A04;
    public static final EnumC39840Ivl A05;
    public static final EnumC39840Ivl A06;
    public static final EnumC39840Ivl A07;
    public static final EnumC39840Ivl A08;
    public static final EnumC39840Ivl A09;

    static {
        EnumC39840Ivl enumC39840Ivl = new EnumC39840Ivl("GOOD_CHIP", 0);
        A09 = enumC39840Ivl;
        EnumC39840Ivl enumC39840Ivl2 = new EnumC39840Ivl("BAD_CHIP", 1);
        A02 = enumC39840Ivl2;
        EnumC39840Ivl enumC39840Ivl3 = new EnumC39840Ivl("BAD_NOT_RELEVANT_CHIP", 2);
        A05 = enumC39840Ivl3;
        EnumC39840Ivl enumC39840Ivl4 = new EnumC39840Ivl("BAD_NOT_ACCURATE_CHIP", 3);
        A04 = enumC39840Ivl4;
        EnumC39840Ivl enumC39840Ivl5 = new EnumC39840Ivl("BAD_TOO_REPETITIVE_CHIP", 4);
        A08 = enumC39840Ivl5;
        EnumC39840Ivl enumC39840Ivl6 = new EnumC39840Ivl("BAD_HARMFUL_OR_OFFENSIVE_CHIP", 5);
        A03 = enumC39840Ivl6;
        EnumC39840Ivl enumC39840Ivl7 = new EnumC39840Ivl("BAD_NOT_VISUALLY_APPEALING", 6);
        A06 = enumC39840Ivl7;
        EnumC39840Ivl enumC39840Ivl8 = new EnumC39840Ivl("BAD_OTHER_CHIP", 7);
        A07 = enumC39840Ivl8;
        EnumC39840Ivl[] enumC39840IvlArr = {enumC39840Ivl, enumC39840Ivl2, enumC39840Ivl3, enumC39840Ivl4, enumC39840Ivl5, enumC39840Ivl6, enumC39840Ivl7, enumC39840Ivl8};
        A01 = enumC39840IvlArr;
        A00 = AbstractC269016z.A00(enumC39840IvlArr);
    }

    public EnumC39840Ivl(String str, int i) {
    }

    public static EnumC39840Ivl valueOf(String str) {
        return (EnumC39840Ivl) Enum.valueOf(EnumC39840Ivl.class, str);
    }

    public static EnumC39840Ivl[] values() {
        return (EnumC39840Ivl[]) A01.clone();
    }
}
