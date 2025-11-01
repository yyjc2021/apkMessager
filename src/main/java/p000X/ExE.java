package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ExE extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;
    public C89744Gn A03;

    public ExE() {
        super("StarRatingBar");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i != -1336101728) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C41681s6 c41681s6 = c89744Gn.A00.A00;
        int iA01 = AnonymousClass001.A01(c89744Gn.A03[0]);
        C24750yX.A0G(c41681s6, 0);
        C1GB c1gb = c41681s6.A02;
        if (c1gb != null && (c89744Gn2 = ((ExE) c1gb).A03) != null) {
            C33697Fu0 c33697Fu0 = new C33697Fu0();
            c33697Fu0.A00 = iA01;
            c89744Gn2.A00(c33697Fu0);
        }
        return false;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        Object[] objArr;
        Object objValueOf;
        C49312Fh c49312FhA05;
        Drawable drawable = this.A01;
        Drawable drawable2 = this.A02;
        float f = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C18O.A1L(drawable, 2, drawable2);
        if (f < 0.0f || f > 5.0f) {
            throw C18N.A0k();
        }
        drawable2.mutate();
        drawable.mutate();
        C37073Hi6 c37073Hi6 = new C37073Hi6();
        c37073Hi6.A02 = drawable2;
        c37073Hi6.A01 = drawable;
        c37073Hi6.A00 = 0.5f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A0Z(0.0f);
        anonymousClass273A00.A2Q(C28u.FLEX_START);
        double d = f;
        double dFloor = Math.floor(d + 0.25d);
        double dCeil = Math.ceil(d - 0.25d);
        int i2 = 0;
        while (i2 < 5) {
            if (i2 < dFloor) {
                c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                c49312FhA05.A2S(drawable2);
            } else {
                double d2 = i2;
                c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                if (d2 >= dCeil) {
                    c49312FhA05.A2S(drawable);
                } else {
                    c49312FhA05.A2S(c37073Hi6);
                }
            }
            c49312FhA05.A2H(true);
            i2++;
            c49312FhA05.A2A(AbstractC10760Rg.A0i("STAR_", "_OF_5", i2));
            Context context = c41681s6.A0C;
            Integer numValueOf = Integer.valueOf(i2);
            c49312FhA05.A2L(context.getString(2132017794, AnonymousClass001.A1a(numValueOf, 5)));
            c49312FhA05.A1i(c41681s6.A0G(ExE.class, "StarRatingBar", new Object[]{numValueOf}, -1336101728));
            c49312FhA05.A0Z(0.0f);
            c49312FhA05.A20(AnonymousClass277.START, 0);
            anonymousClass273A00.A2O(c49312FhA05);
        }
        double dFloor2 = Math.floor(d);
        Context context2 = c41681s6.A0C;
        if (d == dFloor2) {
            i = 2132017795;
            objArr = new Object[2];
            objValueOf = Integer.valueOf((int) f);
        } else {
            i = 2132017796;
            objArr = new Object[2];
            objValueOf = Float.valueOf(f);
        }
        objArr[0] = objValueOf;
        objArr[1] = 5;
        anonymousClass273A00.A2L(context2.getString(i, objArr));
        AnonymousClass271 anonymousClass271 = anonymousClass273A00.A00;
        C24750yX.A0C(anonymousClass271);
        return anonymousClass271;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, 0, Float.valueOf(this.A00)};
    }
}
