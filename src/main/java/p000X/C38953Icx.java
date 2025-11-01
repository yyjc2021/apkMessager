package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Icx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38953Icx extends N3y {
    public SettableFuture A00;
    public Context A01;
    public CurrencyAmount A02;
    public P2pPaymentData A03;
    public N1Y A04;
    public final C0M4 A05 = C271818c.A00(16469);

    @Override // p000X.N3y
    public ListenableFuture A09(FbUserSession fbUserSession, String str) {
        CurrencyAmount currencyAmount = this.A02;
        if (currencyAmount != null) {
            CurrencyAmount currencyAmountA00 = this.A03.A00();
            if (currencyAmountA00.A00.equals(currencyAmount.A00) && !"REQUEST".equals(str) && currencyAmountA00.compareTo(currencyAmount) < 0) {
                this.A00 = C18N.A0f();
                C37893Hzj c37893Hzj = new C37893Hzj(this.A01);
                c37893Hzj.A03(2132030153);
                c37893Hzj.A0A(C18O.A0f(this.A01, this.A02.A03(C0RG.A00, ((C1D3) this.A05.get()).A04()), 2132030152));
                c37893Hzj.A0C(false);
                c37893Hzj.A0D(DialogInterfaceOnClickListenerC42096JvP.A00(this, 26), 2132021612);
                c37893Hzj.A00().show();
                return this.A00;
            }
        }
        return new C1FJ(MG4.SUCCESS);
    }

    @Override // p000X.N3y
    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        super.A00 = true;
        this.A01 = context;
        this.A03 = p2pPaymentData;
        this.A04 = n1y;
        this.A02 = p2pPaymentConfig.A04;
        if (bundle == null || !bundle.containsKey("extra_amount")) {
            return;
        }
        this.A02 = (CurrencyAmount) bundle.getParcelable("extra_amount");
    }

    @Override // p000X.N3y
    public void A0H(P2pPaymentData p2pPaymentData) {
        this.A03 = p2pPaymentData;
    }
}
