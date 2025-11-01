package p000X;

import android.text.TextUtils;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;

/* renamed from: X.JXb */
/* loaded from: classes8.dex */
public final class C40898JXb {
    public final C35291fi A00 = (C35291fi) C272118f.A01(65723);

    public void A00(Integer num, String str) {
        String str2;
        Preconditions.checkNotNull(str);
        C37653HuS c37653HuSA00 = C37653HuS.A00(this.A00);
        C2R7 c2r7 = new C2R7("did_tap_commerce_bubble");
        c2r7.A0E("pigeon_reserved_keyword_module", "messenger_commerce");
        c2r7.A0E("bubble_type", "retail_receipt");
        C24750yX.A0G(num, 0);
        if (num == C0RG.A01 || num == C0RG.A0C) {
            str2 = "receipt_id";
        } else if (num == C0RG.A0N || num == C0RG.A1O) {
            str2 = "shipment_id";
        } else {
            if (!AbstractC41091Jc0.A01(num)) {
                Preconditions.checkState(false, "Unsupported bubble type");
                throw C0RU.createAndThrow();
            }
            str2 = "shipment_tracking_id";
        }
        c2r7.A0E(str2, str);
        c37653HuSA00.A03(c2r7);
    }

    public void A01(Integer num, String str, long j, boolean z) {
        String str2;
        C37653HuS c37653HuSA00 = C37653HuS.A00(this.A00);
        C2R7 c2r7 = new C2R7(z ? "network_request_success" : "network_error");
        c2r7.A0E("pigeon_reserved_keyword_module", "messenger_commerce");
        switch (num.intValue()) {
            case 0:
                str2 = "receipt";
                break;
            case 1:
                str2 = "receipt_item";
                break;
            case 2:
                str2 = "shipment";
                break;
            default:
                str2 = "order_history";
                break;
        }
        c2r7.A0E("network_request_type", str2);
        c2r7.A0D("network_time", j);
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        c2r7.A0E(TraceFieldType.ErrorCode, str);
        c37653HuSA00.A03(c2r7);
    }
}
