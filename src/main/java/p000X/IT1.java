package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class IT1 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public IT1() {
        super("NativeTemplatesForEachChildComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IWX iwx = (IWX) AbstractC165617oR.A0K(c41681s6);
        C118825ig c118825ig = this.A01;
        L02 l02 = iwx.A01;
        iwx.A00.A00 = c41681s6;
        return C36597Ha8.A01(c41681s6, l02, c118825ig);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWX();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWX iwx = (IWX) abstractC64162vT;
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        KEZ kez = new KEZ();
        kez.A00 = c41681s6;
        AbstractC42032JuC.A02(c118825ig).A02 = kez;
        iwx.A01 = l02;
        iwx.A00 = kez;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
