package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.7dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159547dw implements InterfaceC164037lT {
    public static final C159547dw A00 = new C159547dw();

    @Override // p000X.InterfaceC164037lT
    public AnonymousClass289 Auy() {
        return C154417Je.A02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    @Override // p000X.InterfaceC164037lT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC161607hO B0D(InterfaceC162797jO interfaceC162797jO) {
        boolean z;
        if (interfaceC162797jO == 0) {
            return null;
        }
        ECS ecs = (ECS) interfaceC162797jO;
        Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(0, 79);
        boolean zBooleanValue = nullableBoolean != null ? nullableBoolean.booleanValue() : false;
        long j = ecs.mResultSet.getLong(0, 43);
        if (j == 1 || j == 8) {
            z = true;
        } else {
            z = false;
            if (j == 16) {
            }
        }
        C154417Je c154417Je = new C154417Je();
        c154417Je.A01 = zBooleanValue;
        c154417Je.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c154417Je;
    }
}
