package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.KpP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44027KpP extends C0RQ implements Function2 {
    public static final C44027KpP A00 = new C44027KpP();

    public C44027KpP() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        J8E j8e = (J8E) obj2;
        C24750yX.A0I(obj, j8e);
        C42500K9y c42500K9y = ((C38754IXr) j8e).A00;
        Object obj3 = c42500K9y.A0J;
        synchronized (obj3) {
            IXB ixb = c42500K9y.A06;
            if (ixb != null) {
                c42500K9y.A0G.Co1(ixb);
                c42500K9y.A06 = null;
            }
        }
        synchronized (obj3) {
            IXA ixa = c42500K9y.A05;
            if (ixa != null) {
                c42500K9y.A0G.Co1(ixa);
                c42500K9y.A05 = null;
            }
        }
        synchronized (c42500K9y) {
            c42500K9y.A0O = 0;
            c42500K9y.A0R = null;
            c42500K9y.A0Q = null;
            c42500K9y.A0P = AbstractC22352AkD.A0P();
            c42500K9y.A0S = null;
            c42500K9y.A0M.set(null);
        }
        return C0Es.A00;
    }
}
