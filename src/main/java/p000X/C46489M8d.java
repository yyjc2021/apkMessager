package p000X;

import android.os.DeadObjectException;
import android.util.Log;
import com.google.android.gms.common.api.Status;

/* renamed from: X.M8d, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46489M8d extends AbstractC65802yT {
    public M8Q A00;

    @Override // p000X.AbstractC65802yT
    public final void A00(Status status) {
        try {
            this.A00.Cyy(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // p000X.AbstractC65802yT
    public final void A01(C35061fG c35061fG, boolean z) {
        M8Q m8q = this.A00;
        c35061fG.A00.put(m8q, Boolean.valueOf(z));
        m8q.A04(new O2J(m8q, c35061fG));
    }

    @Override // p000X.AbstractC65802yT
    public final void A02(C1d6 c1d6) throws DeadObjectException {
        try {
            this.A00.A0C(c1d6.A04);
        } catch (RuntimeException e) {
            A03(e);
        }
    }

    @Override // p000X.AbstractC65802yT
    public final void A03(Exception exc) {
        try {
            this.A00.Cyy(new Status(10, AbstractC10760Rg.A0k(AnonymousClass001.A0X(exc), ": ", exc.getLocalizedMessage())));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }
}
