package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.73U, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73U implements InterfaceC164047lU {
    public static final C73U A00 = new C73U();
    public static final AnonymousClass289 A01 = C73V.A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164047lU
    public /* bridge */ /* synthetic */ InterfaceC876546f A4l(ThreadMetadata threadMetadata, InterfaceC165077nI interfaceC165077nI, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, C5W0 c5w0) {
        C24750yX.A0G(interfaceC162797jO, 0);
        int integer = ((ECS) interfaceC162797jO).mResultSet.getInteger(0, 106);
        if (integer == 0) {
            return C73V.A01;
        }
        return new C73V(integer == 1);
    }

    @Override // p000X.InterfaceC164047lU
    public AnonymousClass289 Auy() {
        return A01;
    }
}
