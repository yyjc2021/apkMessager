package p000X;

import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2TI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2TI {
    public static final /* synthetic */ C2TI[] A00;
    public static final C2TI A01;
    public static final C2TI A02;
    public static final C2TI A03;
    public static final C2TI A04;
    public static final C2TI A05;
    public static final C2TI A06;
    public static final C2TI A07;
    public static final C2TI A08;
    public static final C2TI A09;
    public static final C2TI A0A;
    public static final C2TI A0B;
    public static final C2TI A0C;
    public static final C2TI A0D;
    public static final C2TI A0E;
    public static final C2TI A0F;
    public static final C2TI A0G;
    public static final C2TI A0H;
    public static final C2TI A0I;
    public static final C2TI A0J;
    public static final C2TI A0K;
    public static final C2TI A0L;
    public static final C2TI A0M;
    public static final C2TI A0N;
    public static final C2TI A0O;
    public static final C2TI A0P;
    public static final C2TI A0Q;
    public static final C2TI A0R;
    public static final C2TI A0S;
    public static final C2TI A0T;
    public static final C2TI A0U;
    public static final C2TI A0V;
    public static final C2TI A0W;
    public final String serverValue;

    static {
        C2TI c2ti = new C2TI("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0, "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
        A0W = c2ti;
        C2TI c2ti2 = new C2TI("AI_BOT", 1, "AI_BOT");
        A01 = c2ti2;
        C2TI c2ti3 = new C2TI("BIZ_AI_AGENT", 2, "BIZ_AI_AGENT");
        C2TI c2ti4 = new C2TI("CARRIER_MESSAGING_GROUP", 3, "CARRIER_MESSAGING_GROUP");
        C2TI c2ti5 = new C2TI("CARRIER_MESSAGING_ONE_TO_ONE", 4, "CARRIER_MESSAGING_ONE_TO_ONE");
        C2TI c2ti6 = new C2TI("COMMUNITY_ANNOUNCEMENT_JOINED_THREAD", 5, "COMMUNITY_ANNOUNCEMENT_JOINED_THREAD");
        A02 = c2ti6;
        C2TI c2ti7 = new C2TI("COMMUNITY_ANNOUNCEMENT_UNJOINED_THREAD", 6, "COMMUNITY_ANNOUNCEMENT_UNJOINED_THREAD");
        A03 = c2ti7;
        C2TI c2ti8 = new C2TI("COMMUNITY_BROADCAST_JOINED_THREAD", 7, "COMMUNITY_BROADCAST_JOINED_THREAD");
        A04 = c2ti8;
        C2TI c2ti9 = new C2TI("COMMUNITY_BROADCAST_UNJOINED_THREAD", 8, "COMMUNITY_BROADCAST_UNJOINED_THREAD");
        A05 = c2ti9;
        C2TI c2ti10 = new C2TI("COMMUNITY_CHANNEL_CATEGORY", 9, "COMMUNITY_CHANNEL_CATEGORY");
        A06 = c2ti10;
        C2TI c2ti11 = new C2TI("COMMUNITY_FOLDER", 10, "COMMUNITY_FOLDER");
        A07 = c2ti11;
        C2TI c2ti12 = new C2TI("COMMUNITY_GROUP", 11, "COMMUNITY_GROUP");
        A08 = c2ti12;
        C2TI c2ti13 = new C2TI("COMMUNITY_GROUP_INVITED_UNJOINED", 12, "COMMUNITY_GROUP_INVITED_UNJOINED");
        C2TI c2ti14 = new C2TI("COMMUNITY_GROUP_UNJOINED", 13, "COMMUNITY_GROUP_UNJOINED");
        A09 = c2ti14;
        C2TI c2ti15 = new C2TI("COMMUNITY_PRIVATE_HIDDEN_JOINED_THREAD", 14, "COMMUNITY_PRIVATE_HIDDEN_JOINED_THREAD");
        A0A = c2ti15;
        C2TI c2ti16 = new C2TI("COMMUNITY_PRIVATE_HIDDEN_UNJOINED_THREAD", 15, "COMMUNITY_PRIVATE_HIDDEN_UNJOINED_THREAD");
        A0B = c2ti16;
        C2TI c2ti17 = new C2TI("COMMUNITY_SUB_THREAD", 16, "COMMUNITY_SUB_THREAD");
        A0C = c2ti17;
        C2TI c2ti18 = new C2TI("DISCOVERABLE_PUBLIC_BROADCAST_CHAT", 17, "DISCOVERABLE_PUBLIC_BROADCAST_CHAT");
        A0D = c2ti18;
        C2TI c2ti19 = new C2TI("DISCOVERABLE_PUBLIC_BROADCAST_CHAT_UNJOINED", 18, "DISCOVERABLE_PUBLIC_BROADCAST_CHAT_UNJOINED");
        A0E = c2ti19;
        C2TI c2ti20 = new C2TI("DISCOVERABLE_PUBLIC_CHAT", 19, "DISCOVERABLE_PUBLIC_CHAT");
        A0F = c2ti20;
        C2TI c2ti21 = new C2TI("DISCOVERABLE_PUBLIC_CHAT_UNJOINED", 20, "DISCOVERABLE_PUBLIC_CHAT_UNJOINED");
        A0G = c2ti21;
        C2TI c2ti22 = new C2TI("DISCOVERABLE_PUBLIC_CHAT_V2", 21, "DISCOVERABLE_PUBLIC_CHAT_V2");
        A0H = c2ti22;
        C2TI c2ti23 = new C2TI("DISCOVERABLE_PUBLIC_CHAT_V2_UNJOINED", 22, "DISCOVERABLE_PUBLIC_CHAT_V2_UNJOINED");
        A0I = c2ti23;
        C2TI c2ti24 = new C2TI("FOLDER", 23, "FOLDER");
        A0J = c2ti24;
        C2TI c2ti25 = new C2TI("GEMSTONE", 24, "GEMSTONE");
        C2TI c2ti26 = new C2TI("GROUP", 25, "GROUP");
        A0K = c2ti26;
        C2TI c2ti27 = new C2TI("GROUP_WITH_AI_BOT", 26, "GROUP_WITH_AI_BOT");
        A0L = c2ti27;
        C2TI c2ti28 = new C2TI("LWG", 27, "LWG");
        C2TI c2ti29 = new C2TI("MARKETPLACE", 28, "MARKETPLACE");
        A0M = c2ti29;
        C2TI c2ti30 = new C2TI("META_AI_SIDE_CHAT", 29, "META_AI_SIDE_CHAT");
        C2TI c2ti31 = new C2TI("MONTAGE", 30, "MONTAGE");
        A0N = c2ti31;
        C2TI c2ti32 = new C2TI("ONE_TO_ONE", 31, "ONE_TO_ONE");
        A0O = c2ti32;
        C2TI c2ti33 = new C2TI("PAGE_FOLLOW_UP", 32, "PAGE_FOLLOW_UP");
        A0P = c2ti33;
        C2TI c2ti34 = new C2TI(PaymentDetailChangeTypes$Companion.PHONE_NUMBER, 33, PaymentDetailChangeTypes$Companion.PHONE_NUMBER);
        A0Q = c2ti34;
        C2TI c2ti35 = new C2TI("PINNED", 34, "PINNED");
        C2TI c2ti36 = new C2TI("ROOM", 35, "ROOM");
        A0R = c2ti36;
        C2TI c2ti37 = new C2TI("SECURE_MESSAGE_OVER_WA_GROUP", 36, "SECURE_MESSAGE_OVER_WA_GROUP");
        A0S = c2ti37;
        C2TI c2ti38 = new C2TI("SECURE_MESSAGE_OVER_WA_ONE_TO_ONE", 37, "SECURE_MESSAGE_OVER_WA_ONE_TO_ONE");
        A0T = c2ti38;
        C2TI c2ti39 = new C2TI("TINCAN_GROUP_DISAPPEARING", 38, "TINCAN_GROUP_DISAPPEARING");
        C2TI c2ti40 = new C2TI("TINCAN_ONE_TO_ONE", 39, "TINCAN_ONE_TO_ONE");
        A0U = c2ti40;
        C2TI c2ti41 = new C2TI("TINCAN_ONE_TO_ONE_DISAPPEARING", 40, "TINCAN_ONE_TO_ONE_DISAPPEARING");
        A0V = c2ti41;
        C2TI c2ti42 = new C2TI("XAC_GROUP", 41, "XAC_GROUP");
        C2TI[] c2tiArr = new C2TI[42];
        System.arraycopy(new C2TI[]{c2ti, c2ti2, c2ti3, c2ti4, c2ti5, c2ti6, c2ti7, c2ti8, c2ti9, c2ti10, c2ti11, c2ti12, c2ti13, c2ti14, c2ti15, c2ti16, c2ti17, c2ti18, c2ti19, c2ti20, c2ti21, c2ti22, c2ti23, c2ti24, c2ti25, c2ti26, c2ti27}, 0, c2tiArr, 0, 27);
        System.arraycopy(new C2TI[]{c2ti28, c2ti29, c2ti30, c2ti31, c2ti32, c2ti33, c2ti34, c2ti35, c2ti36, c2ti37, c2ti38, c2ti39, c2ti40, c2ti41, c2ti42}, 0, c2tiArr, 27, 15);
        A00 = c2tiArr;
    }

    public C2TI(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static C2TI valueOf(String str) {
        return (C2TI) Enum.valueOf(C2TI.class, str);
    }

    public static C2TI[] values() {
        return (C2TI[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
