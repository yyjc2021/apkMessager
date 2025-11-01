package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SUD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUD[] A01;
    public static final SUD A02;
    public static final SUD A03;
    public static final SUD A04;

    static {
        SUD sud = new SUD("NONE", 0);
        A03 = sud;
        SUD sud2 = new SUD("DRAW", 1);
        A02 = sud2;
        SUD sud3 = new SUD("REDACT", 2);
        A04 = sud3;
        SUD[] sudArr = {sud, sud2, sud3};
        A01 = sudArr;
        A00 = AbstractC269016z.A00(sudArr);
    }

    public SUD(String str, int i) {
    }

    public static SUD valueOf(String str) {
        return (SUD) Enum.valueOf(SUD.class, str);
    }

    public static SUD[] values() {
        return (SUD[]) A01.clone();
    }
}
