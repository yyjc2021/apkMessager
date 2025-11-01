package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.widget.recyclerview.BetterLinearLayoutManager;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

/* loaded from: classes6.dex */
public final class B64 extends C62082rd implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "TincanSingleUserIdentityKeyFragment";
    public FbUserSession A00;
    public C1XH A01;
    public ThreadKey A02;
    public InterfaceC30151EAl A03;
    public EAK A04;
    public C43961wV A05;
    public BetterRecyclerView A06;
    public String A07;
    public ExecutorService A08;
    public C27591CyC A09;
    public final C0M4 A0B = new C271918d(this, 66203);
    public String A0A = "";

    /* JADX WARN: Removed duplicated region for block: B:34:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01(String str) {
        Boolean boolValueOf;
        String strName;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_armadillo_md_keys_mgmt");
        if (c62112rgA0A.isSampled()) {
            String str2 = this.A07;
            if (str2 != null) {
                User user = (User) AbstractC272018e.A05(66265);
                if (user != null) {
                    boolean z = user.A17.equals(str2);
                    boolValueOf = Boolean.valueOf(z);
                }
            } else {
                boolValueOf = null;
            }
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, str);
            c62112rgA0A.A7f("flow_id", this.A0A);
            c62112rgA0A.A5N("is_self", boolValueOf);
            ThreadKey threadKey = this.A02;
            if (threadKey == null) {
                strName = null;
            } else {
                strName = (threadKey.A1C() ? C2M9.A0D : C2M9.A0M).name();
            }
            c62112rgA0A.A7f("thread_type", strName);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A08 = (ExecutorService) C272118f.A01(16421);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A07 = bundle2.getString("user_id");
            ThreadKey threadKeyA0T = AbstractC22355AkG.A0T(this.mArguments);
            this.A02 = threadKeyA0T;
            AnonymousClass066.A00(threadKeyA0T);
            if (!this.A02.A15()) {
                throw AnonymousClass001.A0P("Trying to load IdentityKeysProvider for an invalid thread type!");
            }
            Integer num = C0RG.A00;
            for (EAK eak : AbstractC272018e.A0A(339)) {
                if (eak.AsB() == num) {
                    this.A04 = eak;
                }
            }
            throw C18O.A0W("Could not find IdentityKeysProvider for id ", "ADVANCED_CRYPTO");
        }
        FbUserSession fbUserSessionA05 = C18O.A0C().A05(this);
        this.A00 = fbUserSessionA05;
        this.A09 = (C27591CyC) C1C7.A04(fbUserSessionA05, 83011);
        this.A01 = (C1XH) C1C7.A04(this.A00, 67913);
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A03 = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-271664234);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e07b5, viewGroup, false);
        C0DX.A08(-146123022, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-489726781);
        super.onDestroyView();
        C27591CyC c27591CyC = this.A09;
        AbstractC93744aC.A0O(c27591CyC.A02).flowMarkPoint(c27591CyC.A00, "keys_list_close");
        C0DX.A08(1968845257, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1663440789);
        super.onResume();
        BetterRecyclerView betterRecyclerView = this.A06;
        if (betterRecyclerView != null) {
            betterRecyclerView.A0w(0);
        }
        C0DX.A08(843489059, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-648550272);
        super.onStart();
        C30299EHe c30299EHe = (C30299EHe) AbstractC165617oR.A0l(this, 66697);
        String str = this.A07;
        if (str != null) {
            UserKey userKeyA0a = C18N.A0a(str);
            User user = (User) AbstractC272018e.A05(66265);
            if (user == null || !user.A17.equals(userKeyA0a.f3830id)) {
                DGJ.A01(AbstractC35081fI.A00(this, C35101fK.A0A), c30299EHe.A00(userKeyA0a), this, 34);
            } else {
                InterfaceC30151EAl interfaceC30151EAl = this.A03;
                if (interfaceC30151EAl != null) {
                    interfaceC30151EAl.Cr9(2132034395);
                }
            }
        }
        this.A0A = C18O.A0e();
        AnonymousClass066.A00(this.A00);
        A01("armadillo_key_mgmt_keys_page_open");
        C0DX.A08(-1302090106, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-402531003);
        super.onStop();
        AnonymousClass066.A00(this.A00);
        A01("armadillo_key_mgmt_keys_page_close");
        C0DX.A08(-2123173766, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C18P.A11(view, (MigColorScheme) this.A0B.get());
        this.A05 = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b0a13);
        BetterRecyclerView betterRecyclerView = (BetterRecyclerView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0a15);
        this.A06 = betterRecyclerView;
        betterRecyclerView.A1G(new BetterLinearLayoutManager(getContext()));
        this.A06.A19(new C30468EOs());
        C27591CyC c27591CyC = this.A09;
        AbstractC93744aC.A0O(c27591CyC.A02).flowMarkPoint(c27591CyC.A00, "keys_list_impression");
        if (this.A02 == null || this.A07 == null) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (C18N.A1X(this.A01.A00, 36315726624729201L)) {
            arrayListA0t.add(this.A04.B0c(this.A00, this.A07, C18N.A1X(this.A01.A00, 36316727349423604L)));
        }
        arrayListA0t.add(this.A04.Ajp(this.A00, this.A02, this.A07));
        C1E6.A0E(new C28533DcN(this), C1E6.A00(arrayListA0t), this.A08);
    }
}
