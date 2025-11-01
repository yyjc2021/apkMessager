package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25437Bwb extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26993Cmv A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 2)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String[] A04;

    public C25437Bwb() {
        super("ReactionsTrayEditorComponent");
    }

    public static final void A05(C41681s6 c41681s6, C26993Cmv c26993Cmv, int i) {
        AbstractC93754aD.A1K(c41681s6, c26993Cmv);
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(Integer.valueOf(i)), "updateState:ReactionsTrayEditorComponent.updateSelectedReactionState");
        }
        DHY dhy = c26993Cmv.A00;
        CallerContext callerContext = DHY.A0e;
        dhy.A00 = i;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C41681s6 c41681s6 = c89744Gn.A00.A00;
        Object[] objArr = c89744Gn.A03;
        A05(c41681s6, (C26993Cmv) objArr[1], AbstractC22360AkL.A07(objArr));
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C25533By9 c25533By9 = (C25533By9) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        String[] strArr = this.A04;
        MigColorScheme migColorScheme = this.A03;
        C26993Cmv c26993Cmv = this.A02;
        int i = this.A00;
        int i2 = c25533By9.A00;
        AbstractC22363AkO.A1U(fbUserSession, strArr, migColorScheme, c26993Cmv);
        InterfaceC22346Ak7 interfaceC22346Ak7 = (InterfaceC22346Ak7) C1C7.A02(null, fbUserSession, 66588);
        if (i2 == -1) {
            i2 = i;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2V();
        c26uA01.A2U();
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        Context contextA00 = C41681s6.A00(c41681s6);
        anonymousClass273A01.A1Q(new C64X(C0CS.A00(contextA00, 25.0f), migColorScheme.AeB()));
        anonymousClass273A01.A10(12.0f);
        anonymousClass273A01.A11(9.0f);
        int length = strArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            String str = strArr[i3];
            Integer num = C0RG.A00;
            Drawable drawableB8a = interfaceC22346Ak7.B8a(contextA00, new Reaction(str, num));
            String strB8d = interfaceC22346Ak7.B8d(new Reaction(str, num));
            if (drawableB8a != null) {
                if (i2 != i3) {
                    drawableB8a.mutate().setAlpha(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                }
                int dimensionPixelSize = contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190061);
                drawableB8a.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                C29Y c29y = C29X.A02;
                long jA0F = AbstractC165627oS.A0F();
                C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(C61682qx.A00(C61682qx.A00(null, C0RG.A04, 0, jA0F), C0RG.A05, 0, jA0F), C0RG.A01, AnonymousClass001.A0K(), 2), new C59823TyF(i3, 2, c26993Cmv, c41681s6), 2);
                if (strB8d != null) {
                    c29xA0W = AbstractC165637oT.A0U(c29xA0W, strB8d, 0);
                }
                C24414BfP c24414BfP = new C24414BfP();
                c24414BfP.A00 = dimensionPixelSize;
                c24414BfP.A01 = dimensionPixelSize;
                c24414BfP.A02 = drawableB8a;
                c24414BfP.A03 = c29xA0W;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass273A01.A2P(c24414BfP);
            }
        }
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25533By9();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25533By9) abstractC64162vT).A00 = -1;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A02, this.A04, Integer.valueOf(this.A00)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
