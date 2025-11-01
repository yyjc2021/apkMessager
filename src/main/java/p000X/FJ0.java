package p000X;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.halfsheet.SwitchAccountsHalfSheetHeader;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbFrameLayout;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class FJ0 extends AbstractC37359Hoh implements InterfaceC75543dE {
    public static final String __redex_internal_original_name = "SwitchAccountsHalfSheet";
    public FbUserSession A00;
    public C0M4 A01;
    public F4O A02;
    public C34009Fzz A03;
    public MigColorScheme A04;
    public SwitchAccountsHalfSheetHeader A05;
    public C35301fk A06;
    public FbFrameLayout A07;
    public final C4KZ A08 = new GwQ(this, 0);

    public static final void A05(FJ0 fj0) {
        Window window;
        MigColorScheme migColorSchemeA0V = fj0.A04;
        if (migColorSchemeA0V == null) {
            migColorSchemeA0V = AbstractC22361AkM.A0V(fj0);
            fj0.A04 = migColorSchemeA0V;
        }
        if (migColorSchemeA0V == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Dialog dialog = fj0.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            AbstractC43401vU.A03(window, migColorSchemeA0V.AlR());
        }
        FbFrameLayout fbFrameLayout = fj0.A07;
        if (fbFrameLayout == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC165617oR.A11(fbFrameLayout, AbstractC53852aZ.A00(migColorSchemeA0V, migColorSchemeA0V.AlR()));
        SwitchAccountsHalfSheetHeader switchAccountsHalfSheetHeader = fj0.A05;
        if (switchAccountsHalfSheetHeader == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        switchAccountsHalfSheetHeader.A01 = migColorSchemeA0V;
        SwitchAccountsHalfSheetHeader.A00(AbstractC93734aB.A0B(switchAccountsHalfSheetHeader), switchAccountsHalfSheetHeader);
    }

    @Override // p000X.C09Z
    public int A0w() {
        return this.A04 instanceof DarkColorScheme ? C01942._name_removed__res_0x7f1f00da : C01942._name_removed__res_0x7f1f00db;
    }

    @Override // p000X.InterfaceC75543dE
    public void CDK() {
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(319319869);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(1342165407, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-447233370);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A01 = C18N.A0L();
        this.A03 = (C34009Fzz) AbstractC272018e.A05(101380);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A06 = (C35301fk) C1C7.A05(fbUserSession, 68397);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0783, viewGroup, false);
        FbFrameLayout fbFrameLayout = (FbFrameLayout) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0581);
        this.A07 = fbFrameLayout;
        if (fbFrameLayout == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-2104844991, iA02);
            throw illegalStateExceptionA0O;
        }
        fbFrameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC36744HcY(this, 5));
        this.A05 = (SwitchAccountsHalfSheetHeader) viewInflate.findViewById(R.id._name_removed__res_0x7f0b09bc);
        C0DX.A08(-1147765040, iA02);
        return viewInflate;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(480047247);
        C35301fk c35301fk = this.A06;
        if (c35301fk == null) {
            C24750yX.A0O("migColorSchemeUpdateAnnouncer");
            throw C0RU.createAndThrow();
        }
        c35301fk.A01(this.A08);
        this.A07 = null;
        this.A05 = null;
        this.A02 = null;
        super.onDestroyView();
        C0DX.A08(-2099541435, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009a  */
    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStart() {
        C35301fk c35301fk;
        String str;
        Window window;
        int iA02 = C0DX.A02(-1947295899);
        super.onStart();
        View view = this.mView;
        if (view != null) {
            Object parent = view.getParent();
            C24750yX.A0K(parent, C18M.A00(0));
            AbstractC165617oR.A11((View) parent, 0);
            Dialog dialog = this.mDialog;
            if (dialog != null && (window = dialog.getWindow()) != null) {
                AbstractC272018e.A05(49152);
                C43411vV.A02(window, 0);
            }
            A05(this);
            EEG eeg = EEG.A0V;
            String str2 = eeg.sourceName;
            F4O f4o = new F4O();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("trigger_dialog_on_resume", "none");
            bundleA0G.putString("target_user_id", null);
            bundleA0G.putString("entering_source", str2);
            bundleA0G.putParcelable("target_account_switch_ui_info", null);
            f4o.setArguments(bundleA0G);
            this.A02 = f4o;
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            F4O f4o2 = this.A02;
            if (f4o2 == null) {
                throw AnonymousClass001.A0O();
            }
            c0a7A0L.A0T(f4o2, __redex_internal_original_name, R.id._name_removed__res_0x7f0b0581);
            c0a7A0L.A06();
            C0M4 c0m4 = this.A01;
            if (c0m4 == null) {
                str = "fbSharedPreferences";
            } else {
                C48c c48cA0V = C18P.A0V(c0m4);
                c48cA0V.CkF(C30721Ph.A02, eeg.sourceName);
                c48cA0V.commit();
                c35301fk = this.A06;
                if (c35301fk == null) {
                    c35301fk.A00(this.A08);
                    C0DX.A08(-850365837, iA02);
                    return;
                }
                str = "migColorSchemeUpdateAnnouncer";
            }
        } else {
            c35301fk = this.A06;
            if (c35301fk == null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
