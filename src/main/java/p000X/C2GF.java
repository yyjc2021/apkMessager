package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.2GF */
/* loaded from: classes2.dex */
public final class C2GF extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImageView.ScaleType A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A03;

    public C2GF() {
        super("Icon");
    }

    public static C2GG A05(C41681s6 c41681s6) {
        C2GF c2gf = new C2GF();
        C2GG c2gg = new C2GG(c2gf, c41681s6, 0, 0);
        c2gg.A00 = c2gf;
        c2gg.A01 = c41681s6;
        return c2gg;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A00;
        Drawable drawable = this.A01;
        ImageView.ScaleType scaleType = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        C45811zp c45811zp = C45801zo.A03;
        Resources resources = c41681s6.A0C.getResources();
        C24750yX.A0C(resources);
        c49312FhA05.A2S(c45811zp.A03(resources, drawable, i));
        c49312FhA05.A2T(scaleType);
        return c49312FhA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, Integer.valueOf(this.A00), this.A01, this.A02};
    }
}
