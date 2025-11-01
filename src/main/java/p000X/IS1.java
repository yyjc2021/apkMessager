package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class IS1 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_TEXT)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    public IS1() {
        super("NTDeprecatedButtonContentComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        anonymousClass273A0S.A2U();
        anonymousClass273A0S.A2V();
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A36(false);
        c2imA05.A34(str);
        c2imA05.A2s(i);
        c2imA05.A2o(i2);
        anonymousClass273A0S.A2O(c2imA05);
        return anonymousClass273A0S.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return C18O.A1a(this.A02, Integer.valueOf(this.A00), this.A01);
    }
}
