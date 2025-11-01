package p000X;

import java.util.Set;

/* renamed from: X.TvV */
/* loaded from: classes11.dex */
public final class RunnableC59684TvV implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionControllerImpl$9";
    public final /* synthetic */ TeX A00;
    public final /* synthetic */ InterfaceC60145UAn A01;
    public final /* synthetic */ TNC A02;

    public RunnableC59684TvV(TeX teX, InterfaceC60145UAn interfaceC60145UAn, TNC tnc) {
        this.A00 = teX;
        this.A01 = interfaceC60145UAn;
        this.A02 = tnc;
    }

    @Override // java.lang.Runnable
    public void run() {
        TeX teX = this.A00;
        synchronized (teX.A0K) {
            if (teX.A0T) {
                Set set = teX.A0P;
                InterfaceC60145UAn interfaceC60145UAn = this.A01;
                if (!set.contains(interfaceC60145UAn)) {
                    C58890TeV c58890TeV = teX.A08;
                    if (interfaceC60145UAn == null) {
                        throw new NullPointerException();
                    }
                    c58890TeV.A00.A03(interfaceC60145UAn);
                    interfaceC60145UAn.Bpe(this.A02);
                }
            } else {
                teX.A0Q.add(this.A01);
            }
        }
    }
}
