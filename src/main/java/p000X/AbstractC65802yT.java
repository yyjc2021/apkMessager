package p000X;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* renamed from: X.2yT */
/* loaded from: classes2.dex */
public abstract class AbstractC65802yT {
    public final int A00;

    public AbstractC65802yT(int i) {
        this.A00 = i;
    }

    public void A00(Status status) {
        ((C37D) this).A01.A04(new C682739i(status));
    }

    public void A01(C35061fG c35061fG, boolean z) {
    }

    public void A02(C1d6 c1d6) {
        C37D c37d = (C37D) this;
        try {
            c1d6.A08.remove(c37d.A00);
            c37d.A01.A03(C18N.A0g());
        } catch (DeadObjectException e) {
            c37d.A00(new Status(19, AbstractC10760Rg.A0k(AnonymousClass001.A0X(e), ": ", e.getLocalizedMessage())));
            throw e;
        } catch (RemoteException e2) {
            c37d.A00(new Status(19, AbstractC10760Rg.A0k(AnonymousClass001.A0X(e2), ": ", e2.getLocalizedMessage())));
        } catch (RuntimeException e3) {
            c37d.A01.A04(e3);
        }
    }

    public void A03(Exception exc) {
        ((C37D) this).A01.A04(exc);
    }
}
