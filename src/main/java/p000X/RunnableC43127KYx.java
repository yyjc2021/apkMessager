package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.KYx */
/* loaded from: classes8.dex */
public final class RunnableC43127KYx implements Runnable {
    public static final String __redex_internal_original_name = "TemplateContextReferenceListener$1";
    public final /* synthetic */ C0L8 A00;
    public final /* synthetic */ KEP A01;
    public final /* synthetic */ L02 A02;
    public final /* synthetic */ C118825ig A03;
    public final /* synthetic */ List A04;

    public RunnableC43127KYx(C0L8 c0l8, KEP kep, L02 l02, C118825ig c118825ig, List list) {
        this.A01 = kep;
        this.A03 = c118825ig;
        this.A04 = list;
        this.A02 = l02;
        this.A00 = c0l8;
    }

    @Override // java.lang.Runnable
    public void run() {
        C118825ig c118825ig = this.A03;
        AbstractC36708Hbw abstractC36708HbwA0x = AbstractC36435HSq.A0x(c118825ig);
        List list = this.A04;
        L02 l02 = this.A02;
        C0L8 c0l8 = this.A00;
        int i = this.A01.A01;
        if (abstractC36708HbwA0x instanceof C36709Hbx) {
            throw AnonymousClass001.A0P("This method is not implemented.");
        }
        AbstractC36436HSr.A1T(c118825ig);
        abstractC36708HbwA0x.A07(AbstractC42032JuC.A02(c118825ig), "nt_foreachref_reconcile_keyed_children");
        String id = l02.getId();
        C0CO.A02(id);
        JWX jwx = AbstractC42032JuC.A02(c118825ig).A04;
        C42611KEf c42611KEf = new C42611KEf();
        c42611KEf.A02 = id;
        c42611KEf.A03 = list;
        c42611KEf.A00 = i;
        c42611KEf.A01 = c0l8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        jwx.A00(c42611KEf);
    }
}
