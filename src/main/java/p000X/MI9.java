package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MI9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MI9[] A01;
    public static final MI9 A02;
    public static final MI9 A03;
    public static final MI9 A04;
    public static final MI9 A05;
    public static final MI9 A06;
    public static final MI9 A07;
    public static final MI9 A08;
    public static final MI9 A09;
    public static final MI9 A0A;
    public static final MI9 A0B;
    public static final MI9 A0C;
    public static final MI9 A0D;
    public static final MI9 A0E;
    public static final MI9 A0F;
    public static final MI9 A0G;
    public static final MI9 A0H;
    public static final MI9 A0I;
    public static final MI9 A0J;
    public static final MI9 A0K;
    public static final MI9 A0L;
    public static final MI9 A0M;
    public static final MI9 A0N;
    public static final MI9 A0O;
    public static final MI9 A0P;
    public static final MI9 A0Q;
    public static final MI9 A0R;
    public static final MI9 A0S;
    public static final MI9 A0T;
    public static final MI9 A0U;
    public static final MI9 A0V;
    public final boolean isError;
    public final String resultMessage;

    static {
        MI9 mi9 = new MI9("BILLING_CLIENT_DISCONNECTED", "Google Billing client disconnected or unavailable", 0, true);
        A02 = mi9;
        MI9 mi92 = new MI9("BILLING_UNAVAILABLE", "Billing API version is not supported for the type requested", 1, true);
        A03 = mi92;
        MI9 mi93 = new MI9("CONSUME_FAILURE", "Failed to consume Google purchase, refund will issue in 3 days", 2, true);
        A04 = mi93;
        MI9 mi94 = new MI9("CONSUME_SKIPPED", "No purchases need to be consumed", 3, false);
        A05 = mi94;
        MI9 mi95 = new MI9("DEVELOPER_ERROR", "Implementation error led to an incorrect state.", 4, true);
        A08 = mi95;
        MI9 mi96 = new MI9("DCP_NOT_ENABLED", "DCP is not enabled for user", 5, true);
        A06 = mi96;
        MI9 mi97 = new MI9("DCP_NOT_ENABLED_FOR_COUNTRY", "DCP is not enabled for the user country", 6, true);
        A07 = mi97;
        MI9 mi98 = new MI9("FB_SYNC_FAILED", "Sync with FB server failed", 7, true);
        A09 = mi98;
        MI9 mi99 = new MI9("FETCH_INTERNAL_BILLING_INFO_FAILED", "Failed to fetch internal billing info", 8, true);
        A0A = mi99;
        MI9 mi910 = new MI9("FI_CHECK_DECLINE", "FI check declined", 9, true);
        A0B = mi910;
        MI9 mi911 = new MI9("FI_CHECK_PENDING", "FI check pending", 10, true);
        A0C = mi911;
        MI9 mi912 = new MI9("IAB_INIT_FAILED", "Error while initializing connection with Google", 11, true);
        A0D = mi912;
        MI9 mi913 = new MI9("IAB_PRODUCT_FETCH_FAILED", "Unable to fetch product from Google", 12, true);
        A0E = mi913;
        MI9 mi914 = new MI9("INIT_NOT_NEEDED", "No need for initializing the in app purchase controller", 13, false);
        A0F = mi914;
        MI9 mi915 = new MI9("INVALID_OFFER_TOKEN", "No valid offer token to purchase subs products", 14, true);
        A0H = mi915;
        MI9 mi916 = new MI9("MALFORMED_DATA", "Data didn't parse properly", 15, true);
        A0I = mi916;
        MI9 mi917 = new MI9("NETWORK_FAILURE", "Network failure, failed to sync with fb", 16, true);
        A0J = mi917;
        MI9 mi918 = new MI9("PENDING_PURCHASE", "Purchase pending on google play", 17, true);
        A0K = mi918;
        MI9 mi919 = new MI9("PENDING_PURCHASE_ON_SKU", "Failure to purchase since item is already owned or active subscription on the same sku", 18, true);
        A0L = mi919;
        MI9 mi920 = new MI9("SERVER_QUOTING_FAILED", "Failed to create quote", 19, true);
        A0M = mi920;
        MI9 mi921 = new MI9("SERVER_VERIFICATION_FAILED", "Failed to verify purchase", 20, true);
        A0N = mi921;
        MI9 mi922 = new MI9("SERVER_VERIFICATION_FAILED_MOCK", "Failed to verify mock purchase", 21, true);
        A0O = mi922;
        MI9 mi923 = new MI9("SUCCESSFUL", "", 22, false);
        A0P = mi923;
        MI9 mi924 = new MI9("SYNCHRONIZATION_FAILED", "Action to synchronize payments with Google completed unsuccessfully", 23, true);
        A0Q = mi924;
        MI9 mi925 = new MI9("SYNCHRONIZATION_SUCCESS", "Action to synchronize payments with Google completed successfully", 24, false);
        A0R = mi925;
        MI9 mi926 = new MI9("UNKNOWN_FAILURE", "Got Unknown State from google", 25, true);
        A0S = mi926;
        MI9 mi927 = new MI9("USER_CANCELLED_PAYMENT", "User cancelled the payment", 26, true);
        A0T = mi927;
        MI9 mi928 = new MI9("USER_CANNOT_ACCESS_PLAY_STORE", "User cannot access Play Store or has Play Store disabled", 27, true);
        A0U = mi928;
        MI9 mi929 = new MI9("USER_PAYMENT_FAILED", "Purchase was unsuccessful in user flow", 28, true);
        A0V = mi929;
        MI9 mi930 = new MI9("INLINE_INITIALIZATION_FAILURE", "Failed to initialize payments inline", 29, true);
        A0G = mi930;
        MI9[] mi9Arr = new MI9[30];
        System.arraycopy(new MI9[]{mi9, mi92, mi93, mi94, mi95, mi96, mi97, mi98, mi99, mi910, mi911, mi912, mi913, mi914, mi915, mi916, mi917, mi918, mi919, mi920, mi921, mi922, mi923, mi924, mi925, mi926, mi927}, 0, mi9Arr, 0, 27);
        System.arraycopy(new MI9[]{mi928, mi929, mi930}, 0, mi9Arr, 27, 3);
        A01 = mi9Arr;
        A00 = AbstractC269016z.A00(mi9Arr);
    }

    public MI9(String str, String str2, int i, boolean z) {
        this.resultMessage = str2;
        this.isError = z;
    }

    public static MI9 valueOf(String str) {
        return (MI9) Enum.valueOf(MI9.class, str);
    }

    public static MI9[] values() {
        return (MI9[]) A01.clone();
    }
}
