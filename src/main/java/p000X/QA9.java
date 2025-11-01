package p000X;

/* loaded from: classes10.dex */
public abstract class QA9 {
    public static QRP A00(PPD ppd, Integer num) {
        C53534QMz c53534QMz = ppd.A01;
        if (c53534QMz == C53534QMz.A02) {
            return QCG.A00;
        }
        if (c53534QMz == C53534QMz.A01) {
            return AbstractC50864Ofz.A0i(num);
        }
        if (c53534QMz == C53534QMz.A03) {
            return AbstractC50864Ofz.A0j(num);
        }
        throw C18P.A0d(c53534QMz, "Unknown AesSivParameters.Variant: ", AnonymousClass001.A0k());
    }
}
