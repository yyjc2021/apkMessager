package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.model.Reaction;

/* loaded from: classes6.dex */
public final class DWw implements InterfaceC22130AgG {
    public FbUserSession A00;
    public CRG A01;
    public C48363N0d A02;
    public C149926yW A03;
    public DWu A04;
    public C148316vo A05;

    @Override // p000X.InterfaceC22130AgG
    public void A7R(Capabilities capabilities, Reaction reaction, Long l, Long l2, String str) {
        Long l3;
        CRG crg = this.A01;
        if (crg instanceof C4I) {
            C4I c4i = (C4I) crg;
            ThreadKey threadKey = ((CRG) c4i).A00;
            if (threadKey == null || (l3 = c4i.A00) == null) {
                return;
            }
            this.A02.A01(threadKey, reaction.A01, c4i.A01, l3.longValue());
        }
    }

    @Override // p000X.InterfaceC22130AgG
    public void CpV(Capabilities capabilities, Long l, String str, String str2) {
        Long l2;
        CRG crg = this.A01;
        if (crg instanceof C4I) {
            C4I c4i = (C4I) crg;
            ThreadKey threadKey = ((CRG) c4i).A00;
            if (threadKey == null || (l2 = c4i.A00) == null) {
                return;
            }
            C48363N0d c48363N0d = this.A02;
            String str3 = c4i.A01;
            long jLongValue = l2.longValue();
            AbstractC93764aE.A13(str2, threadKey, str3);
            C48363N0d.A00(c48363N0d, threadKey, C0RG.A01, str2, str3, jLongValue);
        }
    }
}
