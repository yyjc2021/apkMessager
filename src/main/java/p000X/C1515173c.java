package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.73c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1515173c implements InterfaceC164047lU {
    public static final C1515173c A00 = new C1515173c();
    public static final AnonymousClass289 A01 = C1515273d.A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164047lU
    public /* bridge */ /* synthetic */ InterfaceC876546f A4l(ThreadMetadata threadMetadata, InterfaceC165077nI interfaceC165077nI, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, C5W0 c5w0) {
        C24750yX.A0G(interfaceC162797jO, 0);
        ECS ecs = (ECS) interfaceC162797jO;
        String string = ecs.mResultSet.getString(0, 32);
        if (string == null) {
            return null;
        }
        AnonymousClass289 anonymousClass289 = C1515273d.A02;
        return new C1515273d(string, ecs.mResultSet.getString(0, 8));
    }

    @Override // p000X.InterfaceC164047lU
    public AnonymousClass289 Auy() {
        return A01;
    }
}
