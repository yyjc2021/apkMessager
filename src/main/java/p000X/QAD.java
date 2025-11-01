package p000X;

/* loaded from: classes10.dex */
public abstract class QAD {
    public static QRP A00(PPI ppi, Integer num) {
        QN1 qn1 = ppi.A03;
        if (qn1 == QN1.A03) {
            return QCG.A00;
        }
        if (qn1 == QN1.A02 || qn1 == QN1.A01) {
            return AbstractC50864Ofz.A0i(num);
        }
        if (qn1 == QN1.A04) {
            return AbstractC50864Ofz.A0j(num);
        }
        throw C18P.A0d(qn1, "Unknown HmacParameters.Variant: ", AnonymousClass001.A0k());
    }
}
