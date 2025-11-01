package p000X;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Arrays;

/* renamed from: X.ITu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38653ITu extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;
    public static final GradientDrawable.Orientation A03 = GradientDrawable.Orientation.TOP_BOTTOM;
    public static final int[] A05 = {55, 57, 56};
    public static final int[] A04 = {85, 87, 86};

    public C38653ITu() {
        super("NTGradientComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0025  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        GradientDrawable.Orientation orientation;
        C118825ig c118825ig = this.A02;
        L02 l02 = this.A01;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        String string = l02.getString(58);
        if (string != null) {
            int iCharAt = 0;
            try {
                iCharAt = (string.charAt(0) * 31) + string.charAt(string.length() - 1);
            } catch (Exception unused) {
            }
            orientation = iCharAt != 2122 ? iCharAt != 2126 ? iCharAt != 2128 ? iCharAt != 2440 ? iCharAt != 2626 ? iCharAt != 2686 ? iCharAt != 2680 ? iCharAt == 2681 ? GradientDrawable.Orientation.TOP_BOTTOM : A03 : GradientDrawable.Orientation.TR_BL : GradientDrawable.Orientation.TL_BR : GradientDrawable.Orientation.RIGHT_LEFT : GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.BL_TR : GradientDrawable.Orientation.BOTTOM_TOP : GradientDrawable.Orientation.BR_TL;
        }
        int[] iArr = A05;
        int[] iArrCopyOf = new int[3];
        int i = 0;
        int i2 = 0;
        do {
            if (l02.BLy(iArr[i]) != null || l02.BLy(A04[i]) != null) {
                iArrCopyOf[i2] = l02.Af3(c118825ig, iArr[i], A04[i], 0);
                i2++;
            }
            i++;
        } while (i < 3);
        if (i2 < 3) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i2);
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArrCopyOf);
        gradientDrawable.setSize(1, 1);
        if (l02.Ap7(82, 0.0f) != 0.0f) {
            gradientDrawable = (GradientDrawable) gradientDrawable.mutate();
            gradientDrawable.setCornerRadius(AbstractC41182JdW.A00(r2));
        }
        c49312FhA05.A2S(gradientDrawable);
        c49312FhA05.A2T(ImageView.ScaleType.FIT_XY);
        return c49312FhA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
