package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39831Ivc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39831Ivc[] A01;
    public static final EnumC39831Ivc A02;
    public static final EnumC39831Ivc A03;
    public static final EnumC39831Ivc A04;
    public static final EnumC39831Ivc A05;
    public static final EnumC39831Ivc A06;
    public static final EnumC39831Ivc A07;
    public static final EnumC39831Ivc A08;

    static {
        EnumC39831Ivc enumC39831Ivc = new EnumC39831Ivc("DEFAULT", 0);
        A02 = enumC39831Ivc;
        EnumC39831Ivc enumC39831Ivc2 = new EnumC39831Ivc("ERROR", 1);
        A03 = enumC39831Ivc2;
        EnumC39831Ivc enumC39831Ivc3 = new EnumC39831Ivc("INFO", 2);
        A04 = enumC39831Ivc3;
        EnumC39831Ivc enumC39831Ivc4 = new EnumC39831Ivc("INVERTED", 3);
        A05 = enumC39831Ivc4;
        EnumC39831Ivc enumC39831Ivc5 = new EnumC39831Ivc("MARKER", 4);
        A06 = enumC39831Ivc5;
        EnumC39831Ivc enumC39831Ivc6 = new EnumC39831Ivc("PLACEHOLDER", 5);
        A07 = enumC39831Ivc6;
        EnumC39831Ivc enumC39831Ivc7 = new EnumC39831Ivc("SUCCESS", 6);
        A08 = enumC39831Ivc7;
        EnumC39831Ivc[] enumC39831IvcArr = {enumC39831Ivc, enumC39831Ivc2, enumC39831Ivc3, enumC39831Ivc4, enumC39831Ivc5, enumC39831Ivc6, enumC39831Ivc7, new EnumC39831Ivc("WARNING", 7)};
        A01 = enumC39831IvcArr;
        A00 = AbstractC269016z.A00(enumC39831IvcArr);
    }

    public EnumC39831Ivc(String str, int i) {
    }

    public static EnumC39831Ivc valueOf(String str) {
        return (EnumC39831Ivc) Enum.valueOf(EnumC39831Ivc.class, str);
    }

    public static EnumC39831Ivc[] values() {
        return (EnumC39831Ivc[]) A01.clone();
    }
}
