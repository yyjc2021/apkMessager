package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.AIl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21355AIl implements InterfaceC22036AeY {
    public FbUserSession A00;
    public ThreadKey A01;
    public C4H5 A02;
    public HeterogeneousMap A03;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        boolean zA0V = C24750yX.A0V(context, interfaceC1519178w);
        if (interfaceC1519178w instanceof C9IC) {
            C9IC c9ic = (C9IC) interfaceC1519178w;
            if (c9ic.f679$t == zA0V) {
                C205859pe c205859pe = (C205859pe) AbstractC272018e.A05(67243);
                ThreadKey threadKey = this.A01;
                C4H5 c4h5 = this.A02;
                FbUserSession fbUserSession = this.A00;
                Number number = (Number) c9ic.A01;
                if (number != null) {
                    long jLongValue = number.longValue();
                    HeterogeneousMap heterogeneousMap = this.A03;
                    AbstractC93764aE.A0j(zA0V ? 1 : 0, threadKey, c4h5, fbUserSession);
                    C24750yX.A0G(heterogeneousMap, 5);
                    Object objA0D = C273418w.A0D(c205859pe.A00);
                    if (threadKey.A11()) {
                        ((C37781kC) C1C7.A05(fbUserSession, 65700)).A0J(new GxS(1, jLongValue, fbUserSession, threadKey, c4h5, context, objA0D), jLongValue, 0L);
                    }
                    if (threadKey.A1L()) {
                        ((C2S9) C1C7.A05(fbUserSession, 65705)).A00(new C30259EFm(5, c4h5, context, threadKey, objA0D, fbUserSession), (int) jLongValue);
                    }
                }
            }
        }
    }
}
