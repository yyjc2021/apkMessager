package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.3lv */
/* loaded from: classes3.dex */
public final class C79073lv extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;
    public static final U9Q A0B = EnumC45781zm.A0J;
    public static final U9Q A0A = EnumC45781zm.A0H;
    public static final U9Q A09 = EnumC44601xd.A09;

    public C79073lv() {
        super("BaseMigIconButton");
        this.A08 = true;
        this.A03 = A0A;
        this.A04 = A0B;
        this.A05 = A09;
    }

    public static C79083lw A05(C41681s6 c41681s6) {
        return new C79083lw(c41681s6, new C79073lv());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Drawable drawableA05;
        Drawable drawable = this.A02;
        MigColorScheme migColorScheme = this.A06;
        String str = this.A07;
        int iA00 = this.A01;
        boolean z = this.A08;
        U9Q u9q = this.A04;
        U9Q u9q2 = this.A03;
        U9Q u9q3 = this.A05;
        int i = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(u9q, 7);
        C24750yX.A0G(u9q2, 8);
        C24750yX.A0G(u9q3, 9);
        if (iA00 == 0) {
            Context context = c41681s6.A0C;
            C24750yX.A0C(context);
            iA00 = C0CS.A00(context, C5CC.A00(C0RG.A0C));
        }
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A19(iA00);
        c2ggA05.A1J(iA00);
        c2ggA05.A2T(drawable);
        c2ggA05.A2L(str);
        c2ggA05.A28("android.widget.ImageView");
        c2ggA05.A2U(ImageView.ScaleType.CENTER);
        float f = iA00 / 2.0f;
        if (z) {
            c2ggA05.A2P(migColorScheme.CsG(u9q));
            drawableA05 = AbstractC50172Iv.A01(u9q3, migColorScheme, f);
        } else {
            c2ggA05.A2P(migColorScheme.CsG(u9q2));
            drawableA05 = AbstractC50172Iv.A05(f, migColorScheme.CsG(u9q3));
        }
        c2ggA05.A1Q(drawableA05);
        if (i != 0) {
            c2ggA05.A0m(i);
            c2ggA05.A1T(C2OD.A01());
        }
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c2ggA05.A0D();
        }
        C2GF c2gf = c2ggA05.A00;
        C24750yX.A0C(c2gf);
        return c2gf;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A06, Boolean.valueOf(this.A08), this.A03, this.A04, this.A02, this.A05, AnonymousClass001.A0K(), Integer.valueOf(this.A00), Integer.valueOf(this.A01)};
    }
}
