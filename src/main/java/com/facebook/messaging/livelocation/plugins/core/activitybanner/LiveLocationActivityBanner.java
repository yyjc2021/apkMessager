package com.facebook.messaging.livelocation.plugins.core.activitybanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import p000X.AbstractC165647oU;
import p000X.AbstractC22363AkO;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93744aC;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C37744Hvw;
import p000X.C38758IXv;
import p000X.C38759IXw;
import p000X.C60P;
import p000X.ECF;
import p000X.InterfaceC165037nE;
import p000X.InterfaceC76673fl;
import p000X.J3C;
import p000X.JDH;
import p000X.KAY;
import p000X.LC1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class LiveLocationActivityBanner {
    public C37744Hvw A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;

    public LiveLocationActivityBanner(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A03 = C273318u.A00(99755);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(Context context, ThreadKey threadKey, C60P c60p, InterfaceC165037nE interfaceC165037nE, LC1 lc1) {
        C38759IXw c38759IXw;
        C24750yX.A0G(context, 0);
        AbstractC22363AkO.A1U(threadKey, interfaceC165037nE, c60p, lc1);
        if (this.A00 == null) {
            KAY kay = new KAY(context, this, threadKey, c60p, interfaceC165037nE, lc1);
            J3C j3c = (J3C) C273318u.A05(this.A01, 115524);
            FbUserSession fbUserSession = this.A02;
            C273418w.A0G(j3c.A01);
            if (ThreadKey.A0r(threadKey)) {
                InterfaceC76673fl interfaceC76673fl = j3c.A00.A00.A00;
                C273318u.A06(interfaceC76673fl, 115523);
                Context contextA0C = AbstractC165647oU.A0C(AbstractC272018e.A09(interfaceC76673fl, 66026));
                C38758IXv c38758IXv = new C38758IXv();
                c38758IXv.A00 = contextA0C;
                c38758IXv.A01 = fbUserSession;
                c38758IXv.A02 = AbstractC29061Hl.A00(contextA0C, fbUserSession, 82895);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38759IXw = c38758IXv;
            } else {
                C38759IXw c38759IXw2 = (C38759IXw) AbstractC93744aC.A0f(j3c.A00, 115522);
                c38759IXw2.A00 = fbUserSession;
                c38759IXw = c38759IXw2;
            }
            String strA0z = threadKey.A0z();
            C24750yX.A0C(strA0z);
            C37744Hvw c37744HvwA00 = JDH.A00(c38759IXw, kay, strA0z, null, null, "LiveLocationActivityBanner", ((UserKey) ECF.A1B()).f3830id, -1L, -1L, -1L, -1L, false);
            this.A00 = c37744HvwA00;
            C24750yX.A0F(c37744HvwA00);
            c37744HvwA00.A09(null);
            C37744Hvw c37744Hvw = this.A00;
            C24750yX.A0F(c37744Hvw);
            c37744Hvw.A0B();
        }
    }
}
