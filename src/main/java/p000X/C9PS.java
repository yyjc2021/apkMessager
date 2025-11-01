package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9PS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PS extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A0C("HotLikePreviewItemComponentSpec", "sticker_thread_view");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6T5 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C8ZL A02;

    public C9PS() {
        super("HotLikePreviewItemComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        C8ZL c8zl = this.A02;
        C6T5 c6t5 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, fbUserSession, c8zl, c6t5);
        C271918d c271918dA00 = C271918d.A00(68308);
        C1922794m c1922794m = new C1922794m(c41681s6, new C1922894n());
        C1922894n c1922894n = c1922794m.A01;
        c1922894n.A04 = fbUserSession;
        c1922794m.A02.set(0);
        c1922894n.A05 = InterfaceC84623wX.A05;
        c1922894n.A07 = c8zl;
        c1922894n.A06 = c6t5;
        C209429xY c209429xY = c8zl.A00;
        Drawable drawable = c209429xY.A01;
        if (drawable != null) {
            c1922894n.A03 = drawable;
            c1922894n.A0A = c209429xY.A03;
        } else {
            c271918dA00.get();
            String strA17 = AbstractC93734aB.A17("369239383222810", C1923494u.A00);
            c1922894n.A09 = new C82W(A03, null, strA17 != null ? strA17 : "369239383222810", 255, 0, false, c209429xY.A05, true, false, true);
            c1922894n.A02 = c209429xY.A00;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0z(0.0f);
        c26uA01.A20(AnonymousClass277.TOP, c26uA01.A02.A04(R.attr._name_removed__res_0x7f0409dd));
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A21(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f19002a);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        anonymousClass273A01.A2S(enumC49622Gn);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A1z(AnonymousClass277.RIGHT, 2132344837);
        c26uA012.A1I(C01882._name_removed__res_0x7f190015);
        c26uA012.A1G(C01882._name_removed__res_0x7f190015);
        c26uA012.A2S(enumC49622Gn);
        C28u c28u = C28u.FLEX_END;
        c26uA012.A2R(c28u);
        c1922794m.A1o(c28u);
        c1922794m.A10(7.0f);
        c26uA012.A2O(c1922794m);
        anonymousClass273A01.A2O(c26uA012);
        c26uA01.A2O(anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
