package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;

/* loaded from: classes11.dex */
public final class SIR extends C48U {
    public long A00;
    public long A01;
    public StaticUnitConfig A02;
    public boolean A03;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0F;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "COMMUNITY_CREATE_OR_SUGGEST_CHAT_ENTRY_POINT";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        return equals(interfaceC877646s);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SIR) {
                SIR sir = (SIR) obj;
                if (this.A00 != sir.A00 || this.A01 != sir.A01 || this.A03 != sir.A03 || !C24750yX.areEqual(this.A02, sir.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AbstractC56782gY.A01(AnonymousClass002.A01(this.A01, AnonymousClass002.A00(this.A00)), this.A03));
    }
}
