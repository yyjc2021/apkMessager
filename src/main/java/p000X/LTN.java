package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.receipt.components.ReceiptListView;
import com.facebook.payments.receipt.model.ReceiptCommonParams;
import com.facebook.payments.receipt.model.ReceiptComponentControllerParams;
import java.util.LinkedHashMap;

/* loaded from: classes9.dex */
public final class LTN extends C62082rd implements CallerContextable {
    public static final CallerContext A09 = CallerContext.A06(LTN.class);
    public static final String __redex_internal_original_name = "PaymentsReceiptFragment";
    public FbUserSession A00;
    public ReceiptListView A01;
    public ReceiptCommonParams A02;
    public Context A03;
    public PaymentsLoggingSessionData A04;
    public final C0M4 A06 = C271918d.A00(68409);
    public final C0M4 A05 = AbstractC44814L6t.A0J(this);
    public final C0M4 A07 = AbstractC44814L6t.A0H();
    public final C4GZ A08 = new C49627Nrn(this, 3);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = ECJ.A09(this);
        this.A03 = AbstractC44815L6u.A09(this);
        C272118f.A01(131141);
        this.A02 = (ReceiptCommonParams) requireArguments().getParcelable("extra_receipt_params");
        this.A04 = (PaymentsLoggingSessionData) requireArguments().getParcelable("extra_logging_data");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2033467022);
        View viewA0C = ECF.A0C(layoutInflater.cloneInContext(this.A03), viewGroup, C01932._name_removed__res_0x7f1e0626);
        C0DX.A08(-1786842413, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        PaymentsLoggingSessionData paymentsLoggingSessionData;
        super.onViewCreated(view, bundle);
        LithoView lithoViewA0J = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b10f0);
        lithoViewA0J.setVisibility(0);
        C41681s6 c41681s6 = lithoViewA0J.A0A;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2c(false);
        c93934aXA05.A2T(ECF.A0v(this.A05));
        c93934aXA05.A2S(2132031440);
        c93934aXA05.A2P();
        c93934aXA05.A2a(false);
        LFS.A00(c93934aXA05, this, 14);
        ECI.A1N(c93934aXA05.A2N(), c41681s6, lithoViewA0J);
        LTE lte = (LTE) this.mFragmentManager.A0a("receipt_component_fragment_tag");
        if (lte == null) {
            ReceiptComponentControllerParams receiptComponentControllerParams = this.A02.A01;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("extra_controller_params", receiptComponentControllerParams);
            lte = new LTE();
            lte.setArguments(bundleA0G);
            AbstractC44812L6r.A1N(lte, this.mFragmentManager, "receipt_component_fragment_tag");
        }
        lte.A00 = new C47819Mom(this);
        ReceiptListView receiptListView = (ReceiptListView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b12ab);
        this.A01 = receiptListView;
        receiptListView.A02 = lte;
        lte.A01 = receiptListView;
        ((C40461pg) C272118f.A01(65982)).A01(this, this.A08);
        if (bundle == null && (paymentsLoggingSessionData = this.A04) != null && this.A02.A01.A01() == MG5.SUBSCRIPTION) {
            LinkedHashMap linkedHashMapA04 = AbstractC104534v3.A04(AbstractC47315Mg3.A00(paymentsLoggingSessionData));
            linkedHashMapA04.put("id", C18O.A0c(this.A02.A01.A05));
            C95914eP.A07().A00().Beu("client_load_recurringreceipt_success", linkedHashMapA04);
        }
    }
}
