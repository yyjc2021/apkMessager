package p000X;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;

/* loaded from: classes9.dex */
public final class LGE extends C37E {
    public final C46P A00;
    public final LGF A01;
    public final AnonymousClass415 A02;

    public LGE(C46P c46p, LGF lgf, AnonymousClass415 anonymousClass415, int i) {
        super(i);
        this.A02 = anonymousClass415;
        this.A01 = lgf;
        this.A00 = c46p;
        if (i == 2 && lgf.A01) {
            throw AnonymousClass001.A0L("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // p000X.AbstractC65802yT
    public final void A00(Status status) {
        this.A02.A04(AbstractC47420Mhp.A00(status));
    }

    @Override // p000X.AbstractC65802yT
    public final void A01(C35061fG c35061fG, boolean z) {
        AnonymousClass415 anonymousClass415 = this.A02;
        c35061fG.A01.put(anonymousClass415, Boolean.valueOf(z));
        anonymousClass415.A00.A08(new O3V(c35061fG, anonymousClass415));
    }

    @Override // p000X.AbstractC65802yT
    public final void A02(C1d6 c1d6) throws DeadObjectException {
        try {
            LGF lgf = this.A01;
            lgf.A03.A01.accept(c1d6.A04, this.A02);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            A00(new Status(19, AbstractC10760Rg.A0k(AnonymousClass001.A0X(e2), ": ", e2.getLocalizedMessage())));
        } catch (RuntimeException e3) {
            this.A02.A04(e3);
        }
    }

    @Override // p000X.AbstractC65802yT
    public final void A03(Exception exc) {
        this.A02.A04(exc);
    }

    @Override // p000X.C37E
    public final boolean A04(C1d6 c1d6) {
        return this.A01.A01;
    }

    @Override // p000X.C37E
    public final Feature[] A05(C1d6 c1d6) {
        return this.A01.A02;
    }
}
