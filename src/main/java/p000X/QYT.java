package p000X;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QYT {
    public static final QYT A02 = new QYT();
    public final ConcurrentMap A01 = AbstractC50863Ofy.A15();
    public final InterfaceC55565RkY A00 = new C54598RDf();

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC55961RtH A00(Class cls) {
        C54597RDe c54597RDeA08;
        Charset charset = AbstractC53327QCj.A00;
        if (cls == null) {
            throw AnonymousClass001.A0R("messageType");
        }
        ConcurrentMap concurrentMap = this.A01;
        InterfaceC55961RtH interfaceC55961RtH = (InterfaceC55961RtH) concurrentMap.get(cls);
        InterfaceC55961RtH interfaceC55961RtH2 = interfaceC55961RtH;
        if (interfaceC55961RtH == null) {
            C54598RDf c54598RDf = (C54598RDf) this.A00;
            QTT qtt = AbstractC53643QUn.A00;
            PMK.class.isAssignableFrom(cls);
            InterfaceC55563RkW interfaceC55563RkWDNi = c54598RDf.A00.DNi(cls);
            RDY rdy = (RDY) interfaceC55563RkWDNi;
            int i = rdy.A00;
            if ((i & 2) == 2) {
                QTT qtt2 = AbstractC53643QUn.A00;
                QTS qts = QCA.A00;
                InterfaceC55564RkX interfaceC55564RkX = rdy.A01;
                C54596RDd c54596RDd = new C54596RDd();
                c54596RDd.A02 = qtt2;
                c54596RDd.A00 = qts;
                c54596RDd.A01 = interfaceC55564RkX;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c54597RDeA08 = c54596RDd;
            } else {
                AbstractC53267Q9t abstractC53267Q9t = AbstractC53267Q9t.$redex_init_class;
                AbstractC53265Q9r abstractC53265Q9r = AbstractC53265Q9r.$redex_init_class;
                QTT qtt3 = AbstractC53643QUn.A00;
                if ((i & 1) != 0 || (i & 4) == 4) {
                    QTS qts2 = QCA.A00;
                }
                AbstractC53266Q9s abstractC53266Q9s = AbstractC53266Q9s.$redex_init_class;
                c54597RDeA08 = C54597RDe.A08(interfaceC55563RkWDNi, qtt3);
            }
            InterfaceC55961RtH interfaceC55961RtH3 = (InterfaceC55961RtH) concurrentMap.putIfAbsent(cls, c54597RDeA08);
            interfaceC55961RtH2 = c54597RDeA08;
            if (interfaceC55961RtH3 != null) {
                return interfaceC55961RtH3;
            }
        }
        return interfaceC55961RtH2;
    }
}
