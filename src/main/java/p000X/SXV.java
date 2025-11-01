package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXV {
    public static final /* synthetic */ SXV[] A00;
    public static final SXV A01;
    public static final SXV A02;
    public final String serverValue;

    static {
        SXV sxvA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A02 = sxvA00;
        SXV sxvA002 = A00("AI_ACTIVE", 1);
        SXV sxvA003 = A00("ARCHIVED", 2);
        SXV sxvA004 = A00("BACKGROUND", 3);
        SXV sxvA005 = A00("BC_PARTNERSHIP", 4);
        SXV sxvA006 = A00("BLOCKED", 5);
        SXV sxvA007 = A00("BUSINESS", 6);
        SXV sxvA008 = A00("BUSINESS_SUPPORT", 7);
        SXV sxvA009 = A00("COMMUNITY", 8);
        SXV sxvA0010 = A00("DISABLED", 9);
        SXV sxvA0011 = A00("DONE", 10);
        SXV sxvA0012 = A00("E2EE_CUTOVER", 11);
        SXV sxvA0013 = A00("E2EE_CUTOVER_ARCHIVED", 12);
        SXV sxvA0014 = A00("E2EE_CUTOVER_OTHER", 13);
        SXV sxvA0015 = A00("E2EE_CUTOVER_PENDING", 14);
        SXV sxvA0016 = A00("E2EE_CUTOVER_RESTRICTED", 15);
        SXV sxvA0017 = A00("HIDDEN", 16);
        SXV sxvA0018 = A00("INBOX", 17);
        A01 = sxvA0018;
        SXV sxvA0019 = A00("INTEROP", 18);
        SXV sxvA0020 = A00("INTEROP_PENDING", 19);
        SXV sxvA0021 = A00("JOBS", 20);
        SXV sxvA0022 = A00("LEGACY", 21);
        SXV sxvA0023 = A00("MESSENGER_MARKETING_MESSAGE", 22);
        SXV sxvA0024 = A00("META_AI_GROUP_SIDE_CHAT", 23);
        SXV sxvA0025 = A00("META_AI_THREAD", 24);
        SXV sxvA0026 = A00("MPLACE", 25);
        SXV sxvA0027 = A00("NFB_OVERFLOW", 26);
        SXV[] sxvArr = new SXV[34];
        System.arraycopy(new SXV[]{A00("OTHER", 27), A00("PENDING", 28), A00("RESTRICTED", 29), A00("SALSA_RESTRICTED", 30), A00("SECRET_CONVERSATIONS", 31), A00("SPAM", 32), A00("WEBCHAT_PLUGIN", 33)}, C18O.A1X(new SXV[]{sxvA00, sxvA002, sxvA003, sxvA004, sxvA005, sxvA006, sxvA007, sxvA008, sxvA009, sxvA0010, sxvA0011, sxvA0012, sxvA0013, sxvA0014, sxvA0015, sxvA0016, sxvA0017, sxvA0018, sxvA0019, sxvA0020, sxvA0021, sxvA0022, sxvA0023, sxvA0024, sxvA0025, sxvA0026, sxvA0027}, sxvArr) ? 1 : 0, sxvArr, 27, 7);
        A00 = sxvArr;
    }

    public SXV(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXV A00(String str, int i) {
        return new SXV(str, i, str);
    }

    public static SXV valueOf(String str) {
        return (SXV) Enum.valueOf(SXV.class, str);
    }

    public static SXV[] values() {
        return (SXV[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
