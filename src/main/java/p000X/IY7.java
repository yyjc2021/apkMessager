package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.resources.p103ui.FbEditText;
import com.google.common.base.Preconditions;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class IY7 extends AbstractC37746Hwm implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "BankPickerFragment";
    public Filter A00;
    public C37274HmF A01;
    public PaymentsLoggingSessionData A02;
    public PaymentItemType A03;
    public ArrayList A04;
    public ArrayList A05;
    public ListView A06;
    public FbEditText A07;
    public final NMB A08 = (NMB) C272118f.A01(132002);

    @Override // p000X.C62082rd
    public Activity A1Q() {
        Activity activityA1Q = super.A1Q();
        Preconditions.checkNotNull(activityA1Q);
        return activityA1Q;
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        String strA00 = AbstractC44809L6o.A00(146);
        PaymentsLoggingSessionData paymentsLoggingSessionData = this.A02;
        if (paymentsLoggingSessionData == null) {
            return false;
        }
        this.A08.A04(PaymentsFlowStep.A1w, paymentsLoggingSessionData, strA00);
        return false;
    }

    @Override // androidx.fragment.app.Fragment, p000X.C0LR
    public Context getContext() {
        Context context = super.getContext();
        Preconditions.checkNotNull(context);
        return context;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1031366748);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e009f);
        C0DX.A08(1421416283, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        PaymentItemType paymentItemType;
        super.onViewCreated(view, bundle);
        PaymentsLoggingSessionData paymentsLoggingSessionData = this.A02;
        if (paymentsLoggingSessionData != null && (paymentItemType = this.A03) != null) {
            this.A08.A03(bundle, PaymentsFlowStep.A1w, paymentsLoggingSessionData, paymentItemType);
        }
        FbEditText fbEditText = (FbEditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b01fe);
        this.A07 = fbEditText;
        C42131JyC.A00(fbEditText, this, 3);
        this.A01 = new C37274HmF(getContext(), this);
        ListView listView = (ListView) AbstractC22352AkD.A07(this, android.R.id.list);
        this.A06 = listView;
        listView.setAdapter((ListAdapter) this.A01);
        ArrayList arrayList = this.A05;
        if (arrayList != null) {
            this.A01.addAll(arrayList);
        }
        this.A06.setOnItemClickListener(new C48844Nbv(this, 2));
    }
}
