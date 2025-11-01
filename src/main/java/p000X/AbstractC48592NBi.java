package p000X;

import java.util.Map;

/* renamed from: X.NBi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48592NBi {
    public static final Map A00;
    public static final Map A01;

    static {
        MGn mGn = MGn.A02;
        C03R c03rA00 = A00(mGn, "BILLING_UNAVAILABLE", "Billing API version is not supported for the type requested");
        MGn mGn2 = MGn.A03;
        C03R c03rA002 = A00(mGn2, "DEVELOPER_ERROR", "Invalid arguments provided to the API");
        MGn mGn3 = MGn.A04;
        C03R c03rA003 = A00(mGn3, "ERROR", "Fatal error during the API action");
        MGn mGn4 = MGn.A05;
        C03R c03rA004 = A00(mGn4, "FEATURE_NOT_SUPPORTED", "Requested feature is not supported by Play Store on the current device");
        MGn mGn5 = MGn.A06;
        C03R c03rA005 = A00(mGn5, "ITEM_ALREADY_OWNED", "Failure to purchase since item is already owned");
        MGn mGn6 = MGn.A07;
        C03R c03rA006 = A00(mGn6, "ITEM_NOT_OWNED", "Failure to consume since item is not owned");
        MGn mGn7 = MGn.A08;
        C03R c03rA007 = A00(mGn7, "ITEM_UNAVAILABLE", "Requested product is not available for purchase");
        MGn mGn8 = MGn.A0A;
        C03R c03rA008 = A00(mGn8, "OK", "Success");
        MGn mGn9 = MGn.A0B;
        C03R c03rA009 = A00(mGn9, "SERVICE_DISCONNECTED", "Play Store service is not connected now - potentially transient state");
        MGn mGn10 = MGn.A0D;
        C03R c03rA0010 = A00(mGn10, "SERVICE_UNAVAILABLE", "The service is currently unavailable");
        MGn mGn11 = MGn.A0E;
        C03R c03rA0011 = A00(mGn11, "USER_CANCELED", "User pressed back or canceled a dialog");
        MGn mGn12 = MGn.A09;
        A01 = C05A.A0D(c03rA00, c03rA002, c03rA003, c03rA004, c03rA005, c03rA006, c03rA007, c03rA008, c03rA009, c03rA0010, c03rA0011, A00(mGn12, "NETWORK_ERROR", "Network connection is down"));
        A00 = C05A.A0D(A00(mGn, "BILLING_UNAVAILABLE", "Billing API version is not supported for the type requested"), A00(mGn2, "DEVELOPER_ERROR", "Invalid arguments provided to the API"), A00(mGn3, "ERROR", "Fatal error during the API action"), A00(mGn4, "FEATURE_NOT_SUPPORTED", "Requested feature is not supported by Play Store on the current device"), A00(mGn5, "ITEM_ALREADY_OWNED", "Failure to purchase since item is already owned"), A00(mGn6, "ITEM_NOT_OWNED", "Failure to consume since item is not owned"), A00(mGn7, "ITEM_UNAVAILABLE", "Requested product is not available for purchase"), A00(mGn8, "OK", "Success"), A00(mGn9, "SERVICE_DISCONNECTED", "Play Store service is not connected now - potentially transient state"), A00(mGn10, "SERVICE_TIMEOUT", "The request has reached the maximum timeout before Google Play responds"), A00(mGn11, "USER_CANCELED", "User pressed back or canceled a dialog"), A00(mGn12, "SERVICE_UNAVAILABLE", "Network connection is down"));
    }

    public static C03R A00(Object obj, String str, String str2) {
        return new C03R(obj, new C47943Mqu(str, str2));
    }
}
