package p000X;

import java.util.concurrent.ConcurrentMap;

/* renamed from: X.Qi4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53889Qi4 {
    public static final C53889Qi4 A02 = new C53889Qi4();
    public final ConcurrentMap A01 = AbstractC50863Ofy.A15();
    public final InterfaceC55749Rnt A00 = new C54614RDw();

    public static C53889Qi4 A00() {
        return A02;
    }

    public final InterfaceC55988Rtp A01(Class cls) {
        Qlj.A03(cls);
        ConcurrentMap concurrentMap = this.A01;
        InterfaceC55988Rtp interfaceC55988RtpDNV = (InterfaceC55988Rtp) concurrentMap.get(cls);
        if (interfaceC55988RtpDNV == null) {
            interfaceC55988RtpDNV = this.A00.DNV(cls);
            Qlj.A03(cls);
            InterfaceC55988Rtp interfaceC55988Rtp = (InterfaceC55988Rtp) concurrentMap.putIfAbsent(cls, interfaceC55988RtpDNV);
            if (interfaceC55988Rtp != null) {
                return interfaceC55988Rtp;
            }
        }
        return interfaceC55988RtpDNV;
    }
}
