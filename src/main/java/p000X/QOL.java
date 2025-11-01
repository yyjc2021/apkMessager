package p000X;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public final class QOL {
    public ByteBuffer A00;
    public final InterfaceC56001Ru4 A01;
    public final InterfaceC55979Rtf A02;
    public final QQH A03;
    public final QZ6 A04;
    public final ConcurrentHashMap A05;

    public QOL(InterfaceC56001Ru4 interfaceC56001Ru4, InterfaceC55979Rtf interfaceC55979Rtf, QQH qqh, QZ6 qz6) {
        HashMap mapA0E;
        this.A01 = interfaceC56001Ru4;
        this.A02 = interfaceC55979Rtf;
        ByteBuffer byteBufferA0l = AbstractC44813L6s.A0l(0);
        C24750yX.A0C(byteBufferA0l);
        this.A00 = byteBufferA0l;
        this.A04 = qz6;
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv != null && (mapA0E = c54044Qmv.A0E(PfR.A02)) != null) {
            mapA0E.size();
        }
        this.A05 = AbstractC50863Ofy.A15();
        this.A03 = qqh;
    }

    public ByteBuffer A00(String str) {
        ConcurrentHashMap concurrentHashMap = this.A05;
        ByteBuffer byteBufferA0l = (ByteBuffer) concurrentHashMap.get(str);
        if (byteBufferA0l == null) {
            byteBufferA0l = AbstractC44813L6s.A0l(this.A04.A0F.A01 * 1024 * 2);
            concurrentHashMap.put(str, byteBufferA0l);
            if (byteBufferA0l == null) {
                throw AnonymousClass001.A0O();
            }
        } else {
            byteBufferA0l.clear();
        }
        return byteBufferA0l;
    }
}
