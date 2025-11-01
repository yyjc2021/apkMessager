package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NMB {
    public C46867MTr A00;
    public final C35291fi A01;
    public final InterfaceC17960lN A02;
    public final C47803MoW A03 = (C47803MoW) C272118f.A01(132000);

    public NMB() {
        InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
        C35291fi c35291fiA0C = AbstractC44814L6t.A0C();
        this.A02 = interfaceC17960lNA09;
        this.A01 = c35291fiA0C;
    }

    private void A00(PaymentsFlowStep paymentsFlowStep, String str, Throwable th) {
        C47803MoW c47803MoW = this.A03;
        C46867MTr c46867MTr = this.A00;
        PaymentsLoggingSessionData paymentsLoggingSessionData = c46867MTr.A00;
        String str2 = paymentsLoggingSessionData.paymentsFlowName.mValue;
        String str3 = paymentsLoggingSessionData.sessionId;
        String str4 = paymentsLoggingSessionData.source;
        String str5 = paymentsLoggingSessionData.externalSessionId;
        Map map = c46867MTr.A02;
        Map map2 = c46867MTr.A03;
        map2.putAll(paymentsLoggingSessionData.loggingExtraData);
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        Iterator itA12 = AnonymousClass001.A12(map2);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c2l6A0v.A0r(AnonymousClass001.A0j(entryA13), entryA13.getValue().toString());
        }
        String string = c2l6A0v.toString();
        HashMap map3 = new HashMap(map);
        map3.put("session_id", str3);
        map3.put(Property.SYMBOL_Z_ORDER_SOURCE, str4);
        map3.put("external_session_id", str5);
        map3.put("flow_name", str2);
        map3.put("flow_step", paymentsFlowStep.mValue);
        AbstractC47316Mg4.A00(th, map3);
        if (!TextUtils.isEmpty(string)) {
            map3.put("paymod_extra_data", string);
        }
        ((O1L) c47803MoW.A00.get()).Beu(str, map3);
    }

    private void A01(PaymentsLoggingSessionData paymentsLoggingSessionData) {
        if (this.A00 == null || (!r0.A00.sessionId.equals(paymentsLoggingSessionData.sessionId))) {
            C46867MTr c46867MTr = new C46867MTr();
            c46867MTr.A00 = paymentsLoggingSessionData;
            c46867MTr.A01 = AnonymousClass001.A0w();
            c46867MTr.A02 = AnonymousClass001.A0w();
            c46867MTr.A03 = new Hashtable();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A00 = c46867MTr;
        }
    }

    public void A02(Bundle bundle, PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType) {
        A01(paymentsLoggingSessionData);
        C46867MTr c46867MTr = this.A00;
        String str = paymentItemType.mValue;
        Map map = c46867MTr.A02;
        if (bundle != null) {
            map.put("product", str);
        } else {
            map.put("product", str);
            A00(paymentsFlowStep, "payflows_display", null);
        }
    }

    public void A03(Bundle bundle, PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType) {
        A01(paymentsLoggingSessionData);
        C46867MTr c46867MTr = this.A00;
        String str = paymentItemType.mValue;
        Map map = c46867MTr.A02;
        if (bundle != null) {
            map.put("product", str);
        } else {
            map.put("product", str);
            A00(paymentsFlowStep, "payflows_init", null);
        }
    }

    public void A04(PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData, String str) {
        Preconditions.checkArgument(!"payflows_init".equals(str), "Use logInitEvent(...) for INIT event");
        Preconditions.checkArgument(!"payflows_display".equals(str), "Use logDisplayEvent(...) for DISPLAY event");
        A01(paymentsLoggingSessionData);
        A00(paymentsFlowStep, str, null);
    }

    public void A05(PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData, Throwable th) {
        A01(paymentsLoggingSessionData);
        A00(paymentsFlowStep, "payflows_fail", th);
    }

    public void A06(PaymentsLoggingSessionData paymentsLoggingSessionData, Object obj, String str) {
        A01(paymentsLoggingSessionData);
        this.A00.A02.put(str, obj);
    }

    public void A07(PaymentsLoggingSessionData paymentsLoggingSessionData, Object obj, String str) {
        A01(paymentsLoggingSessionData);
        C46867MTr c46867MTr = this.A00;
        if (obj != null) {
            c46867MTr.A03.put(str, obj);
        }
    }
}
