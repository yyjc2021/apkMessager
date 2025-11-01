package p000X;

import android.os.Process;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class R4U implements InterfaceC56076RvQ {
    public InterfaceC56076RvQ A00;
    public InterfaceC55718RnJ A01;
    public InterfaceC55719RnK A02;
    public InterfaceC56070RvK A03;
    public InterfaceC55722RnN A04;

    @Override // p000X.InterfaceC56076RvQ
    public void logEvent(String str, Map map) {
        C24750yX.A0I(str, map);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        InterfaceC55722RnN interfaceC55722RnN = this.A04;
        if (interfaceC55722RnN != null) {
            linkedHashMap.put("network_status", interfaceC55722RnN.B1k().toString());
        }
        InterfaceC55718RnJ interfaceC55718RnJ = this.A01;
        if (interfaceC55718RnJ != null) {
            linkedHashMap.put(C18M.A00(950), interfaceC55718RnJ.AZV().toString());
        }
        InterfaceC55719RnK interfaceC55719RnK = this.A02;
        if (interfaceC55719RnK != null) {
            linkedHashMap.put("battery_info", interfaceC55719RnK.AbM().toString());
        }
        linkedHashMap.put("process_id", String.valueOf(Process.myPid()));
        InterfaceC56070RvK interfaceC56070RvK = this.A03;
        if (interfaceC56070RvK != null && str.equals("media_upload_debug_info")) {
            Object obj = linkedHashMap.get("desc");
            if ("cancel session".equals(obj) || "session failure".equals(obj) || "session fatal".equals(obj)) {
                linkedHashMap.put("internet_status", interfaceC56070RvK.AuA());
            }
        }
        this.A00.logEvent(str, linkedHashMap);
    }

    @Override // p000X.InterfaceC56076RvQ
    public long now() {
        return this.A00.now();
    }
}
