package com.facebook.xapp.messaging.threadview.summary.graphql;

import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22363AkO;
import p000X.AnonymousClass001;
import p000X.BTO;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18N;
import p000X.C23833BNm;
import p000X.C23834BNn;
import p000X.C23835BNo;
import p000X.C23836BNp;
import p000X.C23837BNq;
import p000X.C25860CHg;
import p000X.C25876CHw;
import p000X.C39433Iox;
import p000X.C43307Kcp;
import p000X.DAw;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;
import p000X.JGU;

/* renamed from: com.facebook.xapp.messaging.threadview.summary.graphql.GenAIThreadSummaryGraphQLController$performQueryUnreadMessagesSummary$$inlined$map$1$2 */
/* loaded from: classes6.dex */
public final class C0375xb0c2db9d implements InterfaceC17470kT {
    public final /* synthetic */ DAw A00;
    public final /* synthetic */ InterfaceC17470kT A01;

    @NeverInline
    public C0375xb0c2db9d(DAw dAw, InterfaceC17470kT interfaceC17470kT) {
        this.A01 = interfaceC17470kT;
        this.A00 = dAw;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ba  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        String strA0t;
        if (C43307Kcp.A01(20, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 20);
            }
        }
        Object obj2 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(obj2);
            InterfaceC17470kT interfaceC17470kT = this.A01;
            Object c39433Iox = (JGU) obj;
            if (c39433Iox instanceof C25860CHg) {
                HT4 ht4 = (HT4) JGU.A01(c39433Iox);
                C25876CHw c25876CHwA00 = null;
                if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C23837BNq.class, 411749955, -1458944391)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C23836BNp.class, -340323263, 1058097511)) == null) {
                    c39433Iox = new C39433Iox(c25876CHwA00);
                } else {
                    HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0J2, C23835BNo.class, 1313030311, 1928437806, -963718780);
                    if (ht4A0O == null || (strA0t = ht4A0O.A0t(-1857640538)) == null) {
                        HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J2, C23834BNn.class, -1846203315, 751331622, -155059317);
                        if (ht4A0O2 != null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("code: ");
                            c25876CHwA00 = C25876CHw.A00(ht4A0O2, AbstractC22363AkO.A0i(ht4A0O2, C23833BNm.class, -1217763516), sbA0k);
                        }
                        c39433Iox = new C39433Iox(c25876CHwA00);
                    } else {
                        c39433Iox = new C25860CHg(new BTO((Long) null, strA0t, (String) null));
                    }
                }
            } else if (!(c39433Iox instanceof C39433Iox)) {
                throw C18N.A16();
            }
            c43307Kcp.A00 = 1;
            if (interfaceC17470kT.emit(c39433Iox, c43307Kcp) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj2);
        }
        return C0Es.A00;
    }
}
