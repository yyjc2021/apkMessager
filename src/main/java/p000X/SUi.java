package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SUi {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUi[] A01;
    public static final SUi A02;
    public static final SUi A03;
    public static final SUi A04;
    public static final SUi A05;
    public static final SUi A06;
    public static final SUi A07;
    public static final SUi A08;
    public static final SUi A09;
    public static final SUi A0A;
    public static final SUi A0B;
    public static final SUi A0C;
    public static final SUi A0D;
    public static final SUi A0E;
    public static final SUi A0F;
    public static final SUi A0G;
    public static final SUi A0H;
    public static final SUi A0I;
    public final int value;

    static {
        SUi sUi = new SUi(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0);
        A0I = sUi;
        SUi sUi2 = new SUi("INTERNAL", 1, 1);
        A0A = sUi2;
        SUi sUi3 = new SUi("ACCESS_DENIED", 2, 2);
        A02 = sUi3;
        SUi sUi4 = new SUi("ACCOUNT_NOT_FOUND", 3, 3);
        A06 = sUi4;
        SUi sUi5 = new SUi("MALFORMED_INPUT", 4, 4);
        A0F = sUi5;
        SUi sUi6 = new SUi("REGISTRATION_NOT_IN_PROGRESS", 5, 5);
        A0G = sUi6;
        SUi sUi7 = new SUi("LOGIN_NOT_IN_PROGRESS", 6, 6);
        A0D = sUi7;
        SUi sUi8 = new SUi("ACCOUNT_DELETED", 7, 7);
        A04 = sUi8;
        SUi sUi9 = new SUi("INCOMPLETE_REGISTRATION", 8, 8);
        A09 = sUi9;
        SUi sUi10 = new SUi("ACCOUNT_ALREADY_REGISTERED", 9, 9);
        A03 = sUi10;
        SUi sUi11 = new SUi("LOGIN_ATTEMPTS_EXHAUSTED", 10, 10);
        A0C = sUi11;
        SUi sUi12 = new SUi("LOGIN_RATE_LIMITED", 11, 11);
        A0E = sUi12;
        SUi sUi13 = new SUi("INTERNAL_NON_RETRYABLE", 12, 12);
        A0B = sUi13;
        SUi sUi14 = new SUi("ACCOUNT_MIGRATED", 13, 13);
        A05 = sUi14;
        SUi sUi15 = new SUi("REQUEST_IN_PROGRESS", 14, 14);
        A0H = sUi15;
        SUi sUi16 = new SUi("GET_USERS_PENDING_FLEET_MIGRATION_RATE_LIMITED", 15, 15);
        A07 = sUi16;
        SUi sUi17 = new SUi("INCOMPATIBLE_API_VERSION", 16, 16);
        A08 = sUi17;
        SUi[] sUiArr = {sUi, sUi2, sUi3, sUi4, sUi5, sUi6, sUi7, sUi8, sUi9, sUi10, sUi11, sUi12, sUi13, sUi14, sUi15, sUi16, sUi17, new SUi("SERVICE_OVERLOADED", 17, 17)};
        A01 = sUiArr;
        A00 = AbstractC269016z.A00(sUiArr);
    }

    public SUi(String str, int i, int i2) {
        this.value = i2;
    }

    public static SUi valueOf(String str) {
        return (SUi) Enum.valueOf(SUi.class, str);
    }

    public static SUi[] values() {
        return (SUi[]) A01.clone();
    }
}
