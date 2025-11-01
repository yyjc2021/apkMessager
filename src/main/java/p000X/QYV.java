package p000X;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QYV {
    public static final QYV A02 = new QYV();
    public final ConcurrentMap A00 = AbstractC50863Ofy.A15();
    public final QWI A01 = new QWI();

    /* JADX WARN: Multi-variable type inference failed */
    public InterfaceC55998Ru0 A00(Class cls) {
        QAL qal;
        QMG qmg;
        QZD qzd;
        C53618QTd c53618QTd;
        QTe qTe;
        RFJ rfjA0E;
        QZD qzd2;
        C53618QTd c53618QTd2;
        Class cls2;
        Charset charset = AbstractC53354QDk.A04;
        if (cls == null) {
            throw AnonymousClass001.A0R("messageType");
        }
        ConcurrentMap concurrentMap = this.A00;
        InterfaceC55998Ru0 interfaceC55998Ru0 = (InterfaceC55998Ru0) concurrentMap.get(cls);
        InterfaceC55998Ru0 interfaceC55998Ru02 = interfaceC55998Ru0;
        if (interfaceC55998Ru0 == null) {
            QWI qwi = this.A01;
            QZD qzd3 = AbstractC53843Qh9.A01;
            if (!AbstractC51992PRh.class.isAssignableFrom(cls) && (cls2 = AbstractC53843Qh9.A02) != null && !cls2.isAssignableFrom(cls)) {
                throw AnonymousClass001.A0L("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
            }
            C52614PqL c52614PqLBkA = qwi.A00.BkA(cls);
            if ((c52614PqLBkA.A00 & 2) == 2) {
                if (AbstractC51992PRh.class.isAssignableFrom(cls)) {
                    qzd2 = AbstractC53843Qh9.A01;
                    c53618QTd2 = AbstractC53334QCq.A01;
                } else {
                    qzd2 = AbstractC53843Qh9.A00;
                    c53618QTd2 = AbstractC53334QCq.A00;
                    if (c53618QTd2 == null) {
                        throw AnonymousClass001.A0P("Protobuf runtime is not correctly loaded.");
                    }
                }
                InterfaceC56192Rxq interfaceC56192Rxq = c52614PqLBkA.A01;
                RFI rfi = new RFI();
                rfi.A02 = qzd2;
                rfi.A00 = c53618QTd2;
                rfi.A01 = interfaceC56192Rxq;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                rfjA0E = rfi;
            } else {
                boolean zIsAssignableFrom = AbstractC51992PRh.class.isAssignableFrom(cls);
                boolean z = AbstractC50865Og0.A0l(c52614PqLBkA.A00).intValue() != 1;
                if (zIsAssignableFrom) {
                    qal = AbstractC53336QCs.A01;
                    qmg = QMG.A01;
                    qzd = AbstractC53843Qh9.A01;
                    if (z) {
                        c53618QTd = AbstractC53334QCq.A01;
                        qTe = AbstractC53335QCr.A01;
                    } else {
                        c53618QTd = null;
                        qTe = AbstractC53335QCr.A01;
                    }
                } else {
                    qal = AbstractC53336QCs.A00;
                    qmg = QMG.A00;
                    qzd = AbstractC53843Qh9.A00;
                    if (z) {
                        c53618QTd = AbstractC53334QCq.A00;
                        if (c53618QTd == null) {
                            throw AnonymousClass001.A0P("Protobuf runtime is not correctly loaded.");
                        }
                        qTe = AbstractC53335QCr.A00;
                    } else {
                        c53618QTd = null;
                        qTe = AbstractC53335QCr.A00;
                    }
                }
                rfjA0E = RFJ.A0E(c53618QTd, qmg, qTe, qal, c52614PqLBkA, qzd);
            }
            InterfaceC55998Ru0 interfaceC55998Ru03 = (InterfaceC55998Ru0) concurrentMap.putIfAbsent(cls, rfjA0E);
            interfaceC55998Ru02 = rfjA0E;
            if (interfaceC55998Ru03 != null) {
                return interfaceC55998Ru03;
            }
        }
        return interfaceC55998Ru02;
    }
}
