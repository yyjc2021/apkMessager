package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.List;

/* renamed from: X.Bza */
/* loaded from: classes6.dex */
public final class C25622Bza extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;
    public C89744Gn A01;
    public C89744Gn A02;
    public C89744Gn A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A04;

    public C25622Bza() {
        super("ViewPagerSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 != 239257522) {
            return null;
        }
        C44101wk c44101wk = (C44101wk) c89744Gn.A00.A00;
        Object obj2 = ((C2QO) obj).A01;
        C89744Gn c89744Gn2 = c44101wk.A0V() == null ? null : ((C25622Bza) c44101wk.A0V()).A02;
        C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
        C27075CoS c27075CoS = new C27075CoS();
        c27075CoS.A00 = obj2;
        return AbstractC22354AkF.A0d((C1GB) c89744Gn2.A00(c27075CoS), c2q5A0X);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0c(C44101wk c44101wk) {
        List list = this.A04;
        int i = this.A00;
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC90174Ip.A0I(c44101wk, i);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        C89744Gn c89744Gn;
        if (i4 < 0 || c44101wk.A0V() == null || (c89744Gn = ((C25622Bza) c44101wk.A0V()).A03) == null) {
            return;
        }
        C27076CoT c27076CoT = new C27076CoT();
        c27076CoT.A00 = i4;
        c89744Gn.A00(c27076CoT);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list = this.A04;
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q0 c2q0 = new C2Q0();
        c2q0.A05 = list;
        c2q0.A02 = AbstractC90174Ip.A0C(c44101wk, C25622Bza.class, "ViewPagerSection");
        if (c44101wk.A0V() != null) {
            c44101wk.A0V();
        }
        c2q0.A00 = null;
        c2q0.A01 = c44101wk.A0V() == null ? null : ((C25622Bza) c44101wk.A0V()).A01;
        c45131yYA0W.A01(c2q0);
        return c45131yYA0W.A00;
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
                C25622Bza c25622Bza = (C25622Bza) abstractC874845h;
                List list = this.A04;
                List list2 = c25622Bza.A04;
                if (list == null) {
                    if (list2 != null) {
                        return false;
                    }
                }
                if (this.A00 != c25622Bza.A00) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
