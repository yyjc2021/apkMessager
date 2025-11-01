package p000X;

import java.security.GeneralSecurityException;

/* loaded from: classes10.dex */
public final class QO1 {
    public final PjI A00;
    public final InterfaceC55583Rkq A01;
    public final Class A02;
    public final String A03;

    public QO1(PjI typeUrl, InterfaceC55583Rkq primitiveClass, Class keyMaterialType, String protobufKeyParser) {
        this.A01 = primitiveClass;
        this.A03 = protobufKeyParser;
        this.A02 = keyMaterialType;
        this.A00 = typeUrl;
    }

    public final C51967PQc A00(RKR serializedKeyFormat) throws GeneralSecurityException {
        PQ3 pq3 = (PQ3) AbstractC54628REk.A0C(C51968PQd.DEFAULT_INSTANCE);
        pq3.A09(this.A03);
        pq3.A08(serializedKeyFormat);
        pq3.A07(PjK.RAW);
        C54618REa c54618REaA00 = C54618REa.A00((C51968PQd) pq3.A04());
        C54042Qmq c54042Qmq = C54042Qmq.A01;
        return AbstractC54628REk.A0A((C54619REb) c54042Qmq.A06(Qi1.A00(c54042Qmq.A05(c54618REaA00), Qi1.A02)));
    }
}
