package p000X;

import android.content.Context;
import android.database.SQLException;
import android.os.Bundle;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* loaded from: classes7.dex */
public final class F57 extends AbstractC35722Gzq {
    public Context A00;
    public C49Y A01;
    public C119975lA A02;
    public C120145lT A03;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws SQLException {
        H0N h0n = (H0N) C32393FEv.A00((C32393FEv) c34199GCc.A02, 21);
        h0n.toString();
        if (h0n.adsRefresh.booleanValue()) {
            this.A03.A04(new C120155lU(C119975lA.A00(this.A02, AbstractC93724aA.A00(1237))), ConstantsKt.CAMERA_ID_BACK);
            this.A01.Cur(AnonymousClass001.A08("com.facebook.orca.ACTION_MESSENGER_ADS_SERVER_FETCH_REQUEST"));
        }
    }
}
