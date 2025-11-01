package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.newfriendbump.turnonsetting.appjob.NewFriendBumpTurnOnSettingAppJob;

/* renamed from: X.EFy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30270EFy implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f1642$t;
    public final Object A00;

    public C30270EFy(Object obj, int i) {
        this.f1642$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        Context applicationContext;
        HT4 ht4A0I;
        HT4 ht4A0J;
        TreeJNI treeJNIA0O;
        TreeJNI treeJNIA0L;
        if (this.f1642$t != 0) {
            HT4 ht4A0I2 = AbstractC22352AkD.A0I(interfaceC50532OXf);
            if (ht4A0I2 == null || (treeJNIA0L = ht4A0I2.A0L(-385546967, C31252EjY.class, -1417348776)) == null || !treeJNIA0L.getBooleanValue(-160224211)) {
                return;
            }
            GQW gqw = (GQW) C273418w.A0D(((NewFriendBumpTurnOnSettingAppJob) this.A00).A00);
            C28051Cd c28051Cd = GQW.A08;
            C18N.A1I(C273418w.A0B(gqw.A02).edit(), GQW.A09, true);
            return;
        }
        boolean booleanValue = (interfaceC50532OXf == null || (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) == null || (ht4A0J = C18N.A0J(ht4A0I, C5Fc.class, -708702006, 1466437175)) == null || (treeJNIA0O = ht4A0J.A0O(C5Fd.class, 1824113325)) == null) ? false : treeJNIA0O.getBooleanValue(2087901169);
        C95204d1 c95204d1 = (C95204d1) this.A00;
        if (!booleanValue) {
            C110365Fe c110365Fe = (C110365Fe) C273418w.A0D(c95204d1.A02);
            Object objBMb = C273418w.A0B(c110365Fe.A00).BMb(c110365Fe.A00(C0RG.A0N));
            if (!(objBMb instanceof String)) {
                objBMb = null;
            }
            String str = (String) objBMb;
            if (str == null) {
                str = "";
            }
            if (str.length() <= 0) {
                c95204d1.A01(null);
                return;
            }
        }
        Activity activityA0D = ((C1GO) C273418w.A0D(c95204d1.A01)).A0D();
        if (activityA0D == null || (applicationContext = activityA0D.getApplicationContext()) == null) {
            return;
        }
        C110375Ff c110375Ff = (C110375Ff) C273418w.A0D(c95204d1.A03);
        FbUserSession fbUserSession = c95204d1.A00;
        String str2 = ((FbUserSessionImpl) fbUserSession).A02;
        C95214d3 c95214d3 = c110375Ff.A00;
        if (c95214d3 == null) {
            c95214d3 = (C95214d3) AbstractC272018e.A07(applicationContext, 49455);
            c110375Ff.A00 = c95214d3;
        }
        if (c95214d3 != null) {
            String strA00 = AbstractC93724aA.A00(1401);
            if (c95214d3.A0F(strA00)) {
                return;
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("userId", str2);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30916Ee5.class, null, "MessengerQuietTime", null, "fbandroid", null, -1501279167, 0, 1674275419L, 1674275419L, false, true));
            ((AbstractC91064Mx) c84793wtA0F).A03 = 0L;
            c84793wtA0F.A04 = 0L;
            C95214d3 c95214d32 = c110375Ff.A00;
            if (c95214d32 != null) {
                c95214d32.A09(fbUserSession, C34857GgY.A00, new C21169AAz(c95204d1, 1), c84793wtA0F, strA00, C273418w.A0E(c110375Ff.A01));
                return;
            }
        }
        C24750yX.A0O("graphServiceObserverHolder");
        throw C0RU.createAndThrow();
    }
}
