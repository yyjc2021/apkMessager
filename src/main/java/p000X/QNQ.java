package p000X;

/* loaded from: classes10.dex */
public abstract class QNQ {
    public final QNQ A00;
    public final Object A01;

    public QNQ(QNQ qnq, Object obj) {
        this.A00 = qnq;
        this.A01 = obj;
    }

    public void A00(Object obj) throws Exception {
        if (this instanceof PJb) {
            PJb pJb = (PJb) this;
            pJb.A00.A0P(obj, pJb.A01);
        } else {
            if (this instanceof PJd) {
                return;
            }
            PJc pJc = (PJc) this;
            pJc.A00.A03(obj, pJc.A01, ((QNQ) pJc).A01);
        }
    }
}
