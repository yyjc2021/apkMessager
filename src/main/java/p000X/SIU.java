package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;

/* loaded from: classes11.dex */
public final class SIU extends C48U {
    public static final StaticUnitConfig A04 = new StaticUnitConfig(C0RG.A0M, "1982129382136295", null, true);
    public long A00;
    public BR0 A01;
    public String A02;
    public String A03;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0K;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "COMMUNITY_HIGHLIGHTS_MODULE";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof SIU)) {
            return false;
        }
        SIU siu = (SIU) interfaceC877646s;
        return this.A00 == siu.A00 && C24750yX.areEqual(this.A03, siu.A03) && C24750yX.areEqual(this.A01, siu.A01) && C24750yX.areEqual(this.A02, siu.A02);
    }
}
