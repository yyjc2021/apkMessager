package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.protocol.AuthIdentifyUserResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.CustomLinearLayout;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4N extends AbstractC25831CFz implements InterfaceC83863v3, CallerContextable {
    public static final String __redex_internal_original_name = "SwitchOneClickFragment";
    public AuthIdentifyUserResult A00;
    public FbUserSession A01;
    public LithoView A02;
    public LithoView A03;
    public final C273418w A04 = C273318u.A02(this, 16682);
    public final C33705FuC A05 = new C33705FuC(this);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && bundle2.getParcelable("auth_identify_user") != null) {
            this.A00 = (AuthIdentifyUserResult) bundle2.getParcelable("auth_identify_user");
            C37931kS c37931kS = (C37931kS) C273418w.A0D(this.A04);
            if (this.A01 == null) {
                throw AnonymousClass001.A0O();
            }
            c37931kS.A06(this.A00, EnumC46611MHt.A3u);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.putExtra("account_switch_add_account_selection", "account_switch_add_account_selection_cancel_click_extra_value");
            activity.setResult(-1, intentA03);
            A1b();
        }
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_accounts_one_click";
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(399569376);
        CustomLinearLayout customLinearLayout = new CustomLinearLayout(requireContext());
        AbstractC22355AkG.A15(customLinearLayout, -1);
        customLinearLayout.setOrientation(1);
        Context context = customLinearLayout.getContext();
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        this.A03 = lithoView;
        ECI.A1C(lithoView, customLinearLayout);
        LithoView lithoView2 = new LithoView(context, (AttributeSet) null);
        this.A02 = lithoView2;
        customLinearLayout.addView(lithoView2, new LinearLayout.LayoutParams(-1, -1));
        C0DX.A08(1259083925, iA02);
        return customLinearLayout;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A03;
        if (lithoView != null) {
            C24750yX.A0F(lithoView.A0A);
            lithoView.A10(new C25126Bqt(null, AbstractC22354AkF.A0k(this), EnumC93924aW.A02, EnumC34121dP.A02, GwU.A00(this, 1), null, null, null, 0, true, false, false, false));
        }
        LithoView lithoView2 = this.A02;
        if (lithoView2 == null || this.A00 == null) {
            return;
        }
        C41681s6 c41681s6 = lithoView2.A0A;
        ECF.A1L(lithoView2, A1a());
        LithoView lithoView3 = this.A02;
        if (lithoView3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C32027Exn c32027Exn = new C32027Exn();
        C31792EtT c31792EtT = new C31792EtT(c32027Exn, c41681s6, 0, 0);
        c31792EtT.A03 = new String[]{"authIdentifyUserResult", "fbUserSession", "listener", "migColorScheme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c31792EtT.A02 = bitSetA1D;
        c31792EtT.A01 = c32027Exn;
        c31792EtT.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c32027Exn.A01 = fbUserSession;
        bitSetA1D.set(1);
        AuthIdentifyUserResult authIdentifyUserResult = this.A00;
        if (authIdentifyUserResult == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c32027Exn.A00 = authIdentifyUserResult;
        bitSetA1D.set(0);
        MigColorScheme migColorSchemeA1a = A1a();
        C32027Exn c32027Exn2 = c31792EtT.A01;
        c32027Exn2.A03 = migColorSchemeA1a;
        BitSet bitSet = c31792EtT.A02;
        bitSet.set(3);
        c32027Exn2.A02 = this.A05;
        bitSet.set(2);
        AbstractC88894Cm.A05(bitSet, c31792EtT.A03, 4);
        c31792EtT.A0D();
        lithoView3.A10(c31792EtT.A01);
    }
}
