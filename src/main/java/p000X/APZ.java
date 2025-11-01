package p000X;

import java.util.Iterator;

/* loaded from: classes5.dex */
public final class APZ implements Runnable {
    public static final String __redex_internal_original_name = "AudioComposerRecorder$updateVolumeAmplitudeCallbackRunnable$1";
    public final /* synthetic */ A4b A00;

    public APZ(A4b a4b) {
        this.A00 = a4b;
    }

    @Override // java.lang.Runnable
    public void run() {
        A4b a4b = this.A00;
        if (a4b.A0F) {
            double dA06 = ((C139016fC) C273418w.A0D(a4b.A05)).A06();
            C208609vh c208609vh = a4b.A08;
            c208609vh.A00(dA06);
            long jA00 = (C273418w.A00(a4b.A06) - a4b.A03) - a4b.A02;
            A62 a62 = c208609vh.A00;
            C199429ba c199429ba = a62.A01;
            if (c199429ba != null) {
                Iterator it = c199429ba.A00.iterator();
                while (it.hasNext()) {
                    ((InterfaceC22247AiR) it.next()).DIs(jA00);
                }
                AbstractC93754aD.A0I(a4b.A07).postDelayed(this, 50L);
                if (jA00 < a4b.A00) {
                    return;
                }
                A4b.A02(a4b);
                C199429ba c199429ba2 = a62.A01;
                if (c199429ba2 != null) {
                    Iterator it2 = c199429ba2.A00.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC22247AiR) it2.next()).COP();
                    }
                    return;
                }
            }
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
    }
}
