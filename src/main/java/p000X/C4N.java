package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;

/* loaded from: classes6.dex */
public final class C4N extends C48U {
    public long A00;
    public long A01;
    public C23919BQw A02;
    public StaticUnitConfig A03;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0L;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "COMMUNITY_INSIGHTS_DASHBOARD_ENTRY_POINT";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        return equals(interfaceC877646s);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4N) {
                C4N c4n = (C4N) obj;
                if (this.A00 != c4n.A00 || this.A01 != c4n.A01 || !C24750yX.areEqual(this.A02, c4n.A02) || !C24750yX.areEqual(this.A03, c4n.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass002.A01(this.A01, AnonymousClass002.A00(this.A00))));
    }
}
