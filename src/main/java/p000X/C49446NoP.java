package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageParams;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageResult;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.NoP */
/* loaded from: classes9.dex */
public final class C49446NoP implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SendPaymentMessageMethod";
    public Context A00;
    public C30851Pw A01;
    public InterfaceC76673fl A02;
    public C6UO A03;
    public NF1 A04;
    public C47P A05;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) throws JSONException {
        C864640t c864640tA0G;
        SendPaymentMessageParams sendPaymentMessageParams = (SendPaymentMessageParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String str = sendPaymentMessageParams.A0C;
        arrayListA0t.add(new BasicNameValuePair("offline_threading_id", str));
        CurrencyAmount currencyAmount = sendPaymentMessageParams.A00;
        arrayListA0t.add(new BasicNameValuePair("amount", currencyAmount.A01.toString()));
        arrayListA0t.add(new BasicNameValuePair("currency", currencyAmount.A00));
        String str2 = sendPaymentMessageParams.A0J;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair("sender_credential", str2));
        }
        String str3 = sendPaymentMessageParams.A0B;
        if (str3 != null) {
            arrayListA0t.add(new BasicNameValuePair("memo_text", str3));
        }
        String str4 = sendPaymentMessageParams.A0D;
        if (str4 != null) {
            arrayListA0t.add(new BasicNameValuePair("fbpay_pin", str4));
        }
        String str5 = sendPaymentMessageParams.A0G;
        if (str5 != null) {
            arrayListA0t.add(new BasicNameValuePair("reauth_token", str5));
        }
        String str6 = sendPaymentMessageParams.A07;
        if (str6 != null) {
            arrayListA0t.add(new BasicNameValuePair("touchid_nonce", str6));
            arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(this.A01)));
        }
        String str7 = sendPaymentMessageParams.A04;
        if (str7 != null) {
            arrayListA0t.add(new BasicNameValuePair("client_auth_token", str7));
            arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(this.A01)));
            arrayListA0t.add(new BasicNameValuePair("app_id", this.A00.getPackageName()));
        }
        String str8 = sendPaymentMessageParams.A0F;
        if (!TextUtils.isEmpty(str8)) {
            arrayListA0t.add(new BasicNameValuePair("platform_trust_token", str8));
        }
        String str9 = sendPaymentMessageParams.A0M;
        if (str9 != null) {
            arrayListA0t.add(new BasicNameValuePair("theme_id", str9));
        }
        String str10 = sendPaymentMessageParams.A0N;
        if (str10 != null) {
            arrayListA0t.add(new BasicNameValuePair("theme_name", str10));
        }
        String str11 = sendPaymentMessageParams.A09;
        if (str11 != null) {
            arrayListA0t.add(new BasicNameValuePair("gift_type", str11));
        }
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair(ECE.A00(13), StringFormatUtil.formatStrLocaleSafe("%s_%s", str, "messenger_payments")));
        }
        String str12 = sendPaymentMessageParams.A0A;
        if (str12 != null) {
            arrayListA0t.add(new BasicNameValuePair("group_thread_id", str12));
        }
        String str13 = sendPaymentMessageParams.A0E;
        if (str13 != null) {
            arrayListA0t.add(new BasicNameValuePair("platform_context_id", str13));
        }
        String str14 = sendPaymentMessageParams.A0K;
        if (str14 != null) {
            arrayListA0t.add(new BasicNameValuePair("shipping_address_id", str14));
        }
        String str15 = sendPaymentMessageParams.A0L;
        if (str15 != null) {
            arrayListA0t.add(new BasicNameValuePair("shipping_option_id", str15));
        }
        String str16 = sendPaymentMessageParams.A0I;
        if (str16 != null) {
            arrayListA0t.add(new BasicNameValuePair(TraceFieldType.RequestID, str16));
        }
        String str17 = sendPaymentMessageParams.A06;
        if (str17 != null) {
            arrayListA0t.add(new BasicNameValuePair("csc", str17));
        }
        String str18 = sendPaymentMessageParams.A08;
        if (str18 != null) {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            JSONObject jSONObjectA0r = AbstractC44811L6q.A0r(str18, "funding_option_id", jSONObjectA15);
            JSONObject jSONObjectA0r2 = AbstractC44811L6q.A0r(jSONObjectA15, "paypal_options", jSONObjectA0r);
            jSONObjectA0r2.put("payment_options", jSONObjectA0r);
            arrayListA0t.add(new BasicNameValuePair(AbstractC36434HSp.A00(299), jSONObjectA0r2.toString()));
        }
        String str19 = sendPaymentMessageParams.A05;
        if (str19 != null) {
            arrayListA0t.add(new BasicNameValuePair("completed_auth_challenges", str19));
        }
        C7BY c7by = this.A03.A00;
        if (c7by != null) {
            String str20 = c7by.A04;
            if (str20 != null) {
                arrayListA0t.add(new BasicNameValuePair("session_id", str20));
            }
            String str21 = c7by.A02;
            if (str21 != null) {
                arrayListA0t.add(new BasicNameValuePair("entry_point", str21));
            }
        }
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        if (!TextUtils.isEmpty(str8) || (str17 == null && str4 == null)) {
            c864640tA0G = AbstractC44810L6p.A0G();
            String str22 = sendPaymentMessageParams.A0H;
            Preconditions.checkNotNull(str22);
            c864640tA0G.A0F = StringFormatUtil.formatStrLocaleSafe("/%d/%s", C18O.A0c(str22), "messenger_payments");
        } else {
            String str23 = sendPaymentMessageParams.A0H;
            Preconditions.checkNotNull(str23);
            Object[] objArr = {C18O.A0c(str23), "messenger_payments"};
            c864640tA0G = AbstractC44810L6p.A0G();
            c864640tA0G.A0F = StringFormatUtil.formatStrLocaleSafe(AbstractC10760Rg.A0Z("ajax/payment/token_proxy.php?tpe=", "/%d/%s"), objArr);
            c864640tA0G.A0P = true;
        }
        ECF.A1P(c864640tA0G, "messenger_payments");
        c864640tA0G.A0J = arrayListA0t;
        c864640tA0G.A06 = C0RG.A01;
        MediaResource mediaResource = sendPaymentMessageParams.A03;
        if (mediaResource != null) {
            c864640tA0G.A0I = ImmutableList.m411of((Object) new C864240o(this.A04.A01(mediaResource), "memo_images"));
        }
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        C47P c47p = this.A05;
        return c47p.A0L(new C4Qu(null, abstractC38141kxA0h), c47p._typeFactory.A0A(SendPaymentMessageResult.class));
    }
}
