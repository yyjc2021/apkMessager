package p000X;

/* renamed from: X.33n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C673333n extends C48U {
    public CharSequence A00;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0z;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "NFB_OVERFLOW_FOLDER_HEADER";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (interfaceC877646s instanceof C673333n) {
            return C24750yX.areEqual(this.A00, ((C673333n) interfaceC877646s).A00);
        }
        return false;
    }
}
