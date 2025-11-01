package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39754IuN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39754IuN[] A01;
    public static final EnumC39754IuN A02;
    public static final EnumC39754IuN A03;

    static {
        EnumC39754IuN enumC39754IuN = new EnumC39754IuN("PER_ITEM", 0);
        A02 = enumC39754IuN;
        EnumC39754IuN enumC39754IuN2 = new EnumC39754IuN("PER_SECTION", 1);
        A03 = enumC39754IuN2;
        EnumC39754IuN[] enumC39754IuNArr = {enumC39754IuN, enumC39754IuN2};
        A01 = enumC39754IuNArr;
        A00 = AbstractC269016z.A00(enumC39754IuNArr);
    }

    public EnumC39754IuN(String str, int i) {
    }

    public static EnumC39754IuN valueOf(String str) {
        return (EnumC39754IuN) Enum.valueOf(EnumC39754IuN.class, str);
    }

    public static EnumC39754IuN[] values() {
        return (EnumC39754IuN[]) A01.clone();
    }
}
