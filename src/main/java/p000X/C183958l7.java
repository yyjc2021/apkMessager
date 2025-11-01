package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.8l7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183958l7 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    public C183958l7() {
        super("ProgressSpinnerListItem");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A00;
        int i2 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0q(100.0f);
        anonymousClass273A01.A19(i2);
        anonymousClass273A01.A2R(C28u.CENTER);
        anonymousClass273A01.A2S(EnumC49622Gn.CENTER);
        C57702iD c57702iDA05 = C57692iC.A05(c41681s6);
        c57702iDA05.A19(i);
        c57702iDA05.A1J(i);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c57702iDA05.A0D();
        }
        anonymousClass273A01.A2P(c57702iDA05.A01);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return AnonymousClass001.A1a(Integer.valueOf(this.A00), this.A01);
    }
}
