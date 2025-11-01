package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.67i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1293167i implements C67T {
    public static final C1293167i A01 = new C1293167i();
    public static final C273418w A00 = C273518x.A00(68528);

    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        C24750yX.A0G(interfaceC165077nI, 1);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return C6DT.A00(c6dj, interfaceC165077nI, C6DS.A00, i);
    }
}
