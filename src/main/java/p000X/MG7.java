package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MG7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MG7[] A01;
    public static final MG7 A02;
    public static final MG7 A03;
    public static final MG7 A04;

    static {
        MG7 mg7 = new MG7("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A03 = mg7;
        MG7 mg72 = new MG7("TAGGEES", 1);
        A02 = mg72;
        MG7 mg73 = new MG7("UNSPECIFIED", 2);
        A04 = mg73;
        MG7[] mg7Arr = {mg7, mg72, mg73};
        A01 = mg7Arr;
        A00 = AbstractC269016z.A00(mg7Arr);
    }

    public MG7(String str, int i) {
    }

    public static MG7 valueOf(String str) {
        return (MG7) Enum.valueOf(MG7.class, str);
    }

    public static MG7[] values() {
        return (MG7[]) A01.clone();
    }
}
