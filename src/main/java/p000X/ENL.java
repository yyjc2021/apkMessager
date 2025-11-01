package p000X;

import android.os.Parcelable;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.proxygen.TraceFieldType;
import java.io.IOException;
import java.util.zip.DataFormatException;

/* loaded from: classes7.dex */
public final class ENL {
    public static final byte[] A04 = AbstractC93744aC.A1Z("B.", AnonymousClass062.A05);
    public final C273418w A00 = C273518x.A00(100291);
    public final C273418w A01 = C273518x.A00(98421);
    public final C273418w A03 = C273518x.A00(67805);
    public final C273418w A02 = C273318u.A00(67575);

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.1kx, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.1kx] */
    public final AbstractC38141kx A00(AbstractC38141kx abstractC38141kx, Long l, String str) {
        ?? A0F = 0;
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("payload"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "PushNotifID", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "message_type_id", null);
        if (strA0J == null) {
            if (l != null) {
                ((C5v7) C273418w.A0D(this.A02)).A09(C0RG.A02, l.longValue());
            }
            AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) C273418w.A0D(this.A03);
            AbstractC22375Akb.A01(abstractC22375Akb, new ENP(abstractC22375Akb, "push_missing_payload", strA0q, strA0q2));
            C78343kV.A03.A06("RtcSignalingPushPayloadUtils", AnonymousClass001.A0Z(abstractC38141kx, "Error reading gcm multiway message missing payload ", AnonymousClass001.A0k()), new Object[0]);
            if (str != null) {
                A01(str, "push_missing_payload");
            }
            return null;
        }
        try {
            A0F = ((C47P) C273418w.A0D(this.A01)).A0F(strA0J);
            return A0F;
        } catch (IOException e) {
            if (l != null) {
                ((C5v7) C273418w.A0D(this.A02)).A0A(C0RG.A1G, e.getMessage(), l.longValue());
            }
            AbstractC22375Akb abstractC22375Akb2 = (AbstractC22375Akb) C273418w.A0D(this.A03);
            AbstractC22375Akb.A01(abstractC22375Akb2, new ENP(abstractC22375Akb2, "push_reading_payload", A0F, A0F));
            C78343kV.A03.A02("RtcSignalingPushPayloadUtils", "Error reading gcm multiway message", e, new Object[0]);
            A01(str, "push_missing_multiway_payload");
            return A0F;
        }
    }

    public final void A01(String str, String str2) {
        if (str == null || str.length() == 0) {
            return;
        }
        C0M4 c0m4 = this.A00.A00;
        FbTraceNode fbTraceNodeA02 = ((C34370GKg) c0m4.get()).A02(str);
        C24750yX.A0C(fbTraceNodeA02);
        InterfaceC36433HSo interfaceC36433HSoA00 = FhW.A00(fbTraceNodeA02);
        interfaceC36433HSoA00.put("op", "webrtc_application_receive");
        interfaceC36433HSoA00.put("service", "receiver_webrtc_application_layer");
        interfaceC36433HSoA00.put("from_notification", "true");
        c0m4.get();
        Parcelable.Creator creator = FbTraceNode.CREATOR;
        interfaceC36433HSoA00.put(TraceFieldType.ErrorCode, str2);
        interfaceC36433HSoA00.put("success", "false");
        c0m4.get();
    }

    public final byte[] A02(AbstractC38141kx abstractC38141kx, String str) {
        AbstractC22375Akb abstractC22375Akb;
        String str2;
        try {
            AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("y");
            if (abstractC38141kxA0G != null) {
                String strA0K = abstractC38141kxA0G.A0K();
                if (strA0K == null) {
                    throw AnonymousClass001.A0O();
                }
                byte[] bArrA00 = AbstractC44921LCo.A00(strA0K);
                if (bArrA00 != null) {
                    return AbstractC12580aL.A01(bArrA00, 0, bArrA00.length);
                }
            } else {
                AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G("z");
                if (abstractC38141kxA0G2 != null) {
                    byte[] bArrA0g = abstractC38141kxA0G2.A0g();
                    if (bArrA0g != null) {
                        return AbstractC12580aL.A01(bArrA0g, 0, bArrA0g.length);
                    }
                } else {
                    AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kx.A0G("binaryPayload");
                    if (abstractC38141kxA0G3 != null) {
                        return abstractC38141kxA0G3.A0g();
                    }
                }
            }
            return null;
        } catch (IOException e) {
            C78343kV.A03.A02("RtcSignalingPushPayloadUtils", AnonymousClass001.A0Z(abstractC38141kx, "Error reading multiway gcm thrift payload ", AnonymousClass001.A0k()), e, new Object[0]);
            A01(str, "push_missing_payload");
            abstractC22375Akb = (AbstractC22375Akb) C273418w.A0D(this.A03);
            str2 = "push_missing_payload_json";
            AbstractC22375Akb.A01(abstractC22375Akb, new ENP(abstractC22375Akb, str2, null, null));
            return null;
        } catch (DataFormatException e2) {
            C78343kV.A03.A02("RtcSignalingPushPayloadUtils", "Error decompressing multiway gcm thrift payload", e2, new Object[0]);
            A01(str, "push_missing_compressed_payload");
            abstractC22375Akb = (AbstractC22375Akb) C273418w.A0D(this.A03);
            str2 = "push_decompress_payload";
            AbstractC22375Akb.A01(abstractC22375Akb, new ENP(abstractC22375Akb, str2, null, null));
            return null;
        }
    }
}
