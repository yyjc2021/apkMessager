package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.p2p.service.model.transactions.SendCampaignPaymentMessageParams;
import com.facebook.payments.p2p.service.model.transactions.SendCampaignPaymentMessageResult;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.NoH */
/* loaded from: classes9.dex */
public final class C49438NoH implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SendCampaignPaymentMessageMethod";
    public InterfaceC12750aj A00;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        SendCampaignPaymentMessageParams sendCampaignPaymentMessageParams = (SendCampaignPaymentMessageParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("receiver_ids", AbstractC10760Rg.A0k("[", AbstractC29281Ij.A06(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, sendCampaignPaymentMessageParams.A00), "]")));
        arrayListA0t.add(new BasicNameValuePair("campaign_name", sendCampaignPaymentMessageParams.A01));
        arrayListA0t.add(new BasicNameValuePair("external_request_id", sendCampaignPaymentMessageParams.A02));
        String str = sendCampaignPaymentMessageParams.A03;
        if (!AbstractC29281Ij.A0A(str)) {
            arrayListA0t.add(new BasicNameValuePair("message", str));
        }
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        InterfaceC12750aj interfaceC12750aj = this.A00;
        if (interfaceC12750aj.get() == null) {
            throw AnonymousClass001.A0P("null ViewerContextUser found sending payments via campaign flow.");
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "p2p_campaign_transfers");
        ECH.A1H(c864640tA0G, StringFormatUtil.formatStrLocaleSafe("/%s/%s", AbstractC44811L6q.A0k(interfaceC12750aj), "p2p_campaign_transfers"), arrayListA0t);
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        EnumC56012eo enumC56012eoA0I = abstractC38141kxA0h.A0I();
        if (enumC56012eoA0I != EnumC56012eo.ARRAY) {
            throw AbstractC44812L6r.A0z(enumC56012eoA0I, "Invalid response type %s received from server");
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = abstractC38141kxA0h.iterator();
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kxA0V = AbstractC44810L6p.A0V(it);
            if (abstractC38141kxA0V.A0G("id") == null) {
                throw AnonymousClass001.A0L("Invalid response received from server - 'id' not found.");
            }
            builderA0x.add((Object) ECG.A11(abstractC38141kxA0V, "id"));
        }
        ImmutableList immutableListBuild = builderA0x.build();
        SendCampaignPaymentMessageResult sendCampaignPaymentMessageResult = new SendCampaignPaymentMessageResult();
        sendCampaignPaymentMessageResult.A00 = immutableListBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sendCampaignPaymentMessageResult;
    }
}
