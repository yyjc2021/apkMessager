package p000X;

/* renamed from: X.33k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C673033k extends C48U {
    public CharSequence A00;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A03;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "ARCHIVED_CHATS_HEADER";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (interfaceC877646s instanceof C673033k) {
            return C24750yX.areEqual(this.A00, ((C673033k) interfaceC877646s).A00);
        }
        return false;
    }
}
