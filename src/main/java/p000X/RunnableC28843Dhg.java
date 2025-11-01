package p000X;

/* renamed from: X.Dhg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28843Dhg implements Runnable {
    public static final String __redex_internal_original_name = "NTFDSToggleActionAdapter$clickHandlerForAction$1$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC36708Hbw A01;
    public final /* synthetic */ C118825ig A02;
    public final /* synthetic */ boolean A03;

    public RunnableC28843Dhg(AbstractC36708Hbw abstractC36708Hbw, C118825ig c118825ig, int i, boolean z) {
        this.A01 = abstractC36708Hbw;
        this.A03 = z;
        this.A00 = i;
        this.A02 = c118825ig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A04(this.A02, Boolean.valueOf(this.A03), "NTFDSToggleActionAdapter.dispatchOnEvent", 52, this.A00);
    }
}
