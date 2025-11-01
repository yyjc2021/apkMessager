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
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes6.dex */
public final class B5R extends C62082rd implements C0LR {
    public static final C26509Cei A09 = new C26509Cei();
    public static final String __redex_internal_original_name = "SharedAlbumAllAlbumsListFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public ThreadKey A03;
    public C27000CnC A04;
    public Cy5 A05;
    public final C273418w A06 = AbstractC22354AkF.A0V(this);
    public final C273418w A08 = C273318u.A00(164118);
    public final C273418w A07 = C273318u.A00(83174);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(952077163);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0719, viewGroup, false);
        this.A02 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b1471);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Parcelable parcelable = bundle2.getParcelable("SharedAlbumAllAlbumsListFragment.allAlbumsListArgs");
        if (parcelable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A03 = (ThreadKey) parcelable;
        C273418w.A0G(this.A08);
        Context contextRequireContext = requireContext();
        ThreadKey threadKey = this.A03;
        if (threadKey == null) {
            AbstractC22352AkD.A13();
            throw C0RU.createAndThrow();
        }
        this.A05 = new Cy5(contextRequireContext, threadKey);
        C0DX.A08(-573258684, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-278351511);
        super.onDestroyView();
        Cy5 cy5 = this.A05;
        if (cy5 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        cy5.A00();
        this.A02 = null;
        C0DX.A08(1741515919, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        this.A04 = new C27000CnC(this);
        Cy5 cy5 = this.A05;
        if (cy5 != null) {
            cy5.A01();
            Cy5 cy52 = this.A05;
            if (cy52 != null) {
                DGL.A00(this, cy52.A00, C22540AnK.A01(this, 37), 103);
                return;
            }
        }
        C24750yX.A0O("presenter");
        throw C0RU.createAndThrow();
    }
}
