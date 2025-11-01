package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutorService;

/* renamed from: X.Gpy */
/* loaded from: classes7.dex */
public final class C35316Gpy implements InterfaceC36393HQs {
    public Context A00;
    public C176528Md A01;
    public C176518Mc A02;
    public InterfaceC76673fl A03;
    public C30239EEm A04;
    public ListenableFuture A05;
    public ExecutorService A06;

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        this.A04.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        this.A04.A01(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        String str = (String) obj;
        synchronized (this) {
            if (AbstractC85763z2.A02(this.A05)) {
                this.A05.cancel(true);
            }
            C64352vo c64352voA00 = C64352vo.A00(15);
            c64352voA00.A08(AbstractC165597oP.A00(718), str != null ? str : "");
            c64352voA00.A07("limit", 50);
            c64352voA00.A06(AbstractC165597oP.A00(578), true);
            C176528Md c176528Md = this.A01;
            c176528Md.A00(c64352voA00);
            c176528Md.A01(c64352voA00);
            c176528Md.A02(c64352voA00);
            C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
            FbUserSession fbUserSessionA0F = ECI.A0F(this.A03);
            C85303yD c85303yDA0A = ECG.A0A(fbUserSessionA0F, c84793wtA00);
            this.A05 = c85303yDA0A;
            C1E6.A0E(new EWl(this, fbUserSessionA0F, g65, str, 2), c85303yDA0A, this.A06);
        }
        return EMV.A05;
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "PaymentP2pContactDataSource";
    }
}
