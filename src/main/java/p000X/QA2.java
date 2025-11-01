package p000X;

/* loaded from: classes10.dex */
public abstract class QA2 {
    public static QRP A00(PPA ppa, Integer num) {
        C53528QMt c53528QMt = ppa.A05;
        if (c53528QMt == C53528QMt.A02) {
            return QCG.A00;
        }
        if (c53528QMt == C53528QMt.A01) {
            return AbstractC50864Ofz.A0i(num);
        }
        if (c53528QMt == C53528QMt.A03) {
            return AbstractC50864Ofz.A0j(num);
        }
        throw C18P.A0d(c53528QMt, "Unknown AesCtrHmacAeadParameters.Variant: ", AnonymousClass001.A0k());
    }
}
