package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.google.common.collect.ImmutableList;

/* renamed from: X.29E, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C29E extends C48U {
    public static final StaticUnitConfig A01 = C18O.A0H(C0RG.A0P, "947827448626337", null);
    public ImmutableList A00;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A15;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "PEOPLE_YOU_MAY_KNOW_HSCROLL";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C29E)) {
            return false;
        }
        "PEOPLE_YOU_MAY_KNOW_HSCROLL".equals("PEOPLE_YOU_MAY_KNOW_HSCROLL");
        ImmutableList immutableList = this.A00;
        int size = immutableList.size();
        ImmutableList immutableList2 = ((C29E) interfaceC877646s).A00;
        if (size != immutableList2.size()) {
            return false;
        }
        int size2 = immutableList.size();
        for (int i = 0; i < size2; i++) {
            if (!C24750yX.areEqual(immutableList2.get(i), immutableList.get(i))) {
                return false;
            }
        }
        return true;
    }
}
