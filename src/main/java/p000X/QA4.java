package p000X;

/* loaded from: classes10.dex */
public abstract class QA4 {
    public static QRP A00(PP7 pp7, Integer num) {
        C53529QMu c53529QMu = pp7.A03;
        if (c53529QMu == C53529QMu.A02) {
            return QCG.A00;
        }
        if (c53529QMu == C53529QMu.A01) {
            return AbstractC50864Ofz.A0i(num);
        }
        if (c53529QMu == C53529QMu.A03) {
            return AbstractC50864Ofz.A0j(num);
        }
        throw C18P.A0d(c53529QMu, "Unknown AesEaxParameters.Variant: ", AnonymousClass001.A0k());
    }
}
