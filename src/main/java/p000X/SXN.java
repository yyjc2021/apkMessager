package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXN {
    public static final /* synthetic */ SXN[] A00;
    public static final SXN A01;
    public final String serverValue;

    static {
        SXN sxnA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = sxnA00;
        SXN sxnA002 = A00("AI_ACTIVE", 1);
        SXN sxnA003 = A00("ARCHIVED", 2);
        SXN sxnA004 = A00("BC_PARTNERSHIP", 3);
        SXN sxnA005 = A00("BLOCKED", 4);
        SXN sxnA006 = A00("COMMUNITY", 5);
        SXN sxnA007 = A00("DISABLED", 6);
        SXN sxnA008 = A00("E2EE_CUTOVER", 7);
        SXN sxnA009 = A00("E2EE_CUTOVER_ARCHIVED", 8);
        SXN sxnA0010 = A00("E2EE_CUTOVER_OTHER", 9);
        SXN sxnA0011 = A00("E2EE_CUTOVER_PENDING", 10);
        SXN sxnA0012 = A00("E2EE_CUTOVER_RESTRICTED", 11);
        SXN sxnA0013 = A00("HIDDEN", 12);
        SXN sxnA0014 = A00("INBOX", 13);
        SXN sxnA0015 = A00("INTEROP", 14);
        SXN sxnA0016 = A00("INTEROP_PENDING", 15);
        SXN sxnA0017 = A00("LEGACY", 16);
        SXN sxnA0018 = A00("MESSENGER_MARKETING_MESSAGE", 17);
        SXN sxnA0019 = A00("META_AI_GROUP_SIDE_CHAT", 18);
        SXN sxnA0020 = A00("META_AI_THREAD", 19);
        SXN sxnA0021 = A00("MONTAGE", 20);
        SXN sxnA0022 = A00("NFB_OVERFLOW", 21);
        SXN sxnA0023 = A00("OTHER", 22);
        SXN sxnA0024 = A00("PAGE_BACKGROUND", 23);
        SXN sxnA0025 = A00("PAGE_DONE", 24);
        SXN sxnA0026 = A00("PENDING", 25);
        SXN sxnA0027 = A00("RESTRICTED", 26);
        SXN[] sxnArr = new SXN[32];
        ECH.A1X(new SXN[]{A00("SALSA_RESTRICTED", 27), A00("SECRET_CONVERSATIONS", 28), A00("SPAM", 29), A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 30), A00("WEBCHAT_PLUGIN", 31)}, C18O.A1X(new SXN[]{sxnA00, sxnA002, sxnA003, sxnA004, sxnA005, sxnA006, sxnA007, sxnA008, sxnA009, sxnA0010, sxnA0011, sxnA0012, sxnA0013, sxnA0014, sxnA0015, sxnA0016, sxnA0017, sxnA0018, sxnA0019, sxnA0020, sxnA0021, sxnA0022, sxnA0023, sxnA0024, sxnA0025, sxnA0026, sxnA0027}, sxnArr) ? 1 : 0, sxnArr);
        A00 = sxnArr;
    }

    public SXN(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXN A00(String str, int i) {
        return new SXN(str, i, str);
    }

    public static SXN valueOf(String str) {
        return (SXN) Enum.valueOf(SXN.class, str);
    }

    public static SXN[] values() {
        return (SXN[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
