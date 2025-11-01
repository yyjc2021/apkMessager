package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

@Deprecated
/* renamed from: X.7Ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154777Ko extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C109665Cj A00;

    public C154777Ko() {
        super("MigEmptyTileLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C109665Cj c109665Cj = this.A00;
        C24750yX.A0I(c41681s6, c109665Cj);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A0p(1 - c109665Cj.A00.intValue() != 0 ? 36 : 32);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
