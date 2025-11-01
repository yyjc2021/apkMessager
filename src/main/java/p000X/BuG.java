package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class BuG extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A05;

    public BuG() {
        super("TextBadge");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A04;
        String str = this.A05;
        U9Q u9q = this.A03;
        U9Q u9q2 = this.A01;
        U9Q u9q3 = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1V(migColorScheme, str, u9q, u9q2, u9q3);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        int iCsG = migColorScheme.CsG(u9q3);
        float[] fArr = new float[8];
        Arrays.fill(fArr, C0CS.A00(C41681s6.A00(c41681s6), 11.0f));
        ShapeDrawable shapeDrawableA0E = AbstractC165637oT.A0E(fArr);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        shapeDrawableA0E.setColorFilter(iCsG, mode);
        anonymousClass273A00.A1Q(shapeDrawableA0E);
        AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
        int iCsG2 = migColorScheme.CsG(u9q2);
        float[] fArr2 = new float[8];
        Arrays.fill(fArr2, C0CS.A00(C41681s6.A00(c41681s6), 8.0f));
        ShapeDrawable shapeDrawableA0E2 = AbstractC165637oT.A0E(fArr2);
        shapeDrawableA0E2.setColorFilter(iCsG2, mode);
        anonymousClass273A002.A1Q(shapeDrawableA0E2);
        anonymousClass273A002.A1s(AnonymousClass277.ALL, 3.0f);
        anonymousClass273A002.A0K();
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, str, 0);
        c2heA0h.A2o(C29T.A0E);
        c2heA0h.A2n(u9q);
        c2heA0h.A01.A0X = false;
        c2heA0h.A10(4.0f);
        AbstractC22355AkG.A1O(anonymousClass273A002, c2heA0h);
        anonymousClass273A002.A2U();
        anonymousClass273A002.A2V();
        anonymousClass273A00.A2O(anonymousClass273A002);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A05, this.A02, this.A04, this.A00, this.A03};
    }
}
