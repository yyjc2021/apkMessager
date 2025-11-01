package p000X;

/* renamed from: X.6At, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130206At implements InterfaceC164037lT {
    public static final C130206At A00 = new C130206At();

    @Override // p000X.InterfaceC164037lT
    public AnonymousClass289 Auy() {
        return C130876Dr.A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164037lT
    public /* bridge */ /* synthetic */ InterfaceC161607hO B0D(InterfaceC162797jO interfaceC162797jO) {
        Long nullableLong;
        if (interfaceC162797jO == 0) {
            return null;
        }
        ECS ecs = (ECS) interfaceC162797jO;
        if (!ecs.mResultSet.getBoolean(0, 84) || (nullableLong = ecs.mResultSet.getNullableLong(0, 88)) == null) {
            return null;
        }
        return new C130876Dr(nullableLong.longValue());
    }
}
