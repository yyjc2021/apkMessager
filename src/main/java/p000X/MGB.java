package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGB[] A01;
    public static final MGB A02;
    public static final MGB A03;
    public static final MGB A04;
    public static final MGB A05;

    static {
        MGB mgb = new MGB("EVENT_INPUT_SHOWN", 0);
        A04 = mgb;
        MGB mgb2 = new MGB("EVENT_INPUT_HIDDEN", 1);
        A03 = mgb2;
        MGB mgb3 = new MGB("EVENT_INPUT_UNAVAILABLE", 2);
        A05 = mgb3;
        MGB mgb4 = new MGB("AUTOFILL", 3);
        A02 = mgb4;
        MGB[] mgbArr = {mgb, mgb2, mgb3, mgb4};
        A01 = mgbArr;
        A00 = AbstractC269016z.A00(mgbArr);
    }

    public MGB(String str, int i) {
    }

    public static MGB valueOf(String str) {
        return (MGB) Enum.valueOf(MGB.class, str);
    }

    public static MGB[] values() {
        return (MGB[]) A01.clone();
    }
}
