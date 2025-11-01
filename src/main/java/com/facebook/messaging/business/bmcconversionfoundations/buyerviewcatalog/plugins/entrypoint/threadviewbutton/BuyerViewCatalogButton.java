package com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.threadviewbutton;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import p000X.A0N;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93944aY;
import p000X.C0M4;
import p000X.C114015Wm;
import p000X.C141436jZ;
import p000X.C183598kV;
import p000X.C187208rO;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C197509Sq;
import p000X.C1CO;
import p000X.C1DM;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C29105DnE;
import p000X.C42271tO;
import p000X.C60U;
import p000X.C9HC;
import p000X.CBO;
import p000X.DS3;
import p000X.EnumC34131dQ;
import p000X.HXU;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class BuyerViewCatalogButton {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C60U A07;
    public final C28051Cd A08;
    public final C28051Cd A09;
    public final ThreadViewColorScheme A0A;
    public final C28051Cd A0B;

    public BuyerViewCatalogButton(Context context, FbUserSession fbUserSession, C60U c60u, ThreadViewColorScheme threadViewColorScheme) {
        String str;
        String str2;
        int iA0A = AbstractC165627oS.A0A(context, threadViewColorScheme, 1);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A0A = threadViewColorScheme;
        this.A07 = c60u;
        this.A05 = AbstractC165607oQ.A0M();
        this.A03 = C273318u.A00(67359);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 67361);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 99773);
        this.A02 = C18N.A0L();
        C28051Cd c28051Cd = C1DM.A2S;
        C28051Cd c28051CdA0K = C18O.A0K(c28051Cd, "num_item_in_cart");
        this.A08 = c28051CdA0K;
        this.A0B = C18O.A0K(c28051Cd, "bmop/red_dot_enabled");
        this.A09 = C18O.A0K(c28051Cd, "bmop/red_dot_click_count");
        User user = c60u.A05;
        if (user != null) {
            if (user.A0D() && (str2 = user.A17) != null) {
                C183598kV c183598kV = (C183598kV) C273418w.A0D(this.A06);
                C183598kV.A01(c183598kV, new C29105DnE(c183598kV, Long.parseLong(str2), iA0A));
            }
            String str3 = user.A17;
            if (str3 != null) {
                A0N.A00((A0N) C273418w.A0D(this.A03), AbstractC93724aA.A00(1127), Long.parseLong(str3));
            }
        }
        C273418w.A0B(this.A02).AxM(C18O.A0K(c28051CdA0K, (user == null || (str = user.A17) == null) ? XplatRemoteAsset.UNKNOWN : str), 0L);
        if (user != null) {
            ((CBO) C273418w.A0D(this.A04)).A00(new C187208rO(this, 2), AbstractC93734aB.A09(user.A17));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC93944aY A00() throws Resources.NotFoundException {
        String str;
        boolean z;
        C9HC c9hc;
        String strA0r;
        ThreadKey threadKey;
        String strA0r2;
        ThreadKey threadKey2;
        Context context = this.A00;
        HXU.A00(context);
        DS3 ds3 = new DS3(AbstractC165627oS.A0M(), this, 9);
        C0M4 c0m4 = this.A02.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C28051Cd c28051Cd = this.A08;
        C60U c60u = this.A07;
        User user = c60u.A05;
        String str2 = XplatRemoteAsset.UNKNOWN;
        if (user == null || (str = user.A17) == null) {
            str = XplatRemoteAsset.UNKNOWN;
        }
        long jAxM = fbSharedPreferencesA0R.AxM(C18O.A0K(c28051Cd, str), 0L);
        if (C18N.A1X(C1CO.A08(), 36318836160477828L)) {
            z = jAxM > 0;
        }
        int iA04 = AbstractC165617oR.A0D(this.A05).A04(EnumC34131dQ.A6r);
        String strA0k = AbstractC93744aC.A0k(context.getResources(), 2132019603);
        C42271tO c42271tO = null;
        if (z) {
            c42271tO = new C42271tO((int) jAxM, C18M.A00(24));
            c9hc = new C9HC();
            c9hc.A00 = 0.45f;
            c9hc.A01 = 0.01f;
        } else {
            c9hc = null;
        }
        FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m4);
        C28051Cd c28051Cd2 = this.A0B;
        ThreadSummary threadSummary = c60u.A03;
        if (threadSummary == null || (threadKey2 = threadSummary.A0i) == null || (strA0r = AbstractC165617oR.A0r(threadKey2.A05)) == null) {
            strA0r = XplatRemoteAsset.UNKNOWN;
        }
        if (fbSharedPreferencesA0R2.Ac7(C18O.A0K(c28051Cd2, strA0r), false)) {
            FbSharedPreferences fbSharedPreferencesA0R3 = C18N.A0R(c0m4);
            C28051Cd c28051Cd3 = this.A09;
            if (threadSummary != null && (threadKey = threadSummary.A0i) != null && (strA0r2 = AbstractC165617oR.A0r(threadKey.A05)) != null) {
                str2 = strA0r2;
            }
            if (fbSharedPreferencesA0R3.Atr(C18O.A0K(c28051Cd3, str2), 0) < 1) {
                int i = AbstractC93944aY.A00;
                C141436jZ c141436jZ = new C141436jZ(strA0k);
                MigColorScheme migColorScheme = this.A0A.A0E;
                C24750yX.A0C(migColorScheme);
                c141436jZ.A06 = migColorScheme;
                c141436jZ.A00 = iA04;
                c141436jZ.A03 = new C42271tO(1, C18M.A00(MapboxConstants.ANIMATION_DURATION));
                c141436jZ.A08 = "buyer_view_catalog_button";
                c141436jZ.A04 = ds3;
                return new C114015Wm(c141436jZ);
            }
        }
        MigColorScheme migColorScheme2 = this.A0A.A0E;
        C24750yX.A0C(migColorScheme2);
        C197509Sq c197509Sq = new C197509Sq();
        c197509Sq.A00 = iA04;
        c197509Sq.A05 = strA0k;
        c197509Sq.A06 = "buyer_view_catalog_button";
        c197509Sq.A03 = ds3;
        c197509Sq.A04 = migColorScheme2;
        c197509Sq.A07 = true;
        c197509Sq.A02 = c9hc;
        c197509Sq.A01 = c42271tO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c197509Sq;
    }
}
