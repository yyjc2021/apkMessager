package p000X;

import android.content.Context;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Glu */
/* loaded from: classes7.dex */
public final class C35180Glu implements InterfaceC162377id {
    public final Context A00 = C18N.A0D();
    public final C273418w A01 = C273518x.A00(16959);
    public final C273418w A02 = AbstractC165607oQ.A0K();
    public volatile C1737989p A03;
    public volatile C119495kE A04;

    @Override // p000X.InterfaceC162377id
    public C119495kE ALp() {
        if (this.A04 == null) {
            Context context = this.A00;
            Executor executorA0E = C273418w.A0E(this.A01);
            Executor executorA0E2 = C273418w.A0E(this.A02);
            C58933TfH c58933TfH = new C58933TfH();
            c58933TfH.A00 = context.getApplicationContext();
            c58933TfH.A01 = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A04 = new C119495kE(c58933TfH, executorA0E, executorA0E2);
        }
        C119495kE c119495kE = this.A04;
        C24750yX.A0K(c119495kE, "null cannot be cast to non-null type com.facebook.locationsharing.core.LiveLocationSessionRepositoryProxy");
        return c119495kE;
    }
}
