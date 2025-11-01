package p000X;

import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class ISW extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C40601JKs A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40334JAd A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C37934I1e A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C37935I1f A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Runnable A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public ISW() {
        super("FDSActionCellImplComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            ISW isw = (ISW) c4aq;
            View.OnClickListener onClickListener = isw.A00;
            Runnable runnable = isw.A05;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            if (runnable != null) {
                runnable.run();
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence;
        C40334JAd c40334JAd = this.A02;
        C37935I1f c37935I1f = this.A04;
        boolean z = this.A06;
        C37934I1e c37934I1e = this.A03;
        C40601JKs c40601JKs = this.A01;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, c40334JAd, c37935I1f);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        CharSequence charSequence2 = c37935I1f.A02;
        if (charSequence2 != null) {
            AbstractC49542Gf.A08(charSequence2, sbA0k, false);
        }
        if (c37934I1e != null && (charSequence = c37934I1e.A02) != null) {
            AbstractC49542Gf.A08(charSequence, sbA0k, zA1a);
        }
        I1F i1f = new I1F(c41681s6);
        i1f.A09 = new C37938I1i(c37935I1f);
        i1f.A0s(EnumC39791Iuy.A04);
        if (c37934I1e != null) {
            i1f.A08 = new C37937I1h(c37934I1e);
        }
        i1f.A01 = c40601JKs;
        i1f.A0E = z;
        i1f.A0B = c41681s6.A0B(ISW.class, "FDSActionCellImplComponent");
        i1f.A0k(sbA0k.toString());
        i1f.A0D = "android.widget.Button";
        AbstractC88894Cm abstractC88894CmACd = i1f.ACd(c40334JAd);
        if (abstractC88894CmACd != null) {
            return abstractC88894CmACd.A2N();
        }
        return null;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, this.A04, this.A05, Boolean.valueOf(this.A06), this.A01, this.A00};
    }
}
