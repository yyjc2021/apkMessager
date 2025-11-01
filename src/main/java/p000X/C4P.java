package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.google.common.base.Objects;

/* loaded from: classes6.dex */
public final class C4P extends C48U {
    public final long A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4P(StaticUnitConfig staticUnitConfig, String str, long j) {
        super(null, staticUnitConfig);
        C18P.A1I(staticUnitConfig, str);
        this.A01 = str;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0B;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "COMMUNITIES_CATEGORY";
    }

    @Override // p000X.AbstractC877946x, p000X.InterfaceC877646s
    public boolean BRH() {
        return false;
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        if (C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC877646s, 0), C4P.class)) {
            return Objects.equal(this.A01, ((C4P) interfaceC877646s).A01);
        }
        return false;
    }
}
