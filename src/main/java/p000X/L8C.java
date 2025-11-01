package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class L8C {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ L8C[] A01;
    public static final L8C A02;
    public static final L8C A03;
    public static final L8C A04;
    public static final L8C A05;
    public static final L8C A06;
    public static final L8C A07;
    public static final L8C A08;
    public static final L8C A09;
    public static final L8C A0A;
    public static final L8C A0B;
    public static final L8C A0C;
    public static final L8C A0D;
    public final String flow;

    static {
        L8C l8c = new L8C("LOGOUT_SPI", 0, "logout_spi");
        A0B = l8c;
        L8C l8c2 = new L8C("LOGIN_LOGOUT", 1, "login_logout");
        A05 = l8c2;
        L8C l8c3 = new L8C("LOGIN_SMART_LOCK", 2, "login_smart_lock");
        A09 = l8c3;
        L8C l8c4 = new L8C("LOGIN_SPI", 3, "login_spi");
        A0A = l8c4;
        L8C l8c5 = new L8C("LOGIN_LOGOUT_INTEGRATION", 4, "login_logout_integration");
        A06 = l8c5;
        L8C l8c6 = new L8C("PREFILL_PHONE_HINT", 5, "prefill_phone_hint");
        A0C = l8c6;
        L8C l8c7 = new L8C("LOGIN_FRICTIONLESS_LOGIN", 6, "login_frictionless_login");
        A04 = l8c7;
        L8C l8c8 = new L8C("LOGIN_PWD_ENCRYPTION", 7, "login_pwd_encryption");
        A08 = l8c8;
        L8C l8c9 = new L8C("LOGIN_CREDENTIAL_MANAGER", 8, "login_credential_manager");
        A03 = l8c9;
        L8C l8c10 = new L8C("LOGIN_NONCE_REFRESH", 9, "login_nonce_refresh");
        A07 = l8c10;
        L8C l8c11 = new L8C("SMS_RETRIEVER", 10, "sms_retriever");
        A0D = l8c11;
        L8C l8c12 = new L8C("LOGGED_IN_BACKGROUND_NONCE_REFRESH", 11, "logged_in_background_nonce_refresh");
        A02 = l8c12;
        L8C[] l8cArr = {l8c, l8c2, l8c3, l8c4, l8c5, l8c6, l8c7, l8c8, l8c9, l8c10, l8c11, l8c12, new L8C("LOGOUT_NONCE_REFRESH", 12, "logout_nonce_refresh")};
        A01 = l8cArr;
        A00 = AbstractC269016z.A00(l8cArr);
    }

    public L8C(String str, int i, String str2) {
        this.flow = str2;
    }

    public static L8C valueOf(String str) {
        return (L8C) Enum.valueOf(L8C.class, str);
    }

    public static L8C[] values() {
        return (L8C[]) A01.clone();
    }
}
