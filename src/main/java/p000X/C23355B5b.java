package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5b, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23355B5b extends C62082rd implements C0LR, C4AH {
    public static final C27386Cu4 A05 = new C27386Cu4();
    public static final String __redex_internal_original_name = "AiPageCustomCommandFragment";
    public FbUserSession A00;
    public LithoView A01;
    public Integer A02;
    public List A03;
    public final C273418w A04 = AbstractC22354AkF.A0V(this);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        View view = this.mView;
        if (view == null) {
            return true;
        }
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        if (!interfaceC875145mA00.Baj()) {
            return true;
        }
        interfaceC875145mA00.Coh(__redex_internal_original_name);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1938816140);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        this.A01 = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A03 = requireArguments().getParcelableArrayList("AiPageCustomCommandFragment.custom_commands");
        this.A02 = AbstractC22356AkH.A0h(requireArguments(), "AiPageCustomCommandFragment.subtitle_string_res");
        frameLayoutA08.addView(this.A01);
        C0DX.A08(-1714827896, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-938390966);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(233274624, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LithoView lithoView;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        List list = this.A03;
        Integer num = this.A02;
        if (list == null || !(!list.isEmpty()) || num == null || (lithoView = this.A01) == null) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A04);
        int iIntValue = num.intValue();
        C28261DSh c28261DShA00 = C28261DSh.A00(this, 32);
        C24750yX.A0G(migColorSchemeA0o, 2);
        C24467BgG c24467BgG = new C24467BgG();
        c24467BgG.A01 = fbUserSession;
        c24467BgG.A02 = migColorSchemeA0o;
        c24467BgG.A04 = list;
        c24467BgG.A00 = iIntValue;
        c24467BgG.A03 = c28261DShA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c24467BgG);
    }
}
