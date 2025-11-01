package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;

/* renamed from: X.29D, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C29D extends C48U {
    public static final StaticUnitConfig A02 = C18O.A0H(C0RG.A0O, "947827448626337", null);
    public int A00;
    public C22614AoY A01;

    @Override // p000X.C48U, p000X.AbstractC877946x
    public long A00() {
        C24750yX.A0C(((C48U) this).A00.A03);
        return C0CV.A00(r1, this.A01.A06);
    }

    @Override // p000X.C48U, p000X.AbstractC877946x
    public String A01() {
        String str = ((C48U) this).A00.A03;
        C24750yX.A0C(str);
        return AbstractC10760Rg.A0b(str, this.A01.A06, ':');
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A12;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "PEOPLE_YOU_MAY_KNOW";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C29D)) {
            return false;
        }
        "PEOPLE_YOU_MAY_KNOW".equals("PEOPLE_YOU_MAY_KNOW");
        return C24750yX.areEqual(this.A01, ((C29D) interfaceC877646s).A01);
    }
}
