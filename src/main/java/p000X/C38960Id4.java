package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.resources.p103ui.FbTextView;
import java.math.BigDecimal;

/* renamed from: X.Id4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38960Id4 extends N3y {
    public Context A00;
    public View A01;
    public P2pPaymentData A02;
    public FbTextView A03;
    public final C1D3 A04 = AbstractC36440HSv.A0J();

    private void A00() {
        if (this.A01 == null || this.A03 == null) {
            return;
        }
        int size = this.A02.A06.size();
        View view = this.A01;
        if (size == 1) {
            view.setVisibility(8);
            return;
        }
        view.setVisibility(0);
        FbTextView fbTextView = this.A03;
        Context context = this.A00;
        P2pPaymentData p2pPaymentData = this.A02;
        CurrencyAmount currencyAmountA00 = p2pPaymentData.A00();
        AbstractC36438HSt.A13(context, fbTextView, new CurrencyAmount(currencyAmountA00.A00, currencyAmountA00.A01.multiply(new BigDecimal(p2pPaymentData.A06.size()))).A03(C0RG.A0C, this.A04.A04()), 2132023407);
    }

    @Override // p000X.N3y
    public View A0D(Context context, ViewGroup viewGroup) {
        return this.A01;
    }

    @Override // p000X.N3y
    public Integer A0F() {
        return C0RG.A01;
    }

    @Override // p000X.N3y
    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        super.A00 = true;
        this.A00 = context;
        this.A02 = p2pPaymentData;
        View viewA0C = ECF.A0C(LayoutInflater.from(context), null, C01932._name_removed__res_0x7f1e05d4);
        this.A01 = viewA0C;
        this.A03 = (FbTextView) AbstractC07540Bh.A02(viewA0C, R.id._name_removed__res_0x7f0b1773);
        AbstractC36435HSq.A0l(this.A01, R.id._name_removed__res_0x7f0b1103).setText(AbstractC10760Rg.A0Z(context.getString(2132023403), " \u00b7 "));
        A00();
    }

    @Override // p000X.N3y
    public void A0H(P2pPaymentData p2pPaymentData) {
        this.A02 = p2pPaymentData;
        A00();
    }
}
