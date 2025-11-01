package p000X;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;

/* loaded from: classes9.dex */
public final class LX2 extends C4N4 {
    public static final String __redex_internal_original_name = "BugReportRunJobLogic";
    public ListenableFuture A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final AnonymousClass469 A04;

    public LX2() {
        AnonymousClass469 anonymousClass469ListeningDecorator;
        super(C18N.A0D());
        this.A01 = C273518x.A00(131191);
        C273418w c273418wA00 = C273518x.A00(16960);
        this.A02 = c273418wA00;
        C273418w c273418wA002 = C273318u.A00(16420);
        this.A03 = c273418wA002;
        if (C1XO.A00()) {
            anonymousClass469ListeningDecorator = MoreExecutors.listeningDecorator(ECH.A18(c273418wA002));
            C24750yX.A0F(anonymousClass469ListeningDecorator);
        } else {
            anonymousClass469ListeningDecorator = ECH.A0p(c273418wA00);
        }
        this.A04 = anonymousClass469ListeningDecorator;
    }

    @Override // p000X.C4N4
    public boolean A03(int i) {
        ListenableFuture listenableFuture = this.A00;
        if (listenableFuture == null) {
            return false;
        }
        listenableFuture.cancel(true);
        return true;
    }

    @Override // p000X.C4N4
    public boolean A04(Bundle bundle, InterfaceC50450OTf interfaceC50450OTf, int i) {
        C24750yX.A0G(interfaceC50450OTf, 2);
        this.A00 = this.A04.submit(new RunnableC50052OAq(this, interfaceC50450OTf));
        return true;
    }
}
