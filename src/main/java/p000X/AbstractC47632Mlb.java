package p000X;

/* renamed from: X.Mlb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47632Mlb {
    public static final NEj A00;
    public static final NEj A01;
    public static final NEj A02;
    public static final NEj A03;
    public static final NEj A04;
    public static final NEj A05;
    public static final NEj A06;
    public static final NEj A07;
    public static final NEj A08;
    public static final NEj A09;
    public static final NEj A0A;
    public static final NEj A0B;
    public static final NEj A0C;
    public static final NEj A0D;
    public static final NEj A0E;
    public static final NEj A0F;
    public static final NEj A0G;
    public static final NEj A0H;
    public static final NEj A0I;
    public static final NEj A0J;
    public static final NEj A0K;

    static {
        NEj nEj = new NEj();
        nEj.A00 = 3;
        nEj.A01 = "Google Play In-app Billing API version is less than 3";
        A03 = nEj;
        A04 = NEj.A00("Google Play In-app Billing API version is less than 9", 3);
        A05 = NEj.A00("Billing service unavailable on device.", 3);
        NEj nEj2 = new NEj();
        nEj2.A00 = 5;
        nEj2.A01 = "Client is already in the process of connecting to billing service.";
        A06 = nEj2;
        A07 = NEj.A00("The list of SKUs can't be empty.", 5);
        A08 = NEj.A00("SKU type can't be empty.", 5);
        A09 = NEj.A00("Product type can't be empty.", 5);
        NEj nEj3 = new NEj();
        nEj3.A00 = -2;
        nEj3.A01 = "Client does not support extra params.";
        A0A = nEj3;
        NEj nEj4 = new NEj();
        nEj4.A00 = 5;
        nEj4.A01 = "Invalid purchase token.";
        A0B = nEj4;
        NEj nEj5 = new NEj();
        nEj5.A00 = 6;
        nEj5.A01 = "An internal error occurred.";
        A0C = nEj5;
        NEj nEj6 = new NEj();
        nEj6.A00 = 0;
        nEj6.A01 = "";
        A0D = nEj6;
        NEj nEj7 = new NEj();
        nEj7.A00 = -1;
        nEj7.A01 = "Service connection is disconnected.";
        A0E = nEj7;
        NEj nEj8 = new NEj();
        nEj8.A00 = 2;
        nEj8.A01 = "Timeout communicating with service.";
        A0F = nEj8;
        NEj nEj9 = new NEj();
        nEj9.A00 = -2;
        nEj9.A01 = "Client does not support subscriptions.";
        A0G = nEj9;
        A0H = NEj.A00("Client does not support get purchase history.", -2);
        A0I = NEj.A00("Client does not support multi-item purchases.", -2);
        A0J = NEj.A00("Client does not support offer_id_token.", -2);
        A0K = NEj.A00("Client does not support ProductDetails.", -2);
        A00 = NEj.A00("Play Store version installed does not support get billing config.", -2);
        NEj nEj10 = new NEj();
        nEj10.A00 = 4;
        nEj10.A01 = "Item is unavailable for purchase.";
        A01 = nEj10;
        NEj nEj11 = new NEj();
        nEj11.A00 = 5;
        nEj11.A01 = "To use this API you must specify a PurchasesUpdateListener when initializing a BillingClient.";
        A02 = nEj11;
    }
}
