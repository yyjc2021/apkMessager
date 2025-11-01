package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.facebook.payments.shipping.model.ShippingParams;
import com.facebook.payments.shipping.model.ShippingStyle;
import com.facebook.widget.titlebar.TitleBarButtonSpec;

/* renamed from: X.NDi */
/* loaded from: classes9.dex */
public final class C48632NDi {
    public C47821Moo A00;
    public ShippingParams A01;
    public PaymentsTitleBarViewStub A02;
    public InterfaceC50571OZg A03;
    public final JUQ A04;
    public final Context A05 = FbInjector.A00();

    public C48632NDi() {
        TitleBarButtonSpec titleBarButtonSpec = TitleBarButtonSpec.A0Q;
        JUQ juq = new JUQ();
        juq.A08 = false;
        this.A04 = juq;
    }

    public static void A00(C48632NDi c48632NDi) {
        if (((ShippingCommonParams) c48632NDi.A01).shippingStyle != ShippingStyle.SIMPLE_V2) {
            JUQ juq = c48632NDi.A04;
            juq.A07 = c48632NDi.A05.getResources().getString(2132033106);
            InterfaceC50571OZg.A01(c48632NDi.A03, juq);
            InterfaceC50571OZg.A02(c48632NDi.A03, c48632NDi, 5);
        }
    }
}
