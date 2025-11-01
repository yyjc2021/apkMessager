package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MG3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MG3[] A01;
    public static final MG3 A02;
    public static final MG3 A03;
    public static final MG3 A04;

    static {
        MG3 mg3 = new MG3("Success", 0);
        A03 = mg3;
        MG3 mg32 = new MG3("UserIneligible", 1);
        A04 = mg32;
        MG3 mg33 = new MG3("PlatformError", 2);
        A02 = mg33;
        MG3[] mg3Arr = {mg3, mg32, mg33};
        A01 = mg3Arr;
        A00 = AbstractC269016z.A00(mg3Arr);
    }

    public MG3(String str, int i) {
    }

    public static MG3 valueOf(String str) {
        return (MG3) Enum.valueOf(MG3.class, str);
    }

    public static MG3[] values() {
        return (MG3[]) A01.clone();
    }
}
