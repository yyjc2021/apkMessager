package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.List;

/* renamed from: X.HxL */
/* loaded from: classes8.dex */
public final class C37780HxL extends C62082rd implements InterfaceC83863v3, CallerContextable {
    public static final String __redex_internal_original_name = "InstantGameArcadeFragment";
    public FbUserSession A00;
    public C124755u4 A01;
    public C41681s6 A02;
    public LithoView A03;
    public EB9 A04;
    public String A05;
    public NH0 A07;
    public final List A0C = AnonymousClass001.A0t();
    public boolean A06 = true;
    public final AbstractC89334Eq A0D = new C36749Hce(this, 5);
    public final C273418w A09 = C27791Ba.A01(this, 115290);
    public final C273418w A08 = C27791Ba.A01(this, 115097);
    public final C273418w A0A = C27791Ba.A01(this, 132801);
    public final C273418w A0B = C273518x.A00(132785);
    public final String A0E = "instant_game_arcade";

    public static final void A01(C37780HxL c37780HxL, boolean z) {
        C41681s6 c41681s6 = c37780HxL.A02;
        NH0 nh0 = c37780HxL.A07;
        if (c37780HxL.A03 == null || c41681s6 == null || nh0 == null) {
            return;
        }
        AbstractC22352AkD.A1I(c41681s6);
        IXO ixo = new IXO();
        FbUserSession fbUserSession = c37780HxL.A00;
        if (fbUserSession == null) {
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        ixo.A00 = fbUserSession;
        ixo.A01 = c37780HxL.A01;
        ixo.A05 = (C41724JmU) C273418w.A0D(c37780HxL.A09);
        ixo.A04 = nh0;
        ixo.A06 = AnonymousClass001.A0v(c37780HxL.A0C);
        ixo.A07 = z;
        EB9 eb9 = c37780HxL.A04;
        if (eb9 != null) {
            ixo.A03 = eb9;
        }
        C0M4 c0m4 = c37780HxL.A08.A00;
        if (c0m4.get() != null) {
            ixo.A02 = (C41717JmN) c0m4.get();
        }
        LithoView lithoView = c37780HxL.A03;
        if (lithoView != null) {
            C2Sd c2SdA05 = C2SV.A05(c37780HxL.A02);
            c2SdA05.A2W(ixo);
            c2SdA05.A01.A0V = false;
            c2SdA05.A2R(z ? null : c37780HxL.A0D);
            c2SdA05.A2a(true);
            c2SdA05.A0T();
            lithoView.A10(c2SdA05.A2N());
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        if (this.A06) {
            return;
        }
        ((C41724JmU) C273418w.A0D(this.A09)).A0I = new C40906JXj(this);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return this.A0E;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        if (this.A06) {
            super.onAttach(context);
            Object objA1Q = A1Q();
            if (objA1Q instanceof OS9) {
                AbstractC22359AkK.A1D(this, ((FragmentActivity) ((OS9) objA1Q)).BH4());
                return;
            } else {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(objA1Q);
                throw new ClassCastException(AnonymousClass001.A0e(" must implement ArcadeHostingActivity", sbA0k));
            }
        }
        this.A00 = C18P.A0L(this);
        Object objA1Q2 = A1Q();
        if (!(objA1Q2 instanceof OS9)) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append(objA1Q2);
            throw new ClassCastException(AnonymousClass001.A0e(" must implement ArcadeHostingActivity", sbA0k2));
        }
        this.A07 = ((C47838Mp9) C273418w.A0D(this.A0A)).A00;
        this.A02 = AbstractC22352AkD.A0L((Context) ((OS9) objA1Q2));
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1739665368);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0074, viewGroup, false);
        C0DX.A08(-297757326, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1912026248);
        super.onDestroy();
        C41724JmU c41724JmU = (C41724JmU) C273418w.A0D(this.A09);
        c41724JmU.A0I = null;
        c41724JmU.A0E = null;
        c41724JmU.A02();
        C0DX.A08(-2067757624, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-867682327);
        super.onDestroyView();
        this.A03 = null;
        C0DX.A08(1949191320, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        this.A03 = (LithoView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b03fe);
        A01(this, false);
        C41724JmU c41724JmU = (C41724JmU) C273418w.A0D(this.A09);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C41724JmU.A01(fbUserSession, c41724JmU, this.A05, false);
    }
}
