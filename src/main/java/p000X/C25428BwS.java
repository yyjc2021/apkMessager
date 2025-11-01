package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25428BwS extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    public C25428BwS() {
        super("PermissionRequestComponent");
    }

    public static C24038BYl A05(C41681s6 c41681s6) {
        C25428BwS c25428BwS = new C25428BwS();
        C24038BYl c24038BYl = new C24038BYl(c25428BwS, c41681s6, 0, 0);
        c24038BYl.A03 = new String[]{"fbUserSession", "permissionButtonCornerRadius", "permissionButtonText", "permissionsText"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c24038BYl.A02 = bitSetA1D;
        c24038BYl.A01 = c25428BwS;
        c24038BYl.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24038BYl;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C1GB c1gbA0M = AbstractC22356AkH.A0M(c89744Gn.A00.A00);
        if (c1gbA0M != null) {
            c89744Gn2 = ((C25428BwS) c1gbA0M).A04;
            if (c89744Gn2 == null) {
            }
            c89744Gn2.A00(new C26602CgR());
            return null;
        }
        c89744Gn2 = null;
        C18960nH.A0G("PermissionRequestComponentSpec", "Tried to ask for permissions but no event handler");
        c89744Gn2.A00(new C26602CgR());
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A06;
        String str2 = this.A05;
        int i = this.A00;
        int i2 = this.A01;
        Drawable drawable = this.A02;
        AbstractC93764aE.A0j(0, c41681s6, str, str2);
        C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
        c26uA0Q.A2P(drawable != null ? AbstractC165607oQ.A0g(drawable, c41681s6, 0).A2N() : null);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A2W();
        c2imA05.A34(str);
        c2imA05.A2t(R.dimen._name_removed__res_0x7f07006a);
        c2imA05.A2o(i2);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c2imA05.A21(anonymousClass277, R.dimen._name_removed__res_0x7f070069);
        c2imA05.A1O(2132344938);
        c26uA0Q.A2P(c2imA05.A2N());
        C94094an c94094anA05 = C94084am.A05(c41681s6);
        Context contextA00 = C41681s6.A00(c41681s6);
        C7QV c7qv = new C7QV();
        c7qv.A02 = android.R.attr.state_enabled;
        c7qv.A00 = i;
        c7qv.A01 = contextA00.getColor(C01872._name_removed__res_0x7f18023f);
        c94094anA05.A2R(c7qv);
        C7QV c7qv2 = new C7QV();
        c7qv2.A02 = android.R.attr.state_pressed;
        c7qv2.A00 = i;
        c7qv2.A01 = contextA00.getColor(C01872._name_removed__res_0x7f1800e8);
        c94094anA05.A2R(c7qv2);
        c94094anA05.A1O(C01882._name_removed__res_0x7f190004);
        c94094anA05.A21(anonymousClass277, C01882._name_removed__res_0x7f19000e);
        c94094anA05.A00.A0G = str2;
        c94094anA05.A2Q(R.dimen._name_removed__res_0x7f07006a);
        c94094anA05.A00.A08 = Typeface.DEFAULT_BOLD;
        c94094anA05.A00.A06 = AbstractC08530Ft.A02(contextA00, C01872._name_removed__res_0x7f18034f);
        AbstractC165607oQ.A1N(c94094anA05, c41681s6, C25428BwS.class, "PermissionRequestComponent");
        c94094anA05.A0D();
        c26uA0Q.A2P(c94094anA05.A00);
        c26uA0Q.A2V();
        return c26uA0Q.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, Integer.valueOf(this.A00), this.A05, this.A02, this.A06, Integer.valueOf(this.A01)};
    }
}
