package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FN8 {
    public static final /* synthetic */ FN8[] A00;
    public static final FN8 A01;
    public static final FN8 A02;
    public final String serverValue;

    static {
        FN8 fn8A00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A02 = fn8A00;
        FN8 fn8A002 = A00("ADMIN_ASSIGNMENT", 1);
        FN8 fn8A003 = A00("APPOINTMENT_FOLLOW_UP", 2);
        FN8 fn8A004 = A00("APPOINTMENT_REMINDER", 3);
        FN8 fn8A005 = A00("ASSIGN_CONVERSATION", 4);
        FN8 fn8A006 = A00("AUTOMATED_CHECKOUT", 5);
        FN8 fn8A007 = A00("AUTOMATED_LEAD", 6);
        FN8 fn8A008 = A00("AUTOMATED_ORDER", 7);
        FN8 fn8A009 = A00("AUTO_SAVED_REPLY", 8);
        FN8 fn8A0010 = A00("AWAY_MESSAGE", 9);
        FN8 fn8A0011 = A00("BUYER_INFORMATION_FORM", 10);
        FN8 fn8A0012 = A00("CD_SHIPPING_UPDATES", 11);
        FN8 fn8A0013 = A00("COMMENT_TO_INBOX", 12);
        FN8 fn8A0014 = A00("COMMENT_TO_INBOX_FOR_ADS", 13);
        FN8 fn8A0015 = A00("COMMENT_TO_INBOX_V2", 14);
        FN8 fn8A0016 = A00("CRM_REENGAGEMENT", 15);
        FN8 fn8A0017 = A00("CUSTOM_AUTOMATION", 16);
        FN8 fn8A0018 = A00("CUSTOM_QUESTIONS", 17);
        A01 = fn8A0018;
        FN8 fn8A0019 = A00("FOLLOWUP_QUESTION", 18);
        FN8 fn8A0020 = A00("FUNDRAISER_CREATED", 19);
        FN8 fn8A0021 = A00("FUNDRAISER_DONATION", 20);
        FN8 fn8A0022 = A00("ICEBREAKER", 21);
        FN8 fn8A0023 = A00("INSTANT_REPLY", 22);
        FN8 fn8A0024 = A00("JOB_APPLICATION", 23);
        FN8 fn8A0025 = A00("KEYWORD_AUTOMATION", 24);
        FN8 fn8A0026 = A00("KEYWORD_DETECTION_FOR_MARKETING_OPT_IN", 25);
        FN8 fn8A0027 = A00("MM_STALE_THREAD_SEND_FOLLOW_UP", 26);
        FN8[] fn8Arr = new FN8[45];
        System.arraycopy(new FN8[]{A00("MULTI_STEP", 27), A00("NEGATIVE_RECOMMENDATION", 28), A00("NOT_RESPONDED", 29), A00("ORDER_CREATION", 30), A00("ORGANIC_INTAKE_FORM", 31), A00("PAYMENT_CONFIRMATION", 32), A00("PLACEHOLDER_FOR_LOGGING", 33), A00("POSITIVE_RECOMMENDATION", 34), A00("PRIORITY_INBOX", 35), A00("QUALIFIED_LEAD", 36), A00("SAVED_REPLY", 37), A00("SHIPMENT_CONFIRMATION", 38), A00("SMART_REPLY_CONTACT", 39), A00("SMART_REPLY_HOURS", 40), A00("SMART_REPLY_LOCATION", 41), A00("SMART_REPLY_NEGATIVE_FEEDBACK", 42), A00("SMART_REPLY_POSITIVE_FEEDBACK", 43), A00("WELCOME_MESSAGE", 44)}, C18O.A1X(new FN8[]{fn8A00, fn8A002, fn8A003, fn8A004, fn8A005, fn8A006, fn8A007, fn8A008, fn8A009, fn8A0010, fn8A0011, fn8A0012, fn8A0013, fn8A0014, fn8A0015, fn8A0016, fn8A0017, fn8A0018, fn8A0019, fn8A0020, fn8A0021, fn8A0022, fn8A0023, fn8A0024, fn8A0025, fn8A0026, fn8A0027}, fn8Arr) ? 1 : 0, fn8Arr, 27, 18);
        A00 = fn8Arr;
    }

    public FN8(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static FN8 A00(String str, int i) {
        return new FN8(str, i, str);
    }

    public static FN8 valueOf(String str) {
        return (FN8) Enum.valueOf(FN8.class, str);
    }

    public static FN8[] values() {
        return (FN8[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
