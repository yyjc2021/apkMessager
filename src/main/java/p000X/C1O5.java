package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1O5 */
/* loaded from: classes2.dex */
public final class C1O5 {
    public Long A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C4BH A0O;
    public final C4BH A0P;

    public C1O5(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0A = AbstractC29061Hl.A00(contextA00, fbUserSession, 98354);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0B = AbstractC29061Hl.A00(contextA002, fbUserSession, 65702);
        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA003);
        this.A09 = AbstractC29061Hl.A00(contextA003, fbUserSession, 65705);
        Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA004);
        this.A0C = AbstractC29061Hl.A00(contextA004, fbUserSession, 16585);
        this.A0J = AbstractC29061Hl.A02(fbUserSession, 68037);
        this.A06 = C273518x.A00(67424);
        this.A0K = C273518x.A00(68032);
        Context contextA005 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA005);
        this.A07 = AbstractC29061Hl.A00(contextA005, fbUserSession, 67237);
        Context contextA006 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA006);
        this.A0M = AbstractC29061Hl.A00(contextA006, fbUserSession, 67932);
        this.A0L = C273518x.A00(67340);
        this.A0D = C273518x.A00(66918);
        this.A08 = C273518x.A00(67226);
        this.A0E = C273518x.A00(66919);
        this.A05 = C273518x.A00(68083);
        this.A03 = C273518x.A00(101384);
        this.A0N = C273518x.A00(68423);
        this.A0F = C273518x.A00(67814);
        this.A0G = C273518x.A00(67349);
        this.A0I = C273518x.A00(67350);
        this.A04 = C273518x.A00(16545);
        this.A0H = C273518x.A00(67351);
        this.A0P = new C62412sB(this, 2);
        this.A0O = new C62412sB(this, 1);
        ((C4GJ) this.A0C.A00.get()).A09(new C62232rt(this, 9));
    }

    public static final void A00(C1O5 c1o5, FetchThreadListResult fetchThreadListResult) {
        C02M.A05("MsysThreadListAdapter.fetchPresenceDataForPageIds", -138604647);
        try {
            ArrayList arrayList = new ArrayList();
            C4GG it = fetchThreadListResult.A0A.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                User user = (User) it.next();
                if (user.A0X == C1CR.A08) {
                    String str = user.A17;
                    C24750yX.A0C(str);
                    arrayList.add(Long.valueOf(Long.parseLong(str)));
                }
            }
            C2OI c2oi = (C2OI) c1o5.A0M.A00.get();
            if (!arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    long jLongValue = ((Number) it2.next()).longValue();
                    Set set = c2oi.A06;
                    Long lValueOf = Long.valueOf(jLongValue);
                    if (!set.contains(lValueOf)) {
                        arrayList2.add(lValueOf);
                    }
                }
                c2oi.A06.addAll(arrayList2);
                ((C2OJ) c2oi.A02.A00.get()).A01(C2OK.A00, ((C48272Au) c2oi.A04.A00.get()).A00("681066249448173"), arrayList2);
            }
            C02M.A00(315249915);
        } catch (Throwable th) {
            C02M.A00(-780953212);
            throw th;
        }
    }
}
