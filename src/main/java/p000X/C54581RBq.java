package p000X;

import java.util.List;

/* renamed from: X.RBq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54581RBq implements InterfaceC55826RqM {
    public long A00;
    public long A01;
    public C53448QHu A02;
    public C53734QZx A03;
    public RB6 A04;
    public QYO A05;
    public C53783Qb5 A06;
    public C53783Qb5 A07;
    public QL6 A08;
    public boolean A09;
    public boolean A0A;

    public static final void A00(C54581RBq c54581RBq) {
        C53448QHu c53448QHu = c54581RBq.A02;
        if (c53448QHu == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c54581RBq.A09) {
            return;
        }
        c54581RBq.A09 = true;
        QL6 ql6 = c54581RBq.A08;
        if (ql6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        boolean z = !c53448QHu.A01;
        List list = ql6.A0C;
        if (list == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        List list2 = ql6.A0D;
        int i = 0;
        AbstractC54086QoK.A09(AnonymousClass001.A1P(list2.size(), list.size()), "Presentation time list and FrameBufferTexture time list should be the same");
        C53448QHu c53448QHu2 = ql6.A06;
        if (c53448QHu2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        long jA08 = !c53448QHu2.A01 ? ECI.A08(list2, AbstractC22353AkE.A05(list2, 1)) : 0L;
        int size = list.size();
        int i2 = size - 1;
        if (z) {
            i2 = size - 2;
            i = 1;
        }
        if (i > i2) {
            return;
        }
        while (true) {
            QL6.A00((QZg) list.get(i2), ql6, ECI.A08(list2, AbstractC22353AkE.A05(list2, 1) - i2) + jA08);
            if (i2 == i) {
                return;
            } else {
                i2--;
            }
        }
    }

    @Override // p000X.InterfaceC55826RqM
    public InterfaceC56003Ru7 AK3() {
        return new C54574RBj(this);
    }

    @Override // p000X.InterfaceC55826RqM
    public InterfaceC56014RuK AKF() {
        return new C54576RBl(this);
    }
}
