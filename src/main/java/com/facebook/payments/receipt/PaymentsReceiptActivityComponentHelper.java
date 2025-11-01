package com.facebook.payments.receipt;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.receipt.model.ReceiptCommonParams;
import com.facebook.payments.receipt.model.ReceiptComponentControllerParams;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashSet;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C2N6;
import p000X.C4T5;
import p000X.InterfaceC76673fl;
import p000X.MG5;
import p000X.SY0;

/* loaded from: classes9.dex */
public final class PaymentsReceiptActivityComponentHelper extends C4T5 {
    public Context A00;
    public ViewerContext A01;
    public InterfaceC76673fl A02;

    @Override // p000X.C4T5
    public Intent A00(Context context, Intent intent) throws UnsupportedEncodingException {
        Context context2 = this.A00;
        ViewerContext viewerContext = this.A01;
        Bundle extras = intent.getExtras();
        SY0 sy0A00 = SY0.A00(extras.getString("product_type"));
        String string = extras.getString("title");
        if (string != null) {
            try {
                string = URLDecoder.decode(string, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C2N6.A07(sy0A00, "paymentModulesClient");
        String string2 = extras.getString("product_id");
        C2N6.A07(string2, "productId");
        int iOrdinal = sy0A00.ordinal();
        return PaymentsReceiptActivity.A1A(context2, viewerContext, new ReceiptCommonParams(PaymentsDecoratorParams.A01(), new ReceiptComponentControllerParams(sy0A00, iOrdinal != 2 ? iOrdinal != 11 ? MG5.SIMPLE : MG5.MFS_CASHOUT : MG5.P2P, string2, AbstractC93764aE.A0e("receiptStyle", hashSetA0x, hashSetA0x)), string != null ? string : null));
    }
}
