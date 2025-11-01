package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LT7 extends C62082rd implements InterfaceC83863v3 {
    public static final String __redex_internal_original_name = "AccountPasswordSetupFragment";
    public int A00;
    public FbUserSession A01;
    public LL8 A02;
    public LithoView A03;
    public C47746MnV A04;
    public InterfaceC50409ORk A05;
    public N2P A06;
    public NCI A07;
    public boolean A08;
    public User A0A;
    public final C47747MnW A0F = new C47747MnW(this);
    public final N1H A0D = new C45214LZy(this, 4);
    public final DialogInterface.OnDismissListener A0C = new DialogInterfaceOnDismissListenerC48751NQx(this, 1);
    public final DialogInterface.OnDismissListener A0B = new DialogInterfaceOnDismissListenerC48751NQx(this, 2);
    public final C0M4 A0E = AbstractC44814L6t.A0J(this);
    public boolean A09 = true;

    public static void A01(LT7 lt7) {
        LithoView lithoView = lt7.A03;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            C46152LsN c46152LsN = new C46152LsN();
            C46120Lra c46120Lra = new C46120Lra(c46152LsN, c41681s6, 0, 0);
            c46120Lra.A03 = new String[]{"colorScheme", "controller", "fbUserSession", "headerVisible", "initialCurrentPassword", "initialNewPassword", "initialPasswordVisible", "initialRetypedPassword", "initialSaveButtonEnabled", "update"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(10);
            c46120Lra.A02 = bitSetA1D;
            c46120Lra.A01 = c46152LsN;
            c46120Lra.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession = lt7.A01;
            AnonymousClass066.A00(fbUserSession);
            c46120Lra.A01.A00 = fbUserSession;
            c46120Lra.A02.set(2);
            MigColorScheme migColorSchemeA0v = ECF.A0v(lt7.A0E);
            C46152LsN c46152LsN2 = c46120Lra.A01;
            c46152LsN2.A02 = migColorSchemeA0v;
            BitSet bitSet = c46120Lra.A02;
            bitSet.set(0);
            N2P n2p = lt7.A06;
            boolean z = n2p.A04;
            c46152LsN2.A09 = z;
            bitSet.set(9);
            c46152LsN2.A06 = lt7.A09;
            bitSet.set(3);
            c46152LsN2.A01 = n2p;
            bitSet.set(1);
            c46152LsN2.A03 = n2p.A01;
            bitSet.set(4);
            String str = n2p.A02;
            c46152LsN2.A04 = str;
            bitSet.set(5);
            if (z) {
                str = n2p.A03;
            }
            c46152LsN2.A05 = str;
            bitSet.set(7);
            c46152LsN2.A07 = n2p.A05;
            bitSet.set(6);
            c46120Lra.A01.A08 = n2p.A01();
            BitSet bitSet2 = c46120Lra.A02;
            bitSet2.set(8);
            AbstractC88894Cm.A05(bitSet2, c46120Lra.A03, 10);
            c46120Lra.A0D();
            lithoView.A10(c46120Lra.A01);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        boolean zA1S;
        this.A01 = ECJ.A09(this);
        this.A0A = (User) AbstractC272018e.A05(66265);
        this.A04 = (C47746MnV) AbstractC272018e.A05(132402);
        this.A06 = (N2P) AbstractC272018e.A05(132400);
        this.A07 = (NCI) AbstractC272018e.A05(132401);
        boolean z = this.A0A.A2I;
        N2P n2p = this.A06;
        n2p.A04 = z;
        n2p.A00 = this.A0F;
        if (bundle != null) {
            n2p.A01 = bundle.getString("current_password", "");
            n2p.A02 = bundle.getString("new_password", "");
            n2p.A03 = bundle.getString("retyped_password", "");
            zA1S = AbstractC44810L6p.A1S(bundle, "password_visible");
        } else {
            zA1S = !z;
        }
        n2p.A05 = zA1S;
        LL8 ll8A01 = LL8.A01(this.mFragmentManager, C18M.A00(178));
        this.A02 = ll8A01;
        ll8A01.A00 = this.A0D;
        this.A00 = AbstractC93744aC.A05(this).getDimensionPixelSize(2132344973);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return this.A06.A04 ? "account_password_update" : "account_password_create";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        if (context instanceof InterfaceC50409ORk) {
            this.A05 = (InterfaceC50409ORk) context;
        }
        super.onAttach(context);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        A01(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(262000354);
        LinearLayout linearLayout = new LinearLayout(layoutInflater.getContext());
        linearLayout.setOrientation(1);
        LithoView lithoView = new LithoView(getContext());
        this.A03 = lithoView;
        lithoView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC48831Nbi(this, 2));
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            String strA00 = ECE.A00(160);
            if (bundle2.getString(strA00) != null) {
                Preconditions.checkNotNull(this.mArguments.getString(strA00));
                AnonymousClass066.A00(this.A01);
            }
        }
        Toolbar toolbar = (Toolbar) layoutInflater.inflate(C01932._name_removed__res_0x7f1e003b, viewGroup, false);
        linearLayout.addView(toolbar, -1, -2);
        toolbar.A0L(2132019846);
        ViewOnClickListenerC48818NbV.A02(toolbar, this, 53);
        C32991Fgp c32991Fgp = (C32991Fgp) AbstractC272018e.A05(100734);
        c32991Fgp.A00(toolbar.A0F(), new MenuInflater(getContext()));
        toolbar.A0K = new C48855NcC(this, c32991Fgp);
        linearLayout.addView(this.A03, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        C0DX.A08(-2101095388, iA02);
        return linearLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-546888530);
        super.onDestroyView();
        this.A03 = null;
        C0DX.A08(575093407, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1725266579);
        super.onPause();
        getContext();
        AbstractC1072652a.A01(this.mView);
        C0DX.A08(-263379075, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("current_password", this.A06.A01);
        bundle.putString("new_password", this.A06.A02);
        N2P n2p = this.A06;
        bundle.putString("retyped_password", n2p.A04 ? n2p.A03 : n2p.A02);
        bundle.putBoolean("password_visible", this.A06.A05);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        AnonymousClass066.A00(this.A01);
        A01(this);
    }
}
