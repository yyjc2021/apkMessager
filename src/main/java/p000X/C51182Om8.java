package p000X;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.Om8 */
/* loaded from: classes10.dex */
public final class C51182Om8 {
    public static final C51182Om8 A02 = new C51182Om8();
    public final ConcurrentMap A00 = AbstractC50863Ofy.A15();
    public final QWJ A01 = new QWJ();

    public InterfaceC55989Rtq A00(Class messageType) {
        QAO qao;
        QMH qmh;
        QZE qze;
        QTf qTf;
        QTg qTg;
        QZE qze2;
        QTf qTf2;
        Class cls;
        Charset charset = AbstractC53355QDl.A04;
        if (messageType == null) {
            throw AnonymousClass001.A0R("messageType");
        }
        ConcurrentMap concurrentMap = this.A00;
        InterfaceC55989Rtq interfaceC55989RtqA01 = (InterfaceC55989Rtq) concurrentMap.get(messageType);
        if (interfaceC55989RtqA01 == null) {
            QWJ qwj = this.A01;
            QZE qze3 = AbstractC54028QmY.A01;
            if (!AbstractC51181Om7.class.isAssignableFrom(messageType) && (cls = AbstractC54028QmY.A02) != null && !cls.isAssignableFrom(messageType)) {
                throw AnonymousClass001.A0L("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
            }
            C51267Ooz c51267OozBkB = qwj.A00.BkB(messageType);
            int i = c51267OozBkB.A00;
            if ((i & 2) == 2) {
                if (AbstractC51181Om7.class.isAssignableFrom(messageType)) {
                    qze2 = AbstractC54028QmY.A01;
                    qTf2 = AbstractC53338QCu.A01;
                } else {
                    qze2 = AbstractC54028QmY.A00;
                    qTf2 = AbstractC53338QCu.A00;
                    if (qTf2 == null) {
                        throw AnonymousClass001.A0P("Protobuf runtime is not correctly loaded.");
                    }
                }
                interfaceC55989RtqA01 = RFN.A00(qTf2, c51267OozBkB.A01, qze2);
            } else {
                boolean zIsAssignableFrom = AbstractC51181Om7.class.isAssignableFrom(messageType);
                boolean z = ((i & 1) != 0 ? C0RG.A00 : (i & 4) == 4 ? C0RG.A0C : C0RG.A01).intValue() != 1;
                if (zIsAssignableFrom) {
                    qao = AbstractC53340QCw.A01;
                    qmh = QMH.A01;
                    qze = AbstractC54028QmY.A01;
                    if (z) {
                        qTf = AbstractC53338QCu.A01;
                        qTg = AbstractC53339QCv.A01;
                    } else {
                        qTf = null;
                        qTg = AbstractC53339QCv.A01;
                    }
                } else {
                    qao = AbstractC53340QCw.A00;
                    qmh = QMH.A00;
                    qze = AbstractC54028QmY.A00;
                    if (z) {
                        qTf = AbstractC53338QCu.A00;
                        if (qTf == null) {
                            throw AnonymousClass001.A0P("Protobuf runtime is not correctly loaded.");
                        }
                        qTg = AbstractC53339QCv.A00;
                    } else {
                        qTf = null;
                        qTg = AbstractC53339QCv.A00;
                    }
                }
                interfaceC55989RtqA01 = C51183Om9.A01(qTf, qmh, qTg, qao, c51267OozBkB, qze);
            }
            InterfaceC55989Rtq interfaceC55989Rtq = (InterfaceC55989Rtq) concurrentMap.putIfAbsent(messageType, interfaceC55989RtqA01);
            if (interfaceC55989Rtq != null) {
                return interfaceC55989Rtq;
            }
        }
        return interfaceC55989RtqA01;
    }
}
