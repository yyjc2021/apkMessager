package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import redex.C$StoreFenceHelper;

/* renamed from: X.JmP */
/* loaded from: classes8.dex */
public final class C41719JmP {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final QuickPerformanceLogger A03;

    public C41719JmP(int i) {
    }

    public void A00(Context context, L0J l0j, Object obj, String str) {
        String str2;
        boolean zA1a = AbstractC22361AkM.A1a(context, str, l0j);
        if (AbstractC061004r.A0I(str, new String[]{"upload_audio_interstitial", C18M.A00(23), C18M.A00(29), C18M.A00(47)})) {
            QuickPerformanceLogger quickPerformanceLogger = this.A03;
            quickPerformanceLogger.markerStart(238949909);
            quickPerformanceLogger.markerAnnotate(238949909, "interstitial_type", str);
        }
        FbUserSession fbUserSessionA02 = C1BN.A02();
        if (!C18N.A1X(C1CO.A08(), 36315743784020232L)) {
            ((C42024Ju1) C273418w.A0D(this.A02)).A09(context, l0j, obj, str);
            return;
        }
        JUR jur = (JUR) C273418w.A0D(this.A01);
        C24750yX.A0G(fbUserSessionA02, 0);
        C0M4 c0m4 = jur.A08.A00;
        C57261Sjt c57261SjtA09 = ((C50e) c0m4.get()).A09(fbUserSessionA02, "upsell_dialog_flow");
        if (c57261SjtA09 == null || (str2 = c57261SjtA09.A02) == null || str2.length() == 0) {
            l0j.BxF(obj);
            return;
        }
        jur.A00 = l0j;
        jur.A02 = obj;
        C0NH c0nhA06 = C273418w.A06(jur.A03);
        C5ER c5er = new C5ER(context);
        DialogC39078Ifp dialogC39078Ifp = new DialogC39078Ifp(c5er, DialogC37024HhJ.A00(c5er, 0));
        dialogC39078Ifp.A00 = 0.9d;
        dialogC39078Ifp.A02 = l0j;
        dialogC39078Ifp.A03 = obj;
        dialogC39078Ifp.A01 = c0nhA06;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        jur.A01 = dialogC39078Ifp;
        dialogC39078Ifp.show();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        C57261Sjt c57261SjtA092 = ((C50e) c0m4.get()).A09(fbUserSessionA02, "upsell_dialog_flow");
        String str3 = c57261SjtA092 != null ? c57261SjtA092.A02 : "";
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        AbstractC22362AkN.A1L(graphQlQueryParamSetA0U, jur.A04);
        graphQlQueryParamSetA0U.A06("feature_key", str);
        graphQlQueryParamSetA0U.A06("device_id_string", AbstractC22361AkM.A0s(jur.A06));
        graphQlQueryParamSetA0U.A06("encrypted_subno", str3);
        graphQlQueryParamSetA0U.A06(TraceFieldType.NetworkType, ((C57422hk) C273418w.A0D(jur.A07)).A02());
        C84783ws c84783ws = new C84783ws(I7J.class, null, "ZeroMessengerUpsellsEmbedBloksQuery", null, "fbandroid", null, 1567073466, 0, 942510813L, 942510813L, false, zA1a);
        AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        FbInjector.A00();
        C273418w.A0J(jur.A05, new HXI(11, fbUserSessionA02, jur, c41681s6A0L), AbstractC93744aC.A0T(fbUserSessionA02, c84793wtA07));
    }

    public void A01(Context context, L0J l0j, String str) {
        AbstractC93764aE.A13(context, str, l0j);
        if (((C40691qE) C273418w.A0D(this.A00)).A06(str)) {
            A00(context, l0j, null, str);
        } else {
            l0j.BxF(null);
        }
    }

    public C41719JmP() {
        this.A00 = C273518x.A00(16674);
        this.A02 = C273518x.A00(115155);
        this.A01 = C273518x.A00(115154);
        this.A03 = AbstractC22359AkK.A0m();
    }
}
