package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cdt */
/* loaded from: classes6.dex */
public abstract class AbstractC26459Cdt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final AnonymousClass271 A00(FbUserSession fbUserSession, C41681s6 c41681s6, ThreadKey threadKey, MigColorScheme migColorScheme, InterfaceC78183kB interfaceC78183kB, ImmutableList immutableList) {
        String strA15;
        HeterogeneousMap heterogeneousMapA02;
        C5TR c5tr;
        C271918d c271918dA00 = C271918d.A00(68671);
        C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
        c53332ZjA05.A2P(fbUserSession);
        C53292Zf c53292Zf = AbstractC53282Ze.A00;
        c53332ZjA05.A2Q(c53292Zf);
        c53332ZjA05.A2S(interfaceC78183kB);
        c53332ZjA05.A2R(migColorScheme);
        c53332ZjA05.A2L(c41681s6.A0P(2132020014));
        c53332ZjA05.A01.A06 = C85C.A0R;
        c53332ZjA05.A2C("tile");
        C53322Zi c53322ZiA2N = c53332ZjA05.A2N();
        ImmutableList immutableListBMX = interfaceC78183kB.BMX();
        C24750yX.A0C(immutableListBMX);
        UserKey userKey = (UserKey) AbstractC12100Xa.A0V(immutableListBMX);
        if (userKey == null || (strA15 = userKey.f3830id) == null) {
            strA15 = AbstractC93734aB.A15(threadKey);
        }
        C5W0 c5w0 = (C5W0) AbstractC12100Xa.A0V(immutableList);
        String str = (c5w0 == null || (heterogeneousMapA02 = c5w0.A02()) == null || (c5tr = (C5TR) heterogeneousMapA02.A00(C5TR.A01)) == null) ? null : c5tr.A00;
        if (threadKey.A1F() && str != null) {
            c271918dA00.get();
            if (C18N.A1X(C1CO.A08(), 36324471157577311L)) {
                C24750yX.A0D(c53292Zf);
                CJJ cjj = CJJ.A04;
                C29247DpY c29247DpY = C29247DpY.A00;
                C18O.A1O(strA15, 3, c29247DpY);
                C24582Bi7 c24582Bi7 = new C24582Bi7();
                c24582Bi7.A00 = fbUserSession;
                c24582Bi7.A01 = c53322ZiA2N;
                c24582Bi7.A04 = strA15;
                c24582Bi7.A03 = c53292Zf;
                c24582Bi7.A02 = cjj;
                c24582Bi7.A05 = c29247DpY;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c53322ZiA2N = c24582Bi7;
            }
        }
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2P(c53322ZiA2N);
        AbstractC165617oR.A1J(anonymousClass273A00, EnumC45451zD.A04, AnonymousClass277.ALL);
        return anonymousClass273A00.A00;
    }
}
