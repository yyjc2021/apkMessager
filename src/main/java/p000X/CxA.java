package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class CxA {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final C1279460y A03;
    public final C6BA A04;
    public final MailboxThreadSourceKey A05;

    public CxA(Context context, FbUserSession fbUserSession, C6BA c6ba, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A05 = mailboxThreadSourceKey;
        this.A04 = c6ba;
        this.A02 = mailboxThreadSourceKey.A00;
        this.A03 = new C1279460y(context, fbUserSession, mailboxThreadSourceKey);
    }

    public final List A00(C112255Nq c112255Nq) {
        FbUserSession fbUserSession = this.A01;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 83303);
        InterfaceC163997lP interfaceC163997lP = new InterfaceC163997lP() { // from class: X.7do
            @Override // p000X.InterfaceC163997lP
            public C6ER Aql(InterfaceC164647mX interfaceC164647mX, InterfaceC164647mX interfaceC164647mX2, InterfaceC164647mX interfaceC164647mX3) {
                return C6ER.A05;
            }

            @Override // p000X.InterfaceC163997lP
            public /* synthetic */ C6ER Aqm(List list, int i) {
                return C6EK.A00(this, list, i);
            }
        };
        C273418w c273418wA00 = C273318u.A00(83295);
        C1279460y c1279460y = this.A03;
        ThreadKey threadKey = this.A02;
        C130386Bn c130386Bn = (C130386Bn) c1279460y.AfB(threadKey).AGt(null, c1279460y.AXh(threadKey).A4k(c112255Nq, null));
        if (c130386Bn == null) {
            return C17700kr.A00;
        }
        C6CR c6cr = C6CR.A00;
        Context context = this.A00;
        ArrayList arrayListA04 = c6cr.A04(c130386Bn, null, null, C29382Drj.A00, threadKey.A16());
        C6BA c6ba = this.A04;
        Capabilities capabilitiesAe2 = c130386Bn.Ae2();
        C24750yX.A0C(capabilitiesAe2);
        ImmutableList immutableListA00 = C6CS.A00(c130386Bn);
        C6CO c6co = new C6CO(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        return AbstractC12100Xa.A0k(C6CR.A01(context, fbUserSession, null, null, null, threadKey, (C61M) C273418w.A0D(c273418wA00), c6ba, capabilitiesAe2, null, interfaceC163997lP, (C61K) C273418w.A0D(c273418wA02), c6co, arrayListA04, immutableListA00, null));
    }
}
