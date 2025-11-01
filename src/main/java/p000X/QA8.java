package p000X;

/* loaded from: classes10.dex */
public abstract class QA8 {
    public static QRP A00(PPB ppb, Integer num) {
        C53531QMw c53531QMw = ppb.A01;
        if (c53531QMw == C53531QMw.A02) {
            return QCG.A00;
        }
        if (c53531QMw == C53531QMw.A01) {
            return AbstractC50864Ofz.A0i(num);
        }
        if (c53531QMw == C53531QMw.A03) {
            return AbstractC50864Ofz.A0j(num);
        }
        throw C18P.A0d(c53531QMw, "Unknown AesGcmSivParameters.Variant: ", AnonymousClass001.A0k());
    }
}
