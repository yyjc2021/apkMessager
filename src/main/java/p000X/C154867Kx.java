package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.7Kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154867Kx extends AbstractC63432tz {

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5EK A01;

    public C154867Kx() {
        super("SettingListItemDecorationLayout");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1803022739) {
            C5EK c5ek = ((C154867Kx) c89744Gn.A00.A01).A01;
            C24750yX.A0G(c5ek, 1);
            c5ek.A00.CeS(c5ek.A01);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A00;
        C24750yX.A0I(c41681s6, c1gb);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2P(c1gb);
        anonymousClass273A01.A1l(c41681s6.A0C(C154867Kx.class, "SettingListItemDecorationLayout"));
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C154867Kx c154867Kx = (C154867Kx) super.makeShallowCopy();
        c154867Kx.A00 = AbstractC93754aD.A0R(c154867Kx.A00);
        return c154867Kx;
    }
}
