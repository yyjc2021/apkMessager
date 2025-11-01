package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes7.dex */
public final class GnS implements InterfaceC163657ko {
    public static final GnS A00 = new GnS();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163657ko
    public /* bridge */ /* synthetic */ InterfaceC161477hB A4o(FbUserSession fbUserSession, InterfaceC21890AcA interfaceC21890AcA, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities) {
        C24750yX.A0G(interfaceC162797jO, 2);
        if (C2MM.A00(C2ML.A00(((ECS) interfaceC162797jO).mResultSet.getLong(0, 64))).A02()) {
            return null;
        }
        return GnT.A00;
    }

    @Override // p000X.InterfaceC163657ko
    public AnonymousClass289 Auy() {
        return GnT.A01;
    }
}
