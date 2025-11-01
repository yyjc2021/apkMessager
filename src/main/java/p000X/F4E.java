package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsData;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class F4E extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "ReachabilitySettingsBaseFragment";
    public FbUserSession A00;
    public C34163GAb A01;
    public C33976FzE A02;
    public GBc A03;
    public C4EB A06;
    public final C33978FzG A08 = new C33978FzG(this);
    public final C273418w A07 = AbstractC165607oQ.A0Q();
    public final C0M4 A09 = C273318u.A02(this, 686);
    public final HOD A0A = new C35615Gvq(this);
    public ReachabilitySettingsData A04 = ReachabilitySettingsData.A03;
    public Integer A05 = C0RG.A00;

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) throws JSONException {
        Integer num;
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C24750yX.A0G(fbUserSessionA0L, 0);
        this.A00 = fbUserSessionA0L;
        if (bundle != null) {
            ReachabilitySettingsData reachabilitySettingsData = (ReachabilitySettingsData) bundle.getParcelable("reachability_settings_data_key");
            if (reachabilitySettingsData == null) {
                throw AnonymousClass001.A0O();
            }
            this.A04 = reachabilitySettingsData;
            String string = bundle.getString("loading_state");
            if (string != null && string.length() != 0) {
                if (string.equals("LOADING")) {
                    num = C0RG.A00;
                } else if (string.equals("SUCCESS")) {
                    num = C0RG.A01;
                } else {
                    if (!string.equals("FAILED")) {
                        throw AnonymousClass001.A0L(string);
                    }
                    num = C0RG.A0C;
                }
                this.A05 = num;
            }
        }
        C4MP c4mp = (C4MP) this.A09.get();
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        AbstractC272018e.A0F(c4mp);
        try {
            GBc gBc = new GBc();
            gBc.A00 = contextRequireContext;
            gBc.A01 = fbUserSession;
            gBc.A0A = this;
            gBc.A07 = C273318u.A00(99792);
            gBc.A09 = AbstractC165607oQ.A0J();
            gBc.A06 = C273318u.A00(82825);
            gBc.A02 = C273318u.A00(100062);
            gBc.A03 = C273318u.A00(65882);
            gBc.A05 = AbstractC29061Hl.A02(fbUserSession, 82337);
            gBc.A04 = C273318u.A01(contextRequireContext, 100195);
            gBc.A08 = C273318u.A00(100196);
            gBc.A0C = AnonymousClass001.A0w();
            gBc.A0D = AnonymousClass001.A0w();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A03 = gBc;
            C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(AbstractC22356AkH.A0l(this, 65619)), new EGR(this, 21), "com.facebook.orca.ACTION_REACHABILITY_SETTINGS_UPDATED");
            this.A06 = c28301DrA0N;
            c28301DrA0N.Cm1();
            C34163GAb c34163GAb = new C34163GAb(requireActivity());
            Bundle bundleA00 = AbstractC204489n7.A00.A00("MESSENGER_REACHABILITY_SETTINGS_INTEROP");
            C37754Hwu c37754Hwu = new C37754Hwu();
            c37754Hwu.setArguments(bundleA00);
            c34163GAb.A01 = c37754Hwu;
            c34163GAb.A02 = AbstractC44809L6o.A00(554);
            this.A01 = c34163GAb;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public void A1e(ReachabilitySetting reachabilitySetting, String str, String str2) {
        C33976FzE c33976FzE = this.A02;
        if (c33976FzE == null) {
            C24750yX.A0O("openViewListener");
            throw C0RU.createAndThrow();
        }
        HOD hod = this.A0A;
        C24750yX.A0G(hod, 3);
        AbstractC33452Fpr.A00(hod, reachabilitySetting, null, str, str2, new HIr(c33976FzE.A00, 0));
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(1678319914);
        super.onDestroy();
        C4EB c4eb = this.A06;
        if (c4eb == null) {
            C24750yX.A0O("selfRegistrableReceiver");
            throw C0RU.createAndThrow();
        }
        c4eb.DGl();
        C0DX.A08(-1224337208, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("reachability_settings_data_key", this.A04);
        switch (this.A05.intValue()) {
            case 1:
                str = "SUCCESS";
                break;
            case 2:
                str = "FAILED";
                break;
            default:
                str = "LOADING";
                break;
        }
        bundle.putString("loading_state", str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1956516711);
        super.onStart();
        GBc gBc = this.A03;
        if (gBc == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        gBc.A01();
        C0DX.A08(-143387776, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-297638904);
        super.onStop();
        GBc gBc = this.A03;
        if (gBc == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        AbstractC22356AkH.A1W(gBc.A0B);
        C0DX.A08(221890333, iA02);
    }
}
