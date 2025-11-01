package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;

/* renamed from: X.33o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C673433o extends C48U {
    public static final StaticUnitConfig A01 = C18O.A0H(C0RG.A0F, "825947051740957", null);
    public BTO A00;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A1I;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "SUGGESTED_COMMUNITY_CHATS_HEADER";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C673433o)) {
            return false;
        }
        "SUGGESTED_COMMUNITY_CHATS_HEADER".equals("SUGGESTED_COMMUNITY_CHATS_HEADER");
        return C24750yX.areEqual(this.A00, ((C673433o) interfaceC877646s).A00);
    }
}
