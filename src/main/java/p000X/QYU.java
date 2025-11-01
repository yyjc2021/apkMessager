package p000X;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QYU {
    public static final QYU A02 = new QYU();
    public final ConcurrentMap A00 = AbstractC50863Ofy.A15();
    public final QWH A01 = new QWH();

    /* JADX WARN: Multi-variable type inference failed */
    public InterfaceC55997Rtz A00(Class cls) {
        QAG qag;
        QMF qmf;
        QZC qzc;
        C53615QTa c53615QTa;
        C53616QTb c53616QTb;
        C54632REo c54632REoA0B;
        QZC qzc2;
        C53615QTa c53615QTa2;
        Class cls2;
        Charset charset = AbstractC53353QDj.A04;
        if (cls == null) {
            throw AnonymousClass001.A0R("messageType");
        }
        ConcurrentMap concurrentMap = this.A00;
        InterfaceC55997Rtz interfaceC55997Rtz = (InterfaceC55997Rtz) concurrentMap.get(cls);
        InterfaceC55997Rtz interfaceC55997Rtz2 = interfaceC55997Rtz;
        if (interfaceC55997Rtz == null) {
            QWH qwh = this.A01;
            QZC qzc3 = QVL.A01;
            if (!PPK.class.isAssignableFrom(cls) && (cls2 = QVL.A02) != null && !cls2.isAssignableFrom(cls)) {
                throw AnonymousClass001.A0L("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
            }
            C52613PqK c52613PqKBk9 = qwh.A00.Bk9(cls);
            if ((c52613PqKBk9.A00 & 2) == 2) {
                if (PPK.class.isAssignableFrom(cls)) {
                    qzc2 = QVL.A01;
                    c53615QTa2 = AbstractC53330QCm.A01;
                } else {
                    qzc2 = QVL.A00;
                    c53615QTa2 = AbstractC53330QCm.A00;
                    if (c53615QTa2 == null) {
                        throw AnonymousClass001.A0P("Protobuf runtime is not correctly loaded.");
                    }
                }
                InterfaceC56191Rxp interfaceC56191Rxp = c52613PqKBk9.A01;
                C54631REn c54631REn = new C54631REn();
                c54631REn.A02 = qzc2;
                c54631REn.A00 = c53615QTa2;
                c54631REn.A01 = interfaceC56191Rxp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c54632REoA0B = c54631REn;
            } else {
                boolean zIsAssignableFrom = PPK.class.isAssignableFrom(cls);
                boolean z = ((c52613PqKBk9.A00 & 1) != 0 ? C0RG.A00 : C0RG.A01).intValue() != 1;
                if (zIsAssignableFrom) {
                    qag = AbstractC53332QCo.A01;
                    qmf = QMF.A01;
                    qzc = QVL.A01;
                    if (z) {
                        c53615QTa = AbstractC53330QCm.A01;
                        c53616QTb = AbstractC53331QCn.A01;
                    } else {
                        c53615QTa = null;
                        c53616QTb = AbstractC53331QCn.A01;
                    }
                } else {
                    qag = AbstractC53332QCo.A00;
                    qmf = QMF.A00;
                    qzc = QVL.A00;
                    if (z) {
                        c53615QTa = AbstractC53330QCm.A00;
                        if (c53615QTa == null) {
                            throw AnonymousClass001.A0P("Protobuf runtime is not correctly loaded.");
                        }
                        c53616QTb = AbstractC53331QCn.A00;
                    } else {
                        c53615QTa = null;
                        c53616QTb = AbstractC53331QCn.A00;
                    }
                }
                c54632REoA0B = C54632REo.A0B(c53615QTa, qmf, c53616QTb, qag, c52613PqKBk9, qzc);
            }
            InterfaceC55997Rtz interfaceC55997Rtz3 = (InterfaceC55997Rtz) concurrentMap.putIfAbsent(cls, c54632REoA0B);
            interfaceC55997Rtz2 = c54632REoA0B;
            if (interfaceC55997Rtz3 != null) {
                return interfaceC55997Rtz3;
            }
        }
        return interfaceC55997Rtz2;
    }
}
