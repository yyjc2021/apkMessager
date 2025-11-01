package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.IXa */
/* loaded from: classes8.dex */
public final class C38737IXa extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC41993JtO A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC41993JtO A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC41993JtO A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A05;

    public C38737IXa() {
        super("NTHScrollRecyclerGroupSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != 239257522) {
            if (i != 1171108835) {
                return null;
            }
            C2QD c2qd = (C2QD) obj;
            L02 l02 = (L02) c2qd.A01;
            L02 l022 = (L02) c2qd.A00;
            C18P.A1I(l02, l022);
            return Boolean.valueOf(AnonymousClass001.A1P(l02.Aeo(), l022.Aeo()));
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        L02 l023 = (L02) ((C2QO) obj).A01;
        C118825ig c118825ig = ((C38737IXa) c4aq).A05;
        AbstractC93764aE.A0j(0, c41681s6, c118825ig, l023);
        try {
            C2Q5 c2q5 = new C2Q5();
            II7 ii7A05 = C38645ITl.A05(c41681s6);
            C38645ITl c38645ITl = ii7A05.A01;
            c38645ITl.A00 = l023;
            BitSet bitSet = ii7A05.A02;
            bitSet.set(1);
            c38645ITl.A01 = c118825ig;
            bitSet.set(0);
            c2q5.A03(ii7A05);
            return new C2Q6(c2q5);
        } catch (Exception e) {
            AbstractC41934Js0.A00(c118825ig, e);
            C2Q5 c2q52 = new C2Q5();
            IG4 ig4A05 = C38644ITk.A05(c41681s6);
            ig4A05.A0D();
            return AbstractC22354AkF.A0d(ig4A05.A01, c2q52);
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        C38725IWo c38725IWo = (C38725IWo) abstractC64162vT;
        C38725IWo c38725IWo2 = (C38725IWo) abstractC64162vT2;
        c38725IWo2.A00 = c38725IWo.A00;
        c38725IWo2.A02 = c38725IWo.A02;
        c38725IWo2.A01 = c38725IWo.A01;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C38725IWo c38725IWo = (C38725IWo) super.A03;
        AtomicInteger atomicInteger = new AtomicInteger(Integer.MAX_VALUE);
        AtomicInteger atomicInteger2 = new AtomicInteger(Integer.MIN_VALUE);
        c38725IWo.A02 = true;
        c38725IWo.A00 = atomicInteger;
        c38725IWo.A01 = atomicInteger2;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0c(C44101wk c44101wk) {
        C38725IWo c38725IWo = (C38725IWo) super.A03;
        L02 l02 = this.A04;
        boolean z = c38725IWo.A02;
        boolean zA0U = C24750yX.A0U(c44101wk, l02);
        if (z) {
            if (c44101wk.A0V() != null) {
                AbstractC22364AkP.A10(c44101wk, Boolean.valueOf(zA0U));
            }
            String string = l02.getString(57);
            if (string != null) {
                List listA09 = L02.A09(l02);
                C24750yX.A0C(listA09);
                int size = listA09.size();
                for (int i = 0; i < size; i++) {
                    if (string.equals(L02.A03(AbstractC36435HSq.A15(listA09, i)))) {
                        AbstractC90174Ip.A0I(c44101wk, i);
                        return;
                    }
                }
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        int i6 = i4;
        C38725IWo c38725IWo = (C38725IWo) super.A03;
        L02 l02 = this.A04;
        C118825ig c118825ig = this.A05;
        AbstractC41993JtO abstractC41993JtO = this.A03;
        AbstractC41993JtO abstractC41993JtO2 = this.A02;
        AbstractC41993JtO abstractC41993JtO3 = this.A01;
        int i7 = this.A00;
        AtomicInteger atomicInteger = c38725IWo.A00;
        AtomicInteger atomicInteger2 = c38725IWo.A01;
        C24750yX.A0G(c44101wk, 0);
        AbstractC22360AkL.A1P(l02, c118825ig);
        AbstractC22357AkI.A1Q(atomicInteger, 12, atomicInteger2);
        if (abstractC41993JtO2 != null) {
            try {
                int andSet = atomicInteger2.getAndSet(i2);
                int iMax = Math.max(Math.min(i3 - l02.getInt(63, 0), i3 - 1), 0);
                if (i2 >= iMax && andSet < iMax) {
                    abstractC41993JtO2.A06();
                }
            } catch (Exception e) {
                AbstractC41934Js0.A00(c118825ig, e);
                return;
            }
        }
        if (abstractC41993JtO != null) {
            int andSet2 = atomicInteger.getAndSet(i);
            int iMax2 = Math.max(Math.min(l02.getInt(66, 0), i3 - 1), 0);
            if (i <= iMax2 && andSet2 > iMax2) {
                abstractC41993JtO.A06();
            }
        }
        if (i7 != -1) {
            if (i7 != Integer.MAX_VALUE) {
                i = -1;
            } else {
                if (i4 != 0) {
                    i6 = i5 == i3 + (-1) ? i5 : (i + i2) / 2;
                }
                i = i6;
            }
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("currentIndex", Integer.valueOf(i));
        mapA0w.put("numItems", Integer.valueOf(i3));
        AbstractC22363AkO.A0X(l02, c118825ig).A00[1] = mapA0w;
        if (abstractC41993JtO3 != null) {
            abstractC41993JtO3.A06();
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        L02 l02 = this.A04;
        C24750yX.A0I(c44101wk, l02);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
        c2q1A00.A06(L02.A09(l02));
        c2q1A00.A05(AbstractC90174Ip.A0C(c44101wk, C38737IXa.class, "NTHScrollRecyclerGroupSection"));
        c2q1A00.A04(AbstractC90174Ip.A08(c44101wk, C38737IXa.class, "NTHScrollRecyclerGroupSection"));
        c45131yYA0W.A00(c2q1A00);
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C38725IWo();
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C38737IXa c38737IXa = (C38737IXa) abstractC874845h;
                C118825ig c118825ig = this.A05;
                C118825ig c118825ig2 = c38737IXa.A05;
                if (c118825ig != null) {
                    if (c118825ig.equals(c118825ig2)) {
                    }
                } else if (c118825ig2 != null) {
                    return false;
                }
                AbstractC41993JtO abstractC41993JtO = this.A01;
                AbstractC41993JtO abstractC41993JtO2 = c38737IXa.A01;
                if (abstractC41993JtO != null) {
                    if (!abstractC41993JtO.equals(abstractC41993JtO2)) {
                        return false;
                    }
                } else if (abstractC41993JtO2 != null) {
                    return false;
                }
                AbstractC41993JtO abstractC41993JtO3 = this.A02;
                AbstractC41993JtO abstractC41993JtO4 = c38737IXa.A02;
                if (abstractC41993JtO3 != null) {
                    if (!abstractC41993JtO3.equals(abstractC41993JtO4)) {
                        return false;
                    }
                } else if (abstractC41993JtO4 != null) {
                    return false;
                }
                AbstractC41993JtO abstractC41993JtO5 = this.A03;
                AbstractC41993JtO abstractC41993JtO6 = c38737IXa.A03;
                if (abstractC41993JtO5 != null) {
                    if (!abstractC41993JtO5.equals(abstractC41993JtO6)) {
                        return false;
                    }
                } else if (abstractC41993JtO6 != null) {
                    return false;
                }
                if (this.A00 == c38737IXa.A00) {
                    L02 l02 = this.A04;
                    L02 l022 = c38737IXa.A04;
                    if (l02 != null) {
                        if (!l02.equals(l022)) {
                            return false;
                        }
                    } else if (l022 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
