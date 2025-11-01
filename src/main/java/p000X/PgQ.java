package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PgQ {
    public static final /* synthetic */ PgQ[] A00;
    public static final PgQ A01;
    public final String serverValue;

    static {
        PgQ pgQ = new PgQ("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0, "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
        A01 = pgQ;
        PgQ pgQ2 = new PgQ("CASUAL", 1, "CASUAL");
        PgQ pgQ3 = new PgQ("COWORKERS", 2, "COWORKERS");
        PgQ pgQ4 = new PgQ("CUSTOM", 3, "CUSTOM");
        PgQ pgQ5 = new PgQ("FOR_SALE", 4, "FOR_SALE");
        PgQ pgQ6 = new PgQ("FOR_WORK", 5, "FOR_WORK");
        PgQ pgQ7 = new PgQ("GAME", 6, "GAME");
        PgQ pgQ8 = new PgQ("HEALTH_SUPPORT", 7, "HEALTH_SUPPORT");
        PgQ pgQ9 = new PgQ("JOBS", 8, "JOBS");
        PgQ pgQ10 = new PgQ("LEARNING", 9, "LEARNING");
        PgQ pgQ11 = new PgQ("NONE", 10, "NONE");
        PgQ pgQ12 = new PgQ("PARENTING", 11, "PARENTING");
        PgQ pgQ13 = new PgQ("STREAMER", 12, "STREAMER");
        PgQ pgQ14 = new PgQ("WORK_ANNOUNCEMENT", 13, "WORK_ANNOUNCEMENT");
        PgQ pgQ15 = new PgQ("WORK_DEMO_GROUP", 14, "WORK_DEMO_GROUP");
        PgQ pgQ16 = new PgQ("WORK_DISCUSSION", 15, "WORK_DISCUSSION");
        PgQ pgQ17 = new PgQ("WORK_EPHEMERAL", 16, "WORK_EPHEMERAL");
        PgQ pgQ18 = new PgQ("WORK_FEEDBACK", 17, "WORK_FEEDBACK");
        PgQ pgQ19 = new PgQ("WORK_FOR_SALE", 18, "WORK_FOR_SALE");
        PgQ pgQ20 = new PgQ("WORK_GARDEN", 19, "WORK_GARDEN");
        PgQ pgQ21 = new PgQ("WORK_INTEGRITY", 20, "WORK_INTEGRITY");
        PgQ pgQ22 = new PgQ("WORK_LEARNING", 21, "WORK_LEARNING");
        PgQ pgQ23 = new PgQ("WORK_MENTORSHIP", 22, "WORK_MENTORSHIP");
        PgQ pgQ24 = new PgQ("WORK_MULTI_COMPANY", 23, "WORK_MULTI_COMPANY");
        PgQ pgQ25 = new PgQ("WORK_RECRUITING", 24, "WORK_RECRUITING");
        PgQ pgQ26 = new PgQ("WORK_SOCIAL", 25, "WORK_SOCIAL");
        PgQ pgQ27 = new PgQ("WORK_STAGES", 26, "WORK_STAGES");
        PgQ pgQ28 = new PgQ("WORK_TEAM", 27, "WORK_TEAM");
        PgQ pgQ29 = new PgQ("WORK_TEAMWORK", 28, "WORK_TEAMWORK");
        PgQ[] pgQArr = new PgQ[29];
        System.arraycopy(new PgQ[]{pgQ, pgQ2, pgQ3, pgQ4, pgQ5, pgQ6, pgQ7, pgQ8, pgQ9, pgQ10, pgQ11, pgQ12, pgQ13, pgQ14, pgQ15, pgQ16, pgQ17, pgQ18, pgQ19, pgQ20, pgQ21, pgQ22, pgQ23, pgQ24, pgQ25, pgQ26, pgQ27}, 0, pgQArr, 0, 27);
        System.arraycopy(new PgQ[]{pgQ28, pgQ29}, 0, pgQArr, 27, 2);
        A00 = pgQArr;
    }

    public PgQ(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static PgQ valueOf(String str) {
        return (PgQ) Enum.valueOf(PgQ.class, str);
    }

    public static PgQ[] values() {
        return (PgQ[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
