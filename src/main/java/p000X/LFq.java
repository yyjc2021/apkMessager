package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class LFq {
    public static final LFq[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ LFq[] A02;
    public static final LFq A03;
    public static final LFq A04;
    public static final LFq A05;
    public final String value;

    static {
        LFq lFq = new LFq("AUTO", 0, "auto");
        A03 = lFq;
        LFq lFq2 = new LFq("ENABLED", 1, "enabled");
        A05 = lFq2;
        LFq lFq3 = new LFq("DISABLED", 2, "disabled");
        A04 = lFq3;
        LFq[] lFqArr = {lFq, lFq2, lFq3};
        A02 = lFqArr;
        C268916y c268916yA00 = AbstractC269016z.A00(lFqArr);
        A01 = c268916yA00;
        A00 = (LFq[]) c268916yA00.toArray(new LFq[0]);
    }

    public LFq(String str, int i, String str2) {
        this.value = str2;
    }

    public static LFq valueOf(String str) {
        return (LFq) Enum.valueOf(LFq.class, str);
    }

    public static LFq[] values() {
        return (LFq[]) A02.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
