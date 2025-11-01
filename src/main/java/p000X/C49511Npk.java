package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.auth.pin.model.DeletePaymentPinParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Npk */
/* loaded from: classes9.dex */
public final class C49511Npk implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "DeletePaymentPinMethod";
    public final NOr A00 = AbstractC44814L6t.A0W();

    public static final C49511Npk A00() {
        return new C49511Npk();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        DeletePaymentPinParams deletePaymentPinParams = (DeletePaymentPinParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair(deletePaymentPinParams.A02 ? "pin" : "password", deletePaymentPinParams.A01));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d", Long.valueOf(deletePaymentPinParams.A00));
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0F = strLocaleSafe;
        c864640tA0G.A0D = "delete_payment_pins";
        c864640tA0G.A0E = "DELETE";
        c864640tA0G.A0J = arrayListA0t;
        return AbstractC44811L6q.A0B(c864640tA0G);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44815L6u.A0b(c867842a);
    }
}
