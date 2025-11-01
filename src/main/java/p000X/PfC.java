package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PfC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PfC[] A01;
    public static final PfC A02;
    public static final PfC A03;
    public static final PfC A04;
    public final String contentType;

    static {
        PfC pfC = new PfC("NORMAL", 0, "PUBLISH");
        A02 = pfC;
        PfC pfC2 = new PfC("SCHEDULE_POST", 1, "SCHEDULED");
        A04 = pfC2;
        PfC pfC3 = new PfC("SAVE_DRAFT", 2, "DRAFT");
        A03 = pfC3;
        PfC[] pfCArr = {pfC, pfC2, pfC3};
        A01 = pfCArr;
        A00 = AbstractC269016z.A00(pfCArr);
    }

    public PfC(String str, int i, String str2) {
        this.contentType = str2;
    }

    public static PfC valueOf(String str) {
        return (PfC) Enum.valueOf(PfC.class, str);
    }

    public static PfC[] values() {
        return (PfC[]) A01.clone();
    }
}
