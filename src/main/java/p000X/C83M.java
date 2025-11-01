package p000X;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.83M, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C83M {
    public static final LayerDrawable A00(Resources resources, C45761zk c45761zk, C83K c83k, MigColorScheme migColorScheme) {
        C24750yX.A0G(c45761zk, 3);
        EnumC34131dQ enumC34131dQ = c83k.A00;
        int iCsG = migColorScheme.CsG(c83k.A02);
        int iCsG2 = migColorScheme.CsG(c83k.A01);
        int iA04 = AbstractC81593qX.A04(resources, EnumC45451zD.A07.A00());
        ShapeDrawable shapeDrawableA01 = A01(iCsG2, AbstractC81593qX.A04(resources, 32.0f));
        if (enumC34131dQ == null) {
            return null;
        }
        return new LayerDrawable(new Drawable[]{shapeDrawableA01, new InsetDrawable(c45761zk.A0B(enumC34131dQ, EnumC45771zl.SIZE_32, iCsG), iA04)});
    }

    public static final ShapeDrawable A01(int i, int i2) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setIntrinsicHeight(i2);
        shapeDrawable.setIntrinsicWidth(i2);
        shapeDrawable.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        return shapeDrawable;
    }
}
