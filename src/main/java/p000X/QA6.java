package p000X;

/* loaded from: classes10.dex */
public abstract class QA6 {
    public static QRP A00(PP8 pp8, Integer num) {
        C53530QMv c53530QMv = pp8.A03;
        if (c53530QMv == C53530QMv.A02) {
            return QCG.A00;
        }
        if (c53530QMv == C53530QMv.A01) {
            return AbstractC50864Ofz.A0i(num);
        }
        if (c53530QMv == C53530QMv.A03) {
            return AbstractC50864Ofz.A0j(num);
        }
        throw C18P.A0d(c53530QMv, "Unknown AesGcmParameters.Variant: ", AnonymousClass001.A0k());
    }
}
