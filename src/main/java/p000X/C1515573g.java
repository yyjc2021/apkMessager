package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.73g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1515573g implements InterfaceC164047lU {
    public static final C1515573g A00 = new C1515573g();
    public static final AnonymousClass289 A01 = C1515673h.A01;

    @Override // p000X.InterfaceC164047lU
    public /* bridge */ /* synthetic */ InterfaceC876546f A4l(ThreadMetadata threadMetadata, InterfaceC165077nI interfaceC165077nI, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, C5W0 c5w0) {
        C24750yX.A0G(capabilities, 2);
        if (!capabilities.A00(268) || interfaceC165077nI == null) {
            return null;
        }
        int count = interfaceC165077nI.getCount();
        C272118f.A01(68070);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C24750yX.A0G(C1BN.A06(interfaceC90234Iy), 0);
        if (count >= ((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36604451488013492L))) {
            return C1515673h.A00;
        }
        return null;
    }

    @Override // p000X.InterfaceC164047lU
    public AnonymousClass289 Auy() {
        return A01;
    }
}
