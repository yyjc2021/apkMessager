package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.73W, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73W implements InterfaceC164047lU {
    public static final C73W A00 = new C73W();
    public static final AnonymousClass289 A01 = C73X.A01;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    @Override // p000X.InterfaceC164047lU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC876546f A4l(ThreadMetadata threadMetadata, InterfaceC165077nI interfaceC165077nI, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, C5W0 c5w0) {
        boolean z;
        int count;
        if (interfaceC165077nI == null || (count = interfaceC165077nI.getCount()) <= 0) {
            z = false;
        } else {
            z = true;
            if (interfaceC165077nI.AzB(count - 1) != 45 && interfaceC165077nI.AzB(count - 1) != 2) {
            }
        }
        C73X c73x = new C73X();
        c73x.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c73x;
    }

    @Override // p000X.InterfaceC164047lU
    public AnonymousClass289 Auy() {
        return A01;
    }
}
