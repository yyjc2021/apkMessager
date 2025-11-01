package p000X;

import android.net.Uri;

/* renamed from: X.54V, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C54V {
    public final Uri A00(InterfaceC162197iL interfaceC162197iL) {
        InterfaceC162197iL interfaceC162197iL2;
        if (interfaceC162197iL instanceof InterfaceC1077253z) {
            return ((InterfaceC1077253z) interfaceC162197iL).BME();
        }
        if (interfaceC162197iL instanceof C1076953w) {
            interfaceC162197iL2 = ((C1076953w) interfaceC162197iL).A01;
        } else {
            if (!(interfaceC162197iL instanceof AnonymousClass541)) {
                if (interfaceC162197iL instanceof C53Z) {
                    return ((InterfaceC165267ne) interfaceC162197iL).AsZ();
                }
                Uri uri = Uri.EMPTY;
                C24750yX.A0D(uri);
                return uri;
            }
            interfaceC162197iL2 = (InterfaceC162197iL) AbstractC061004r.A02(((AnonymousClass541) interfaceC162197iL).A00);
        }
        return A00(interfaceC162197iL2);
    }
}
