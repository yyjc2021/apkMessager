package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;

/* renamed from: X.2yA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65642yA extends C48U {
    public final CharSequence A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C65642yA(StaticUnitConfig staticUnitConfig, CharSequence charSequence) {
        super(null, staticUnitConfig);
        C18P.A1I(staticUnitConfig, charSequence);
        this.A00 = charSequence;
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0f;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "MESSAGE_REQUEST_DISCLAIMER";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        return C24750yX.areEqual(interfaceC877646s.getClass(), C65642yA.class) && this.A00 == ((C65642yA) interfaceC877646s).A00;
    }
}
