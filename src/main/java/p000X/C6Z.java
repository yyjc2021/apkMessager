package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class C6Z extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "ManageAiMemorySettingsFragment";
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public MigColorScheme A03;
    public final C0K4 A05;
    public long A00 = -1;
    public final C34781ei A04 = AbstractC22359AkK.A0U();

    public C6Z() {
        C22782ArZ c22782ArZA01 = C22782ArZ.A01(this, 39);
        C0K4 c0k4A00 = C22782ArZ.A00(C0RG.A0C, C22782ArZ.A01(this, 33), 34);
        this.A05 = AbstractC22352AkD.A0C(C22782ArZ.A01(c0k4A00, 35), c22782ArZA01, C29676DwV.A00(c0k4A00, null, 35), AbstractC93734aB.A1G(C23137Axo.class));
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = C18P.A0L(this);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        int iA02 = C0DX.A02(-1326529609);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A00 = requireArguments().getLong("thread_ID");
        this.A03 = AbstractC22362AkN.A0k(this);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            MigColorScheme migColorScheme = this.A03;
            if (migColorScheme != null) {
                AbstractC43401vU.A03(window, migColorScheme.BHB());
                C43411vV.A03(window, false);
                MigColorScheme migColorScheme2 = this.A03;
                if (migColorScheme2 != null) {
                    C43411vV.A02(window, migColorScheme2.BHB());
                }
            }
            C24750yX.A0O("colorScheme");
            throw C0RU.createAndThrow();
        }
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        lithoViewA08.setOnTouchListener(DFU.A00);
        AnonymousClass209 anonymousClass209A0a = AbstractC22354AkF.A0a(lithoViewA08);
        anonymousClass209A0a.A08 = AnonymousClass050.A00(null, AnonymousClass050.defaultInstance, null, null, null, null, null, null, null, null, null, -33, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        AbstractC22354AkF.A1L(anonymousClass209A0a, lithoViewA08);
        String strValueOf = String.valueOf(this.A00);
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(this.A05);
        AbstractC42681u7.A02(null, null, new C29016DlC(viewModelA0J, strValueOf, null, 0, this.A04.A1T(strValueOf)), ViewModelKt.getViewModelScope(viewModelA0J), 3);
        C0DX.A08(1983717156, iA02);
        return lithoViewA08;
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putLong("thread_ID", this.A00);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A02 = AbstractC44921yC.A00(view);
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView == null || getContext() == null) {
            return;
        }
        A1c();
        AbstractC42681u7.A02(null, null, new C22434AlY(lithoView, this, null, 24), AbstractC22355AkG.A0E(this), 3);
        C22436Ala.A03(this, AbstractC22355AkG.A0E(this), 24);
    }
}
