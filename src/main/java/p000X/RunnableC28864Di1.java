package p000X;

/* renamed from: X.Di1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28864Di1 implements Runnable {
    public static final String __redex_internal_original_name = "NTSwitchComponentSpec$1";
    public final /* synthetic */ AbstractC36708Hbw A00;
    public final /* synthetic */ L02 A01;
    public final /* synthetic */ C118825ig A02;
    public final /* synthetic */ boolean A03;

    public RunnableC28864Di1(AbstractC36708Hbw abstractC36708Hbw, L02 l02, C118825ig c118825ig, boolean z) {
        this.A00 = abstractC36708Hbw;
        this.A03 = z;
        this.A01 = l02;
        this.A02 = c118825ig;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A04(this.A02, Boolean.valueOf(this.A03), "NTSwitchComponent.onSwitchChange", 57, this.A01.Aeo());
    }
}
