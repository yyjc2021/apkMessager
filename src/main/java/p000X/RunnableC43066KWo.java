package p000X;

/* renamed from: X.KWo */
/* loaded from: classes8.dex */
public final class RunnableC43066KWo implements Runnable {
    public static final String __redex_internal_original_name = "TemplateContextReferenceListener$3";
    public final /* synthetic */ KEP A00;
    public final /* synthetic */ KEP A01;
    public final /* synthetic */ Object A02;

    public RunnableC43066KWo(KEP kep, KEP kep2, Object obj) {
        this.A00 = kep;
        this.A01 = kep2;
        this.A02 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        C118825ig c118825ig;
        L02 l02A02;
        L02 l02A022;
        KEP kep = this.A01;
        Object obj = this.A02;
        C42033JuD.A05();
        int i = kep.A01;
        if (i == -1 || (c118825ig = (C118825ig) kep.A03.get()) == null || (l02A02 = AbstractC42032JuC.A03(c118825ig).A02(c118825ig, kep.A02)) == null || (l02A022 = AbstractC42032JuC.A03(c118825ig).A02(c118825ig, kep.A00)) == null) {
            return;
        }
        C42033JuD.A06(AbstractC42032JuC.A01(c118825ig).A00.A00.A03(c118825ig.A00, l02A02.BGX()), "Unsupported Reference Style: %d");
        if (AbstractC57752iI.A00(l02A022.BLy(i), obj)) {
            return;
        }
        AbstractC36435HSq.A0x(c118825ig).A06(c118825ig, new RunnableC43065KWn(kep, c118825ig, obj));
    }
}
