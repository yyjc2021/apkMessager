package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$layout.C01932;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1cu */
/* loaded from: classes2.dex */
public final class C33861cu extends C62082rd implements HRL {
    public static final String __redex_internal_original_name = "StatusBarFragment";
    public FbUserSession A00;
    public AnonymousClass475 A01;
    public List A02;
    public final C273418w A03 = C273518x.A00(67762);
    public final C273418w A04 = C273518x.A00(67782);
    public final C273418w A05 = C273518x.A00(68502);
    public final C33881cw A06 = new C33881cw(this);

    /* JADX WARN: Removed duplicated region for block: B:38:0x003f  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        DQS dqs;
        this.A00 = ((C19p) C272118f.A01(66011)).A05(this);
        this.A04.A00.get();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            if (!C40501pk.A06(fbUserSession)) {
                this.A03.A00.get();
                if (this.A00 != null) {
                    boolean z = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340211480269310L);
                    if (z) {
                        requireContext();
                        FbUserSession fbUserSession2 = this.A00;
                        if (fbUserSession2 != null) {
                            dqs = new DQS(this, fbUserSession2);
                        }
                    } else {
                        dqs = null;
                    }
                    FbUserSession fbUserSession3 = this.A00;
                    if (fbUserSession3 != null) {
                        requireContext();
                        C40521pm c40521pm = new C40521pm(fbUserSession3);
                        C40681qD c40681qD = new C40681qD();
                        this.A05.A00.get();
                        Context context = getContext();
                        FbUserSession fbUserSession4 = this.A00;
                        if (fbUserSession4 != null) {
                            this.A02 = AbstractC061004r.A0C(new AnonymousClass475[]{dqs, c40521pm, c40681qD, C40701qF.A00(context, fbUserSession4) ? new C82493sB(requireContext(), this) : null});
                            return;
                        }
                    }
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(562948881);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0751, viewGroup, false);
        C24750yX.A0C(viewInflate);
        C0DX.A08(-1804104310, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1713063831);
        super.onStart();
        List list = this.A02;
        if (list == null) {
            C24750yX.A0O("statusBarFragmentControllers");
            throw C0RU.createAndThrow();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AnonymousClass475) it.next()).A6O(this.A06);
        }
        C0DX.A08(-1526460280, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(1396510315);
        List list = this.A02;
        if (list == null) {
            C24750yX.A0O("statusBarFragmentControllers");
            throw C0RU.createAndThrow();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AnonymousClass475) it.next()).Cop();
        }
        super.onStop();
        C0DX.A08(978215063, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
    }
}
