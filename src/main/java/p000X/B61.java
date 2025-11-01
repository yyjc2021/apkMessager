package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes6.dex */
public final class B61 extends C62082rd implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "GroupUsersFragment";
    public FbUserSession A00;
    public C1CI A01;
    public LithoView A02;
    public C1XH A03;
    public C27148Cpf A04;
    public InterfaceC30151EAl A05;
    public InterfaceC30127E9n A06;
    public EAK A07;
    public String A08 = "";
    public final C273418w A0A = C273518x.A00(16427);
    public final C273418w A09 = AbstractC22354AkF.A0C();

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = AbstractC165627oS.A0N();
        this.A04 = (C27148Cpf) AbstractC272018e.A05(83006);
        FbUserSession fbUserSessionA0C = AbstractC22361AkM.A0C(this, this.A09);
        this.A00 = fbUserSessionA0C;
        if (fbUserSessionA0C == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A03 = (C1XH) C1C7.A05(fbUserSessionA0C, 67913);
        Parcelable parcelableA0B = AbstractC22359AkK.A0B(this);
        if (parcelableA0B == null) {
            throw AnonymousClass001.A0O();
        }
        if (!((ThreadKey) parcelableA0B).A15()) {
            throw AnonymousClass001.A0P("Trying to load IdentityKeysProvider for an invalid thread type!");
        }
        Integer num = C0RG.A00;
        C24750yX.A0C(num);
        for (EAK eak : C273318u.A08(requireContext(), 339)) {
            if (eak.AsB() == num) {
                this.A07 = eak;
                return;
            }
        }
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A05 = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-885024083);
        this.A02 = AbstractC22361AkM.A0G(this);
        Parcelable parcelableA0B = AbstractC22359AkK.A0B(this);
        if (parcelableA0B == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) parcelableA0B;
        Context contextA02 = AbstractC22354AkF.A02(this, 83008);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        DGL.A00(this, D0M.A00(contextA02, fbUserSession, threadKey).A01, C22660ApM.A00(threadKey, this, 23), 91);
        LithoView lithoView = this.A02;
        C0DX.A08(1538737351, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1800237926);
        super.onDestroyView();
        this.A02 = null;
        C0DX.A08(-102917519, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1323990014);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A05;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132022291);
        }
        this.A08 = C18O.A0e();
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_armadillo_md_keys_mgmt");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "armadillo_key_mgmt_users_page_open");
            c62112rgA0A.A7f("flow_id", this.A08);
            c62112rgA0A.Beo();
        }
        C0DX.A08(1431299271, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-1939285345);
        super.onStop();
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_armadillo_md_keys_mgmt");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "armadillo_key_mgmt_users_page_close");
            c62112rgA0A.A7f("flow_id", this.A08);
            c62112rgA0A.Beo();
        }
        C0DX.A08(701172082, iA02);
    }
}
