package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class ISL extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public ISL() {
        super("NTRatioLayoutComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        L02 l02A02 = L02.A02(l02);
        if (l02A02 == null) {
            return null;
        }
        C1GB c1gbA01 = C36597Ha8.A01(c41681s6, l02A02, c118825ig);
        if (View.MeasureSpec.getMode(i) != 0) {
            i = AbstractC36436HSr.A06(View.MeasureSpec.getSize(i));
        }
        if (View.MeasureSpec.getMode(i2) != 0) {
            i2 = AbstractC36436HSr.A06(View.MeasureSpec.getSize(i2));
        }
        C2GO c2goA0e = AbstractC165607oQ.A0e(c1gbA01, c41681s6);
        float fAp7 = l02.Ap7(55, 1.0f);
        C44301x5 c44301x5 = new C44301x5();
        AbstractC53732aN.A03(c44301x5, 1.0f / fAp7, i, i2);
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        int i3 = c44301x5.A01;
        c2goA0e.A1H(i3);
        c2goA0e.A1D(i3);
        int i4 = c44301x5.A00;
        c2goA0e.A1F(i4);
        c2goA0e.A1C(i4);
        anonymousClass273A0S.A2O(c2goA0e);
        return anonymousClass273A0S.A00;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
