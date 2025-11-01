package p000X;

import android.content.res.TypedArray;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVO extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC39072Ifi A06;
    public static final int A08 = EnumC41571rt.A1X.attr;
    public static final int A07 = EnumC41571rt.A1D.attr;

    public IVO() {
        super("SurveyQuestionTitleComponent");
        this.A00 = A07;
        this.A01 = C01882._name_removed__res_0x7f190030;
        this.A02 = 0;
        this.A03 = A08;
        this.A04 = C01882._name_removed__res_0x7f1900c6;
        this.A05 = 0;
    }

    public static C38370IIt A05(C41681s6 c41681s6, int i) {
        IVO ivo = new IVO();
        C38370IIt c38370IIt = new C38370IIt(ivo, c41681s6, 0, i);
        c38370IIt.A03 = new String[]{"question"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c38370IIt.A02 = bitSetA1D;
        c38370IIt.A01 = ivo;
        c38370IIt.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38370IIt;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2IK c2ikA2N;
        AbstractC39072Ifi abstractC39072Ifi = this.A06;
        int i = this.A04;
        int i2 = this.A03;
        int i3 = this.A05;
        int i4 = this.A01;
        int i5 = this.A00;
        int i6 = this.A02;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2V();
        c26uA01.A2Q(C28u.CENTER);
        c26uA01.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f190009);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c26uA01.A1z(anonymousClass277, 2132344911);
        c26uA01.A1z(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f19000e);
        c26uA01.A1z(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f19000e);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A34(((HT4) abstractC39072Ifi.A00).A0k());
        c2imA05.A2t(i);
        c2imA05.A2p(i2);
        c2imA05.A2u(i3);
        c2imA05.A1s(anonymousClass277, 2.0f);
        c26uA01.A2P(c2imA05.A2N());
        if (abstractC39072Ifi.A01) {
            C2IM c2imA052 = C2IK.A05(c41681s6, 0);
            c2imA052.A2r(2132031377);
            c2imA052.A2t(i4);
            c2imA052.A2p(i5);
            c2imA052.A2u(i6);
            c2ikA2N = c2imA052.A2N();
        } else {
            c2ikA2N = null;
        }
        return AbstractC165607oQ.A0X(c26uA01, c2ikA2N);
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        Integer numA0a = null;
        Integer numA0a2 = null;
        Integer numA0c = null;
        Integer numA0a3 = null;
        Integer numA0a4 = null;
        Integer numA0c2 = null;
        TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC43441vY.A21);
        for (int i = 0; i < typedArrayA03.getIndexCount(); i++) {
            int index = typedArrayA03.getIndex(i);
            if (index == 22) {
                numA0a = AbstractC36440HSv.A0a(typedArrayA03, index, C01882._name_removed__res_0x7f1900c6);
            } else if (index == 21) {
                numA0a2 = AbstractC36440HSv.A0a(typedArrayA03, index, A08);
            } else if (index == 23) {
                numA0c = AbstractC36440HSv.A0c(typedArrayA03, index, 0);
            } else if (index == 19) {
                numA0a3 = AbstractC36440HSv.A0a(typedArrayA03, index, C01882._name_removed__res_0x7f190030);
            } else if (index == 18) {
                numA0a4 = AbstractC36440HSv.A0a(typedArrayA03, index, A07);
            } else if (index == 20) {
                numA0c2 = AbstractC36440HSv.A0c(typedArrayA03, index, 0);
            }
        }
        typedArrayA03.recycle();
        if (numA0a != null) {
            this.A04 = numA0a.intValue();
        }
        if (numA0a2 != null) {
            this.A03 = numA0a2.intValue();
        }
        if (numA0c != null) {
            this.A05 = numA0c.intValue();
        }
        if (numA0a3 != null) {
            this.A01 = numA0a3.intValue();
        }
        if (numA0a4 != null) {
            this.A00 = numA0a4.intValue();
        }
        if (numA0c2 != null) {
            this.A02 = numA0c2.intValue();
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A06, Integer.valueOf(this.A03), Integer.valueOf(this.A04), Integer.valueOf(this.A05)};
    }
}
