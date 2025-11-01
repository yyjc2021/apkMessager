package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.73m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1516073m implements InterfaceC164047lU {
    public static final C1516073m A00 = new C1516073m();
    public static final AnonymousClass289 A01 = C1516173n.A01;

    @Override // p000X.InterfaceC164047lU
    public /* bridge */ /* synthetic */ InterfaceC876546f A4l(ThreadMetadata threadMetadata, InterfaceC165077nI interfaceC165077nI, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, C5W0 c5w0) {
        C24750yX.A0G(interfaceC162797jO, 0);
        AnonymousClass289 anonymousClass289 = C1516173n.A01;
        ThreadMetadata threadMetadataB03 = interfaceC162797jO.B03();
        boolean z = false;
        if (threadMetadataB03 != null && threadMetadataB03.A00.hasFieldValueByHashCode(-1968746664)) {
            z = true;
        }
        C1516173n c1516173n = new C1516173n();
        c1516173n.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1516173n;
    }

    @Override // p000X.InterfaceC164047lU
    public AnonymousClass289 Auy() {
        return A01;
    }
}
