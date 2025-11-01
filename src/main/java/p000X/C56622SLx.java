package p000X;

import android.graphics.Rect;
import java.util.List;
import java.util.Set;

/* renamed from: X.SLx */
/* loaded from: classes11.dex */
public final class C56622SLx extends N3S {
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0142, code lost:
    
        r4 = new android.graphics.Rect(0, 0, r6.width(), r6.height());
     */
    @Override // p000X.N3S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC58375TCb A00(NMM nmm) {
        Rect rect;
        int i;
        if (TWF.A0E(nmm)) {
            MZI mziA0d = nmm.A0d();
            SX7 sx7 = SX7.A0d;
            Object objA00 = mziA0d.A00(sx7);
            String strA00 = C18M.A00(1);
            C24750yX.A0K(objA00, strA00);
            boolean zA1U = AnonymousClass001.A1U(objA00);
            MZI mziA0d2 = nmm.A0d();
            SX7 sx72 = SX7.A0i;
            Object objA002 = mziA0d2.A00(sx72);
            C24750yX.A0K(objA002, strA00);
            boolean zA1U2 = AnonymousClass001.A1U(objA002);
            if (zA1U || zA1U2) {
                boolean zA0H = TWF.A0H(sx7, AbstractC56225RyY.A0p(nmm));
                boolean zA0H2 = TWF.A0H(sx72, AbstractC56225RyY.A0q(nmm));
                if (zA0H || zA0H2) {
                    int iA00 = TWF.A00(SX7.A1T, AbstractC56225RyY.A0q(nmm));
                    Number number = (Number) nmm.A0d().A00(SX7.A1Q);
                    Rect rectA0n = nmm.A0n();
                    C24750yX.A0C(rectA0n);
                    NMM nmmA0Z = nmm.A0Z();
                    while (true) {
                        if (nmmA0Z == null || !TWF.A0D(nmmA0Z)) {
                            break;
                        }
                        List list = (List) nmmA0Z.A0d().A00(SX7.A1Y);
                        if (list != null && !list.isEmpty()) {
                            int size = list.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                C57144Sgw c57144Sgw = (C57144Sgw) list.get(i2);
                                Long l = c57144Sgw.A02;
                                C24750yX.A0B(l);
                                long jLongValue = l.longValue();
                                SX7 sx73 = c57144Sgw.A01;
                                if (sx73 != null) {
                                    int iOrdinal = sx73.ordinal();
                                    if (iOrdinal == 82) {
                                        i = (iA00 > jLongValue ? 1 : (iA00 == jLongValue ? 0 : -1));
                                    } else if (iOrdinal == 80 && number != null) {
                                        i = (jLongValue > number.longValue() ? 1 : (jLongValue == number.longValue() ? 0 : -1));
                                    }
                                    if (i == 0) {
                                        Rect rectA0n2 = nmmA0Z.A0n();
                                        C24750yX.A0C(rectA0n2);
                                        int i3 = rectA0n.left - rectA0n2.left;
                                        int i4 = rectA0n.top - rectA0n2.top;
                                        Rect rectA0Y = c57144Sgw.A00;
                                        if (rectA0Y == null) {
                                            rectA0Y = AbstractC36435HSq.A0Y();
                                        }
                                        int i5 = rectA0Y.left - i3;
                                        int i6 = rectA0Y.top - i4;
                                        rect = new Rect(i5, i6, rectA0Y.width() + i5, rectA0Y.height() + i6);
                                    }
                                }
                            }
                        }
                        nmmA0Z = nmmA0Z.A0Z();
                    }
                    if (rect.width() != 0 && rect.height() != 0) {
                        nmm.A0d().A01(SX7.A1H, rect);
                        Object objA003 = nmm.A0d().A00(SX7.A1C);
                        C24750yX.A0K(objA003, AbstractC76793hO.A00(0));
                        float fA00 = C18N.A00(objA003);
                        float fHeight = rect.height() / fA00;
                        if (rect.width() / fA00 >= 44.0f && fHeight >= 44.0f) {
                            SM1 sm1 = new SM1();
                            AbstractC58375TCb.A00(this, sm1, nmm);
                            return sm1;
                        }
                        C56624SLz c56624SLz = new C56624SLz();
                        AbstractC58375TCb.A00(this, c56624SLz, nmm);
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(44.0f);
                        sbA0k.append("dp x ");
                        sbA0k.append(44.0f);
                        c56624SLz.A02 = C24750yX.A07(AbstractC10760Rg.A0a("Make sure that tap targets are at least ", AnonymousClass001.A0e("dp", sbA0k), '.'));
                        return c56624SLz;
                    }
                }
            }
        }
        SM0 sm0 = new SM0();
        AbstractC58375TCb.A00(this, sm0, nmm);
        return sm0;
    }

    @Override // p000X.N3S
    public String A01() {
        return "SMALL_TAP_TARGET";
    }

    @Override // p000X.N3S
    public List A02() {
        return C24750yX.A07(SUN.VIEW);
    }

    @Override // p000X.N3S
    public Set A03() {
        Set setA06 = AbstractC23750vr.A06(SX7.A1R, SX7.A1Q, SX7.A1T, SX7.A1Y, SX7.A0d, SX7.A0i, SX7.A1C);
        setA06.addAll(TWF.A03);
        return setA06;
    }
}
