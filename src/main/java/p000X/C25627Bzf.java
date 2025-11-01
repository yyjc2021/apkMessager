package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Bzf */
/* loaded from: classes6.dex */
public final class C25627Bzf extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2Q0 A01;

    public C25627Bzf() {
        super("ViewPagerHelperSection");
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C25515Bxr) abstractC64162vT2).A00 = ((C25515Bxr) abstractC64162vT).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        ((C25515Bxr) this.A03).A00 = new AtomicInteger(-1);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0c(C44101wk c44101wk) {
        int i = this.A00;
        if (i >= 0) {
            AbstractC90174Ip.A0I(c44101wk, i);
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        AtomicInteger atomicInteger = ((C25515Bxr) this.A03).A00;
        if (atomicInteger.get() == i4 || i4 < 0) {
            return;
        }
        atomicInteger.set(i4);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C2Q0 c2q0 = this.A01;
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        c45131yYA0W.A01(c2q0);
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C25515Bxr();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L31;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25627Bzf c25627Bzf = (C25627Bzf) abstractC874845h;
                C2Q0 c2q0 = this.A01;
                C2Q0 c2q02 = c25627Bzf.A01;
                if (c2q0 == null) {
                    if (c2q02 != null) {
                        return false;
                    }
                }
                if (this.A00 != c25627Bzf.A00) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
