package p000X;

import android.content.Context;
import android.os.Bundle;
import android.preference.Preference;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.lang.reflect.InvocationTargetException;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4B extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "M4ContactsPreferencesFragment";
    public FbUserSession A00;
    public final C273418w A01 = C273318u.A02(this, 101371);
    public final C273418w A02 = C273318u.A00(101375);
    public final C33741Fuq A03 = new C33741Fuq(this);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        C0M4 c0m4 = this.A01.A00;
        ((C32812FcX) c0m4.get()).A05 = this.A03;
        C32812FcX c32812FcX = (C32812FcX) c0m4.get();
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(c32812FcX.A04)), c32812FcX.A07, "com.facebook.orca.users.ACTION_USERS_UPDATED");
        c32812FcX.A01 = c28301DrA0N;
        c28301DrA0N.Cm1();
    }

    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        Context context = getContext();
        if (lithoView == null || context == null) {
            return;
        }
        C41681s6 c41681s6A07 = AbstractC25831CFz.A07(context, this);
        C27357CtL c27357CtL = new C27357CtL(null, S2B.A01, InterfaceC36401HRb.A01, null, 2132032957, 0, true, true, false);
        Context contextRequireContext = requireContext();
        C31990Ewu c31990Ewu = new C31990Ewu();
        C31795EtW c31795EtW = new C31795EtW(c31990Ewu, c41681s6A07, 0, 0);
        c31795EtW.A03 = new String[]{"blockPeoplePreference", "colorScheme", "contactsSyncingPreference", "fbUserSession", "manageContactsPreference"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c31795EtW.A02 = bitSetA1D;
        c31795EtW.A01 = c31990Ewu;
        c31795EtW.A00 = c41681s6A07;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            c31990Ewu.A02 = fbUserSession;
            bitSetA1D.set(3);
            c31795EtW.A01.A03 = A1a();
            c31795EtW.A02.set(1);
            C32812FcX c32812FcX = (C32812FcX) C273418w.A0D(this.A01);
            if (c32812FcX.A06 == null) {
                EOA eoa = ((C32681FVx) AbstractC93744aC.A0f(c32812FcX.A02, 101372)).A01;
                C33741Fuq c33741Fuq = c32812FcX.A05;
                c32812FcX.A06 = eoa;
                if (eoa != null && c33741Fuq != null) {
                    eoa.A02 = c33741Fuq;
                    C35695Gyt c35695Gyt = new C35695Gyt(eoa, 5);
                    eoa.A03 = c35695Gyt;
                    FbSharedPreferences fbSharedPreferences = eoa.A04;
                    C28051Cd c28051Cd = C51H.A02;
                    C24750yX.A0C(c28051Cd);
                    fbSharedPreferences.CmZ(c35695Gyt, c28051Cd);
                }
            }
            c31795EtW.A01.A00 = c32812FcX.A06;
            c31795EtW.A02.set(2);
            C0M4 c0m4 = this.A02.A00;
            C33742Fur c33742Fur = (C33742Fur) c0m4.get();
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 != null) {
                Preference preference = c33742Fur.A00;
                Preference preference2 = preference;
                if (preference == null) {
                    EO9 eo9 = new EO9(contextRequireContext);
                    eo9.A00 = fbUserSession2;
                    eo9.A04 = ECG.A0J();
                    eo9.setLayoutResource(C01932._name_removed__res_0x7f1e059b);
                    eo9.A01 = C273318u.A01(contextRequireContext, 82430);
                    eo9.A03 = ECG.A0G();
                    eo9.A02 = C273518x.A00(16721);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c33742Fur.A00 = eo9;
                    preference2 = eo9;
                }
                c31795EtW.A01.A01 = preference2;
                c31795EtW.A02.set(4);
                c0m4.get();
                BitSet bitSet = c31795EtW.A02;
                bitSet.set(0);
                AbstractC88894Cm.A05(bitSet, c31795EtW.A03, 5);
                c31795EtW.A0D();
                C31990Ewu c31990Ewu2 = c31795EtW.A01;
                C24750yX.A0C(c31990Ewu2);
                lithoView.A10(A1Z(c31990Ewu2, c41681s6A07, c27357CtL));
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1957893719);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(-1659448162, iA05);
        return lithoViewA1Y;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C4GU c4gu;
        int iA02 = C0DX.A02(221640751);
        C32812FcX c32812FcX = (C32812FcX) C273418w.A0D(this.A01);
        ((C40371pX) C273418w.A0D(c32812FcX.A03)).A00("Leave current preference ", C0RG.A0j);
        C4EB c4eb = c32812FcX.A01;
        if (c4eb != null) {
            c4eb.DGl();
        }
        EOA eoa = c32812FcX.A06;
        if (eoa != null && (c4gu = eoa.A03) != null) {
            FbSharedPreferences fbSharedPreferences = eoa.A04;
            C28051Cd c28051Cd = C51H.A02;
            C24750yX.A0C(c28051Cd);
            fbSharedPreferences.DH3(c4gu, c28051Cd);
        }
        super.onDestroy();
        C0DX.A08(-2096001921, iA02);
    }
}
