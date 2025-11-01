package p000X;

import androidx.lifecycle.Lifecycle;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class ELZ {
    public Lifecycle A00;
    public final long A01;
    public final C30395ELe A02;

    public ELZ(Lifecycle lifecycle, C30395ELe c30395ELe, long j) {
        C24750yX.A0G(c30395ELe, 1);
        this.A02 = c30395ELe;
        this.A01 = j;
        this.A00 = lifecycle;
    }

    public final ListenableFuture A00() {
        long j = this.A01;
        Lifecycle lifecycle = this.A00;
        C30395ELe c30395ELe = this.A02;
        SettableFuture settableFutureA0f = C18N.A0f();
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "447151659733423");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        ((C52742Wq) C273418w.A0D(c30395ELe.A00)).A01(new C22463Am3(settableFutureA0f, c30395ELe, 44), privacyContextNewPrivacyContextNative, j);
        return !lifecycle.equals(C2BG.A00) ? AbstractC33076FjY.A00(lifecycle, settableFutureA0f) : settableFutureA0f;
    }

    public final void A01(InterfaceC36285HMl interfaceC36285HMl) {
        C4E6 c4e6A03 = C4E6.A03(A00());
        C24750yX.A0C(c4e6A03);
        C1E6.A0E(ED8.A00(this, interfaceC36285HMl, 17), c4e6A03, C26G.A01);
    }
}
