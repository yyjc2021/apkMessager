package p000X;

import android.os.Looper;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class ITJ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Looper A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C142556le A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C4N1 A03;

    public ITJ() {
        super("SurfaceConfigComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0L() {
        return this.A01;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        IW5 iw5 = (IW5) AbstractC165617oR.A0K(c41681s6);
        c45111yWA00.A03(C142556le.class, this.A02);
        c45111yWA00.A03(C4N1.class, this.A03);
        c45111yWA00.A03(C2SY.class, iw5.A00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        return AbstractC165607oQ.A0e(this.A01, c41681s6).A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IW5();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        boolean z;
        IW5 iw5 = (IW5) abstractC64162vT;
        boolean z2 = false;
        Object objA02 = this.A03.A02("use_background_changeset");
        if (!(objA02 instanceof Boolean) || AnonymousClass001.A1U(objA02)) {
            z = true;
        } else {
            z = false;
            z2 = true;
        }
        iw5.A00 = new C2SY(new C44241wy(), null, null, z, z2);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        ITJ itj = (ITJ) super.makeShallowCopy();
        itj.A01 = AbstractC93754aD.A0R(itj.A01);
        return itj;
    }
}
