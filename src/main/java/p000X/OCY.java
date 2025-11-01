package p000X;

/* loaded from: classes9.dex */
public final class OCY implements Runnable {
    public static final String __redex_internal_original_name = "NetworkBoundResource$RequestObservableLiveData$2";
    public final /* synthetic */ C45036LLe A00;
    public final /* synthetic */ NPO A01;

    public OCY(C45036LLe c45036LLe, NPO npo) {
        this.A00 = c45036LLe;
        this.A01 = npo;
    }

    @Override // java.lang.Runnable
    public void run() {
        NKp nKp = this.A00.A02;
        NPO npo = this.A01;
        C45036LLe c45036LLe = nKp.A03;
        if (c45036LLe.getValue() != npo) {
            c45036LLe.setValue(npo);
        }
    }
}
