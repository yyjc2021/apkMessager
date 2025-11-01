package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GCt {
    public static final EnumC34131dQ A05 = EnumC34131dQ.A0x;
    public Drawable.ConstantState A00;
    public C45761zk A01;
    public C1Ae A02;
    public MigColorScheme A03;
    public HT1 A04;

    public final InterfaceC162287iU A00(FbUserSession fbUserSession, User user) {
        Drawable drawable;
        C18O.A1K(user, 0, fbUserSession);
        C1083956z c1083956zA00 = AbstractC1083856y.A00(AbstractC22353AkE.A0z(user));
        if (c1083956zA00 == null || !user.A2G) {
            return c1083956zA00;
        }
        Drawable.ConstantState constantState = this.A00;
        if (constantState != null) {
            Drawable drawableNewDrawable = constantState.newDrawable();
            C24750yX.A0C(drawableNewDrawable);
            drawable = drawableNewDrawable;
        } else {
            float f = this.A04.getDisplayMetrics().density;
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.A01.A0A(A05, this.A03.BMz())});
            layerDrawable.setLayerInset(0, 0, Math.round(1.0f * f), 0, Math.round((-1.0f) * f));
            this.A00 = layerDrawable.getConstantState();
            drawable = layerDrawable;
        }
        return new C5DU(drawable, c1083956zA00, null, 20.0f, 20.0f, EnumC45451zD.A09.A00());
    }

    public final String A01(FbUserSession fbUserSession, C56862gg c56862gg, User user) {
        C18P.A1I(c56862gg, fbUserSession);
        C271918d c271918dA0W = ECF.A0W(this.A02.A00.A00, 100132);
        if (!user.A0C()) {
            String str = user.A1b;
            return str == null ? AbstractC22359AkK.A11(((C32883Fdx) c271918dA0W.get()).A02, c56862gg.A06().format(Long.valueOf(user.A0L)), 2132026209) : str;
        }
        String str2 = user.A1S;
        if (str2 == null) {
            throw AnonymousClass001.A0O();
        }
        return str2;
    }
}
