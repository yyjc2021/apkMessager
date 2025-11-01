package p000X;

/* renamed from: X.Dhh */
/* loaded from: classes6.dex */
public final class RunnableC28844Dhh implements Runnable {
    public static final String __redex_internal_original_name = "FigNTRadioButtonComponentSpec$onCheckedChanged$1";
    public final /* synthetic */ AbstractC41993JtO A00;
    public final /* synthetic */ L02 A01;
    public final /* synthetic */ C118825ig A02;
    public final /* synthetic */ boolean A03;

    public RunnableC28844Dhh(AbstractC41993JtO abstractC41993JtO, L02 l02, C118825ig c118825ig, boolean z) {
        this.A03 = z;
        this.A00 = abstractC41993JtO;
        this.A02 = c118825ig;
        this.A01 = l02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A03;
        if (z) {
            this.A00.A06();
        }
        C118825ig c118825ig = this.A02;
        AbstractC42032JuC.A01(c118825ig).A01.A04(c118825ig, Boolean.valueOf(z), "FigNTRadioButtonComponent.onCheckedChanged", 53, this.A01.Aeo());
    }
}
