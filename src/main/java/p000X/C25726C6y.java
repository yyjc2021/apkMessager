package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.proactivenudging.repository.AiBotProactiveNudgingRepository;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.C6y, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25726C6y extends AbstractC25831CFz implements C0LR, InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "AiInitiatedMessagingControlFragment";
    public InterfaceC875145m A00;
    public AiBotProactiveNudgingRepository A01;
    public boolean A02 = true;
    public FbUserSession A03;
    public InterfaceC30151EAl A04;

    public static final void A01(LithoView lithoView, C25726C6y c25726C6y, boolean z) {
        Bundle bundle = c25726C6y.mArguments;
        String string = bundle != null ? bundle.getString("AiInitiatedMessagingControlFragment.bot_name") : null;
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(c25726C6y);
        C29960E3b c29960E3bA00 = C29960E3b.A00(c25726C6y, 9);
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(c25726C6y, 67);
        C24468BgH c24468BgH = new C24468BgH();
        c24468BgH.A01 = string;
        c24468BgH.A00 = migColorSchemeA0k;
        c24468BgH.A04 = z;
        c24468BgH.A03 = c29960E3bA00;
        c24468BgH.A02 = c22615AoZA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c24468BgH);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A03 = C18P.A0L(this);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        AiBotProactiveNudgingRepository aiBotProactiveNudgingRepository = new AiBotProactiveNudgingRepository();
        aiBotProactiveNudgingRepository.A00 = contextRequireContext;
        aiBotProactiveNudgingRepository.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = aiBotProactiveNudgingRepository;
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        C24750yX.A0G(interfaceC30151EAl, 0);
        this.A04 = interfaceC30151EAl;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1757743588);
        A1d();
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-1498420058, iA05);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-221371630);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A04;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132034300);
        }
        C0DX.A08(82172229, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC44921yC.A00(view);
    }
}
