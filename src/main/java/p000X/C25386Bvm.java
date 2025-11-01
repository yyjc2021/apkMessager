package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bvm */
/* loaded from: classes6.dex */
public final class C25386Bvm extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A0B("ProfileFeaturedPhotosGridComponentSpec");

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A02;

    public C25386Bvm() {
        super("ProfileFeaturedPhotosGridComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x003c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        C51762Ra c51762RaA05;
        ImmutableList immutableList = this.A02;
        MigColorScheme migColorScheme = this.A01;
        C89744Gn c89744Gn = this.A00;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A15(migColorScheme.AeB());
        c26uA01.A10(10.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c26uA01.A1t(anonymousClass277, 0.0f);
        c26uA01.A0T();
        int i2 = 0;
        boolean zA1R = AbstractC93754aD.A1R(immutableList.size() % 2);
        while (i2 < immutableList.size()) {
            int i3 = i2;
            if (i2 == 0) {
                i = zA1R ? 1 : 2;
            }
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            boolean z = true;
            boolean z2 = i == 1;
            while (i3 < i2 + i) {
                String strA0w = C18N.A0w(immutableList, i3);
                float f = z2 ? 2.0f : 1.0f;
                C53E c53eA06 = C53C.A06(c41681s6);
                c53eA06.A15(167772160);
                AbstractC22354AkF.A1G(c53eA06, strA0w);
                c53eA06.A2T(A03);
                c53eA06.A1a(c89744Gn);
                c53eA06.A2O(f);
                c53eA06.A1s(anonymousClass277, 4.0f);
                anonymousClass273A01.A2P(AbstractC22352AkD.A0F(c53eA06));
                if (z2 || !z) {
                    c51762RaA05 = null;
                } else {
                    c51762RaA05 = C2RZ.A05(c41681s6);
                    c51762RaA05.A0p(4.0f);
                    c51762RaA05.A2P(migColorScheme.AeB());
                }
                anonymousClass273A01.A2O(c51762RaA05);
                i3++;
                z = false;
            }
            AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
            i2 += i;
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
