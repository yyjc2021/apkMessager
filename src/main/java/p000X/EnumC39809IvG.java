package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39809IvG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39809IvG[] A01;
    public static final EnumC39809IvG A02;
    public static final EnumC39809IvG A03;
    public static final EnumC39809IvG A04;
    public static final EnumC39809IvG A05;

    static {
        EnumC39809IvG enumC39809IvG = new EnumC39809IvG("AI_HOME_MSGR", 0);
        A04 = enumC39809IvG;
        EnumC39809IvG enumC39809IvG2 = new EnumC39809IvG("AI_HOME_IG", 1);
        A02 = enumC39809IvG2;
        EnumC39809IvG enumC39809IvG3 = new EnumC39809IvG("AI_HOME_IGOR", 2);
        A03 = enumC39809IvG3;
        EnumC39809IvG enumC39809IvG4 = new EnumC39809IvG("AI_HOME_WA", 3);
        A05 = enumC39809IvG4;
        EnumC39809IvG[] enumC39809IvGArr = {enumC39809IvG, enumC39809IvG2, enumC39809IvG3, enumC39809IvG4, new EnumC39809IvG("AI_HOME_FB", 4)};
        A01 = enumC39809IvGArr;
        A00 = AbstractC269016z.A00(enumC39809IvGArr);
    }

    public EnumC39809IvG(String str, int i) {
    }

    public static EnumC39809IvG valueOf(String str) {
        return (EnumC39809IvG) Enum.valueOf(EnumC39809IvG.class, str);
    }

    public static EnumC39809IvG[] values() {
        return (EnumC39809IvG[]) A01.clone();
    }
}
