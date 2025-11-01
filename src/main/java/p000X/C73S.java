package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.73S, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73S implements InterfaceC164047lU {
    public static final C73S A00 = new C73S();
    public static final AnonymousClass289 A01 = C73T.A01;

    @Override // p000X.InterfaceC164047lU
    public /* bridge */ /* synthetic */ InterfaceC876546f A4l(ThreadMetadata threadMetadata, InterfaceC165077nI interfaceC165077nI, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, C5W0 c5w0) {
        Capabilities capabilities2;
        return (c5w0 == null || (capabilities2 = c5w0.A04) == null) ? C73T.A02 : new C73T(capabilities2);
    }

    @Override // p000X.InterfaceC164047lU
    public AnonymousClass289 Auy() {
        return A01;
    }
}
