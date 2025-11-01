package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MJ6 {
    public static final MJ6[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ MJ6[] A02;
    public static final MJ6 A03;
    public static final MJ6 A04;
    public static final MJ6 A05;
    public final String value;

    static {
        MJ6 mj6 = new MJ6("AUTO", 0, "auto");
        A03 = mj6;
        MJ6 mj62 = new MJ6("ENABLED", 1, "enabled");
        A05 = mj62;
        MJ6 mj63 = new MJ6("DISABLED", 2, "disabled");
        A04 = mj63;
        MJ6[] mj6Arr = {mj6, mj62, mj63};
        A02 = mj6Arr;
        C268916y c268916yA00 = AbstractC269016z.A00(mj6Arr);
        A01 = c268916yA00;
        A00 = (MJ6[]) c268916yA00.toArray(new MJ6[0]);
    }

    public MJ6(String str, int i, String str2) {
        this.value = str2;
    }

    public static MJ6 valueOf(String str) {
        return (MJ6) Enum.valueOf(MJ6.class, str);
    }

    public static MJ6[] values() {
        return (MJ6[]) A02.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
