package p000X;

import java.util.UUID;

/* loaded from: classes10.dex */
public final class QzN implements InterfaceC55600RlN {
    public String A00;

    @Override // p000X.InterfaceC55600RlN
    public InterfaceC56012RuI A3r(UUID uuid) {
        InterfaceC55600RlN interfaceC55600RlN = C54270QzQ.A03;
        C0OO.A00(interfaceC55600RlN);
        InterfaceC56012RuI interfaceC56012RuIA3r = interfaceC55600RlN.A3r(uuid);
        C0OO.A00(interfaceC56012RuIA3r);
        String str = this.A00;
        if (!str.isEmpty()) {
            try {
                interfaceC56012RuIA3r.D3j(str);
            } catch (Exception unused) {
            }
        }
        return interfaceC56012RuIA3r;
    }
}
