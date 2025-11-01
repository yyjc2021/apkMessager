package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.EVs */
/* loaded from: classes7.dex */
public final class C30603EVs extends C62082rd implements InterfaceC83863v3, InterfaceC83873v4 {
    public static final String __redex_internal_original_name = "BusinessProfileFragment";
    public PopupWindow.OnDismissListener A00;
    public FbUserSession A01;
    public C26078CQv A02;
    public C34076G3n A03;
    public C34410GQa A04;
    public MigColorScheme A05;
    public User A06;
    public String A07;
    public long A08;
    public C0Js A09;
    public final C0M4 A0C = C271918d.A00(49374);
    public final C0M4 A0A = C271818c.A00(100027);
    public final GPg A0B = (GPg) C272118f.A01(101253);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = ECJ.A09(this);
        this.A09 = (C0Js) C272118f.A01(65750);
        this.A05 = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        this.A04 = (C34410GQa) AbstractC22356AkH.A0l(this, 100121);
        ((C145286qN) this.A0C.get()).A0A(getContext());
        setRetainInstance(true);
    }

    @Override // p000X.InterfaceC83873v4
    public Map AYu() {
        return AnonymousClass001.A0w();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "messenger_business_contextual_profile";
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-228525562);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e00e7, viewGroup, false);
        LithoView lithoView = (LithoView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b121a);
        this.A07 = this.mArguments.getString("pageId");
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        C35254Gon c35254Gon = new C35254Gon(this, 0);
        C26078CQv c26078CQv = this.A02;
        AnonymousClass066.A00(c26078CQv);
        String str = this.A07;
        MigColorScheme migColorScheme = this.A05;
        AnonymousClass066.A00(migColorScheme);
        AbstractC93764aE.A0k(1, fbUserSession, c26078CQv, str);
        C24750yX.A0G(migColorScheme, 5);
        C24475BgO c24475BgO = new C24475BgO();
        c24475BgO.A00 = fbUserSession;
        c24475BgO.A03 = c35254Gon;
        c24475BgO.A01 = c26078CQv;
        c24475BgO.A04 = str;
        c24475BgO.A02 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c24475BgO);
        C0DX.A08(-1206944200, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1341572788);
        super.onPause();
        C34076G3n c34076G3n = this.A03;
        if (c34076G3n != null) {
            long jNow = this.A09.now() - this.A08;
            GQH gqh = (GQH) c34076G3n.A04.A01.get();
            String str = c34076G3n.A03.A08;
            int iA01 = C1TD.A01(jNow);
            C62112rg c62112rgA0A = C18O.A0A(GQH.A00(gqh), "mn_story_ads_business_profile_time_spent");
            if (c62112rgA0A.isSampled()) {
                ECF.A1N(c62112rgA0A, str);
                c62112rgA0A.A69("time_on_screen_in_ms", Integer.valueOf(iA01));
                c62112rgA0A.Beo();
            }
        }
        C0DX.A08(1844535145, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1539932903);
        super.onResume();
        this.A08 = this.A09.now();
        C0DX.A08(-1159305402, iA02);
    }
}
