package p000X;

/* renamed from: X.Dhj */
/* loaded from: classes6.dex */
public final class RunnableC28846Dhj implements Runnable {
    public static final String __redex_internal_original_name = "AudioMessageStatusBarComponent$render$updateUiRunnable$1";
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C2JG A02;
    public final /* synthetic */ C25042BpX A03;

    public RunnableC28846Dhj(C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C25042BpX c25042BpX) {
        this.A03 = c25042BpX;
        this.A00 = c2jg;
        this.A02 = c2jg2;
        this.A01 = c2jg3;
    }

    @Override // java.lang.Runnable
    public void run() {
        C02M.A05(".run", -1443519831);
        try {
            C25042BpX c25042BpX = this.A03;
            boolean zA07 = c25042BpX.A02.A07();
            AbstractC22355AkG.A1P(this.A00, zA07);
            if (zA07) {
                this.A02.A03(C25042BpX.A05(c25042BpX));
                C2JG c2jg = this.A01;
                C82503sC c82503sC = c25042BpX.A02;
                C54003QlR c54003QlRA01 = c82503sC.A01();
                int iA03 = c54003QlRA01 != null ? c54003QlRA01.A03() : 1;
                c2jg.A03(Float.valueOf(iA03 == 0 ? 0.0f : (c82503sC.A01() != null ? r0.A04() : 0) / iA03));
            }
            c25042BpX.A00.postDelayed(this, 25L);
            C02M.A00(160302874);
        } catch (Throwable th) {
            C02M.A00(2093144477);
            throw th;
        }
    }
}
