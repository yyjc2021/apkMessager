package p000X;

/* renamed from: X.2Pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51492Pt extends AbstractC874845h {
    public C51492Pt() {
        super("TopScrollPositionHackSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C24750yX.A0G(c44101wk, 0);
        C45131yY c45131yY = new C45131yY();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C51542Pz c51542PzA05 = C51532Py.A05(c44101wk);
        c51542PzA05.A2R(0);
        c51542PzA05.A2Q(0);
        c51542PzA05.A00.A02 = 1;
        c51502PvA00.A04(c51542PzA05);
        c45131yY.A00(c51502PvA00);
        C45141yZ c45141yZ = c45131yY.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            return abstractC874845h != null && getClass() == abstractC874845h.getClass();
        }
        return true;
    }
}
