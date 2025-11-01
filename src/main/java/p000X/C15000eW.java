package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0eW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15000eW implements InterfaceC14870eJ {
    public boolean A00 = true;

    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) throws JSONException {
        C0Ix c0Ix = (C0Ix) abstractC14600ds;
        long j = c0Ix.coarseTimeMs;
        if (j != 0) {
            interfaceC14920eO.A53("coarse_time_ms", j);
        }
        long j2 = c0Ix.mediumTimeMs;
        if (j2 != 0) {
            interfaceC14920eO.A53("medium_time_ms", j2);
        }
        long j3 = c0Ix.fineTimeMs;
        if (j3 != 0) {
            interfaceC14920eO.A53("fine_time_ms", j3);
        }
        long j4 = c0Ix.wifiScanCount;
        if (j4 != 0) {
            interfaceC14920eO.A53("wifi_scan_count", j4);
        }
        if (this.A00 && c0Ix.isAttributionEnabled && !c0Ix.tagLocationDetails.isEmpty()) {
            try {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                int size = c0Ix.tagLocationDetails.size();
                for (int i = 0; i < size; i++) {
                    String str = (String) c0Ix.tagLocationDetails.A04(i);
                    C14810eD c14810eD = (C14810eD) c0Ix.tagLocationDetails.A06(i);
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    AnonymousClass066.A00(c14810eD);
                    jSONObjectA152.put("coarse_time_ms", c14810eD.A00);
                    jSONObjectA152.put("medium_time_ms", c14810eD.A02);
                    jSONObjectA152.put("fine_time_ms", c14810eD.A01);
                    jSONObjectA15.put(str, jSONObjectA152);
                }
                interfaceC14920eO.A55("location_tag_time_ms", jSONObjectA15.toString());
            } catch (JSONException e) {
                AbstractC09940Nm.A00("LocationMetrics", "Failed to serialize attribution data", e);
            }
        }
    }
}
