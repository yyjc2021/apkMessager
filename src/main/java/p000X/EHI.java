package p000X;

/* loaded from: classes7.dex */
public final class EHI implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerPageFragment$5";
    public final /* synthetic */ EGJ A00;

    public EHI(EGJ egj) {
        this.A00 = egj;
    }

    @Override // java.lang.Runnable
    public void run() {
        EGJ egj = this.A00;
        if (egj.A0x) {
            return;
        }
        egj.A0A.setVisibility(0);
    }
}
