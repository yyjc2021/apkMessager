package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39756IuP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39756IuP[] A01;
    public static final EnumC39756IuP A02;
    public static final EnumC39756IuP A03;

    static {
        EnumC39756IuP enumC39756IuP = new EnumC39756IuP("SUGGESTED_PROMPT", 0);
        A03 = enumC39756IuP;
        EnumC39756IuP enumC39756IuP2 = new EnumC39756IuP("SUGGESTED_CONTENT", 1);
        A02 = enumC39756IuP2;
        EnumC39756IuP[] enumC39756IuPArr = {enumC39756IuP, enumC39756IuP2};
        A01 = enumC39756IuPArr;
        A00 = AbstractC269016z.A00(enumC39756IuPArr);
    }

    public EnumC39756IuP(String str, int i) {
    }

    public static EnumC39756IuP valueOf(String str) {
        return (EnumC39756IuP) Enum.valueOf(EnumC39756IuP.class, str);
    }

    public static EnumC39756IuP[] values() {
        return (EnumC39756IuP[]) A01.clone();
    }
}
