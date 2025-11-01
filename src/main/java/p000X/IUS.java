package p000X;

import android.content.res.TypedArray;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes8.dex */
public final class IUS extends AbstractC63432tz {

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
    public FbUserSession A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C39067Ifd A07;
    public static final int A09 = EnumC41571rt.A1X.attr;
    public static final int A08 = EnumC41571rt.A20.attr;

    public IUS() {
        super("SurveyMessageComponent");
        this.A00 = A08;
        this.A01 = C01882._name_removed__res_0x7f190017;
        this.A02 = 0;
        this.A03 = A09;
        this.A04 = C01882._name_removed__res_0x7f1900c6;
        this.A05 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        C2IM c2imA05;
        Layout.Alignment alignment;
        String strA0o;
        C39067Ifd c39067Ifd = this.A07;
        int i2 = this.A04;
        int i3 = this.A03;
        int i4 = this.A05;
        int i5 = this.A01;
        int i6 = this.A00;
        int i7 = this.A02;
        if (!C18N.A1X(C1CO.A08(), 36310697198814470L) || c39067Ifd.A01.B8R().isEmpty()) {
            i = 0;
            c2imA05 = C2IK.A05(c41681s6, 0);
            alignment = Layout.Alignment.ALIGN_NORMAL;
            c2imA05.A2w(alignment);
            c2imA05.A34(((HT4) c39067Ifd.A01).A0k());
        } else {
            L0T l0t = c39067Ifd.A01;
            String strA0k = ((HT4) l0t).A0k();
            if (strA0k != null) {
                SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA0k);
                C4GG it = l0t.B8R().iterator();
                while (it.hasNext()) {
                    L0S l0s = (L0S) it.next();
                    C58462jc c58462jcAmP = l0s.AmP();
                    if (c58462jcAmP != null && (strA0o = c58462jcAmP.A0o()) != null) {
                        URLSpan uRLSpan = new URLSpan(strA0o);
                        TreeJNI treeJNI = (TreeJNI) l0s;
                        int iA02 = ECG.A02(treeJNI);
                        spannableStringBuilderA0A.setSpan(uRLSpan, iA02, iA02 + ECG.A01(treeJNI), 18);
                    }
                }
                i = 0;
                c2imA05 = C2IK.A05(c41681s6, 0);
                alignment = Layout.Alignment.ALIGN_NORMAL;
                c2imA05.A2w(alignment);
                c2imA05.A34(spannableStringBuilderA0A);
            }
        }
        c2imA05.A2t(i5);
        c2imA05.A2p(i6);
        c2imA05.A2u(i7);
        C2IK c2ikA2N = c2imA05.A2N();
        C26u c26uA0g = AbstractC36436HSr.A0g(c41681s6, i);
        c26uA0g.A21(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f19000e);
        c26uA0g.A21(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f19000e);
        c26uA0g.A1M(C01882._name_removed__res_0x7f190009);
        C2IM c2imA052 = C2IK.A05(c41681s6, i);
        c2imA052.A34(((HT4) c39067Ifd.A00).A0k());
        c2imA052.A2p(i3);
        c2imA052.A2t(i2);
        c2imA052.A0s(20.0f);
        c2imA052.A1M(C01882._name_removed__res_0x7f19001b);
        c2imA052.A2u(i4);
        c2imA052.A2w(alignment);
        c26uA0g.A2P(c2imA052.A2N());
        return AbstractC165607oQ.A0X(c26uA0g, c2ikA2N);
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
            if (index == 10) {
                numA0a = AbstractC36440HSv.A0a(typedArrayA03, index, C01882._name_removed__res_0x7f1900c6);
            } else if (index == 9) {
                numA0a2 = AbstractC36440HSv.A0a(typedArrayA03, index, A09);
            } else if (index == 11) {
                numA0c = AbstractC36440HSv.A0c(typedArrayA03, index, 0);
            } else if (index == 7) {
                numA0a3 = AbstractC36440HSv.A0a(typedArrayA03, index, C01882._name_removed__res_0x7f190017);
            } else if (index == 6) {
                numA0a4 = AbstractC36440HSv.A0a(typedArrayA03, index, A08);
            } else if (index == 8) {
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
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A06, this.A07, Integer.valueOf(this.A03), Integer.valueOf(this.A04), Integer.valueOf(this.A05)};
    }
}
