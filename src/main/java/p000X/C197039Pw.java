package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197039Pw extends AbstractC63432tz {
    public static final BTS A06 = new BTS((List) null, 3);

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BTS A03;
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C70M A05;

    public C197039Pw() {
        super("MentionsResultsComponent");
        this.A00 = -7829368;
        this.A03 = A06;
        this.A01 = -9473418;
        this.A02 = -16250871;
    }

    public static C9JI A05(C41681s6 c41681s6) {
        C197039Pw c197039Pw = new C197039Pw();
        C9JI c9ji = new C9JI(c197039Pw, c41681s6, 0, 0);
        c9ji.A03 = new String[]{"layout"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c9ji.A02 = bitSetA1D;
        c9ji.A01 = c197039Pw;
        c9ji.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9ji;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C51532Py c51532PyA2N;
        C70M c70m = this.A05;
        BTS bts = this.A03;
        int i = this.A00;
        int i2 = this.A02;
        int i3 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0H(c70m, 1, bts);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0T();
        if (((List) bts.A00).isEmpty() && ((List) bts.A01).isEmpty() && AbstractC165607oQ.A1a(c70m.A01)) {
            c51532PyA2N = null;
        } else {
            C51542Pz c51542PzA05 = C51532Py.A05(c41681s6);
            c51542PzA05.A0T();
            c51542PzA05.A2R(0);
            c51542PzA05.A2Q(i);
            c51542PzA05.A00.A02 = 1;
            c51532PyA2N = c51542PzA05.A2N();
        }
        c26uA00.A2P(c51532PyA2N);
        for (C196479Nq c196479Nq : (List) bts.A00) {
            if (c70m.A00.contains(c196479Nq.A04)) {
                c26uA00.A2P(c196479Nq);
            }
        }
        ImmutableList immutableList = c70m.A01;
        C24750yX.A0C(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            C5W0 c5w0 = (C5W0) it.next();
            C24750yX.A0F(c5w0);
            C22405Al5 c22405Al5 = new C22405Al5(c41681s6, 12);
            C24750yX.A0G(c5w0, 1);
            C9NB c9nb = new C9NB();
            c9nb.A02 = c5w0;
            c9nb.A01 = i2;
            c9nb.A00 = i3;
            c9nb.A03 = c22405Al5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26uA00.A2P(c9nb);
        }
        for (C196479Nq c196479Nq2 : (List) bts.A01) {
            if (c70m.A00.contains(c196479Nq2.A04)) {
                c26uA00.A2P(c196479Nq2);
            }
        }
        c22826AsKA05.A2R(c26uA00.A00);
        return c22826AsKA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, Integer.valueOf(this.A00), this.A03, Integer.valueOf(this.A01), Integer.valueOf(this.A02)};
    }
}
