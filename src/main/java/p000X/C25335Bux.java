package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.Bux, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25335Bux extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    public C25335Bux() {
        super("DynamicDescriptorCloseButton");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(412873616736935L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            View.OnClickListener onClickListener = ((C25335Bux) c4aq).A00;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        Drawable drawableA04 = ((K4Z) C272118f.A01(115091)).A04(C41681s6.A00(c41681s6), SY2.A6a);
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2T(drawableA04);
        c2ggA05.A2R(C01872._name_removed__res_0x7f18012a);
        anonymousClass273A0S.A2P(AbstractC22352AkD.A0E(c2ggA05));
        AbstractC165607oQ.A1N(anonymousClass273A0S, c41681s6, C25335Bux.class, "DynamicDescriptorCloseButton");
        return anonymousClass273A0S.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
