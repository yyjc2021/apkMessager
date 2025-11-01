package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.9P0 */
/* loaded from: classes5.dex */
public final class C9P0 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    public C9P0() {
        super("OverlayPhotoAttributionIconComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2S(i);
        c2ggA05.A0R();
        c2ggA05.A0p(72.0f);
        c2ggA05.A0a(36.0f);
        return AbstractC165617oR.A0C(c2ggA05);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return AnonymousClass001.A1Z(this.A00);
    }
}
