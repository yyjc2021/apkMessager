package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C72 extends AbstractC25831CFz implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "MessageExpirationSettingFragment";
    public long A00;
    public FbUserSession A01;
    public InterfaceC30151EAl A02;
    public boolean A03;
    public final C273418w A04 = C273518x.A00(66247);
    public final C273418w A05 = AbstractC22354AkF.A0V(this);
    public final InterfaceC30080E7r A06;
    public final C0K4 A07;

    public C72() {
        C22387Akn c22387Akn = new C22387Akn(this, 34);
        C0K4 c0k4A00 = C22387Akn.A00(C0RG.A0C, new C22387Akn(this, 31), 32);
        this.A07 = AbstractC22352AkD.A0C(new C22387Akn(c0k4A00, 33), c22387Akn, C22398Aky.A04(null, c0k4A00, 5), AbstractC93734aB.A1G(C23147Axz.class));
        this.A00 = -1L;
        this.A06 = new C28156DOg(this);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        C02M.A00(1148587928);
        C22589Ao8.A09(this, AbstractC22355AkG.A0E(this), 13);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        if (bundle != null) {
            this.A00 = bundle.getLong("msys_thread_pk");
            this.A03 = bundle.getBoolean("is_group_thread");
        }
        if (this.A00 < 0) {
            Bundle bundle2 = this.mArguments;
            this.A00 = bundle2 != null ? bundle2.getLong("msys_thread_pk") : -1L;
            Bundle bundle3 = this.mArguments;
            this.A03 = bundle3 != null ? AbstractC165627oS.A1V(bundle3.getBoolean("is_group_thread") ? 1 : 0) : false;
        }
        this.A01 = C18P.A0L(this);
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A02 = interfaceC30151EAl;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -2073134437);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        A1c();
        A1d();
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-969880363, iA05);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(2124656064);
        C23147Axz c23147Axz = (C23147Axz) this.A07.getValue();
        requireContext();
        BTF btf = c23147Axz.A05;
        C0WC c0wc = c23147Axz.A08;
        if (C23147Axz.A00(btf, (BTF) c0wc.getValue(), c23147Axz)) {
            c23147Axz.A07.A00(c23147Axz.A06, (Integer) ((BTF) c0wc.getValue()).A01, ((BTF) c0wc.getValue()).A00, 2L);
        }
        super.onPause();
        C0DX.A08(-491332726, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        long j = this.A00;
        boolean z = this.A03;
        bundle.putLong("msys_thread_pk", j);
        bundle.putBoolean("is_group_thread", z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-762877236);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A02;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132025804);
        }
        C0DX.A08(-890237868, iA02);
    }
}
