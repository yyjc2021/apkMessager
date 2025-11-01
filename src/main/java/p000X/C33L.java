package p000X;

import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.animation.Interpolator;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.33L, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33L extends C1H4 {
    public MigColorScheme A00;

    public static final ShapeDrawable A05(MigColorScheme migColorScheme) {
        float[] fArr = new float[8];
        C18Q.A0b(fArr, AbstractC81593qX.A02(6.0f));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(migColorScheme.B7V());
        return shapeDrawable;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A03, 0, Double.doubleToRawLongBits(6.0d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        Interpolator interpolator = C64O.A00;
        MigColorScheme migColorScheme = this.A00;
        C24750yX.A0G(migColorScheme, 0);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(migColorScheme.CsG(EnumC41021qm.A0D));
        c49312FhA05.A2S(shapeDrawable);
        c49312FhA05.A0s(6.0f);
        c49312FhA05.A1s(AnonymousClass277.LEFT, 11.0f);
        c49312FhA05.A1s(AnonymousClass277.RIGHT, 11.0f);
        c49312FhA05.A0p(56.0f);
        c49312FhA05.A0a(56.0f);
        c2h4A00.A00(c49312FhA05.A2N());
        C49312Fh c49312FhA052 = C49302Fg.A05(c41681s62, 0);
        c49312FhA052.A2S(A05(migColorScheme));
        c49312FhA052.A0s(9.0f);
        c49312FhA052.A0p(44.0f);
        c49312FhA052.A0a(8.0f);
        c2h4A00.A00(c49312FhA052.A2N());
        C49312Fh c49312FhA053 = C49302Fg.A05(c41681s62, 0);
        c49312FhA053.A2S(A05(migColorScheme));
        c49312FhA053.A0s(6.0f);
        c49312FhA053.A0p(33.0f);
        c49312FhA053.A0a(8.0f);
        c2h4A00.A00(c49312FhA053.A2N());
        return C2H5.A0E(c41681s6, c2h4A00, c29xA00);
    }
}
