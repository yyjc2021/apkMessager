package p000X;

/* loaded from: classes10.dex */
public abstract class QAB {
    public static QRP A00(PPH pph, Integer num) {
        QN0 qn0 = pph.A02;
        if (qn0 == QN0.A03) {
            return QCG.A00;
        }
        if (qn0 == QN0.A02 || qn0 == QN0.A01) {
            return AbstractC50864Ofz.A0i(num);
        }
        if (qn0 == QN0.A04) {
            return AbstractC50864Ofz.A0j(num);
        }
        throw C18P.A0d(qn0, "Unknown AesCmacParametersParameters.Variant: ", AnonymousClass001.A0k());
    }
}
