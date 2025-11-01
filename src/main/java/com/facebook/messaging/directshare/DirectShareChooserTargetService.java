package com.facebook.messaging.directshare;

import android.content.ComponentName;
import android.content.IntentFilter;
import androidx.sharetarget.ChooserTargetServiceCompat;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import java.util.concurrent.Executor;
import p000X.AbstractC272018e;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C31351Sk;
import p000X.C3L6;
import p000X.D3C;
import p000X.RunnableC28595DdN;

/* loaded from: classes6.dex */
public class DirectShareChooserTargetService extends ChooserTargetServiceCompat {
    @Override // androidx.sharetarget.ChooserTargetServiceCompat, android.service.chooser.ChooserTargetService
    public List onGetChooserTargets(ComponentName componentName, IntentFilter intentFilter) {
        List list;
        boolean zA1T;
        AbstractC272018e.A05(49305);
        C31351Sk c31351Sk = (C31351Sk) C272118f.A01(68201);
        FbUserSession fbUserSessionA02 = C18O.A0C().A02();
        if (C18N.A1X(C1CO.A08(), 36315769553824019L) || c31351Sk.A07(fbUserSessionA02)) {
            return super.onGetChooserTargets(componentName, intentFilter);
        }
        C24750yX.A0G(fbUserSessionA02, 0);
        C3L6 c3l6 = (C3L6) C1C7.A04(fbUserSessionA02, 82771);
        D3C d3c = c3l6.A03;
        synchronized (d3c) {
            list = d3c.A01;
        }
        if (list == null) {
            List listA01 = C3L6.A01(c3l6);
            synchronized (d3c) {
                d3c.A01 = listA01;
                d3c.A00 = C18P.A0D(d3c.A02);
            }
            return listA01;
        }
        D3C d3c2 = c3l6.A03;
        synchronized (d3c2) {
            zA1T = C18O.A1T(((C18P.A0D(d3c2.A02) - d3c2.A00) > D3C.A03 ? 1 : ((C18P.A0D(d3c2.A02) - d3c2.A00) == D3C.A03 ? 0 : -1)));
        }
        if (zA1T) {
            ((Executor) c3l6.A02.get()).execute(new RunnableC28595DdN(c3l6));
        }
        return list;
    }
}
