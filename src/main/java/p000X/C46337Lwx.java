package p000X;

import com.facebook.inject.FbInjector;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;

/* renamed from: X.Lwx */
/* loaded from: classes9.dex */
public final class C46337Lwx extends AbstractC46990MZl {
    public C46327Lwn A00;
    public PaymentsLoggingSessionData A01;
    public PaymentItemType A02;
    public String A03;
    public String A04;
    public final C0M4 A06;
    public final NNb A09;
    public final NOr A0A;
    public final C0M4 A05 = C271818c.A00(132021);
    public final C0M4 A07 = AbstractC44814L6t.A0G();
    public final C0M4 A08 = ECK.A0N();

    public C46337Lwx() {
        NOr nOrA0W = AbstractC44814L6t.A0W();
        NNb nNbA0T = AbstractC44814L6t.A0T();
        this.A0A = nOrA0W;
        this.A09 = nNbA0T;
        this.A06 = ECF.A0U(FbInjector.A00(), 131985);
    }

    public void A07(OYj oYj, InterfaceC50567OZc interfaceC50567OZc) {
        oYj.D9V();
        if (NOr.A02()) {
            oYj.DAP();
        } else {
            oYj.D4J(FbInjector.A00().getString(2132022636));
        }
        interfaceC50567OZc.AGE(-1, this.A04);
    }
}
