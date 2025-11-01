package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.58G */
/* loaded from: classes4.dex */
public final class C58G extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC163557ke A00;

    public C58G() {
        super("ListItemLayout");
    }

    @NeverInline
    public static C58H A05(C41681s6 c41681s6) {
        return new C58H(c41681s6, new C58G());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        InterfaceC163557ke interfaceC163557ke = this.A00;
        C58I c58i = (C58I) C272118f.A01(82993);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2P(c58i.A00(c41681s6, interfaceC163557ke));
        anonymousClass273A01.A2A("list_item");
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
