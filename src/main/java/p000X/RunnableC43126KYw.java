package p000X;

/* renamed from: X.KYw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43126KYw implements Runnable {
    public static final String __redex_internal_original_name = "CameraFocusAnimation$AnimationRunnable";
    public float A00;
    public float A01;
    public final C113475Ty A02;
    public final Runnable A03 = new RunnableC42946KRy(this);
    public final /* synthetic */ C40803JTe A04;

    public RunnableC43126KYw(C40803JTe c40803JTe) {
        this.A04 = c40803JTe;
        C113475Ty c113475TyA0a = AbstractC36439HSu.A0a(c40803JTe.A01);
        c113475TyA0a.A09(C40803JTe.A05);
        c113475TyA0a.A05 = true;
        this.A02 = c113475TyA0a;
        c113475TyA0a.A0A(new C39034If6(this));
    }

    @Override // java.lang.Runnable
    public void run() {
        C43961wV c43961wV = this.A04.A03;
        c43961wV.A01().setX(this.A00 - AbstractC36435HSq.A0M(c43961wV.A01()));
        c43961wV.A01().setY(this.A01 - (c43961wV.A01().getHeight() / 2));
        C113475Ty c113475Ty = this.A02;
        c113475Ty.A06(0.0d);
        c113475Ty.A04();
    }
}
