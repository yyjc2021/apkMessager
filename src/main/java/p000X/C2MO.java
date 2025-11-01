package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2MO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2MO {
    public static final /* synthetic */ C2MO[] A00;
    public static final C2MO A01;
    public static final C2MO A02;
    public static final C2MO A03;
    public static final C2MO A04;
    public static final C2MO A05;
    public static final C2MO A06;
    public static final C2MO A07;
    public static final C2MO A08;
    public static final C2MO A09;
    public static final C2MO A0A;
    public static final C2MO A0B;
    public static final C2MO A0C;
    public final String serverValue;

    static {
        C2MO c2mo = new C2MO("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0, "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
        A0B = c2mo;
        C2MO c2mo2 = new C2MO("ANNOUNCEMENT_CHAT_READ_ONLY", 1, "ANNOUNCEMENT_CHAT_READ_ONLY");
        A01 = c2mo2;
        C2MO c2mo3 = new C2MO("BLOCKED", 2, "BLOCKED");
        A02 = c2mo3;
        C2MO c2mo4 = new C2MO("BLOCKED_BY_CHAT_GOVERNANCE", 3, "BLOCKED_BY_CHAT_GOVERNANCE");
        C2MO c2mo5 = new C2MO("BROADCAST_CHAT_READ_ONLY", 4, "BROADCAST_CHAT_READ_ONLY");
        A03 = c2mo5;
        C2MO c2mo6 = new C2MO("CM_PAGES_AP_PLUS_READ_ONLY", 5, "CM_PAGES_AP_PLUS_READ_ONLY");
        A04 = c2mo6;
        C2MO c2mo7 = new C2MO("COMPOSER_DISABLED_BOT", 6, "COMPOSER_DISABLED_BOT");
        C2MO c2mo8 = new C2MO("GEMSTONE_NO_MATCH_WITH_CONVERSATION", 7, "GEMSTONE_NO_MATCH_WITH_CONVERSATION");
        C2MO c2mo9 = new C2MO("HAS_EMAIL_PARTICIPANT", 8, "HAS_EMAIL_PARTICIPANT");
        C2MO c2mo10 = new C2MO("MESSENGER_BLOCKEE", 9, "MESSENGER_BLOCKEE");
        A05 = c2mo10;
        C2MO c2mo11 = new C2MO("MONTAGE_NOT_AUTHOR", 10, "MONTAGE_NOT_AUTHOR");
        A06 = c2mo11;
        C2MO c2mo12 = new C2MO("OBJECT_ORIGINATED", 11, "OBJECT_ORIGINATED");
        C2MO c2mo13 = new C2MO("PARTICIPANTS_IN_RESTRICTED_JURISDICTION", 12, "PARTICIPANTS_IN_RESTRICTED_JURISDICTION");
        C2MO c2mo14 = new C2MO("PARTNERSHIP_THREAD_DISABLED_FOR_BRAND", 13, "PARTNERSHIP_THREAD_DISABLED_FOR_BRAND");
        C2MO c2mo15 = new C2MO("PARTNERSHIP_THREAD_DISABLED_FOR_CREATOR", 14, "PARTNERSHIP_THREAD_DISABLED_FOR_CREATOR");
        C2MO c2mo16 = new C2MO("PARTNERSHIP_THREAD_DISABLED_FOR_VIEWER", 15, "PARTNERSHIP_THREAD_DISABLED_FOR_VIEWER");
        C2MO c2mo17 = new C2MO("PAUSED_BY_ADMINLESS_STANDALONE_COMMUNITY", 16, "PAUSED_BY_ADMINLESS_STANDALONE_COMMUNITY");
        C2MO c2mo18 = new C2MO("PAUSED_BY_SOFT_ACTION", 17, "PAUSED_BY_SOFT_ACTION");
        A07 = c2mo18;
        C2MO c2mo19 = new C2MO("PAUSED_FOR_CC_DEPRECATION", 18, "PAUSED_FOR_CC_DEPRECATION");
        A08 = c2mo19;
        C2MO c2mo20 = new C2MO("PAUSED_THREAD", 19, "PAUSED_THREAD");
        C2MO c2mo21 = new C2MO("READ_ONLY", 20, "READ_ONLY");
        A09 = c2mo21;
        C2MO c2mo22 = new C2MO("RECIPIENTS_INACTIVE_WORK_ACC", 21, "RECIPIENTS_INACTIVE_WORK_ACC");
        C2MO c2mo23 = new C2MO("RECIPIENTS_INVALID", 22, "RECIPIENTS_INVALID");
        C2MO c2mo24 = new C2MO("RECIPIENTS_IS_LIMITED_WORK_ACCOUNT", 23, "RECIPIENTS_IS_LIMITED_WORK_ACCOUNT");
        C2MO c2mo25 = new C2MO("RECIPIENTS_NOT_LOADABLE", 24, "RECIPIENTS_NOT_LOADABLE");
        A0A = c2mo25;
        C2MO c2mo26 = new C2MO("RECIPIENTS_UNAVAILABLE", 25, "RECIPIENTS_UNAVAILABLE");
        C2MO c2mo27 = new C2MO("VIEWER_CANNOT_PARTICIPATE_IN_FB_PUBLIC_GROUP", 26, "VIEWER_CANNOT_PARTICIPATE_IN_FB_PUBLIC_GROUP");
        C2MO c2mo28 = new C2MO("VIEWER_IS_LIMITED_WORK_ACCOUNT", 27, "VIEWER_IS_LIMITED_WORK_ACCOUNT");
        C2MO c2mo29 = new C2MO("VIEWER_MUTED_IN_FBGROUP", 28, "VIEWER_MUTED_IN_FBGROUP");
        C2MO c2mo30 = new C2MO("VIEWER_NOT_SUBSCRIBED", 29, "VIEWER_NOT_SUBSCRIBED");
        A0C = c2mo30;
        C2MO c2mo31 = new C2MO("WORK_GARDEN_ARCHIVED", 30, "WORK_GARDEN_ARCHIVED");
        C2MO[] c2moArr = new C2MO[31];
        System.arraycopy(new C2MO[]{c2mo, c2mo2, c2mo3, c2mo4, c2mo5, c2mo6, c2mo7, c2mo8, c2mo9, c2mo10, c2mo11, c2mo12, c2mo13, c2mo14, c2mo15, c2mo16, c2mo17, c2mo18, c2mo19, c2mo20, c2mo21, c2mo22, c2mo23, c2mo24, c2mo25, c2mo26, c2mo27}, 0, c2moArr, 0, 27);
        System.arraycopy(new C2MO[]{c2mo28, c2mo29, c2mo30, c2mo31}, 0, c2moArr, 27, 4);
        A00 = c2moArr;
    }

    public C2MO(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static C2MO valueOf(String str) {
        return (C2MO) Enum.valueOf(C2MO.class, str);
    }

    public static C2MO[] values() {
        return (C2MO[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
