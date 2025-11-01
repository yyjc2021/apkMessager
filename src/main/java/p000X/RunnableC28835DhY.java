package p000X;

/* renamed from: X.DhY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28835DhY implements Runnable {
    public static final String __redex_internal_original_name = "SuggestedComponent$render$onTextChanged$1$runnable$1";
    public final /* synthetic */ C25237Bso A00;
    public final /* synthetic */ CWQ A01;
    public final /* synthetic */ String A02;

    public RunnableC28835DhY(C25237Bso c25237Bso, CWQ cwq, String str) {
        this.A01 = cwq;
        this.A00 = c25237Bso;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27556CxS c27556CxSA00 = this.A01.A00("generated_suggested_sticker_search_loader_key");
        if (c27556CxSA00 != null) {
            C25237Bso c25237Bso = this.A00;
            String str = this.A02;
            c27556CxSA00.A01(new C195009Hp(c25237Bso.A09, C18N.A0g(), str));
        }
    }
}
