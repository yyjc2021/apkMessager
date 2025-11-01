package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import redex.C$StoreFenceHelper;

/* renamed from: X.33z, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33z extends C48U {
    public static final StaticUnitConfig A01 = C18O.A0H(C0RG.A0S, "633087555246225", null);
    public boolean A00;

    public C33z() {
        super(null, A01);
        this.A00 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0V;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "FRIEND_REQUEST_HEADER";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C33z)) {
            return false;
        }
        "FRIEND_REQUEST_HEADER".equals("FRIEND_REQUEST_HEADER");
        return this.A00 == ((C33z) interfaceC877646s).A00;
    }
}
