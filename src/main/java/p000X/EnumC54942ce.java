package p000X;

import java.util.Locale;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC54942ce {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC54942ce[] A01;
    public static final EnumC54942ce A02;
    public static final EnumC54942ce A03;
    public static final EnumC54942ce A04;
    public static final EnumC54942ce A05;
    public static final EnumC54942ce A06;
    public static final EnumC54942ce A07;
    public static final EnumC54942ce A08;
    public static final EnumC54942ce A09;
    public static final EnumC54942ce A0A;
    public static final EnumC54942ce A0B;
    public static final EnumC54942ce A0C;

    static {
        EnumC54942ce enumC54942ce = new EnumC54942ce("BIRTHDAY", 0);
        A03 = enumC54942ce;
        EnumC54942ce enumC54942ce2 = new EnumC54942ce("MULTI_AUTHOR", 1);
        A09 = enumC54942ce2;
        EnumC54942ce enumC54942ce3 = new EnumC54942ce("EVENT", 2);
        A04 = enumC54942ce3;
        EnumC54942ce enumC54942ce4 = new EnumC54942ce("GOODWILL", 3);
        A05 = enumC54942ce4;
        EnumC54942ce enumC54942ce5 = new EnumC54942ce("GROUP", 4);
        A06 = enumC54942ce5;
        EnumC54942ce enumC54942ce6 = new EnumC54942ce("HIGHLIGHT", 5);
        A07 = enumC54942ce6;
        EnumC54942ce enumC54942ce7 = new EnumC54942ce("NEWSFEED", 6);
        A0A = enumC54942ce7;
        EnumC54942ce enumC54942ce8 = new EnumC54942ce("PAGE", 7);
        A0B = enumC54942ce8;
        EnumC54942ce enumC54942ce9 = new EnumC54942ce("USER", 8);
        A0C = enumC54942ce9;
        EnumC54942ce enumC54942ce10 = new EnumC54942ce("ARCHIVED", 9);
        A02 = enumC54942ce10;
        EnumC54942ce enumC54942ce11 = new EnumC54942ce("INSTAGRAM", 10);
        A08 = enumC54942ce11;
        EnumC54942ce[] enumC54942ceArr = {enumC54942ce, enumC54942ce2, enumC54942ce3, enumC54942ce4, enumC54942ce5, enumC54942ce6, enumC54942ce7, enumC54942ce8, enumC54942ce9, enumC54942ce10, enumC54942ce11};
        A01 = enumC54942ceArr;
        A00 = AbstractC269016z.A00(enumC54942ceArr);
    }

    public EnumC54942ce(String str, int i) {
    }

    public static EnumC54942ce valueOf(String str) {
        return (EnumC54942ce) Enum.valueOf(EnumC54942ce.class, str);
    }

    public static EnumC54942ce[] values() {
        return (EnumC54942ce[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        String lowerCase = super.toString().toLowerCase(Locale.ROOT);
        C24750yX.A0C(lowerCase);
        return lowerCase;
    }
}
