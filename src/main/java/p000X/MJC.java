package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MJC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MJC[] A01;
    public static final MJC A02;
    public static final MJC A03;
    public static final MJC A04;
    public static final MJC A05;
    public static final MJC A06;
    public static final MJC A07;
    public static final MJC A08;
    public static final MJC A09;
    public static final MJC A0A;
    public static final MJC A0B;
    public static final MJC A0C;
    public static final MJC A0D;
    public static final MJC A0E;
    public static final MJC A0F;
    public static final MJC A0G;
    public static final MJC A0H;
    public static final MJC A0I;
    public static final MJC A0J;
    public static final MJC A0K;
    public static final MJC A0L;
    public final String value;

    static {
        MJC mjc = new MJC("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0, "UNSET");
        A0L = mjc;
        MJC mjc2 = new MJC("IAB_META_CHECKOUT_SDK", 1, "IAB_META_CHECKOUT_SDK");
        A0D = mjc2;
        MJC mjc3 = new MJC("IAB_META_CHECKOUT_SCA", 2, "IAB_META_CHECKOUT_SCA");
        A0C = mjc3;
        MJC mjc4 = new MJC("IAB_META_CHECKOUT_FIRMLY", 3, "IAB_META_CHECKOUT_FIRMLY");
        A0A = mjc4;
        MJC mjc5 = new MJC("IAB_STICKY_UTM_PARAMS", 4, "IAB_STICKY_UTM_PARAMS");
        A0J = mjc5;
        MJC mjc6 = new MJC("IAB_META_CHECKOUT_METAPAYMENTS_SDK", 5, "IAB_META_CHECKOUT_METAPAYMENTS_SDK");
        A0B = mjc6;
        MJC mjc7 = new MJC("IAB_WATCH_AND_BROWSE_WEB_TO_WA", 6, "IAB_WATCH_AND_BROWSE_WEB_TO_WA");
        A0K = mjc7;
        MJC mjc8 = new MJC("IAB_NO_ADS_CONTEXT", 7, "IAB_NO_ADS_CONTEXT");
        A0E = mjc8;
        MJC mjc9 = new MJC("IAB_AUTOFILL_ADS_PERSONALIZATION", 8, "IAB_AUTOFILL_ADS_PERSONALIZATION");
        A05 = mjc9;
        MJC mjc10 = new MJC("IAB_AUTOFILL_ADS_PERSONALIZATION_V2", 9, "IAB_AUTOFILL_ADS_PERSONALIZATION_V2");
        A06 = mjc10;
        MJC mjc11 = new MJC("IAB_PAYPAL_CHECKOUT", 10, "IAB_PAYPAL_CHECKOUT");
        A0F = mjc11;
        MJC mjc12 = new MJC("IAB_PROMO_ADS_AUTOFILL", 11, "IAB_PROMO_ADS_AUTOFILL");
        A0G = mjc12;
        MJC mjc13 = new MJC("IAB_BUY_WITH_PRIME", 12, "IAB_BUY_WITH_PRIME");
        A09 = mjc13;
        MJC mjc14 = new MJC("IAB_SHOPS", 13, "IAB_SHOPS");
        A0H = mjc14;
        MJC mjc15 = new MJC("IAB_B2P_MESSENGER_THREAD", 14, "IAB_B2P_MESSENGER_THREAD");
        A08 = mjc15;
        MJC mjc16 = new MJC("IAB_B2P_DIRECT_THREAD", 15, "IAB_B2P_DIRECT_THREAD");
        A07 = mjc16;
        MJC mjc17 = new MJC("IAB_AGENTIC_SHEET_ENTRYPOINT", 16, "IAB_AGENTIC_SHEET_ENTRYPOINT");
        A02 = mjc17;
        MJC mjc18 = new MJC("IAB_AI_AGENT", 17, "IAB_AI_AGENT");
        A03 = mjc18;
        MJC mjc19 = new MJC("IAB_AI_AGENT_RECRUITED", 18, "IAB_AI_AGENT_RECRUITED");
        A04 = mjc19;
        MJC mjc20 = new MJC("IAB_SHOPS_SHOPIFY_CHECKOUT", 19, "IAB_SHOPS_SHOPIFY_CHECKOUT");
        A0I = mjc20;
        MJC[] mjcArr = {mjc, mjc2, mjc3, mjc4, mjc5, mjc6, mjc7, mjc8, mjc9, mjc10, mjc11, mjc12, mjc13, mjc14, mjc15, mjc16, mjc17, mjc18, mjc19, mjc20, new MJC("IAB_CTWA_WHATSAPP_PLUGIN_ATTRIBUTION", 20, "IAB_CTWA_WHATSAPP_PLUGIN_ATTRIBUTION")};
        A01 = mjcArr;
        A00 = AbstractC269016z.A00(mjcArr);
    }

    public MJC(String str, int i, String str2) {
        this.value = str2;
    }

    public static MJC valueOf(String str) {
        return (MJC) Enum.valueOf(MJC.class, str);
    }

    public static MJC[] values() {
        return (MJC[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
