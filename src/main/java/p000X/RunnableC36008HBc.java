package p000X;

/* renamed from: X.HBc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36008HBc implements Runnable {
    public static final String __redex_internal_original_name = "ContactPickerDelayingListFilter$2";
    public final /* synthetic */ C34799GfW A00;
    public final /* synthetic */ CharSequence A01;

    public RunnableC36008HBc(C34799GfW c34799GfW, CharSequence charSequence) {
        this.A00 = c34799GfW;
        this.A01 = charSequence;
    }

    @Override // java.lang.Runnable
    public void run() {
        C34799GfW c34799GfW = this.A00;
        CharSequence charSequence = this.A01;
        c34799GfW.A04 = null;
        c34799GfW.A00.ATy(charSequence);
    }
}
