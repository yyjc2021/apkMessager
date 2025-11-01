package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import java.util.Map;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fga */
/* loaded from: classes7.dex */
public final class C32979Fga {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public Map A03;
    public Map A04;

    public C32128EzS A00(String str) {
        Map map = this.A03;
        C32128EzS c32128EzS = (C32128EzS) map.get(str);
        if (c32128EzS != null) {
            return c32128EzS;
        }
        String str2 = ((UserKey) ECF.A1B()).f3830id;
        C119495kE c119495kEALp = ((C35180Glu) C273418w.A0D(this.A01)).ALp();
        C142996mO c142996mO = (C142996mO) C273418w.A0D(this.A02);
        C24750yX.A0G(c142996mO, 4);
        C24750yX.A0F(str2);
        C24750yX.A0F(c119495kEALp);
        C32128EzS c32128EzS2 = new C32128EzS();
        ((EUE) c32128EzS2).A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32128EzS2.A01 = str2;
        ((AbstractC32131EzV) c32128EzS2).A00 = c119495kEALp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32128EzS2.A00 = c142996mO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(str, c32128EzS2);
        return c32128EzS2;
    }

    public C32130EzU A01(String str) {
        Map map = this.A04;
        C32130EzU c32130EzU = (C32130EzU) map.get(str);
        if (c32130EzU != null) {
            return c32130EzU;
        }
        String str2 = ((UserKey) ECF.A1B()).f3830id;
        C35180Glu c35180Glu = (C35180Glu) C273418w.A0D(this.A01);
        if (c35180Glu.A03 == null) {
            Context context = c35180Glu.A00;
            Executor executorA0E = C273418w.A0E(c35180Glu.A01);
            Executor executorA0E2 = C273418w.A0E(c35180Glu.A02);
            C58934TfI c58934TfI = new C58934TfI();
            c58934TfI.A00 = context.getApplicationContext();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35180Glu.A03 = new C1737989p(c58934TfI, executorA0E, executorA0E2);
        }
        C1737989p c1737989p = c35180Glu.A03;
        C24750yX.A0K(c1737989p, AbstractC165597oP.A00(654));
        C142996mO c142996mO = (C142996mO) C273418w.A0D(this.A02);
        C24750yX.A0G(c142996mO, 4);
        C24750yX.A0F(str2);
        C24750yX.A0F(c1737989p);
        C32130EzU c32130EzU2 = new C32130EzU(c1737989p, str, str2);
        c32130EzU2.A00 = c142996mO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(str, c32130EzU2);
        return c32130EzU2;
    }
}
