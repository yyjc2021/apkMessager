package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4R extends AbstractC25831CFz implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "GroupMemberAddModeFragment";
    public C5QX A00;
    public C34015G0g A01;
    public InterfaceC30151EAl A02;
    public Integer A03;
    public final C273418w A04 = C273318u.A00(16396);
    public final C273418w A05 = AbstractC22354AkF.A0V(this);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = (C5QX) AbstractC29061Hl.A06(C18P.A0L(this), 100890);
    }

    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView == null || getContext() == null) {
            return;
        }
        A1c();
        if (AbstractC22359AkK.A0B(this) == null) {
            throw AnonymousClass001.A0O();
        }
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A05);
        C34015G0g c34015G0g = this.A01;
        if (c34015G0g == null) {
            C24750yX.A0O("listener");
            throw C0RU.createAndThrow();
        }
        Integer num = this.A03;
        if (num == null) {
            num = C0RG.A0C;
        }
        C24750yX.A0G(migColorSchemeA0o, 1);
        C31892EvJ c31892EvJ = new C31892EvJ();
        c31892EvJ.A01 = migColorSchemeA0o;
        c31892EvJ.A00 = c34015G0g;
        c31892EvJ.A02 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c31892EvJ);
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        C24750yX.A0G(interfaceC30151EAl, 0);
        this.A02 = interfaceC30151EAl;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1759697963);
        Parcelable parcelableA0B = AbstractC22359AkK.A0B(this);
        if (parcelableA0B == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) parcelableA0B;
        if (getContext() != null) {
            ECG.A1C(getViewLifecycleOwner(), AbstractC22359AkK.A0Z().AU7(threadKey), new C29959E3a(this, 36), 19);
        }
        this.A01 = new C34015G0g(threadKey, this);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(189054363, iA05);
        return lithoViewA08;
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        Parcelable parcelableA0B = AbstractC22359AkK.A0B(this);
        if (parcelableA0B == null) {
            throw AnonymousClass001.A0O();
        }
        ECF.A1K(bundle, (ThreadKey) parcelableA0B);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(817359575);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A02;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132034375);
        }
        C0DX.A08(-550482633, iA02);
    }
}
