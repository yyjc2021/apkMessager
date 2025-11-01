package p000X;

import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* renamed from: X.ISp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38623ISp extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40334JAd A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JIY A01;
    public C52052Sj A02;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A03;

    public C38623ISp() {
        super("FDSTetraTableImplComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C40334JAd c40334JAd = this.A00;
        JIY jiy = this.A01;
        ImmutableList immutableList = this.A03;
        C24750yX.A0I(c41681s6, c40334JAd);
        C24750yX.A0G(jiy, 3);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0y(8.0f);
        c26uA00.A0x(8.0f);
        if (immutableList != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                c26uA00.A2O(((InterfaceC44609KzT) c4ggA0e.next()).ACd(c40334JAd));
            }
        }
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 != 550255438) {
            return null;
        }
        C41681s6 c41681s6 = c52052Sj.A00;
        C40334JAd c40334JAd = ((C38623ISp) c52052Sj.A01).A00;
        c41681s6.A0L(ContextChain.class);
        C24750yX.A0G(c40334JAd, 1);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0v(8.0f);
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A02;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, null, C18N.A0g(), this.A03, this.A01};
    }
}
