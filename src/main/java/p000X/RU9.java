package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RU9 implements Runnable {
    public static final String __redex_internal_original_name = "FBMediaCompositionPlayer$updateHdrMode$1";
    public final /* synthetic */ RBW A00;
    public final /* synthetic */ QRI A01;
    public final /* synthetic */ boolean A02;

    public RU9(RBW rbw, QRI qri, boolean z) {
        this.A02 = z;
        this.A00 = rbw;
        this.A01 = qri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QRI qri;
        int i;
        if (this.A02 && RBW.A0S(this.A00)) {
            qri = this.A01;
            i = 7;
        } else {
            qri = this.A01;
            i = 3;
        }
        Iterator itA12 = AnonymousClass001.A12(qri.A0D);
        while (itA12.hasNext()) {
            InterfaceC56024RuU interfaceC56024RuU = ((C54578RBn) C18P.A0g(itA12)).A00;
            if (interfaceC56024RuU != null) {
                interfaceC56024RuU.DIg(i);
            }
        }
    }
}
