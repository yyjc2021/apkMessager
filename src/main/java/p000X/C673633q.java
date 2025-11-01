package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;

/* renamed from: X.33q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C673633q extends C48U {
    public static final StaticUnitConfig A03 = new StaticUnitConfig(C0RG.A0G, "558113793134612", null, true);
    public int A00;
    public int A01;
    public C31737Erc A02;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A1H;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "SUGGESTED_COMMUNITY_CHATS";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C673633q)) {
            return false;
        }
        C673633q c673633q = (C673633q) interfaceC877646s;
        "SUGGESTED_COMMUNITY_CHATS".equals("SUGGESTED_COMMUNITY_CHATS");
        return C24750yX.areEqual(this.A02, c673633q.A02) && this.A00 == c673633q.A00 && this.A01 == c673633q.A01;
    }
}
