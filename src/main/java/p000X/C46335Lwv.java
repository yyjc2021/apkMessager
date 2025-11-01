package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Lwv */
/* loaded from: classes9.dex */
public final class C46335Lwv extends AbstractC46990MZl {
    public PaymentsLoggingSessionData A00;
    public PaymentItemType A01;
    public ListenableFuture A02;
    public String A03;
    public final Context A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C46974MYt A0A;
    public final N2D A0B;
    public final N2O A0C;
    public final NOr A0D;
    public final C0M4 A08 = ECK.A0N();
    public final NNb A09 = AbstractC44814L6t.A0T();
    public final C0M4 A07 = AbstractC44814L6t.A0G();

    public C46335Lwv() {
        Context contextA00 = FbInjector.A00();
        this.A04 = contextA00;
        this.A0B = (N2D) AbstractC272018e.A07(contextA00, 131997);
        this.A0C = (N2O) AbstractC272018e.A07(contextA00, 132013);
        this.A0A = (C46974MYt) AbstractC272018e.A07(contextA00, 132012);
        this.A05 = AbstractC22352AkD.A0J(contextA00, 115369);
        this.A0D = AbstractC44814L6t.A0W();
        this.A06 = ECF.A0U(contextA00, 131985);
    }
}
