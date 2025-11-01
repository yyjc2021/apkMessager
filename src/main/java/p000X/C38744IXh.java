package p000X;

import android.util.Pair;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IXh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38744IXh extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44309KuU A00;
    public C118825ig A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A03;

    public C38744IXh() {
        super("NTSubTreeSection");
    }

    public static IXJ A00(C44101wk c44101wk) {
        C38744IXh c38744IXh = new C38744IXh();
        IXJ ixj = new IXJ(c38744IXh, c44101wk);
        ixj.A03 = new String[]{"bloksContext", "templates"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        ixj.A02 = bitSetA1D;
        ixj.A01 = c38744IXh;
        ixj.A00 = c44101wk;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ixj;
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == 239257522) {
            C44101wk c44101wk = (C44101wk) c89744Gn.A00.A00;
            Pair pair = (Pair) ((C2QO) obj).A01;
            AbstractC93744aC.A17(c44101wk.A0C);
            return AbstractC42003Jtb.A01(pair, c44101wk);
        }
        if (i != 1171108835) {
            return null;
        }
        C2QD c2qd = (C2QD) obj;
        return Boolean.valueOf(AnonymousClass001.A1P(((L02) ((Pair) c2qd.A01).first).Aeo(), ((L02) ((Pair) c2qd.A00).first).Aeo()));
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0S(AbstractC874845h abstractC874845h) {
        return ((C38744IXh) abstractC874845h).A01;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Y(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        ((C38744IXh) abstractC874845h2).A01 = ((C38744IXh) abstractC874845h).A01;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0b(C44101wk c44101wk) {
        this.A01 = this.A02;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C45131yY c45131yYA0W;
        List list = this.A03;
        C118825ig c118825ig = this.A02;
        InterfaceC44309KuU interfaceC44309KuU = this.A00;
        if (c118825ig == null) {
            if (interfaceC44309KuU != null) {
                interfaceC44309KuU.BQM(AnonymousClass001.A0R("NTSubTreeSectionSpec: BloksContext is null in onCreateInitialState."), "NTSubTreeSectionSpec");
            }
            c45131yYA0W = AbstractC22352AkD.A0W();
        } else {
            AbstractC41934Js0.A03(c118825ig, "NTSubTreeSection.createChildren");
            ArrayList arrayListA02 = AbstractC42003Jtb.A02(c118825ig, list);
            c45131yYA0W = AbstractC22352AkD.A0W();
            C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, arrayListA02);
            c2q1A0U.A05(AbstractC90174Ip.A0C(c44101wk, C38744IXh.class, "NTSubTreeSection"));
            c2q1A0U.A04(AbstractC90174Ip.A08(c44101wk, C38744IXh.class, "NTSubTreeSection"));
            c45131yYA0W.A00(c2q1A0U);
        }
        return c45131yYA0W.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C38744IXh c38744IXh = (C38744IXh) abstractC874845h;
                C118825ig c118825ig = this.A02;
                C118825ig c118825ig2 = c38744IXh.A02;
                if (c118825ig == null) {
                    if (c118825ig2 != null) {
                        return false;
                    }
                }
                InterfaceC44309KuU interfaceC44309KuU = this.A00;
                InterfaceC44309KuU interfaceC44309KuU2 = c38744IXh.A00;
                if (interfaceC44309KuU != null) {
                    if (!interfaceC44309KuU.equals(interfaceC44309KuU2)) {
                        return false;
                    }
                } else if (interfaceC44309KuU2 != null) {
                    return false;
                }
                List list = this.A03;
                List list2 = c38744IXh.A03;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
