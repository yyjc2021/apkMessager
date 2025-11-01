package p000X;

import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BdW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24297BdW extends C1H4 {
    public FbUserSession A00;
    public String A01;
    public Function2 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29537DuG.A00);
        InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
        Object objA05 = AbstractC272018e.A05(68418);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "animation_key");
        c51932RwA00.A03(C2IU.A03);
        AbstractC22358AkJ.A14(new DecelerateInterpolator(), c479229a, c51932RwA00, MapboxConstants.ANIMATION_DURATION_SHORT);
        String str = this.A01;
        BasicEmoji basicEmoji = new BasicEmoji(str);
        C41681s6 c41681s6 = c479229a.A06;
        Drawable drawableAlb = interfaceC77103i2A0x.Alb(basicEmoji, AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190020));
        C29Y c29y = C29X.A02;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, C61672qw.A00(C61692qy.A01(AbstractC22362AkN.A0Z(AbstractC22361AkM.A0Q(C0RG.A00, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190020)), AbstractC22353AkE.A0n(0, AbstractC480029j.A02(c479229a)), 0, AbstractC480029j.A02(c479229a)), C0RG.A0C, false, 2), C0RG.A0Y, AbstractC165627oS.A1Y(c2jgA00) ? 0.8f : 1.0f, 2), EnumC51922Rv.LOCAL, str);
        if (str != null) {
            c29xA0X = AbstractC165637oT.A0U(c29xA0X, str, 0);
        }
        C29X c29xA01 = C61692qy.A01(AbstractC22360AkL.A0W(AbstractC22361AkM.A0K(c29xA0X, 0), C29978E3t.A00(objA05, this, 33), 2), C0RG.A04, C22663ApP.A01(c2jgA00, 22), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        AbstractC165607oQ.A1Q(c2h4A0V, AbstractC165607oQ.A0g(drawableAlb, c2h4A0V.A00, 0));
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
