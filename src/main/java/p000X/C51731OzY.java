package p000X;

import com.google.common.collect.EvictingQueue;

/* renamed from: X.OzY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51731OzY extends AbstractC1919993c {
    public final /* synthetic */ C53465QIp A00;
    public final /* synthetic */ C8KY A01;
    public final /* synthetic */ boolean A02;

    public C51731OzY(C53465QIp c53465QIp, C8KY c8ky, boolean z) {
        this.A00 = c53465QIp;
        this.A01 = c8ky;
        this.A02 = z;
    }

    @Override // p000X.AbstractC1919993c
    public void A00() {
        C53465QIp c53465QIp = this.A00;
        if (c53465QIp != null) {
            QIi qIi = c53465QIp.A01;
            qIi.A02.clear();
            qIi.A00 = 0.0d;
            c53465QIp.A00 = 0L;
        }
        this.A01.A0d(null);
    }

    @Override // p000X.AbstractC1919993c
    public void A01() {
        String strValueOf;
        float size;
        EvictingQueue evictingQueue;
        if (this.A02) {
            C53465QIp c53465QIp = this.A00;
            if (c53465QIp != null) {
                long jA01 = C273418w.A01(c53465QIp.A02.A0A);
                long j = c53465QIp.A00;
                long j2 = jA01 - j;
                c53465QIp.A00 = jA01;
                if (j != 0) {
                    QIi qIi = c53465QIp.A01;
                    double d = j2;
                    while (true) {
                        evictingQueue = qIi.A02;
                        C24750yX.A0B(evictingQueue);
                        if (!evictingQueue.isEmpty()) {
                            C03R c03r = (C03R) evictingQueue.peek();
                            C24750yX.A0F(c03r);
                            if (jA01 - AnonymousClass001.A07(c03r.second) <= qIi.A01) {
                                break;
                            }
                            double d2 = qIi.A00;
                            Object objRemove = evictingQueue.remove();
                            C24750yX.A0C(objRemove);
                            qIi.A00 = d2 - AbstractC50863Ofy.A01(((C03R) objRemove).first);
                        } else {
                            break;
                        }
                    }
                    if (evictingQueue.maxSize - evictingQueue.size() == 0) {
                        double d3 = qIi.A00;
                        Object objRemove2 = evictingQueue.remove();
                        C24750yX.A0C(objRemove2);
                        qIi.A00 = d3 - AbstractC50863Ofy.A01(((C03R) objRemove2).first);
                    }
                    if (evictingQueue.isEmpty()) {
                        qIi.A00 = 0.0d;
                    }
                    qIi.A00 += d;
                    evictingQueue.add(C18N.A17(Double.valueOf(d), Long.valueOf(jA01)));
                }
            }
            C8KY c8ky = this.A01;
            if (c53465QIp != null) {
                QIi qIi2 = c53465QIp.A01;
                if (qIi2.A02.isEmpty() || qIi2.A00 / r1.size() == 0.0d) {
                    size = 0.0f;
                } else {
                    size = 1000.0f / ((float) (qIi2.A02.isEmpty() ? 0.0d : qIi2.A00 / r1.size()));
                }
                strValueOf = String.valueOf(size);
            } else {
                strValueOf = null;
            }
            c8ky.A0d(strValueOf);
        }
    }
}
