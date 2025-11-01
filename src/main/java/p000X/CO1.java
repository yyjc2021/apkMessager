package p000X;

import com.facebookpay.offsite.models.message.PayButtonCTAType$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CO1 implements AnonymousClass088 {
    public static final /* synthetic */ CO1[] A00;
    public static final CO1 A01;
    public static final CO1 A02;
    public static final CO1 A03;
    public static final CO1 A04;
    public static final CO1 A05;
    public static final CO1 A06;
    public static final CO1 A07;
    public static final CO1 A08;
    public static final CO1 A09;
    public static final CO1 A0A;
    public static final CO1 A0B;
    public final String mValue;

    static {
        CO1 co1A00 = A00("ASK_META_AI", "ask_meta_ai", 0);
        A01 = co1A00;
        CO1 co1A002 = A00("BAD", "bad", 1);
        CO1 co1A003 = A00("BUTTON", "button", 2);
        CO1 co1A004 = A00("CADENCE_WIDGET", "cadence_widget", 3);
        A02 = co1A004;
        CO1 co1A005 = A00("CANCEL", "cancel", 4);
        CO1 co1A006 = A00(PayButtonCTAType$Companion.CONTINUE, "continue", 5);
        CO1 co1A007 = A00("CREATE", "create", 6);
        A03 = co1A007;
        CO1 co1A008 = A00("DATE_WIDGET", "date_widget", 7);
        A04 = co1A008;
        CO1 co1A009 = A00("DELETE", "delete", 8);
        A05 = co1A009;
        CO1 co1A0010 = A00("EDIT", "edit", 9);
        A06 = co1A0010;
        CO1 co1A0011 = A00("ENTITY", "entity", 10);
        CO1 co1A0012 = A00("FAIL", "fail", 11);
        CO1 co1A0013 = A00("GOOD", "good", 12);
        CO1 co1A0014 = A00("LEARN_MORE", "learn_more", 13);
        A07 = co1A0014;
        CO1 co1A0015 = A00("LINK", "link", 14);
        CO1 co1A0016 = A00("MENU_3DOT", "menu_3dot", 15);
        CO1 co1A0017 = A00("META_AI_ADMIN_MESSAGE", "meta_ai_admin_message", 16);
        CO1 co1A0018 = A00("PROMPT", "prompt", 17);
        CO1 co1A0019 = A00("SEE_MORE", "see_more", 18);
        CO1 co1A0020 = A00("SEE_SUMMARY", "see_summary", 19);
        CO1 co1A0021 = A00("SEND_TO_CHAT", "sent_to_chat", 20);
        A08 = co1A0021;
        CO1 co1A0022 = A00("SHARE", "share", 21);
        CO1 co1A0023 = A00("SOURCES", "sources", 22);
        CO1 co1A0024 = A00("SUBMIT", "submit", 23);
        A09 = co1A0024;
        CO1 co1A0025 = A00("SUCCESS", "success", 24);
        CO1 co1A0026 = A00("TASK_WIDGET_EDIT", "task_widget_edit", 25);
        CO1 co1A0027 = A00("TASK_WIDGET_GET_UPDATES", "task_widget_get_updates", 26);
        A0A = co1A0027;
        CO1 co1A0028 = A00("THREAD_PILL", "thread_pill", 27);
        CO1 co1A0029 = A00("TIME_WIDGET", "time_widget", 28);
        A0B = co1A0029;
        CO1[] co1Arr = new CO1[32];
        System.arraycopy(new CO1[]{co1A0028, co1A0029, A00("UNREAD_ADMIN_MESSAGE", "unread_admin_message", 29), A00("UNREAD_META_AI_ADMIN_MESSAGE", "unread_meta_ai_admin_message", 30), A00("UNREAD_SUMMARY_ADMIN_MESSAGE", "unread_summary_admin_message", 31)}, C18O.A1X(new CO1[]{co1A00, co1A002, co1A003, co1A004, co1A005, co1A006, co1A007, co1A008, co1A009, co1A0010, co1A0011, co1A0012, co1A0013, co1A0014, co1A0015, co1A0016, co1A0017, co1A0018, co1A0019, co1A0020, co1A0021, co1A0022, co1A0023, co1A0024, co1A0025, co1A0026, co1A0027}, co1Arr) ? 1 : 0, co1Arr, 27, 5);
        A00 = co1Arr;
    }

    public CO1(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static CO1 A00(String str, String str2, int i) {
        return new CO1(str, i, str2);
    }

    public static CO1 valueOf(String str) {
        return (CO1) Enum.valueOf(CO1.class, str);
    }

    public static CO1[] values() {
        return (CO1[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
