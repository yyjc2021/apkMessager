package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.splitinput.SplitFieldCodeInputView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LTO extends C62082rd implements CallerContextable {
    public static final String __redex_internal_original_name = "MessengerAccountConfirmFragment";
    public Button A00;
    public AccountCandidateModel A01;
    public FbUserSession A02;
    public BlueServiceOperationFactory A03;
    public InterfaceC50410ORl A04;
    public NFA A05;
    public SplitFieldCodeInputView A06;
    public boolean A08;
    public View A09;
    public InputMethodManager A0A;
    public TextView A0B;
    public C47230Med A0C;
    public C46964MYj A0D;
    public final C0M4 A0E = AbstractC44814L6t.A0G();
    public boolean A07 = false;
    public final C0M4 A0G = AbstractC44814L6t.A0J(this);
    public final InterfaceC50420ORv A0F = new C49614NrT(this, 3);

    public static void A01(LTO lto) {
        Preconditions.checkNotNull(lto.A01);
        boolean z = lto.A08;
        AccountCandidateModel accountCandidateModel = lto.A01;
        ImmutableList immutableListA00 = z ? accountCandidateModel.A00() : accountCandidateModel.A02();
        if (immutableListA00.isEmpty()) {
            return;
        }
        Preconditions.checkNotNull(lto.A02);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36324999438555177L);
        TextView textView = lto.A0B;
        Preconditions.checkNotNull(textView);
        textView.setText(lto.getString(zA1X ? 2132029644 : 2132029643, lto.A01.name, immutableListA00.get(0)));
    }

    public static void A02(LTO lto, boolean z) {
        View view = lto.A09;
        Preconditions.checkNotNull(view);
        if (z) {
            view.setVisibility(0);
            Button button = lto.A00;
            Preconditions.checkNotNull(button);
            button.setVisibility(8);
            SplitFieldCodeInputView splitFieldCodeInputView = lto.A06;
            Preconditions.checkNotNull(splitFieldCodeInputView);
            splitFieldCodeInputView.setVisibility(8);
            lto.A06.clearFocus();
            lto.A0A.hideSoftInputFromWindow(lto.A06.getWindowToken(), 0);
            return;
        }
        view.setVisibility(8);
        Button button2 = lto.A00;
        Preconditions.checkNotNull(button2);
        button2.setVisibility(0);
        SplitFieldCodeInputView splitFieldCodeInputView2 = lto.A06;
        Preconditions.checkNotNull(splitFieldCodeInputView2);
        splitFieldCodeInputView2.setVisibility(0);
        lto.A06.requestFocus();
        lto.A0A.toggleSoftInput(1, 0);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) throws PackageManager.NameNotFoundException {
        this.A0A = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
        this.A03 = AbstractC44811L6q.A09();
        this.A0D = (C46964MYj) AbstractC165617oR.A0l(this, 132358);
        this.A05 = (NFA) C272118f.A01(132356);
        this.A0C = (C47230Med) C272118f.A01(132357);
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        this.A02 = fbUserSessionA09;
        this.A0D.A01(fbUserSessionA09, C0RG.A0Y);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A01 = (AccountCandidateModel) bundle2.getParcelable("selected_account");
            this.A08 = bundle2.getBoolean("sent_via_email");
            this.A07 = bundle2.getBoolean("extra_from_switch_account");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context;
        int i;
        int iA02 = C0DX.A02(-1251554811);
        Preconditions.checkNotNull(this.A01);
        int i2 = this.A01.passwordResetNonceLength;
        if (i2 == 6) {
            context = getContext();
            Preconditions.checkNotNull(context);
            i = C01942._name_removed__res_0x7f1f0294;
        } else {
            if (i2 != 7) {
                if (i2 == 8) {
                    context = getContext();
                    Preconditions.checkNotNull(context);
                    i = C01942._name_removed__res_0x7f1f0296;
                }
                View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e041b);
                C0DX.A08(-810720853, iA02);
                return viewA0C;
            }
            context = getContext();
            Preconditions.checkNotNull(context);
            i = C01942._name_removed__res_0x7f1f0295;
        }
        context.setTheme(i);
        View viewA0C2 = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e041b);
        C0DX.A08(-810720853, iA02);
        return viewA0C2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(759675781);
        super.onDestroy();
        this.A0D.A00();
        C0DX.A08(-1539957654, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(573207568);
        this.A0B = null;
        this.A06 = null;
        this.A00 = null;
        this.A09 = null;
        AbstractC44814L6t.A1E(this.A0E);
        super.onDestroyView();
        C0DX.A08(-1403262328, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1187722705);
        super.onPause();
        this.A05.A00(this.A0F);
        C0DX.A08(130246985, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1368621825);
        super.onResume();
        NFA nfa = this.A05;
        String str = nfa.A01;
        nfa.A01 = null;
        if (str != null) {
            SplitFieldCodeInputView splitFieldCodeInputView = this.A06;
            Preconditions.checkNotNull(splitFieldCodeInputView);
            splitFieldCodeInputView.A02();
            if (str.length() == 6) {
                SplitFieldCodeInputView splitFieldCodeInputView2 = this.A06;
                Preconditions.checkNotNull(splitFieldCodeInputView2);
                splitFieldCodeInputView2.A03(str);
            }
        } else {
            InterfaceC50420ORv interfaceC50420ORv = this.A0F;
            C24750yX.A0G(interfaceC50420ORv, 0);
            nfa.A00 = interfaceC50420ORv;
        }
        C0DX.A08(358272412, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A0B = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b0041);
        this.A06 = (SplitFieldCodeInputView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0142);
        this.A00 = (Button) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b12f7);
        this.A09 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1226);
        SplitFieldCodeInputView splitFieldCodeInputView = this.A06;
        MigColorScheme migColorSchemeA0v = ECF.A0v(this.A0G);
        C40190J4e c40190J4e = new C40190J4e();
        c40190J4e.A01 = 1;
        c40190J4e.A00 = C01903.transparent_drawable;
        c40190J4e.A02 = migColorSchemeA0v;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        splitFieldCodeInputView.A09 = c40190J4e;
        A01(this);
        A02(this, false);
        SplitFieldCodeInputView splitFieldCodeInputView2 = this.A06;
        Preconditions.checkNotNull(splitFieldCodeInputView2);
        splitFieldCodeInputView2.A07 = new C49843O0v(this);
        Button button = this.A00;
        Preconditions.checkNotNull(button);
        ViewOnClickListenerC48818NbV.A01(button, this, 54);
    }
}
