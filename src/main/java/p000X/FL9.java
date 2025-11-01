package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FL9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FL9[] A01;
    public static final FL9 A02;
    public static final FL9 A03;
    public static final FL9 A04;
    public static final FL9 A05;
    public static final FL9 A06;
    public static final FL9 A07;
    public static final FL9 A08;
    public static final FL9 A09;
    public static final FL9 A0A;
    public static final FL9 A0B;

    static {
        FL9 fl9 = new FL9("THREAD_LIST", 0);
        A09 = fl9;
        FL9 fl92 = new FL9("THREAD_DETAILS", 1);
        A07 = fl92;
        FL9 fl93 = new FL9("THREAD_DETAILS_NOTIFICATIONS_PAGE", 2);
        A08 = fl93;
        FL9 fl94 = new FL9("THREAD_BANNER", 3);
        A06 = fl94;
        FL9 fl95 = new FL9("THREAD_ADMIN_TEXT", 4);
        A05 = fl95;
        FL9 fl96 = new FL9("POST_FRX_ACTIONS", 5);
        A04 = fl96;
        FL9 fl97 = new FL9("BLOCK_WARNING_CARD", 6);
        A02 = fl97;
        FL9 fl98 = new FL9(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 7);
        A0B = fl98;
        FL9 fl99 = new FL9("THREAD_LIST_INBOX", 8);
        A0A = fl99;
        FL9 fl910 = new FL9("MARKETING_MESSAGES_OPT_IN_HUB", 9);
        A03 = fl910;
        FL9[] fl9Arr = {fl9, fl92, fl93, fl94, fl95, fl96, fl97, fl98, fl99, fl910, new FL9("ARCHIVE_NUX", 10)};
        A01 = fl9Arr;
        A00 = AbstractC269016z.A00(fl9Arr);
    }

    public FL9(String str, int i) {
    }

    public static FL9 valueOf(String str) {
        return (FL9) Enum.valueOf(FL9.class, str);
    }

    public static FL9[] values() {
        return (FL9[]) A01.clone();
    }
}
