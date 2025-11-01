package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* renamed from: X.Gq0, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35318Gq0 implements InterfaceC36393HQs {
    public FbUserSession A00;
    public C0M4 A01;
    public GB3 A02;
    public GK7 A03;
    public C32983Fgg A04;
    public C30239EEm A05;
    public String A06;
    public ExecutorService A07;
    public Future A08;

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        this.A05.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        this.A05.A01(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        String str = (String) obj;
        synchronized (this) {
            String str2 = g65 == null ? null : g65.A04;
            Future future = this.A08;
            if (future != null) {
                future.cancel(true);
                this.A08 = null;
            }
            if (AbstractC29281Ij.A09(str)) {
                return ECI.A0T();
            }
            C0M4 c0m4 = this.A01;
            c0m4.get();
            int iA00 = ECG.A00();
            ((GDB) c0m4.get()).A02("SearchBlendedServerDataSource", "getServerResults", iA00);
            this.A08 = this.A07.submit(new HGK(this, g65, str, str2, iA00));
            return EMV.A05;
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return this.A06;
    }
}
