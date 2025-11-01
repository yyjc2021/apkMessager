package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IUY extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44309KuU A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public IUY() {
        super("NTContainerComponent");
    }

    public static II8 A05(C41681s6 c41681s6) {
        IUY iuy = new IUY();
        II8 ii8 = new II8(iuy, c41681s6, 0, 0);
        ii8.A03 = new String[]{"bloksContext"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        ii8.A02 = bitSetA1D;
        ii8.A01 = iuy;
        ii8.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ii8;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IWV iwv = (IWV) AbstractC165617oR.A0K(c41681s6);
        C118825ig c118825ig = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A04;
        boolean z3 = this.A02;
        List list = iwv.A01;
        iwv.A00.A00 = c41681s6;
        AbstractC36939Hfp.A00(c118825ig);
        return AbstractC42003Jtb.A00(c41681s6, c118825ig, list, z, z2, z3);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWV();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        List listA04;
        IWV iwv = (IWV) abstractC64162vT;
        KEX kex = null;
        List list = null;
        C118825ig c118825ig = this.A01;
        InterfaceC44309KuU interfaceC44309KuU = this.A00;
        try {
            if (c118825ig == null) {
                C18960nH.A0E("NTContainerComponentSpec", "bloksContext is null in onCreateInitialState");
                if (interfaceC44309KuU != null) {
                    interfaceC44309KuU.BQM(AnonymousClass001.A0P("component is PreInitialized but initialTemplateContext is null"), null);
                }
            } else {
                KEX kex2 = new KEX();
                kex2.A00 = c41681s6;
                C40992JaM c40992JaMA03 = AbstractC42032JuC.A03(c118825ig);
                KK2 kk2A02 = AbstractC42032JuC.A02(c118825ig);
                synchronized (c40992JaMA03.A03) {
                    kk2A02.A02 = kex2;
                    listA04 = c40992JaMA03.A04();
                }
                list = listA04;
                kex = kex2;
            }
        } catch (Exception e) {
            if (c118825ig != null) {
                AbstractC41934Js0.A00(c118825ig, e);
            } else {
                C18960nH.A0H("NTContainerComponentSpec", "initialTemplateContext is null when trying to handle infra exception", e);
                if (interfaceC44309KuU != null) {
                    interfaceC44309KuU.BQM(e, null);
                }
            }
        }
        iwv.A00 = kex;
        iwv.A01 = list;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, Boolean.valueOf(this.A02), Boolean.valueOf(this.A03), Boolean.valueOf(this.A04), null, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
