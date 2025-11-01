package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B46 extends C62082rd {
    public static final String __redex_internal_original_name = "ScheduledBreaksBlockingScreenFragment";
    public FbUserSession A00;
    public LithoView A01;
    public C27763D2y A02;
    public MigColorScheme A03;
    public final C273418w A04 = C18N.A0L();

    public static final void A01(B46 b46, User user) {
        String str;
        LithoView lithoView = b46.A01;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            FbUserSession fbUserSession = b46.A00;
            str = "fbUserSession";
            if (fbUserSession != null) {
                MigColorScheme migColorScheme = b46.A03;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    C27763D2y c27763D2y = b46.A02;
                    if (c27763D2y != null) {
                        Context contextRequireContext = b46.requireContext();
                        C25C c25c = (C25C) C1C7.A05(fbUserSession, 67935);
                        String strA0z = user != null ? AbstractC22353AkE.A0z(user) : null;
                        String strA04 = c25c.A04();
                        DFI dfiA01 = DFI.A01(contextRequireContext, fbUserSession, 30);
                        DFI dfiA012 = DFI.A01(contextRequireContext, c27763D2y, 31);
                        ViewOnClickListenerC27922DEv viewOnClickListenerC27922DEv = new ViewOnClickListenerC27922DEv(2, contextRequireContext, fbUserSession, c27763D2y, user);
                        C23884BPl c23884BPl = new C23884BPl();
                        c23884BPl.A04 = strA0z;
                        c23884BPl.A03 = strA04;
                        c23884BPl.A00 = dfiA01;
                        c23884BPl.A02 = viewOnClickListenerC27922DEv;
                        c23884BPl.A01 = dfiA012;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C24231BcS c24231BcS = new C24231BcS();
                        c24231BcS.A00 = fbUserSession;
                        c24231BcS.A02 = migColorScheme;
                        c24231BcS.A01 = c23884BPl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A11(c24231BcS);
                        return;
                    }
                    str = "presenter";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 120534719);
        this.A00 = C18P.A0L(this);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(layoutInflater.getContext());
        C0DX.A08(-544902500, iA05);
        return lithoViewA0N;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        int iA02 = C0DX.A02(2028787554);
        super.onResume();
        if (this.A02 == null) {
            str = "presenter";
        } else {
            if (this.A00 != null) {
                AbstractC272018e.A05(147790);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "yp_messenger_family_center_core_client_event");
                if (c62112rgA0A.isSampled()) {
                    AbstractC22364AkP.A0t(FOO.A01, c62112rgA0A);
                }
                AbstractC272018e.A05(82355);
                D0W.A00(CNV.IMPRESSION, FOO.A01, EnumC26014CNo.PAGE_LOAD);
                C271918d c271918dA0J = AbstractC22352AkD.A0J(requireContext(), 66826);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    long jAxM = C273418w.A0B(this.A04).AxM(((C25A) C1C7.A02(null, fbUserSession, 67934)).A02(), 0L);
                    if (jAxM != 0) {
                        C2BR c2br = (C2BR) c271918dA0J.get();
                        FbUserSession fbUserSession2 = this.A00;
                        if (fbUserSession2 != null) {
                            c2br.A00(requireContext(), fbUserSession2, AbstractC93744aC.A0P(jAxM)).A02(new DM3(this, 3));
                        }
                    } else {
                        A01(this, null);
                    }
                    C0DX.A08(-1023632836, iA02);
                    return;
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = (LithoView) view;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(C273318u.A01(requireContext(), 66204));
        this.A03 = migColorSchemeA0o;
        LithoView lithoView = this.A01;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            if (migColorSchemeA0o != null) {
                C18P.A11(lithoView, migColorSchemeA0o);
                this.A02 = (C27763D2y) AbstractC272018e.A05(82354);
                return;
            }
            str = "colorScheme";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
