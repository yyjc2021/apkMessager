package p000X;

/* loaded from: classes10.dex */
public abstract class P3Q extends QQJ {
    public QQJ A00;

    public void A06() {
        QPv qPv;
        if (this instanceof C51660OxD) {
            qPv = ((C51660OxD) this).A02;
        } else {
            if (!(this instanceof C51658OxB)) {
                if (this instanceof C51657OxA) {
                    C51657OxA c51657OxA = (C51657OxA) this;
                    c51657OxA.A01.A00 = c51657OxA.A00;
                    return;
                }
                return;
            }
            C51658OxB c51658OxB = (C51658OxB) this;
            if (2 - c51658OxB.f3105$t != 0) {
                return;
            } else {
                qPv = (QPv) c51658OxB.A00;
            }
        }
        R7P r7p = qPv.A00;
        r7p.A01();
        r7p.A06 = false;
        r7p.A00 = null;
    }
}
