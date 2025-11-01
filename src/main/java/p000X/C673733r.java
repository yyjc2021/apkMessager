package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.google.common.collect.ImmutableList;

/* renamed from: X.33r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C673733r extends C48U {
    public static final StaticUnitConfig A04 = C18O.A0H(C0RG.A0T, "947827448626337", null);
    public int A00;
    public int A01;
    public ImmutableList A02;
    public ImmutableList A03;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0W;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "FRIEND_REQUEST_HSCROLL";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C673733r)) {
            return false;
        }
        C673733r c673733r = (C673733r) interfaceC877646s;
        "FRIEND_REQUEST_HSCROLL".equals("FRIEND_REQUEST_HSCROLL");
        return C24750yX.areEqual(this.A02, c673733r.A02) && C24750yX.areEqual(this.A03, c673733r.A03) && this.A00 == c673733r.A00 && this.A01 == c673733r.A01;
    }
}
