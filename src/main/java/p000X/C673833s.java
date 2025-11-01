package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;

/* renamed from: X.33s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C673833s extends C48U {
    public static final StaticUnitConfig A01 = C18O.A0H(C0RG.A0U, "947827448626337", null);
    public C122265pH A00;

    @Override // p000X.C48U, p000X.AbstractC877946x
    public long A00() {
        C24750yX.A0C(((C48U) this).A00.A03);
        return C0CV.A00(r1, this.A00.A06);
    }

    @Override // p000X.C48U, p000X.AbstractC877946x
    public String A01() {
        String str = ((C48U) this).A00.A03;
        C24750yX.A0C(str);
        return AbstractC10760Rg.A0b(str, this.A00.A06, ':');
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0X;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "FRIEND_REQUEST_VLIST";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C673833s)) {
            return false;
        }
        "FRIEND_REQUEST_VLIST".equals("FRIEND_REQUEST_VLIST");
        return C24750yX.areEqual(this.A00, ((C673833s) interfaceC877646s).A00);
    }
}
