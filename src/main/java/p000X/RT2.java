package p000X;

/* loaded from: classes10.dex */
public final class RT2 implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineController$22";
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC55800Rpu A01;
    public final /* synthetic */ String A02;

    public RT2(int i, String str, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A00 = i;
        this.A01 = interfaceC55800Rpu;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = this.A00;
        if (i == 0 || i == 4) {
            this.A01.onSuccess();
            return;
        }
        C51782P2n c51782P2n = new C51782P2n(this.A02);
        c51782P2n.A04("fba_error_code", String.valueOf(i));
        this.A01.C3H(c51782P2n);
    }
}
