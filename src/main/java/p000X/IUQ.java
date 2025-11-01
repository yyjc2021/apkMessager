package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IUQ extends AbstractC63432tz {

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC41993JtO A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC41993JtO A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC41993JtO A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC41993JtO A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public IUQ() {
        super("NTActionDelegateComponent");
        this.A06 = true;
    }

    public static IJY A05(C41681s6 c41681s6) {
        IUQ iuq = new IUQ();
        IJY ijy = new IJY(iuq, c41681s6, 0, 0);
        ijy.A03 = new String[]{"component"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        ijy.A02 = bitSetA1D;
        ijy.A01 = iuq;
        ijy.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ijy;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        AbstractC41993JtO abstractC41993JtO;
        switch (c89744Gn.A01) {
            case -1864886760:
            case 1128539692:
                abstractC41993JtO = (AbstractC41993JtO) c89744Gn.A03[0];
                abstractC41993JtO.A06();
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case -13054308:
                ((AbstractC41993JtO) c89744Gn.A03[0]).A06();
                z = true;
                break;
            case 59939160:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                abstractC41993JtO = (AbstractC41993JtO) c89744Gn.A03[0];
                c41681s6.A0L(InterfaceC44111KrH.class);
                abstractC41993JtO.A06();
                break;
            case 90214667:
                z = true;
                break;
            case 440203301:
                z = false;
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A00;
        AbstractC41993JtO abstractC41993JtO = this.A04;
        AbstractC41993JtO abstractC41993JtO2 = this.A03;
        AbstractC41993JtO abstractC41993JtO3 = this.A01;
        AbstractC41993JtO abstractC41993JtO4 = this.A02;
        boolean z = this.A06;
        boolean z2 = this.A05;
        C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb, c41681s6);
        if (z) {
            if (z2) {
                c2goA0e.A1e(c41681s6.A0E(IUQ.class, "NTActionDelegateComponent", 90214667));
            }
            if (abstractC41993JtO != null) {
                c2goA0e.A1a(c41681s6.A0G(IUQ.class, "NTActionDelegateComponent", new Object[]{abstractC41993JtO}, 59939160));
            }
            if (abstractC41993JtO2 != null) {
                c2goA0e.A1g(c41681s6.A0G(IUQ.class, "NTActionDelegateComponent", new Object[]{abstractC41993JtO2}, -13054308));
            }
        } else {
            c2goA0e.A1i(c41681s6.A0E(IUQ.class, "NTActionDelegateComponent", 440203301));
            c2goA0e.A1e(c41681s6.A0E(IUQ.class, "NTActionDelegateComponent", 90214667));
        }
        if (abstractC41993JtO3 != null) {
            c2goA0e.A1l(c41681s6.A0G(IUQ.class, "NTActionDelegateComponent", new Object[]{abstractC41993JtO3}, 1128539692));
        }
        if (abstractC41993JtO4 != null) {
            c2goA0e.A1f(c41681s6.A0G(IUQ.class, "NTActionDelegateComponent", new Object[]{abstractC41993JtO4}, -1864886760));
        }
        return c2goA0e.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, Boolean.valueOf(this.A05), this.A02, Boolean.valueOf(this.A06), this.A03, this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        IUQ iuq = (IUQ) super.makeShallowCopy();
        iuq.A00 = AbstractC93754aD.A0R(iuq.A00);
        return iuq;
    }
}
