package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MG6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MG6[] A01;
    public static final MG6 A02;
    public static final MG6 A03;
    public static final MG6 A04;

    static {
        MG6 mg6 = new MG6("BACK_ARROW", 0);
        A02 = mg6;
        MG6 mg62 = new MG6("CROSS", 1);
        A03 = mg62;
        MG6 mg63 = new MG6("NO_NAV_ICON", 2);
        A04 = mg63;
        MG6[] mg6Arr = {mg6, mg62, mg63};
        A01 = mg6Arr;
        A00 = AbstractC269016z.A00(mg6Arr);
    }

    public MG6(String str, int i) {
    }

    public static MG6 valueOf(String str) {
        return (MG6) Enum.valueOf(MG6.class, str);
    }

    public static MG6[] values() {
        return (MG6[]) A01.clone();
    }
}
