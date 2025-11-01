package p000X;

import java.nio.charset.Charset;

/* renamed from: X.RDw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54614RDw implements InterfaceC55749Rnt {
    public static final InterfaceC55832RqX A01 = new C54607RDp();
    public final InterfaceC55832RqX A00;

    public C54614RDw() {
        InterfaceC55832RqX interfaceC55832RqX;
        C54609RDr c54609RDrA00 = C54609RDr.A00();
        try {
            interfaceC55832RqX = (InterfaceC55832RqX) AbstractC50865Og0.A0n("com.google.protobuf.DescriptorMessageInfoFactory");
        } catch (Exception unused) {
            interfaceC55832RqX = A01;
        }
        C54608RDq c54608RDq = new C54608RDq(c54609RDrA00, interfaceC55832RqX);
        Charset charset = Qlj.A02;
        this.A00 = c54608RDq;
    }

    public static boolean A00(InterfaceC55882Rrd interfaceC55882Rrd) {
        return interfaceC55882Rrd.DNt() + (-1) != 1;
    }

    @Override // p000X.InterfaceC55749Rnt
    public final InterfaceC55988Rtp DNV(Class cls) {
        C53272Q9y c53272Q9yA00;
        AbstractC53983QkM abstractC53983QkMA00;
        C53784Qb8 c53784Qb8A0C;
        QZA qzaA00;
        QTX qtxA00;
        C53784Qb8 c53784Qb8A0C2;
        QZA qzaA002;
        AbstractC54097Qow.A0U(cls);
        InterfaceC55882Rrd interfaceC55882RrdDNj = this.A00.DNj(cls);
        if (interfaceC55882RrdDNj.DNq()) {
            if (PNC.class.isAssignableFrom(cls)) {
                c53784Qb8A0C2 = AbstractC54097Qow.A0D();
                qzaA002 = AbstractC53834Qgz.A01();
            } else {
                c53784Qb8A0C2 = AbstractC54097Qow.A0C();
                qzaA002 = AbstractC53834Qgz.A00();
            }
            return C54612RDu.A00(qzaA002, interfaceC55882RrdDNj.DNU(), c53784Qb8A0C2);
        }
        boolean zIsAssignableFrom = PNC.class.isAssignableFrom(cls);
        boolean zA00 = A00(interfaceC55882RrdDNj);
        if (zIsAssignableFrom) {
            c53272Q9yA00 = AbstractC53836Qh1.A01();
            abstractC53983QkMA00 = AbstractC53983QkM.A01();
            c53784Qb8A0C = AbstractC54097Qow.A0D();
            if (zA00) {
                qzaA00 = AbstractC53834Qgz.A01();
                qtxA00 = AbstractC53835Qh0.A01();
            } else {
                qzaA00 = null;
                qtxA00 = AbstractC53835Qh0.A01();
            }
        } else {
            c53272Q9yA00 = AbstractC53836Qh1.A00();
            abstractC53983QkMA00 = AbstractC53983QkM.A00();
            c53784Qb8A0C = AbstractC54097Qow.A0C();
            if (zA00) {
                qzaA00 = AbstractC53834Qgz.A00();
                qtxA00 = AbstractC53835Qh0.A00();
            } else {
                qzaA00 = null;
                qtxA00 = AbstractC53835Qh0.A00();
            }
        }
        return C54613RDv.A0N(qzaA00, abstractC53983QkMA00, qtxA00, interfaceC55882RrdDNj, c53272Q9yA00, c53784Qb8A0C);
    }
}
