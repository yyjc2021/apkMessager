package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.73Y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73Y implements InterfaceC164047lU {
    public static final C73Y A00 = new C73Y();
    public static final AnonymousClass289 A01 = C73Z.A01;

    @Override // p000X.InterfaceC164047lU
    public /* bridge */ /* synthetic */ InterfaceC876546f A4l(ThreadMetadata threadMetadata, InterfaceC165077nI interfaceC165077nI, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, C5W0 c5w0) {
        AnonymousClass289 anonymousClass289 = C73Z.A01;
        return new C73Z(threadMetadata != null ? threadMetadata.A00.A0C(736036101) : false);
    }

    @Override // p000X.InterfaceC164047lU
    public AnonymousClass289 Auy() {
        return A01;
    }
}
