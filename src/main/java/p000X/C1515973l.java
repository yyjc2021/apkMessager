package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.businessthreadinitiator.BusinessThreadInitiatorMetadata;

/* renamed from: X.73l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1515973l implements InterfaceC164047lU {
    public static final C1515973l A00 = new C1515973l();
    public static final AnonymousClass289 A01 = BusinessThreadInitiatorMetadata.A01;

    @Override // p000X.InterfaceC164047lU
    public /* bridge */ /* synthetic */ InterfaceC876546f A4l(ThreadMetadata threadMetadata, InterfaceC165077nI interfaceC165077nI, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, C5W0 c5w0) {
        String strA0B;
        if (threadMetadata == null || (strA0B = threadMetadata.A00.A0B(-1238513344)) == null) {
            return null;
        }
        return new BusinessThreadInitiatorMetadata(strA0B);
    }

    @Override // p000X.InterfaceC164047lU
    public AnonymousClass289 Auy() {
        return A01;
    }
}
