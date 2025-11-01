package p000X;

import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import kotlin.jvm.functions.Function0;

/* renamed from: X.B5w, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23375B5w extends C62082rd implements C4EI, C4IY {
    public static final String __redex_internal_original_name = "UgcAiBotPickerLeftNavFoaNativeFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public C4CP A02;
    public Function0 A03 = C29179DoQ.A00;
    public final C22367AkT A04 = C18O.A0G();

    public static final C2ON A01(C23375B5w c23375B5w) {
        String string;
        Bundle bundle = c23375B5w.mArguments;
        if (bundle == null || (string = bundle.getString("arg_entry_point")) == null) {
            return null;
        }
        return C2ON.valueOf(string);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.C4IY
    public DrawerFolderKey Akf() {
        return new AiHomeDrawerFolderKey(EnumC28011By.A08);
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        this.A02 = c4cp;
        this.A03 = C29682Dwb.A01(c4cp, 34);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1962938353);
        FragmentContainerView fragmentContainerView = new FragmentContainerView(requireContext());
        fragmentContainerView.setId(R.id.content);
        AbstractC22359AkK.A19(fragmentContainerView);
        C0DX.A08(1720318463, iA02);
        return fragmentContainerView;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = new C112925Rc(this);
        EnumC39809IvG enumC39809IvG = EnumC39809IvG.A04;
        C2ON c2onA01 = A01(this);
        AiStudioHomeParams aiStudioHomeParams = new AiStudioHomeParams(EnumC39808IvF.A02, enumC39809IvG, c2onA01 != null ? c2onA01.name() : null, 0.75f, 0, 0, 4, false, true);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C28547Dcb c28547Dcb = new C28547Dcb(this);
        C39640IsU c39640IsU = new C39640IsU();
        c39640IsU.setArguments(AbstractC41938Js5.A00(aiStudioHomeParams, null, fbUserSession));
        c39640IsU.A00 = c28547Dcb;
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
        c0a7A0L.A0P(c39640IsU, R.id.content);
        c0a7A0L.A06();
    }
}
