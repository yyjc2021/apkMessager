package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H6Z implements C4EP {
    public final C273418w A00;
    public final ThreadKey A01;

    @NeverInline
    public H6Z(FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1I(fbUserSession, threadKey);
        this.A01 = threadKey;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 99855);
    }

    @Override // p000X.C4EP
    public /* bridge */ /* synthetic */ C1GB ANH(C1GB c1gb, C41681s6 c41681s6, Object obj, Object obj2) {
        FLD fld;
        C31787EtN c31787EtN = (C31787EtN) obj;
        C18P.A1I(c1gb, c31787EtN);
        HO0 ho0 = c31787EtN.A00;
        if (ho0.BO3() != FND.A1B || !(ho0 instanceof C35533Gtw)) {
            return c1gb;
        }
        C31745Erk c31745Erk = (C31745Erk) ((C35533Gtw) ho0).A03().A00(C31745Erk.A01);
        if (c31745Erk == null || (fld = c31745Erk.A00) == null) {
            fld = FLD.A0H;
        }
        GoV goV = new GoV(fld, this);
        C24115Baa c24115Baa = new C24115Baa();
        c24115Baa.A00 = c1gb;
        c24115Baa.A01 = goV;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24115Baa;
    }
}
