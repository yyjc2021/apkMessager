package com.facebook.messaging.neue.nux.acctlogin;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.BitSet;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC37941kT;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C19p;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C37931kS;
import p000X.C41681s6;
import p000X.C47767Mnr;
import p000X.C47933Mqk;
import p000X.C48c;
import p000X.EnumC46611MHt;
import p000X.LrX;
import p000X.LsE;
import p000X.NMC;
import p000X.NPK;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AccountSSOAutoLoginCardFragment extends SlidingSheetDialogFragment {
    public FbUserSession A00;
    public C47933Mqk A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final C273418w A07 = C273318u.A02(this, 66203);
    public final C273418w A09 = C273518x.A00(67075);
    public final C273418w A06 = C273318u.A00(132363);
    public final C273418w A0A = C273518x.A00(132367);
    public final C273418w A05 = C273318u.A02(this, 16682);
    public final C273418w A08 = C18N.A0L();
    public final C19p A0B = AbstractC165627oS.A0L();
    public final C47767Mnr A0C = new C47767Mnr(this);

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-27075945);
        this.A00 = this.A0B.A05(this);
        super.onCreate(bundle);
        ((NMC) C273418w.A0D(this.A0A)).A03("autologin");
        C18N.A1I(C273418w.A0A(this.A08), AbstractC37941kT.A0M, false);
        C0M4 c0m4 = this.A05.A00;
        C37931kS c37931kS = (C37931kS) c0m4.get();
        if (this.A00 != null) {
            this.A02 = c37931kS.A0B();
            C37931kS c37931kS2 = (C37931kS) c0m4.get();
            if (this.A00 != null) {
                this.A03 = c37931kS2.A0C();
                Bundle bundle2 = this.mArguments;
                if (bundle2 == null || !bundle2.getBoolean("is_from_oauth")) {
                    if (this.A02) {
                        AbstractC44812L6r.A0b(this.A06).A09(EnumC46611MHt.A0R);
                    } else if (this.A03) {
                        C37931kS c37931kS3 = (C37931kS) c0m4.get();
                        if (this.A00 != null) {
                            c37931kS3.A07(EnumC46611MHt.A1K);
                        }
                    }
                    C0DX.A08(-955625232, iA02);
                    return;
                }
                NPK npkA0b = AbstractC44812L6r.A0b(this.A06);
                if (this.A00 != null) {
                    EnumC46611MHt enumC46611MHt = EnumC46611MHt.A1o;
                    Bundle bundle3 = this.mArguments;
                    C24750yX.A0F(bundle3);
                    npkA0b.A0E(enumC46611MHt, bundle3.getString("logging_prefix"));
                    C0DX.A08(-955625232, iA02);
                    return;
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        int iA02 = C0DX.A02(-2037772827);
        Dialog dialog = this.mDialog;
        if ((dialog != null ? dialog.getWindow() : null) != null) {
            Dialog dialog2 = this.mDialog;
            C24750yX.A0F(dialog2);
            Window window = dialog2.getWindow();
            C24750yX.A0F(window);
            AbstractC44811L6q.A0w(window, 0);
        }
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(requireContext());
        LithoView lithoView = new LithoView(c41681s6A0L);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && (string = bundle2.getString("user_id")) != null && string.length() != 0) {
            Bundle bundle3 = this.mArguments;
            C24750yX.A0F(bundle3);
            String string2 = bundle3.getString("user_name");
            if (string2 != null && string2.length() != 0) {
                LsE lsE = new LsE();
                LrX lrX = new LrX(lsE, c41681s6A0L, 0, 0);
                lrX.A03 = new String[]{"accountName", "colorScheme", "fbUserSession", "isFromOauth", "userId"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(5);
                lrX.A02 = bitSetA1D;
                lrX.A01 = lsE;
                lrX.A00 = c41681s6A0L;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    C24750yX.A0O("fbUserSession");
                    throw C0RU.createAndThrow();
                }
                lsE.A00 = fbUserSession;
                bitSetA1D.set(2);
                Bundle bundle4 = this.mArguments;
                C24750yX.A0F(bundle4);
                lrX.A01.A03 = bundle4.getString("user_name");
                lrX.A02.set(0);
                Bundle bundle5 = this.mArguments;
                C24750yX.A0F(bundle5);
                lrX.A01.A04 = bundle5.getString("user_id");
                lrX.A02.set(4);
                Bundle bundle6 = this.mArguments;
                C24750yX.A0F(bundle6);
                lrX.A01.A05 = bundle6.getBoolean("is_from_oauth", false);
                lrX.A02.set(3);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A07);
                LsE lsE2 = lrX.A01;
                lsE2.A02 = migColorSchemeA0o;
                BitSet bitSet = lrX.A02;
                bitSet.set(1);
                lsE2.A01 = this.A0C;
                AbstractC88894Cm.A04(bitSet, lrX.A03);
                lrX.A0D();
                lithoView.A10(lrX.A01);
            }
        }
        C0DX.A08(-1007087968, iA02);
        return lithoView;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        ((NMC) C273418w.A0D(this.A0A)).A02("autologin");
        if (this.A02) {
            AbstractC44812L6r.A0b(this.A06).A09(EnumC46611MHt.A0P);
            if (this.A04) {
                C0M4 c0m4 = this.A05.A00;
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(((C37931kS) c0m4.get()).A04);
                C28051Cd c28051Cd = AbstractC37941kT.A05;
                String strBGI = fbSharedPreferencesA0Q.BGI(c28051Cd, "");
                if (strBGI.equals("") || !(strBGI.equals("switcher_first_impression") || strBGI.equals("switcher_second_impression"))) {
                    ((C37931kS) C273418w.A0D(this.A05)).A03();
                } else {
                    C48c c48cA0V = C18P.A0V(((C37931kS) c0m4.get()).A04);
                    c48cA0V.CkF(c28051Cd, "switcher_second_impression");
                    c48cA0V.commit();
                }
            }
        } else if (this.A03) {
            C37931kS c37931kS = (C37931kS) C273418w.A0D(this.A05);
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            c37931kS.A09("");
        }
        C18N.A1I(C273418w.A0A(this.A08), AbstractC37941kT.A0M, false);
    }
}
