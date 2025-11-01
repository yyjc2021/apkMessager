package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MI4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MI4[] A01;
    public static final MI4 A02;
    public static final MI4 A03;
    public static final MI4 A04;
    public static final MI4 A05;
    public static final MI4 A06;
    public static final MI4 A07;
    public static final MI4 A08;
    public static final MI4 A09;
    public static final MI4 A0A;
    public static final MI4 A0B;
    public static final MI4 A0C;
    public static final MI4 A0D;
    public final MG8 effect;
    public final String loggingTag;

    static {
        MG8 mg8 = MG8.A04;
        MI4 mi4 = new MI4(mg8, "CHALLENGE_CARD_POPOVER", "challenge_card_popover", 0);
        A04 = mi4;
        MI4 mi42 = new MI4(MG8.A03, "PLAY_ALL_FACEBOOK_FRIENDS", "play_facebook_friends", 1);
        A0D = mi42;
        MI4 mi43 = new MI4(mg8, "CHALLENGE_LIST", "challenge_list", 2);
        A06 = mi43;
        MI4 mi44 = new MI4(mg8, "CHALLENGE_CREATION", "challenge_creation", 3);
        A05 = mi44;
        MI4 mi45 = new MI4(mg8, "CHALLENGE_CARD", "challenge_card", 4);
        A03 = mi45;
        MI4 mi46 = new MI4(mg8, "LEADERBOARD_ROW", "leaderboard_row", 5);
        A0A = mi46;
        MI4 mi47 = new MI4(mg8, "ACTIVE_NOW_CHALLENGE_NOTIFICATION", "active_now_challenge_notification", 6);
        A02 = mi47;
        MI4 mi48 = new MI4(mg8, "CHALLENGE_LIST_WHATSAPP_ROW", "challenge_list_whatsapp_row", 7);
        A07 = mi48;
        MI4 mi49 = new MI4(mg8, "CONTEXT_SWITCH", "context_switch", 8);
        A09 = mi49;
        MI4 mi410 = new MI4(mg8, "CONTEXT_CREATE", "context_create", 9);
        A08 = mi410;
        MI4 mi411 = new MI4(mg8, "NT_CONTEXT_CREATE", "nt_context_create", 10);
        A0B = mi411;
        MI4 mi412 = new MI4(mg8, "NT_CONTEXT_SWITCH", "nt_context_switch", 11);
        A0C = mi412;
        MI4[] mi4Arr = {mi4, mi42, mi43, mi44, mi45, mi46, mi47, mi48, mi49, mi410, mi411, mi412};
        A01 = mi4Arr;
        A00 = AbstractC269016z.A00(mi4Arr);
    }

    public MI4(MG8 mg8, String str, String str2, int i) {
        this.loggingTag = str2;
        this.effect = mg8;
    }

    public static MI4 valueOf(String str) {
        return (MI4) Enum.valueOf(MI4.class, str);
    }

    public static MI4[] values() {
        return (MI4[]) A01.clone();
    }
}
