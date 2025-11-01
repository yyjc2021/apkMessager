package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.73i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1515773i implements InterfaceC164047lU {
    public static final C1515773i A00 = new C1515773i();
    public static final AnonymousClass289 A01 = C1515873j.A03;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164047lU
    public /* bridge */ /* synthetic */ InterfaceC876546f A4l(ThreadMetadata threadMetadata, InterfaceC165077nI interfaceC165077nI, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, C5W0 c5w0) {
        C24750yX.A0G(interfaceC162797jO, 0);
        C157917aq c157917aq = C157917aq.A00;
        if (!c157917aq.A00(interfaceC162797jO, true)) {
            return null;
        }
        AnonymousClass289 anonymousClass289 = C1515873j.A03;
        Long lValueOf = c157917aq.A00(interfaceC162797jO, false) ? Long.valueOf(((ECS) interfaceC162797jO).mResultSet.getLong(0, 7)) : null;
        ECS ecs = (ECS) interfaceC162797jO;
        Long nullableLong = ecs.mResultSet.getNullableLong(0, 66);
        Integer numValueOf = Integer.valueOf(ecs.mResultSet.getInteger(0, 1));
        C1515873j c1515873j = new C1515873j();
        c1515873j.A02 = lValueOf;
        c1515873j.A01 = nullableLong;
        c1515873j.A00 = numValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1515873j;
    }

    @Override // p000X.InterfaceC164047lU
    public AnonymousClass289 Auy() {
        return A01;
    }
}
