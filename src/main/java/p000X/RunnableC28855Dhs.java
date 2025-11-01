package p000X;

/* renamed from: X.Dhs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28855Dhs implements Runnable {
    public static final String __redex_internal_original_name = "PeopleYouMayKnowHscrollComponent$onHscrollButtonClicked$newItem$1$sendFriendRequest$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ InterfaceC881248q A02;
    public final /* synthetic */ C120855mo A03;

    public RunnableC28855Dhs(InterfaceC881248q interfaceC881248q, C120855mo c120855mo, int i, int i2) {
        this.A03 = c120855mo;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = interfaceC881248q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C120855mo c120855mo = this.A03;
        int i = this.A00 + 1;
        int i2 = this.A01 - 1;
        if (i > i2) {
            i = i2;
        }
        c120855mo.A02(C0RG.A0C, i, AbstractC22356AkH.A02(this.A02, C18O.A05(EnumC45451zD.A04)) * 3);
    }
}
