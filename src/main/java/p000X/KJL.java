package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.zero.service.ZeroInterstitialEligibilityManager;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.CancellationException;

/* loaded from: classes8.dex */
public final class KJL implements C4LW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ZeroInterstitialEligibilityManager A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;

    public KJL(FbUserSession fbUserSession, ZeroInterstitialEligibilityManager zeroInterstitialEligibilityManager, String str, boolean z) {
        this.A01 = zeroInterstitialEligibilityManager;
        this.A00 = fbUserSession;
        this.A03 = z;
        this.A02 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (th instanceof CancellationException) {
            String str = ZeroInterstitialEligibilityManager.A0J;
            return;
        }
        ZeroInterstitialEligibilityManager zeroInterstitialEligibilityManager = this.A01;
        String str2 = ZeroInterstitialEligibilityManager.A0J;
        C41712JmH c41712JmH = (C41712JmH) zeroInterstitialEligibilityManager.A07.get();
        AbstractC93744aC.A0O(c41712JmH.A01).flowEndFail(c41712JmH.A00, "optin_graphql_fetch_failure", "GraphQL fetch failure");
        c41712JmH.A00 = 0L;
        th.getMessage();
        C18N.A0I(zeroInterstitialEligibilityManager.A03).softReport("zero_rating", "Error fetching zero interstitial request", th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Object obj2;
        HT4 ht4;
        C58462jc c58462jcA0K;
        C0M4 c0m4;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        String str = ZeroInterstitialEligibilityManager.A0J;
        ZeroInterstitialEligibilityManager zeroInterstitialEligibilityManager = this.A01;
        C0M4 c0m42 = zeroInterstitialEligibilityManager.A07;
        ((C41712JmH) c0m42.get()).A02("optin_graphql_fetch_success");
        boolean z = this.A03;
        String str2 = this.A02;
        if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null || (ht4 = (HT4) ((HT4) obj2).A0O(C58462jc.class, 205093244)) == null || (c58462jcA0K = C18N.A0K(ht4, -997810495, 175042524)) == null) {
            ((C41712JmH) c0m42.get()).A01("optin_graphql_fetch_not_eligible_for_optin");
            C0M4 c0m43 = zeroInterstitialEligibilityManager.A04;
            C48c c48cA0V = C18P.A0V(c0m43);
            c48cA0V.Cph(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0D));
            c48cA0V.commit();
            C48c c48cA0V2 = C18P.A0V(c0m43);
            c48cA0V2.Cph(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0F));
            c48cA0V2.commit();
            C48c c48cA0V3 = C18P.A0V(c0m43);
            c48cA0V3.Cph(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A03));
            c48cA0V3.commit();
            return;
        }
        zeroInterstitialEligibilityManager.A09.get();
        Context context = zeroInterstitialEligibilityManager.A01;
        String strA0Z = AbstractC10760Rg.A0Z(c58462jcA0K.A0t(1332059137), "_new");
        String typeName = c58462jcA0K.getTypeName() != null ? c58462jcA0K.getTypeName() : "";
        if ("ZeroAutoFlexOptin".equals(typeName) || "ZeroOlympusOptin".equals(typeName)) {
            c0m4 = zeroInterstitialEligibilityManager.A04;
            new C39300Ile(context, c58462jcA0K, C18N.A0Q(c0m4)).A05();
            if (((InterfaceC76493fQ) zeroInterstitialEligibilityManager.A0C.get()).BVX()) {
                strA0Z = "fbinternal://autoflex_new_res_optin";
            }
        } else {
            boolean zEquals = "ZeroDialtoneOptin".equals(typeName);
            c0m4 = zeroInterstitialEligibilityManager.A04;
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
            if (zEquals) {
                C39298Ilc c39298Ilc = new C39298Ilc(c58462jcA0K, fbSharedPreferencesA0Q);
                c39298Ilc.A00 = context;
                c39298Ilc.A08 = AbstractC36437HSs.A12(c58462jcA0K, -877823861);
                c39298Ilc.A07 = AbstractC36437HSs.A12(c58462jcA0K, 1680240221);
                ImmutableList immutableListA0Z = c58462jcA0K.A0Z(27465611);
                if (immutableListA0Z == null) {
                    immutableListA0Z = ImmutableList.m410of();
                }
                c39298Ilc.A01 = immutableListA0Z;
                c39298Ilc.A09 = c58462jcA0K.getBooleanValue(1128249003);
                c39298Ilc.A06 = AbstractC36437HSs.A12(c58462jcA0K, 861951438);
                c39298Ilc.A03 = AbstractC36437HSs.A12(c58462jcA0K, 1022281458);
                c39298Ilc.A04 = AbstractC36437HSs.A12(c58462jcA0K, 1816521811);
                c39298Ilc.A05 = AbstractC36437HSs.A12(c58462jcA0K, 2128760645);
                c39298Ilc.A02 = AbstractC36437HSs.A12(c58462jcA0K, 1251480369);
                c39298Ilc.A05();
            } else {
                C39299Ild c39299Ild = new C39299Ild(c58462jcA0K, fbSharedPreferencesA0Q);
                c39299Ild.A00 = context;
                String strA0i = c58462jcA0K.A0i();
                if (strA0i == null) {
                    strA0i = "";
                }
                c39299Ild.A08 = strA0i;
                c39299Ild.A03 = AbstractC36437HSs.A12(c58462jcA0K, -877823861);
                c39299Ild.A0A = c58462jcA0K.getBooleanValue(883189145);
                c39299Ild.A02 = AbstractC36437HSs.A12(c58462jcA0K, 1680240221);
                ImmutableList immutableListA0Z2 = c58462jcA0K.A0Z(27465611);
                if (immutableListA0Z2 == null) {
                    immutableListA0Z2 = ImmutableList.m410of();
                }
                c39299Ild.A01 = immutableListA0Z2;
                c39299Ild.A05 = AbstractC36437HSs.A12(c58462jcA0K, 1932247292);
                c39299Ild.A04 = AbstractC36437HSs.A12(c58462jcA0K, 933194854);
                c39299Ild.A07 = AbstractC36437HSs.A12(c58462jcA0K, 1687128430);
                c39299Ild.A06 = AbstractC36437HSs.A12(c58462jcA0K, 1597169752);
                c39299Ild.A09 = c58462jcA0K.getBooleanValue(673895027);
                c39299Ild.A05();
                ((C41712JmH) c0m42.get()).A02("optin_interstitial_initiated");
                strA0Z = "fbinternal://zero_flex_optin_interstitial_redesign";
            }
        }
        C28991He c28991HeA0N = C18O.A0N();
        C48c c48cA0V4 = C18P.A0V(c0m4);
        c48cA0V4.CkB(C18N.A0T(c28991HeA0N.A0p), C18P.A0D(zeroInterstitialEligibilityManager.A02));
        c48cA0V4.CkF(C18N.A0T(c28991HeA0N.A0q), typeName);
        c48cA0V4.CkF(C18N.A0T(c28991HeA0N.A0r), C18N.A0b(zeroInterstitialEligibilityManager.A06).A09(C1O2.NORMAL));
        c48cA0V4.commit();
        ZeroInterstitialEligibilityManager.A01(zeroInterstitialEligibilityManager, strA0Z, typeName, str2, z);
    }
}
