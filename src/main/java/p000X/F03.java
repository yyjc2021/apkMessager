package p000X;

import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class F03 extends F06 implements UB0 {
    public C56333S1c A00;
    public EVq A01;

    public static void A00(F03 f03) {
        if (f03.A01 == null || !ECG.A1W(f03)) {
            return;
        }
        C0A7 c0a7A07 = ECH.A07(f03);
        c0a7A07.A0L(f03.A01);
        c0a7A07.A06();
        f03.A01 = null;
    }

    @Override // p000X.LWD
    public void A0X() {
        if (A0V().A0X(R.id._name_removed__res_0x7f0b0fc9) == null) {
            AbstractC93744aC.A17(getContext());
            GRU gru = (GRU) AbstractC272018e.A05(99862);
            EVP evpA01 = EVP.A01(gru.A01, ImmutableList.m410of(), null);
            C0A7 c0a7A07 = ECH.A07(this);
            c0a7A07.A0O(evpA01, R.id._name_removed__res_0x7f0b0fc9);
            c0a7A07.A06();
        }
    }

    @Override // p000X.LWD
    public void A0Y(Fragment fragment) {
        if (fragment instanceof C34231dc) {
            ((C34231dc) fragment).A0a = new ENB(this, 0);
        } else {
            if (fragment instanceof EVq) {
                FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(getContext());
                EVq eVq = (EVq) fragment;
                this.A01 = eVq;
                eVq.A06 = new C35126Gl0(fbUserSessionA0N, this);
                return;
            }
            if (fragment instanceof EVP) {
                ((EVP) fragment).A00 = new GoQ(this);
            }
        }
    }

    @Override // p000X.LWD, p000X.UB0
    public String AYy() {
        return "omni_picker";
    }

    @Override // p000X.LWD, p000X.UB0
    public boolean Bqr() {
        AbstractC93744aC.A17(getContext());
        EVq eVq = this.A01;
        if (eVq == null || !eVq.isVisible()) {
            return super.Bqr();
        }
        EVq eVq2 = this.A01;
        if (EVq.A0B(eVq2) || EVq.A0C(eVq2)) {
            return true;
        }
        A00(this);
        return true;
    }

    @Override // p000X.LWD, p000X.AbstractC56630SMn, p000X.UB0
    public void Bxw() {
        super.Bxw();
        Object systemService = getContext().getSystemService("input_method");
        C0CO.A02(systemService);
        AbstractC22359AkK.A1A(this, (InputMethodManager) systemService);
    }
}
