package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes7.dex */
public final class Ffh {
    public Context A00;
    public Context A01;
    public SXx A02;
    public FbUserSession A03;
    public FbUserSession A04;
    public CallerContext A05;
    public FWM A06;
    public C100264mA A07;
    public C273418w A08;

    public boolean A00() {
        Integer num = ((GRZ) C273418w.A0D(this.A08)).A08;
        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36321245637789073L)) {
            return false;
        }
        boolean zA1X = C18N.A1X(C1CO.A08(), 36321245637920147L);
        C100264mA c100264mA = this.A07;
        String strName = this.A02.name();
        if (zA1X) {
            C28061Ce c28061CeA03 = C28061Ce.A01.A03(AbstractC100274mB.A08, ((FbUserSessionImpl) this.A04).A00);
            C24750yX.A0G(strName, 0);
            if (c100264mA.A02(strName)) {
                C0M4 c0m4 = c100264mA.A02.A00;
                if (C18N.A0R(c0m4).Ac7(c28061CeA03, false)) {
                    return false;
                }
                c100264mA.A01(strName);
                C18P.A14(c0m4, c28061CeA03, true);
                return false;
            }
        } else if (c100264mA.A02(strName)) {
            return false;
        }
        return num == C0RG.A0C;
    }
}
