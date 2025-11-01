package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLG[] A01;
    public static final FLG A02;
    public static final FLG A03;
    public static final FLG A04;
    public static final FLG A05;
    public static final FLG A06;
    public static final FLG A07;
    public static final FLG A08;
    public static final FLG A09;
    public static final FLG A0A;
    public static final FLG A0B;
    public static final FLG A0C;
    public static final FLG A0D;
    public static final FLG A0E;
    public static final FLG A0F;
    public static final FLG A0G;
    public static final FLG A0H;
    public static final FLG A0I;
    public static final FLG A0J;
    public static final FLG A0K;
    public static final FLG A0L;
    public static final FLG A0M;
    public static final FLG A0N;
    public static final FLG A0O;
    public static final FLG A0P;
    public static final FLG A0Q;
    public static final FLG A0R;

    static {
        FLG flg = new FLG("CALL_ACTION", 0);
        A03 = flg;
        FLG flg2 = new FLG("ANSWER_CALL_ACTION", 1);
        A02 = flg2;
        FLG flg3 = new FLG("END_CALL_ACTION", 2);
        A08 = flg3;
        FLG flg4 = new FLG("DECLINE_CALL_ACTION", 3);
        A07 = flg4;
        FLG flg5 = new FLG("GET_CALL_STATE_ACTION", 4);
        A0G = flg5;
        FLG flg6 = new FLG("CHECK_STATE_FOR_ENABLE_STELLA_ACTION", 5);
        A05 = flg6;
        FLG flg7 = new FLG("STELLA_OPT_IN_OUT_ACTION", 6);
        A0Q = flg7;
        FLG flg8 = new FLG("CALL_ENGINE_DISPATCH_ACTION", 7);
        A04 = flg8;
        FLG flg9 = new FLG("LOG_CALL_EVENT_DATA_ACTION", 8);
        A0J = flg9;
        FLG flg10 = new FLG("SEND_MESSAGE_ACTION", 9);
        A0N = flg10;
        FLG flg11 = new FLG("MARK_THREAD_READ_ACTION", 10);
        A0K = flg11;
        FLG flg12 = new FLG("FETCH_UNREAD_MESSAGES_ACTION", 11);
        A0E = flg12;
        FLG flg13 = new FLG("FETCH_MESSAGE_AUDIO_ACTION", 12);
        A0C = flg13;
        FLG flg14 = new FLG("FETCH_MESSAGE_IMAGE_ACTION", 13);
        A0D = flg14;
        FLG flg15 = new FLG("FETCH_CONTACTS", 14);
        A09 = flg15;
        FLG flg16 = new FLG("FETCH_GROUPS", 15);
        A0A = flg16;
        FLG flg17 = new FLG("LOAD_THREADS", 16);
        A0I = flg17;
        FLG flg18 = new FLG("LOAD_MESSAGES", 17);
        A0H = flg18;
        FLG flg19 = new FLG("GET_CALL_HISTORY_ACTION", 18);
        A0F = flg19;
        FLG flg20 = new FLG("OPT_OUT_ACTION", 19);
        A0L = flg20;
        FLG flg21 = new FLG("FETCH_LOGS_ACTION", 20);
        A0B = flg21;
        FLG flg22 = new FLG("CONNECTED_USER_ACTIVE", 21);
        A06 = flg22;
        FLG flg23 = new FLG("SEARCH_MESSAGE_OVER_PSI_ACTION", 22);
        A0M = flg23;
        FLG flg24 = new FLG("START_SHARING_LOCATION_ACTION", 23);
        A0P = flg24;
        FLG flg25 = new FLG("STOP_SHARING_LOCATION_ACTION", 24);
        A0R = flg25;
        FLG flg26 = new FLG("SHARE_CURRENT_PINNED_LOCATION_ACTION", 25);
        A0O = flg26;
        FLG[] flgArr = {flg, flg2, flg3, flg4, flg5, flg6, flg7, flg8, flg9, flg10, flg11, flg12, flg13, flg14, flg15, flg16, flg17, flg18, flg19, flg20, flg21, flg22, flg23, flg24, flg25, flg26};
        A01 = flgArr;
        A00 = AbstractC269016z.A00(flgArr);
    }

    public FLG(String str, int i) {
    }

    public static FLG valueOf(String str) {
        return (FLG) Enum.valueOf(FLG.class, str);
    }

    public static FLG[] values() {
        return (FLG[]) A01.clone();
    }
}
