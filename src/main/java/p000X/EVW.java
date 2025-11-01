package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVW extends C62082rd {
    public static final String __redex_internal_original_name = "RestrictedListFragment";
    public C34100G5g A00;
    public G5s A01;
    public FbUserSession A02;
    public final C0K4 A03 = C30379EKm.A00(this, 43);
    public final C0K4 A04 = C30379EKm.A00(this, 44);
    public final C0K4 A05 = AnonymousClass016.A01(C36210HJm.A00);
    public final C0K4 A06 = AnonymousClass016.A01(C36211HJn.A00);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = C18P.A0L(this);
        Context contextA02 = AbstractC22354AkF.A02(this, 164123);
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession != null) {
            G5s g5s = new G5s();
            g5s.A00 = contextA02;
            g5s.A01 = fbUserSession;
            g5s.A08 = C273318u.A01(contextA02, 99250);
            g5s.A03 = AbstractC29061Hl.A00(contextA02, fbUserSession, 68027);
            g5s.A06 = AbstractC29061Hl.A00(contextA02, fbUserSession, 16670);
            g5s.A04 = AbstractC22354AkF.A0U(contextA02);
            g5s.A07 = C273518x.A00(65574);
            g5s.A05 = C27791Ba.A00(contextA02, 65619);
            g5s.A0A = AbstractC165607oQ.A0K();
            g5s.A09 = C273318u.A01(contextA02, 101073);
            g5s.A02 = AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(g5s.A05)), new EGR(g5s, 19), "com.facebook.orca.users.ACTION_USERS_UPDATED");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01 = g5s;
            Context contextA022 = AbstractC22354AkF.A02(this, 99556);
            FbUserSession fbUserSession2 = this.A02;
            if (fbUserSession2 != null) {
                C34100G5g c34100G5g = new C34100G5g();
                c34100G5g.A00 = contextA022;
                c34100G5g.A02 = fbUserSession2;
                c34100G5g.A05 = C273518x.A00(65574);
                c34100G5g.A03 = AbstractC165607oQ.A0M();
                c34100G5g.A04 = C273318u.A01(contextA022, 101105);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A00 = c34100G5g;
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public void A1X(ThreadKey threadKey) {
        ((C1289265n) AbstractC22356AkH.A0l(this, 68269)).A06(threadKey, "restricted_list_fragment");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(742075936);
        LithoView lithoViewA0E = ECH.A0E(this);
        C34100G5g c34100G5g = this.A00;
        if (c34100G5g == null) {
            C24750yX.A0O("renderer");
            throw C0RU.createAndThrow();
        }
        MigColorScheme migColorScheme = (MigColorScheme) this.A03.getValue();
        GwU gwUA00 = GwU.A00(this, 36);
        Gw3 gw3 = new Gw3(this, 19);
        ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA00 = ViewOnClickListenerC34509Gah.A00(this, 25);
        C24750yX.A0G(migColorScheme, 1);
        c34100G5g.A06 = lithoViewA0E;
        c34100G5g.A08 = migColorScheme;
        c34100G5g.A09 = gwUA00;
        c34100G5g.A07 = gw3;
        c34100G5g.A01 = viewOnClickListenerC34509GahA00;
        C0DX.A08(-1403307802, iA02);
        return lithoViewA0E;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(2007025835);
        G5s g5s = this.A01;
        if (g5s == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        g5s.A0B = null;
        super.onDestroyView();
        C0DX.A08(1965739702, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1283405242);
        G5s g5s = this.A01;
        if (g5s == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        g5s.A02.DGl();
        super.onPause();
        C0DX.A08(1859261826, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1748784366);
        super.onResume();
        G5s g5s = this.A01;
        if (g5s == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        g5s.A02.Cm1();
        G5s.A00(g5s);
        C0DX.A08(2050617391, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A05.getValue();
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            new C37741k8(fbUserSession, contextRequireContext).A00(this);
            G5s g5s = this.A01;
            if (g5s == null) {
                str = "presenter";
            } else {
                g5s.A0B = this;
                C34100G5g c34100G5g = this.A00;
                if (c34100G5g != null) {
                    C34100G5g.A00(c34100G5g, C17700kr.A00, true);
                    return;
                }
                str = "renderer";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
