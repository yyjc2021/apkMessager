package com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNotificationManager;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22363AkO;
import p000X.AbstractC272018e;
import p000X.AbstractC44809L6o;
import p000X.BT7;
import p000X.BW5;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C25014Bp5;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C29X;
import p000X.C29Y;
import p000X.C41681s6;
import p000X.C5Y4;
import p000X.CAZ;
import p000X.CJ9;
import p000X.COA;
import p000X.ECr;
import p000X.EnumC45451zD;
import p000X.N3U;
import p000X.NQE;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class BackgroundAccountNotificationNuxFragment extends NuxFragment implements INeueNuxMilestoneFragment {
    public FbUserSession A00;
    public N3U A01;
    public BackgroundAccountNotificationManager A02;
    public String A03;
    public final C273418w A06 = AbstractC22354AkF.A0V(this);
    public final C273418w A07 = C27791Ba.A01(this, 132370);
    public final View.OnClickListener A05 = ViewOnClickListenerC34510Gai.A00(this, 109);
    public final View.OnClickListener A04 = ViewOnClickListenerC34510Gai.A00(this, MinidumpReader.MODULE_FULL_SIZE);

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1A() {
        View viewFindViewById;
        super.A1A();
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b0ca2)) == null) {
            return;
        }
        C18P.A11(viewFindViewById, AbstractC165627oS.A0o(this.A06));
        viewFindViewById.invalidate();
    }

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public String A1b() {
        return AbstractC44809L6o.A00(44);
    }

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public void A1c(Bundle bundle) {
        ((NQE) C273418w.A0D(this.A07)).A09 = getClass();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        String string;
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A02 = (BackgroundAccountNotificationManager) C1C7.A05(fbUserSessionA0L, 100220);
        this.A01 = (N3U) AbstractC272018e.A07(context, 132369);
        User userA0Y = C18P.A0Y();
        if (userA0Y != null) {
            Name name = userA0Y.A0a;
            String str = name.firstName;
            if (str == null) {
                str = "";
            }
            String str2 = name.lastName;
            String str3 = str2 != null ? str2 : "";
            int length = str.length();
            if (length > 0 && str3.length() > 0) {
                string = AbstractC10760Rg.A0b(str, str3, ' ');
            } else {
                if (length > 0) {
                    this.A03 = str;
                    return;
                }
                if (str3.length() > 0) {
                    this.A03 = str3;
                    return;
                }
                string = context.getString(2132019051);
            }
        } else {
            string = context.getString(2132019051);
        }
        this.A03 = string;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(951539415);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e009d, viewGroup, false);
        AbstractC165617oR.A11(viewInflate.findViewById(R.id._name_removed__res_0x7f0b176f), 0);
        View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0938);
        C0M4 c0m4 = this.A06.A00;
        C18P.A11(viewFindViewById, AbstractC22354AkF.A0i(c0m4));
        View viewFindViewById2 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0ca2);
        C24750yX.A0K(viewFindViewById2, C18M.A00(0));
        C18P.A11(viewFindViewById2, AbstractC22354AkF.A0i(c0m4));
        C0DX.A08(942918961, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1620454958);
        super.onStart();
        BackgroundAccountNotificationManager backgroundAccountNotificationManager = this.A02;
        if (backgroundAccountNotificationManager != null) {
            ((C5Y4) C273418w.A0D(backgroundAccountNotificationManager.A04)).A00(ECr.A00(backgroundAccountNotificationManager, 78), true);
            BackgroundAccountNotificationManager backgroundAccountNotificationManager2 = this.A02;
            if (backgroundAccountNotificationManager2 != null) {
                backgroundAccountNotificationManager2.A04(requireContext());
                C0DX.A08(-957884456, iA02);
                return;
            }
        }
        C24750yX.A0O("backgroundAccountNotificationManager");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C41681s6 c41681s6;
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = (LithoView) view.findViewById(R.id._name_removed__res_0x7f0b0ca2);
        if (lithoView == null || (c41681s6 = lithoView.A0A) == null) {
            return;
        }
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A06);
        String strA0u = AbstractC165617oR.A0u(c41681s6, AbstractC22360AkL.A0q(c41681s6.A0C), 2132019054);
        CAZ caz = new CAZ(COA.A0E, null);
        String str2 = this.A03;
        if (str2 == null) {
            str = "userName";
        } else {
            BW5 bw5 = new BW5(new BT7(this.A05, this.A04, c41681s6.A0P(2132019053), c41681s6.A0P(2132019052), true), caz, AbstractC165617oR.A0u(c41681s6, str2, 2132019050), null, strA0u, null, true, true);
            C29Y c29y = C29X.A02;
            lithoView.A10(new C25014Bp5(AbstractC22363AkO.A0K(null, EnumC45451zD.A05, 0), CJ9.A02, bw5, null, migColorSchemeA0o, false));
            C0M4 c0m4 = this.A07.A00;
            NQE nqe = (NQE) c0m4.get();
            str = "fbUserSession";
            if (this.A00 != null) {
                nqe.A0F(AbstractC44809L6o.A00(44));
                ((NQE) c0m4.get()).A09 = getClass();
                N3U n3u = this.A01;
                if (n3u == null) {
                    str = "nuxAnalyticsLogger";
                } else if (this.A00 != null) {
                    n3u.A03("background_account_notification");
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
