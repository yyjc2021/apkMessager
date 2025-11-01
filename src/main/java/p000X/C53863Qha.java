package p000X;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qha */
/* loaded from: classes10.dex */
public final class C53863Qha {
    public QRm A00;
    public C53858QhV A01;
    public final Object A02;
    public final /* synthetic */ Pbx A03;

    public C53863Qha(Pbx pbx, Object obj) {
        this.A03 = pbx;
        this.A01 = C53858QhV.A00(null, pbx.A04, 0);
        CopyOnWriteArrayList copyOnWriteArrayList = pbx.A03.A02;
        QRm qRm = new QRm();
        qRm.A02 = copyOnWriteArrayList;
        qRm.A00 = 0;
        qRm.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = qRm;
        this.A02 = obj;
    }

    public static C53494QKb A00(C53494QKb c53494QKb) {
        long j = c53494QKb.A04;
        long j2 = c53494QKb.A03;
        if (j == j && j2 == j2) {
            return c53494QKb;
        }
        int i = c53494QKb.A00;
        int i2 = c53494QKb.A02;
        return new C53494QKb(c53494QKb.A05, c53494QKb.A06, i, i2, c53494QKb.A01, j, j2);
    }

    public static boolean A01(C53863Qha c53863Qha, C52830Pu9 c52830Pu9, int i) {
        if (c52830Pu9 != null) {
            Pbx pbx = c53863Qha.A03;
            Object obj = c53863Qha.A02;
            if (pbx instanceof C52125Pbz) {
                List list = ((C52125Pbz) pbx).A05;
                List list2 = (List) list.get(((Number) obj).intValue());
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    if (((C52499PoR) list2.get(i2)).A01.equals(c52830Pu9)) {
                        c52830Pu9 = ((C52499PoR) ((List) list.get(0)).get(i2)).A01;
                        if (c52830Pu9 == null) {
                            return false;
                        }
                    }
                }
                return false;
            }
        } else {
            c52830Pu9 = null;
        }
        Pbx pbx2 = c53863Qha.A03;
        C53858QhV c53858QhV = c53863Qha.A01;
        if (c53858QhV.A00 != i || !AbstractC57752iI.A00(c53858QhV.A01, c52830Pu9)) {
            c53863Qha.A01 = C53858QhV.A00(c52830Pu9, pbx2.A04, i);
        }
        QRm qRm = c53863Qha.A00;
        if (qRm.A00 == i && AbstractC57752iI.A00(qRm.A01, c52830Pu9)) {
            return true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = pbx2.A03.A02;
        QRm qRm2 = new QRm();
        qRm2.A02 = copyOnWriteArrayList;
        qRm2.A00 = i;
        qRm2.A01 = c52830Pu9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c53863Qha.A00 = qRm2;
        return true;
    }
}
