package p000X;

/* renamed from: X.KWn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43065KWn implements Runnable {
    public static final String __redex_internal_original_name = "TemplateContextReferenceListener$2";
    public final /* synthetic */ KEP A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ Object A02;

    public RunnableC43065KWn(KEP kep, C118825ig c118825ig, Object obj) {
        this.A00 = kep;
        this.A01 = c118825ig;
        this.A02 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        C118825ig c118825ig = this.A01;
        AbstractC36708Hbw abstractC36708HbwA0x = AbstractC36435HSq.A0x(c118825ig);
        KEP kep = this.A00;
        abstractC36708HbwA0x.A04(c118825ig, this.A02, "TemplateContextReferenceListener.mainthreadOnlyNotifyRefValueChanged", kep.A01, kep.A00);
    }
}
