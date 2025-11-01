package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKY[] A01;
    public static final CKY A02;
    public static final CKY A03;
    public static final CKY A04;
    public static final CKY A05;
    public static final CKY A06;
    public static final CKY A07;
    public static final CKY A08;
    public static final CKY A09;
    public static final CKY A0A;
    public static final CKY A0B;
    public static final CKY A0C;
    public static final CKY A0D;
    public static final CKY A0E;
    public static final CKY A0F;
    public static final CKY A0G;
    public static final CKY A0H;
    public static final CKY A0I;

    static {
        CKY cky = new CKY("REACTION_NOTIFICATIONS_MUTED", 0);
        A0E = cky;
        CKY cky2 = new CKY("NOTIFICATIONS_GLOBALLY_MUTED", 1);
        A09 = cky2;
        CKY cky3 = new CKY("NOTIFICATION_CHANNEL_OFF", 2);
        A0A = cky3;
        CKY cky4 = new CKY("DMA_UNDECIDED_IN_APP", 3);
        A04 = cky4;
        CKY cky5 = new CKY("DMA_NON_CONSENTED", 4);
        A03 = cky5;
        CKY cky6 = new CKY("NO_USER_FOUND_FOR_PUSH_TOKEN", 5);
        A0B = cky6;
        CKY cky7 = new CKY("USER_LOGGED_OUT", 6);
        A0H = cky7;
        CKY cky8 = new CKY("NEW_MESSAGE_NOTIF_DISABLED_FOR_STORY", 7);
        A08 = cky8;
        CKY cky9 = new CKY("DISABLED_FOR_SECONDARY_MODE", 8);
        A02 = cky9;
        CKY cky10 = new CKY("SCHEDULED_BREAKS", 9);
        A0F = cky10;
        CKY cky11 = new CKY("REACHED_DAILY_TIME_LIMIT", 10);
        A0D = cky11;
        CKY cky12 = new CKY("MESSAGE_READ", 11);
        A07 = cky12;
        CKY cky13 = new CKY("THREAD_MUTED", 12);
        A0G = cky13;
        CKY cky14 = new CKY("GROUP_THREAD_MUTED", 13);
        A05 = cky14;
        CKY cky15 = new CKY("MENTIONS_DISABLED", 14);
        A06 = cky15;
        CKY cky16 = new CKY("OLD_NOTIFICATION", 15);
        A0C = cky16;
        CKY cky17 = new CKY("XAPP_DEDUPLICATION", 16);
        A0I = cky17;
        CKY[] ckyArr = {cky, cky2, cky3, cky4, cky5, cky6, cky7, cky8, cky9, cky10, cky11, cky12, cky13, cky14, cky15, cky16, cky17};
        A01 = ckyArr;
        A00 = AbstractC269016z.A00(ckyArr);
    }

    public CKY(String str, int i) {
    }

    public static CKY valueOf(String str) {
        return (CKY) Enum.valueOf(CKY.class, str);
    }

    public static CKY[] values() {
        return (CKY[]) A01.clone();
    }
}
