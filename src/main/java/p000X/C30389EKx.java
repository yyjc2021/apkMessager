package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.EKx */
/* loaded from: classes7.dex */
public final class C30389EKx {
    public final C273418w A01;
    public final C1Ae A03;
    public final C273418w A04;
    public final C273418w A02 = AbstractC165607oQ.A0M();
    public final C273418w A00 = C273518x.A00(67699);

    public C30389EKx(C1Ae c1Ae) {
        this.A03 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A01 = C273318u.A03(interfaceC76673fl, 66203);
        this.A04 = C273318u.A03(interfaceC76673fl, 66204);
    }

    public static final C45761zk A00(C30389EKx c30389EKx) {
        return AbstractC165617oR.A0D(c30389EKx.A02);
    }

    public static final MigColorScheme A01(C30389EKx c30389EKx) {
        return (MigColorScheme) c30389EKx.A04.A00.get();
    }

    public final Drawable A02(Resources resources) {
        return AbstractC165617oR.A0D(this.A02).A0A(EnumC34131dQ.A0h, resources.getColor(C01872._name_removed__res_0x7f180003, null));
    }

    public final Drawable A03(Resources resources, int i) {
        C36562HYp c36562HYp = new C36562HYp(AbstractC165617oR.A0D(this.A02).A04(EnumC34131dQ.A2l), 0);
        C36562HYp c36562HYp2 = new C36562HYp(i, 0);
        return AbstractC36561HYo.A04(resources, null, c36562HYp2, c36562HYp2, c36562HYp2, c36562HYp2, c36562HYp, c36562HYp, c36562HYp, c36562HYp, false, false);
    }

    public final LayerDrawable A04(Resources resources, boolean z) {
        MigColorScheme migColorSchemeA01 = A01(this);
        return AbstractC36567HYw.A01(AbstractC165617oR.A0D(this.A02).A0A(EnumC34131dQ.A0p, z ? migColorSchemeA01.Ak7() : migColorSchemeA01.AYk()), AbstractC36567HYw.A00(resources, A01(this).BIn()));
    }

    public final LayerDrawable A05(Resources resources, boolean z) {
        MigColorScheme migColorSchemeA01 = A01(this);
        int iAk7 = z ? migColorSchemeA01.Ak7() : migColorSchemeA01.AYk();
        GradientDrawable gradientDrawableA00 = AbstractC36567HYw.A00(resources, A01(this).BIn());
        Drawable drawableA0A = AbstractC165617oR.A0D(this.A02).A0A(EnumC34131dQ.A1e, iAk7);
        C24750yX.A0F(drawableA0A);
        return AbstractC36567HYw.A01(drawableA0A, gradientDrawableA00);
    }

    public final LayerDrawable A06(Resources resources, boolean z) {
        MigColorScheme migColorSchemeA01 = A01(this);
        int iAk7 = z ? migColorSchemeA01.Ak7() : migColorSchemeA01.AYk();
        GradientDrawable gradientDrawableA00 = AbstractC36567HYw.A00(resources, A01(this).BIn());
        Drawable drawableA0A = AbstractC165617oR.A0D(this.A02).A0A(EnumC34131dQ.A4K, iAk7);
        C24750yX.A0F(drawableA0A);
        return AbstractC36567HYw.A01(drawableA0A, gradientDrawableA00);
    }

    public final LayerDrawable A07(Resources resources, boolean z, boolean z2) {
        int iAYk;
        Integer numValueOf;
        int iAYk2;
        MigColorScheme migColorSchemeA01 = A01(this);
        if (z2) {
            iAYk = migColorSchemeA01.Ak7();
        } else {
            if (z) {
                numValueOf = Integer.valueOf(migColorSchemeA01.Abg());
                iAYk2 = A01(this).AYk();
                Integer numValueOf2 = Integer.valueOf(iAYk2);
                return AbstractC36567HYw.A01(AbstractC165617oR.A0D(this.A02).A0A(EnumC34131dQ.A0q, numValueOf.intValue()), AbstractC36567HYw.A00(resources, numValueOf2.intValue()));
            }
            iAYk = migColorSchemeA01.AYk();
        }
        numValueOf = Integer.valueOf(iAYk);
        iAYk2 = A01(this).BIn();
        Integer numValueOf22 = Integer.valueOf(iAYk2);
        return AbstractC36567HYw.A01(AbstractC165617oR.A0D(this.A02).A0A(EnumC34131dQ.A0q, numValueOf.intValue()), AbstractC36567HYw.A00(resources, numValueOf22.intValue()));
    }
}
