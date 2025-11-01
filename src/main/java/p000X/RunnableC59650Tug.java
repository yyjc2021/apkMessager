package p000X;

import java.util.Set;

/* renamed from: X.Tug */
/* loaded from: classes11.dex */
public final class RunnableC59650Tug implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionControllerImpl$13";
    public final /* synthetic */ TeX A00;
    public final /* synthetic */ TNC A01;

    public RunnableC59650Tug(TeX teX, TNC tnc) {
        this.A00 = teX;
        this.A01 = tnc;
    }

    @Override // java.lang.Runnable
    public void run() {
        TeX teX = this.A00;
        synchronized (teX.A0K) {
            Set<InterfaceC60145UAn> set = teX.A0Q;
            for (InterfaceC60145UAn interfaceC60145UAn : set) {
                if (!teX.A0P.contains(interfaceC60145UAn)) {
                    C58890TeV c58890TeV = teX.A08;
                    if (interfaceC60145UAn == null) {
                        throw new NullPointerException();
                    }
                    c58890TeV.A00.A03(interfaceC60145UAn);
                    interfaceC60145UAn.Bpe(this.A01);
                }
            }
            set.clear();
            teX.A0T = true;
        }
        teX.A0G.markerEnd(8716323, teX.A00, (short) 2);
    }
}
