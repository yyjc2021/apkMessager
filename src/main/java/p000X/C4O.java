package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import java.util.List;

/* loaded from: classes6.dex */
public final class C4O extends C48U {
    public long A00;
    public C29L A01;
    public StaticUnitConfig A02;
    public String A03;
    public List A04;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return this.A01;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "COMMUNITY_ADMIN_SUGGESTED_ACTIONS";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4O) {
                C4O c4o = (C4O) obj;
                if (!C24750yX.areEqual(this.A04, c4o.A04) || !C24750yX.areEqual(this.A02, c4o.A02) || this.A00 != c4o.A00 || !C24750yX.areEqual(this.A03, c4o.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC22364AkP.A00(this.A00, AnonymousClass002.A03(this.A02, C18N.A06(this.A04))) + C18P.A05(this.A03);
    }
}
