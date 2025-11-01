package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LSt extends C62082rd {
    public static final String __redex_internal_original_name = "FbAvatarLoadingFragment";
    public FbUserSession A00;
    public LithoView A01;
    public OWD A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fe A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0100 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019d  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) throws ClassNotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        FbUserSession fbUserSession;
        Bundle bundle2;
        Bundle bundle3;
        C49311Nlq c49311Nlq;
        int i;
        String string;
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C24750yX.A0G(fbUserSessionA0L, 0);
        this.A00 = fbUserSessionA0L;
        Bundle bundle4 = this.mArguments;
        String str = "default";
        if (bundle4 != null && (string = bundle4.getString("destination", "default")) != null) {
            str = string;
        }
        Bundle bundle5 = this.mArguments;
        String string2 = bundle5 != null ? bundle5.getString("target_user_id") : null;
        Bundle bundle6 = this.mArguments;
        String string3 = bundle6 != null ? bundle6.getString("deeplink_url") : null;
        Bundle bundle7 = this.mArguments;
        if (bundle7 == null || (i = bundle7.getInt("requests_type")) == 0) {
            C272118f.A01(147456);
            if (str.equals("default") || str.equals("editor")) {
                z = true;
                AbstractC93764aE.A0h();
                z2 = !C18N.A1X(C1CO.A08(), 36318724491655265L) && ((bundle3 = this.mArguments) == null || !bundle3.getBoolean("is_after_avatar_save", false));
                AbstractC93764aE.A0h();
                if (C18N.A1X(C1CO.A08(), 36318724491720802L) || (bundle2 = this.mArguments) == null) {
                    z3 = false;
                    if ((z2 || z3) && z && getContext() != null) {
                        AbstractC93764aE.A0h();
                        C24750yX.A0C(C18N.A0v(C1CO.A08(), 36881674445587720L));
                        fbUserSession = this.A00;
                        if (fbUserSession == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        String str2 = C1CL.A02(fbUserSession).mAuthToken;
                        AbstractC272018e.A05(147613);
                        C24750yX.A0F(str2);
                    }
                    C49311Nlq c49311Nlq2 = new C49311Nlq();
                    c49311Nlq2.A00 = this;
                    c49311Nlq2.A0B = str;
                    c49311Nlq2.A0C = string2;
                    c49311Nlq2.A0A = string3;
                    c49311Nlq2.A09 = C273318u.A01(contextRequireContext, 65552);
                    c49311Nlq2.A01 = C273518x.A00(131991);
                    c49311Nlq2.A07 = C273518x.A00(99751);
                    c49311Nlq2.A04 = C273518x.A00(115563);
                    c49311Nlq2.A06 = C27791Ba.A00(contextRequireContext, 132826);
                    c49311Nlq2.A08 = C27791Ba.A00(contextRequireContext, 132825);
                    c49311Nlq2.A03 = C27791Ba.A00(contextRequireContext, 115562);
                    c49311Nlq2.A05 = C27791Ba.A00(contextRequireContext, 132824);
                    c49311Nlq2.A02 = C27791Ba.A00(contextRequireContext, 115609);
                    c49311Nlq2.A0E = true;
                    C49311Nlq.A00(C273418w.A04(c49311Nlq2.A09), c49311Nlq2);
                    c49311Nlq = c49311Nlq2;
                } else {
                    z3 = true;
                    if (!bundle2.getBoolean("is_after_avatar_save", false)) {
                    }
                    if (z2) {
                        AbstractC93764aE.A0h();
                        C24750yX.A0C(C18N.A0v(C1CO.A08(), 36881674445587720L));
                        fbUserSession = this.A00;
                        if (fbUserSession == null) {
                        }
                    } else {
                        AbstractC93764aE.A0h();
                        C24750yX.A0C(C18N.A0v(C1CO.A08(), 36881674445587720L));
                        fbUserSession = this.A00;
                        if (fbUserSession == null) {
                        }
                    }
                }
            } else {
                z = false;
                if (str.equals("share_to_feed")) {
                }
                AbstractC93764aE.A0h();
                if (C18N.A1X(C1CO.A08(), 36318724491655265L)) {
                    AbstractC93764aE.A0h();
                    if (C18N.A1X(C1CO.A08(), 36318724491720802L)) {
                        z3 = false;
                        if (z2) {
                        }
                    }
                }
            }
        } else if (i == 1) {
            C49310Nlp c49310Nlp = new C49310Nlp();
            c49310Nlp.A00 = this;
            C27791Ba.A00(contextRequireContext, 132826);
            C27791Ba.A00(contextRequireContext, 132825);
            c49310Nlp.A01 = C27791Ba.A00(contextRequireContext, 115562);
            c49310Nlp.A02 = C273518x.A00(131380);
            c49311Nlq = c49310Nlp;
        } else if (i == 2) {
            C49309Nlo c49309Nlo = new C49309Nlo();
            c49309Nlo.A00 = this;
            c49309Nlo.A01 = C27791Ba.A00(contextRequireContext, 115562);
            c49311Nlq = c49309Nlo;
        } else {
            if (i != 3) {
                return;
            }
            C49308Nln c49308Nln = new C49308Nln();
            c49308Nln.A00 = this;
            C273318u.A01(contextRequireContext, 65552);
            C27791Ba.A00(contextRequireContext, 132825);
            c49311Nlq = c49308Nln;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c49311Nlq;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2128080372);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01fa, viewGroup, false);
        LithoView lithoView = (LithoView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0813);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(requireContext());
        ISA isa = new ISA();
        LrE lrE = new LrE(isa, c41681s6A0L, 0, 0);
        String[] strArr = {"fbUserSession"};
        lrE.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        lrE.A02 = bitSetA1D;
        lrE.A00 = isa;
        lrE.A01 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        isa.A00 = fbUserSession;
        bitSetA1D.set(0);
        AbstractC88894Cm.A01(bitSetA1D, strArr);
        lrE.A0D();
        lithoView.A10(lrE.A00);
        this.A01 = lithoView;
        C0DX.A08(-959776960, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1587015711);
        super.onDestroy();
        OWD owd = this.A02;
        if (owd != null) {
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            owd.C08();
        }
        C0DX.A08(114280680, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(166118301);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(1214094651, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(972796015);
        super.onPause();
        OWD owd = this.A02;
        if (owd != null) {
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            owd.CJN();
        }
        C0DX.A08(2020161190, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-683739030);
        super.onStart();
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            lithoView.post(new RunnableC49998O7s(this));
        }
        C0DX.A08(-1282546117, iA02);
    }
}
