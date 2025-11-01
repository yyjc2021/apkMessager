package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.ErP */
/* loaded from: classes7.dex */
public final class C31724ErP extends AbstractC46989MZk {
    public Context A00;
    public C65602y5 A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public C31724ErP() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC46989MZk
    public NG4 A00() {
        return (NG4) C273418w.A0D(this.A05);
    }

    @Override // p000X.AbstractC46989MZk
    public C5LB A01() {
        return ECH.A0d(this.A04);
    }

    @Override // p000X.AbstractC46989MZk
    public ListenableFuture A02(FbUserSession fbUserSession, String str, String str2, String str3) {
        C64352vo c64352voA00 = C64352vo.A00(4);
        String strA03 = C24750yX.A03(new JSONObject(C3K5.A01(AbstractC165637oT.A0z(AbstractC44809L6o.A00(30), str, C18N.A17("session_id", str2), C18N.A17(AbstractC44809L6o.A00(50), str3)))));
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(8);
        c58472jeA0H.A0A("app_id", "com.bloks.www.fb.ixt.trigger.enrollment");
        c58472jeA0H.A0A("bloks_versioning_id", C18M.A00(85));
        c58472jeA0H.A0A("params", strA03);
        c64352voA00.A02(c58472jeA0H, "params");
        c64352voA00.A02(AbstractC84903x6.A00(), "nt_context");
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        AbstractC93754aD.A1B(c84793wtA00, false);
        if (!((FbUserSessionImpl) fbUserSession).A04) {
            return ECG.A0A(fbUserSession, c84793wtA00);
        }
        C65602y5 c65602y5 = this.A01;
        SettableFuture settableFutureA0f = C18N.A0f();
        C65602y5.A01(c65602y5, new C30364EJw(settableFutureA0f, 1), new C34864Ggf(settableFutureA0f, 0), c84793wtA00, null);
        return settableFutureA0f;
    }

    @Override // p000X.AbstractC46989MZk
    public /* bridge */ /* synthetic */ Object A03(Object obj) {
        C58462jc c58462jc = (C58462jc) obj;
        C24750yX.A0G(c58462jc, 0);
        HXU.A00(this.A00);
        return AbstractC36921HfV.A01(c58462jc, (C104284ub) C273418w.A0D(this.A03));
    }

    @Override // p000X.AbstractC46989MZk
    public boolean A04() {
        return true;
    }
}
