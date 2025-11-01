package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QVX {
    public static final C52760Psv A00;
    public static final C52760Psv A01;
    public static final C53450QHw A02;
    public static final C53451QHx A03;
    public static final C53452QHy A04;
    public static final C53453QHz A05;
    public static final QRP A06;

    static {
        QRP qrpA01 = AbstractC53963Qjz.A01("type.googleapis.com/google.crypto.tink.HmacKey");
        A06 = qrpA01;
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        PjK pjK = PjK.RAW;
        QN1 qn1 = QN1.A03;
        mapA0w.put(pjK, qn1);
        mapA0w2.put(qn1, pjK);
        PjK pjK2 = PjK.TINK;
        QN1 qn12 = QN1.A04;
        mapA0w.put(pjK2, qn12);
        mapA0w2.put(qn12, pjK2);
        PjK pjK3 = PjK.LEGACY;
        QN1 qn13 = QN1.A02;
        mapA0w.put(pjK3, qn13);
        mapA0w2.put(qn13, pjK3);
        PjK pjK4 = PjK.CRUNCHY;
        QN1 qn14 = QN1.A01;
        mapA0w.put(pjK4, qn14);
        mapA0w2.put(qn14, pjK4);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(mapA0w);
        Map mapUnmodifiableMap2 = Collections.unmodifiableMap(mapA0w2);
        C52760Psv c52760Psv = new C52760Psv();
        c52760Psv.A00 = mapUnmodifiableMap;
        c52760Psv.A01 = mapUnmodifiableMap2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c52760Psv;
        HashMap mapA0w3 = AnonymousClass001.A0w();
        HashMap mapA0w4 = AnonymousClass001.A0w();
        PjJ pjJ = PjJ.SHA1;
        QN3 qn3 = QN3.A01;
        mapA0w3.put(pjJ, qn3);
        mapA0w4.put(qn3, pjJ);
        PjJ pjJ2 = PjJ.SHA224;
        QN3 qn32 = QN3.A02;
        mapA0w3.put(pjJ2, qn32);
        mapA0w4.put(qn32, pjJ2);
        PjJ pjJ3 = PjJ.SHA256;
        QN3 qn33 = QN3.A03;
        mapA0w3.put(pjJ3, qn33);
        mapA0w4.put(qn33, pjJ3);
        PjJ pjJ4 = PjJ.SHA384;
        QN3 qn34 = QN3.A04;
        mapA0w3.put(pjJ4, qn34);
        mapA0w4.put(qn34, pjJ4);
        PjJ pjJ5 = PjJ.SHA512;
        QN3 qn35 = QN3.A05;
        mapA0w3.put(pjJ5, qn35);
        mapA0w4.put(qn35, pjJ5);
        Map mapUnmodifiableMap3 = Collections.unmodifiableMap(mapA0w3);
        Map mapUnmodifiableMap4 = Collections.unmodifiableMap(mapA0w4);
        C52760Psv c52760Psv2 = new C52760Psv();
        c52760Psv2.A00 = mapUnmodifiableMap3;
        c52760Psv2.A01 = mapUnmodifiableMap4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c52760Psv2;
        A05 = new C53453QHz(new REY(10), PPI.class);
        A04 = REX.A00(qrpA01, 10);
        A03 = new C53451QHx(new REU(11), PPG.class);
        A02 = RET.A00(qrpA01, 10);
    }

    public static C51966PQb A00(PPI parameters) {
        PPJ ppjA0C = AbstractC54628REk.A0C(C51966PQb.DEFAULT_INSTANCE);
        ((C51966PQb) PPJ.A00(ppjA0C)).tagSize_ = parameters.A01;
        C52760Psv c52760Psv = A00;
        QN3 qn3 = parameters.A02;
        Enum r2 = (Enum) c52760Psv.A01.get(qn3);
        if (r2 == null) {
            throw AbstractC50865Og0.A14(qn3, "Unable to convert object enum: ", AnonymousClass001.A0k());
        }
        PjJ pjJ = (PjJ) r2;
        C51966PQb c51966PQb = (C51966PQb) PPJ.A00(ppjA0C);
        if (pjJ == PjJ.UNRECOGNIZED) {
            throw AbstractC50863Ofy.A0e();
        }
        c51966PQb.hash_ = pjJ.value;
        return (C51966PQb) ppjA0C.A04();
    }
}
