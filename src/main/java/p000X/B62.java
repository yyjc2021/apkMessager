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

/* loaded from: classes6.dex */
public final class B62 extends C62082rd implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "CompareKeysFragment";
    public FbUserSession A00;
    public C1CI A01;
    public LithoView A02;
    public C27149Cpg A03;
    public C27591CyC A04;
    public InterfaceC30151EAl A05;
    public InterfaceC30127E9n A06;
    public EAK A07;
    public C1XH A08;
    public final C273418w A0A = C273518x.A00(16427);
    public final C273418w A09 = AbstractC22354AkF.A0C();

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = AbstractC165627oS.A0N();
        this.A03 = (C27149Cpg) AbstractC272018e.A05(83005);
        FbUserSession fbUserSessionA0C = AbstractC22361AkM.A0C(this, this.A09);
        this.A00 = fbUserSessionA0C;
        if (fbUserSessionA0C != null) {
            this.A04 = (C27591CyC) C1C7.A05(fbUserSessionA0C, 83011);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A08 = (C1XH) C1C7.A05(fbUserSession, 67913);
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
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A05 = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(293140220);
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
        DGL.A00(this, D0M.A00(contextA02, fbUserSession, threadKey).A01, C22660ApM.A00(threadKey, this, 24), 93);
        LithoView lithoView = this.A02;
        C0DX.A08(-21305556, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-528560360);
        super.onDestroyView();
        C27591CyC c27591CyC = this.A04;
        if (c27591CyC == null) {
            C24750yX.A0O("keyVerificationLogger");
            throw C0RU.createAndThrow();
        }
        AbstractC93744aC.A0O(c27591CyC.A02).flowMarkPoint(c27591CyC.A00, "compare_keys_close");
        this.A02 = null;
        C0DX.A08(1560313748, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-311301702);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A05;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132020535);
        }
        C0DX.A08(-708839134, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C27591CyC c27591CyC = this.A04;
        if (c27591CyC == null) {
            C24750yX.A0O("keyVerificationLogger");
            throw C0RU.createAndThrow();
        }
        AbstractC93744aC.A0O(c27591CyC.A02).flowMarkPoint(c27591CyC.A00, "compare_keys_impression");
    }
}
