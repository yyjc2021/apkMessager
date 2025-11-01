package p000X;

import com.facebook.common.netchecker.NetChecker;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.3LX */
/* loaded from: classes2.dex */
public final class C3LX {
    public final C273418w A03 = C273518x.A00(131160);
    public final C02S A02 = (C02S) C272118f.A01(131140);
    public final NetChecker A01 = (NetChecker) C272118f.A01(69482);
    public final C82863sq A04 = (C82863sq) C272118f.A01(32871);
    public final C82873sr A00 = (C82873sr) C272118f.A01(32872);

    public static final String A00(C3LX c3lx) {
        return String.valueOf(C273418w.A00(c3lx.A03));
    }

    public final void A01(CreateCustomizableGroupParams createCustomizableGroupParams, C0C8 c0c8, C0C8 c0c82, Integer num, int i, long j, boolean z) {
        String string;
        String string2;
        C24750yX.A0G(num, 6);
        String strValueOf = String.valueOf(createCustomizableGroupParams.A00);
        String strValueOf2 = String.valueOf(j);
        String str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        if (c0c8 == null || (string = c0c8.toString()) == null) {
            string = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        if (c0c82 != null && (string2 = c0c82.toString()) != null) {
            str = string2;
        }
        this.A00.A08("create_group_request", "success", C82863sq.A00("offline_threading_id", strValueOf, "send_time_delta", strValueOf2, "initial_mqtt_connection_state", string, "current_mqtt_connection_state", str, "current_time", A00(this), "network_connected", String.valueOf(z), "mqtt_attempt_number", String.valueOf(i), "network_channel", C3DY.A00(num)));
    }

    public final void A02(CreateCustomizableGroupParams createCustomizableGroupParams, C0C8 c0c8, C0C8 c0c82, String str, int i, int i2, long j, boolean z, boolean z2) {
        String string;
        String string2;
        C24750yX.A0G(createCustomizableGroupParams, 0);
        String strValueOf = String.valueOf(createCustomizableGroupParams.A00);
        String strValueOf2 = String.valueOf(j);
        String strValueOf3 = String.valueOf(i);
        String str2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        if (c0c8 == null || (string = c0c8.toString()) == null) {
            string = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        if (c0c82 != null && (string2 = c0c82.toString()) != null) {
            str2 = string2;
        }
        String strA00 = A00(this);
        String strValueOf4 = String.valueOf(z2);
        String strValueOf5 = String.valueOf(i2);
        String strA002 = AbstractC50862Ofx.A00(247);
        String strValueOf6 = String.valueOf(!z);
        String strA003 = C3DY.A00(C0RG.A00);
        NetChecker netChecker = this.A01;
        this.A00.A06("create_group_request", "failed", null, null, null, C82863sq.A00("offline_threading_id", strValueOf, "send_time_delta", strValueOf2, "error_message", str, "error_number", strValueOf3, "initial_mqtt_connection_state", string, "current_mqtt_connection_state", str2, "current_time", strA00, "network_connected", strValueOf4, "mqtt_attempt_number", strValueOf5, strA002, strValueOf6, "network_channel", strA003, "netcheck_state", String.valueOf(netChecker.A0C), "last_netcheck_time", String.valueOf(netChecker.A0B)));
    }

    public final void A03(CreateCustomizableGroupParams createCustomizableGroupParams, Integer num, boolean z) {
        C18P.A1J(createCustomizableGroupParams, num);
        this.A00.A0C("create_group_attempt", C82863sq.A00("offline_threading_id", String.valueOf(createCustomizableGroupParams.A00), "current_time", A00(this), "network_connected", String.valueOf(z), "network_channel", C3DY.A00(num)));
    }
}
