package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MHe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46596MHe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46596MHe[] A01;
    public static final EnumC46596MHe A02;
    public static final EnumC46596MHe A03;
    public static final EnumC46596MHe A04;
    public static final EnumC46596MHe A05;
    public static final EnumC46596MHe A06;
    public static final EnumC46596MHe A07;
    public static final EnumC46596MHe A08;
    public final String nuxId;

    static {
        EnumC46596MHe enumC46596MHe = new EnumC46596MHe("MESSENGER_FOR_ANDROID_COMMUNITY_CHANNEL_LIST_BANNER_QP", 0, "9821");
        A06 = enumC46596MHe;
        EnumC46596MHe enumC46596MHe2 = new EnumC46596MHe("MESSENGER_FOR_ANDROID_CM_CHANNEL_THREAD_VIEW_QP", 1, "10206");
        A05 = enumC46596MHe2;
        EnumC46596MHe enumC46596MHe3 = new EnumC46596MHe("ANDROID_MESSENGER_THREAD_VIEW_QP", 2, "3545");
        A02 = enumC46596MHe3;
        EnumC46596MHe enumC46596MHe4 = new EnumC46596MHe("MESSENGER_FOR_ANDROID_BUSINESS_CONVERSATION_THREAD_VIEW_QP", 3, "11298");
        A04 = enumC46596MHe4;
        EnumC46596MHe enumC46596MHe5 = new EnumC46596MHe("FACEBOOK_FOR_ANDROID_SERVER_DRIVEN_PROMPT_QP", 4, "11227");
        A03 = enumC46596MHe5;
        EnumC46596MHe enumC46596MHe6 = new EnumC46596MHe("WORKPLACE_FOR_ANDROID_SERVER_DRIVEN_PROMPT_QP", 5, "11267");
        A08 = enumC46596MHe6;
        EnumC46596MHe enumC46596MHe7 = new EnumC46596MHe("MESSENGER_FOR_ANDROID_SERVER_DRIVEN_PROMPT_QP", 6, "11271");
        A07 = enumC46596MHe7;
        EnumC46596MHe[] enumC46596MHeArr = {enumC46596MHe, enumC46596MHe2, enumC46596MHe3, enumC46596MHe4, enumC46596MHe5, enumC46596MHe6, enumC46596MHe7};
        A01 = enumC46596MHeArr;
        A00 = AbstractC269016z.A00(enumC46596MHeArr);
    }

    public EnumC46596MHe(String str, int i, String str2) {
        this.nuxId = str2;
    }

    public static EnumC46596MHe valueOf(String str) {
        return (EnumC46596MHe) Enum.valueOf(EnumC46596MHe.class, str);
    }

    public static EnumC46596MHe[] values() {
        return (EnumC46596MHe[]) A01.clone();
    }
}
