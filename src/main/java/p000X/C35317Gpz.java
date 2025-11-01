package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import java.util.concurrent.Future;

/* renamed from: X.Gpz */
/* loaded from: classes7.dex */
public final class C35317Gpz implements InterfaceC36393HQs {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public GHt A03;
    public C30239EEm A04;
    public String A05;
    public String A06;
    public Future A07;

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A04.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A04.A01(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        String str = (String) obj;
        synchronized (this) {
            Future future = this.A07;
            if (future != null) {
                future.cancel(true);
                this.A07 = null;
            }
            if (str == null || AbstractC18130li.A0Q(str)) {
                return ECI.A0T();
            }
            this.A07 = ECH.A18(this.A02).submit(new HGF(str, this, 0));
            return EMV.A05;
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "EvidenceProfileServerDataSource";
    }
}
