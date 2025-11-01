package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.payments.invoice.creation.p087v2.model.InvoiceData;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;

/* loaded from: classes8.dex */
public final class KF6 implements InterfaceC44318Kud {
    public final Context A00 = FbInjector.A00();

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    @Override // p000X.InterfaceC44318Kud
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BTy(JB6 jb6, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        int i;
        C24750yX.A0G(p2pPaymentData, 3);
        if (jb6 instanceof C37355Hod) {
            K27 k27 = (K27) ((C37355Hod) jb6).A0B;
            k27.D1h(AbstractC36437HSs.A0U(k27.A09.getContext(), C01892.fb_abc_ic_clear_mtrl_alpha));
        } else {
            K27 k272 = (K27) ((C37354Hoc) jb6).A02;
            k272.D1h(AbstractC36437HSs.A0U(k272.A09.getContext(), C01892.fb_abc_ic_clear_mtrl_alpha));
        }
        InvoiceData invoiceData = p2pPaymentData.A02;
        if (invoiceData != null) {
            i = C24750yX.areEqual(invoiceData.A08, "PAYMENT_REQUEST") ? 2132030271 : 2132030272;
        }
        jb6.A04(i);
    }
}
