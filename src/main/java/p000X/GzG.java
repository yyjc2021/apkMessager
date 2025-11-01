package p000X;

import android.os.Parcelable;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.proxygen.TraceFieldType;
import java.io.ByteArrayInputStream;

/* loaded from: classes7.dex */
public final class GzG implements C11G {
    public C34370GKg A00;
    public InterfaceC12750aj A01;

    @Override // p000X.C11G
    public void Bf2(boolean z, String str, Object obj) {
        C24750yX.A0G(obj, 0);
        InterfaceC36433HSo interfaceC36433HSoA00 = FhW.A00((FbTraceNode) obj);
        interfaceC36433HSoA00.put("success", z ? "true" : "false");
        if (str != null) {
            interfaceC36433HSoA00.put(TraceFieldType.ErrorCode, str);
        }
        Parcelable.Creator creator = FbTraceNode.CREATOR;
    }

    @Override // p000X.C11G
    public Object Bge(String str, byte[] bArr) {
        if (!C24750yX.A0W("/t_", C24750yX.A0Q(0, str, bArr) ? 1 : 0, str)) {
            return FbTraceNode.A03;
        }
        try {
            C5GC c5gcA00 = C5GC.A00(new C58952lF().B82(new C58972lH(new ByteArrayInputStream(bArr))));
            String str2 = c5gcA00.traceInfo;
            if (str2 == null || str2.length() != 22) {
                return FbTraceNode.A03;
            }
            FbTraceNode fbTraceNodeA02 = this.A00.A02(str2);
            InterfaceC36433HSo interfaceC36433HSoA00 = FhW.A00(fbTraceNodeA02);
            interfaceC36433HSoA00.put("op", "mqtt_publish_received");
            interfaceC36433HSoA00.put("service", "receiver_mqtt_client");
            interfaceC36433HSoA00.put("appfg", this.A01.get());
            Parcelable.Creator creator = FbTraceNode.CREATOR;
            FbTraceNode fbTraceNodeA00 = C34370GKg.A00(fbTraceNodeA02);
            String strA00 = fbTraceNodeA00.A00();
            C24750yX.A0C(strA00);
            int length = strA00.length();
            String str3 = c5gcA00.traceInfo;
            if (length != str3.length() && !strA00.equals(str3)) {
                return FbTraceNode.A03;
            }
            FhW.A00(fbTraceNodeA00);
            byte[] bArrA00 = ECI.A0e().A00(new C5GC(strA00));
            C24750yX.A0C(bArrA00);
            System.arraycopy(bArrA00, 0, bArr, 0, bArrA00.length);
            return fbTraceNodeA02;
        } catch (C79233mE e) {
            AbstractC19000nL.A04("MqttFbTraceLogger", "Failed to deserialize MQTT header in logPublishReceive", e);
            return FbTraceNode.A03;
        }
    }

    @Override // p000X.C11G
    public Object Bgf(String str, byte[] bArr) {
        if (!C24750yX.A0W("/t_", C24750yX.A0Q(0, str, bArr) ? 1 : 0, str)) {
            return FbTraceNode.A03;
        }
        try {
            C5GC c5gcA00 = C5GC.A00(new C58952lF().B82(new C58972lH(new ByteArrayInputStream(bArr))));
            String str2 = c5gcA00.traceInfo;
            if (str2 == null || str2.length() != 22) {
                return FbTraceNode.A03;
            }
            FbTraceNode fbTraceNodeA02 = this.A00.A02(str2);
            InterfaceC36433HSo interfaceC36433HSoA00 = FhW.A00(fbTraceNodeA02);
            interfaceC36433HSoA00.put("op", "mqtt_publish_send");
            interfaceC36433HSoA00.put("service", "sender_mqtt_client");
            Parcelable.Creator creator = FbTraceNode.CREATOR;
            FbTraceNode fbTraceNodeA00 = C34370GKg.A00(fbTraceNodeA02);
            String strA00 = fbTraceNodeA00.A00();
            C24750yX.A0C(strA00);
            if (strA00.length() != c5gcA00.traceInfo.length()) {
                return FbTraceNode.A03;
            }
            FhW.A00(fbTraceNodeA00).put("op", "proxygen_publish_send");
            byte[] bArrA00 = ECI.A0e().A00(new C5GC(strA00));
            C24750yX.A0C(bArrA00);
            System.arraycopy(bArrA00, 0, bArr, 0, bArrA00.length);
            return fbTraceNodeA02;
        } catch (C79233mE e) {
            AbstractC19000nL.A04("MqttFbTraceLogger", "Failed to deserialize MQTT header in logPublishSend", e);
            return FbTraceNode.A03;
        }
    }

    @Override // p000X.C11G
    public void Bh6(boolean z, String str, Object obj) {
        C24750yX.A0G(obj, 0);
        InterfaceC36433HSo interfaceC36433HSoA00 = FhW.A00((FbTraceNode) obj);
        interfaceC36433HSoA00.put("success", z ? "true" : "false");
        if (str != null) {
            interfaceC36433HSoA00.put(TraceFieldType.ErrorCode, str);
        }
        Parcelable.Creator creator = FbTraceNode.CREATOR;
    }
}
