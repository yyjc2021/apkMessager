package p000X;

/* renamed from: X.DhH */
/* loaded from: classes6.dex */
public final class RunnableC28818DhH implements Runnable {
    public static final String __redex_internal_original_name = "DrawerListVerticalScrollListener$onScrolled$1";
    public final /* synthetic */ C23203Ayv A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;

    public RunnableC28818DhH(C23203Ayv c23203Ayv, boolean z, boolean z2) {
        this.A02 = z;
        this.A01 = z2;
        this.A00 = c23203Ayv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A02;
        boolean z2 = this.A01;
        this.A00.A01.invoke(z ? z2 ? EnumC25955CLb.A04 : EnumC25955CLb.A05 : z2 ? EnumC25955CLb.A02 : EnumC25955CLb.A03);
    }
}
