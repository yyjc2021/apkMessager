package p000X;

/* renamed from: X.Dht, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28856Dht implements Runnable {
    public static final String __redex_internal_original_name = "FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$1$1";
    public final /* synthetic */ C0M4 A00;
    public final /* synthetic */ C2QR A01;
    public final /* synthetic */ C78453ki A02;
    public final /* synthetic */ B55 A03;

    public RunnableC28856Dht(C0M4 c0m4, C2QR c2qr, C78453ki c78453ki, B55 b55) {
        this.A01 = c2qr;
        this.A03 = b55;
        this.A00 = c0m4;
        this.A02 = c78453ki;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2QR c2qr = this.A01;
        InterfaceC875145m interfaceC875145m = c2qr.A04;
        if (interfaceC875145m.Baj()) {
            B55 b55 = this.A03;
            b55.A0K = new E49(12, b55, this.A00, c2qr, this.A02);
            AbstractC22352AkD.A19(b55, interfaceC875145m, B55.__redex_internal_original_name);
        }
    }
}
