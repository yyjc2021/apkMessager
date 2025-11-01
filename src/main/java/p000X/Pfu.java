package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pfu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pfu[] A01;
    public static final Pfu A02;
    public static final Pfu A03;
    public static final Pfu A04;
    public static final Pfu A05;
    public static final Pfu A06;
    public static final Pfu A07;
    public static final Pfu A08;
    public static final Pfu A09;
    public static final Pfu A0A;
    public static final Pfu A0B;
    public static final Pfu A0C;
    public static final Pfu A0D;
    public static final Pfu A0E;
    public static final Pfu A0F;
    public static final Pfu A0G;
    public static final Pfu A0H;
    public static final Pfu A0I;
    public static final Pfu A0J;
    public static final Pfu A0K;
    public static final Pfu A0L;
    public static final Pfu A0M;
    public static final Pfu A0N;
    public static final Pfu A0O;
    public final String buildConstantName;

    static {
        Pfu pfu = new Pfu("FBINTERNAL", 0, "FBINTERNAL_URL_SCHEME");
        A06 = pfu;
        Pfu pfu2 = new Pfu("FB", 1, "FB_URL_SCHEME");
        A05 = pfu2;
        Pfu pfu3 = new Pfu("FB_WWW_LINK", 2, "FB_WWW_LINK_URL_SCHEME");
        A08 = pfu3;
        Pfu pfu4 = new Pfu("FB_SERVICE", 3, "FB_SERVICE_URL_SCHEME");
        A07 = pfu4;
        Pfu pfu5 = new Pfu("IG", 4, "IG_URL_SCHEME");
        A0C = pfu5;
        Pfu pfu6 = new Pfu("INSTAGRAM", 5, "INSTAGRAM_URL_SCHEME");
        A0D = pfu6;
        Pfu pfu7 = new Pfu("MESSENGER", 6, "MESSENGER_URL_SCHEME");
        A0E = pfu7;
        Pfu pfu8 = new Pfu("MESSENGER_SAMETASK", 7, "MESSENGER_SAMETASK_URL_SCHEME");
        A0F = pfu8;
        Pfu pfu9 = new Pfu("MESSENGER_SECURE", 8, "MESSENGER_SECURE_URL_SCHEME");
        A0G = pfu9;
        Pfu pfu10 = new Pfu("MLITE", 9, "MLITE_URL_SCHEME");
        A0H = pfu10;
        Pfu pfu11 = new Pfu("MLITE_SECURE", 10, "MLITE_SECURE_URL_SCHEME");
        A0I = pfu11;
        Pfu pfu12 = new Pfu("TALK", 11, "TALK_URL_SCHEME");
        A0K = pfu12;
        Pfu pfu13 = new Pfu("BIZAPP_INTERNAL", 12, "BIZAPP_INTERNAL_URL_SCHEME");
        A02 = pfu13;
        Pfu pfu14 = new Pfu("CSMOBILE", 13, "CSMOBILE_URL_SCHEME");
        A03 = pfu14;
        Pfu pfu15 = new Pfu("HTTP", 14, "HTTP_SCHEME");
        A0A = pfu15;
        Pfu pfu16 = new Pfu("HTTPS", 15, "HTTPS_SCHEME");
        A0B = pfu16;
        Pfu pfu17 = new Pfu("DIALTONE", 16, "DIALTONE_URL_SCHEME");
        A04 = pfu17;
        Pfu pfu18 = new Pfu("WORKPLACE", 17, "WORKPLACE_URL_SCHEME");
        A0O = pfu18;
        Pfu pfu19 = new Pfu("PAGES_MANAGER", 18, "PAGES_MANAGER_URL_SCHEME");
        A0J = pfu19;
        Pfu pfu20 = new Pfu("WHATSAPP", 19, "WHATSAPP_URL_SCHEME");
        A0N = pfu20;
        Pfu pfu21 = new Pfu("WA_CONSUMER", 20, "WA_CONSUMER_URL_SCHEME");
        A0L = pfu21;
        Pfu pfu22 = new Pfu("WA_SMB", 21, "WA_SMB_URL_SCHEME");
        A0M = pfu22;
        Pfu pfu23 = new Pfu("HOST_APP", 22, "HOST_APP_URL_SCHEME");
        A09 = pfu23;
        Pfu[] pfuArr = {pfu, pfu2, pfu3, pfu4, pfu5, pfu6, pfu7, pfu8, pfu9, pfu10, pfu11, pfu12, pfu13, pfu14, pfu15, pfu16, pfu17, pfu18, pfu19, pfu20, pfu21, pfu22, pfu23, new Pfu("NONE", 23, null)};
        A01 = pfuArr;
        A00 = AbstractC269016z.A00(pfuArr);
    }

    public Pfu(String str, int i, String str2) {
        this.buildConstantName = str2;
    }

    public static Pfu valueOf(String str) {
        return (Pfu) Enum.valueOf(Pfu.class, str);
    }

    public static Pfu[] values() {
        return (Pfu[]) A01.clone();
    }
}
