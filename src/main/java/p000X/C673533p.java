package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.user.model.User;

/* renamed from: X.33p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C673533p extends C48U {
    public static final StaticUnitConfig A01;
    public User A00;

    static {
        C5om c5om = new C5om();
        c5om.A03 = "811963960908127";
        c5om.A00 = C0RG.A0Q;
        A01 = new StaticUnitConfig(c5om);
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0s;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "MSPLIT_CONVERSATION_STARTER_ITEM";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C673533p)) {
            return false;
        }
        "MSPLIT_CONVERSATION_STARTER_ITEM".equals("MSPLIT_CONVERSATION_STARTER_ITEM");
        return AbstractC57752iI.A00(this.A00, ((C673533p) interfaceC877646s).A00);
    }
}
