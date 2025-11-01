package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import java.util.Iterator;

/* renamed from: X.9gs */
/* loaded from: classes5.dex */
public final class C201319gs {
    public FbUserSession A00;
    public C273418w A01;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void A00(FbUserSession fbUserSession) {
        String strA0m;
        BOE boeA0w;
        String strA0m2;
        BOE boeA0w2;
        String strA0m3;
        C24750yX.A0G(fbUserSession, 0);
        if (!A01()) {
            ((C22539AnJ) C273418w.A0D(this.A01)).A02(CO6.A09, fbUserSession).A01();
            C18960nH.A0E("CoplayEndGameUtils", "onForceEndCoplay called with empty match id");
            return;
        }
        C194739Gn c194739Gn = AbstractC165627oS.A0g(AbstractC29061Hl.A02(this.A00, 67469)).A01;
        if (c194739Gn == null || (strA0m = c194739Gn.A0m()) == null) {
            return;
        }
        C8IF c8if = (C8IF) C273418w.A0D(AbstractC29061Hl.A02(this.A00, 68166));
        Long lA0c = C18O.A0c(strA0m);
        EnumC198529Zj enumC198529Zj = EnumC198529Zj.FORCE_END;
        C194669Gg c194669GgA0w = c194739Gn.A0w();
        String strA0l = null;
        Long lA0c2 = (c194669GgA0w == null || (boeA0w2 = c194669GgA0w.A0w()) == null || (strA0m3 = boeA0w2.A0m()) == null) ? null : C18O.A0c(strA0m3);
        C194339Ez c194339EzA0x = c194739Gn.A0x();
        Long lA0c3 = (c194339EzA0x == null || (strA0m2 = c194339EzA0x.A0m()) == null) ? null : C18O.A0c(strA0m2);
        String strA0v = c194739Gn.A0v(GraphQLStringDefUtil.A00(), "GraphQLGamingCoplayMatchStatus", 1489066924);
        EnumC198539Zk enumC198539Zk = null;
        if (strA0v != null) {
            switch (strA0v.hashCode()) {
                case -2026200673:
                    if (strA0v.equals("RUNNING")) {
                        enumC198539Zk = EnumC198539Zk.RUNNING;
                        break;
                    }
                    break;
                case 35394935:
                    if (strA0v.equals("PENDING")) {
                        enumC198539Zk = EnumC198539Zk.PENDING;
                        break;
                    }
                    break;
                case 1692410292:
                    if (strA0v.equals("ABANDONED")) {
                        enumC198539Zk = EnumC198539Zk.ABANDONED;
                        break;
                    }
                    break;
                case 1899449145:
                    if (strA0v.equals("CONCLUDED")) {
                        enumC198539Zk = EnumC198539Zk.CONCLUDED;
                        break;
                    }
                    break;
            }
        }
        c8if.A01(enumC198529Zj, enumC198539Zk, lA0c, lA0c2, lA0c3);
        C8QA c8qaA0g = AbstractC165627oS.A0g(AbstractC29061Hl.A02(this.A00, 67469));
        C194669Gg c194669GgA0w2 = c194739Gn.A0w();
        if (c194669GgA0w2 != null && (boeA0w = c194669GgA0w2.A0w()) != null) {
            strA0l = boeA0w.A0l();
        }
        c8qaA0g.A02();
        Iterator it = c8qaA0g.A0E.iterator();
        while (it.hasNext()) {
            ((AbstractC201719hh) it.next()).A03(strA0l);
        }
        c8qaA0g.A08(false);
    }

    public final boolean A01() {
        C194739Gn c194739Gn = AbstractC165627oS.A0g(AbstractC29061Hl.A02(this.A00, 67469)).A01;
        return (c194739Gn == null || c194739Gn.A0m() == null) ? false : true;
    }
}
