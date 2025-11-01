package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.7cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158847cf implements InterfaceC163657ko {
    public static final C158847cf A00 = new C158847cf();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163657ko
    public /* bridge */ /* synthetic */ InterfaceC161477hB A4o(FbUserSession fbUserSession, InterfaceC21890AcA interfaceC21890AcA, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities) {
        C24750yX.A0G(interfaceC162797jO, 2);
        if (!C157917aq.A00.A00(interfaceC162797jO, false)) {
            return null;
        }
        AnonymousClass289 anonymousClass289 = C7JQ.A02;
        ECS ecs = (ECS) interfaceC162797jO;
        String string = ecs.mResultSet.getString(0, 67);
        Long nullableLong = ecs.mResultSet.getNullableLong(0, 101);
        C7JQ c7jq = new C7JQ();
        c7jq.A01 = string;
        c7jq.A00 = nullableLong;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7jq;
    }

    @Override // p000X.InterfaceC163657ko
    public AnonymousClass289 Auy() {
        return C7JQ.A02;
    }
}
