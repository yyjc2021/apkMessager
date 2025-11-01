package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes8.dex */
public final class IVE extends AbstractC63432tz {
    public static final Typeface A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A04;

    static {
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        C24750yX.A0C(typefaceCreate);
        A05 = typefaceCreate;
    }

    public IVE() {
        super("FigButtonComponent");
    }

    public static IJV A05(C41681s6 c41681s6) {
        IVE ive = new IVE();
        IJV ijv = new IJV(ive, c41681s6, 0, 0);
        ijv.A03 = new String[]{"fbUserSession", "type"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        ijv.A02 = bitSetA1D;
        ijv.A00 = ive;
        ijv.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ijv;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        int i = this.A00;
        CharSequence transformation = this.A04;
        Drawable drawable = this.A01;
        C89744Gn c89744Gn = this.A03;
        C24750yX.A0G(c41681s6, 0);
        C271918d c271918dA00 = C271918d.A00(67704);
        Context contextA00 = C41681s6.A00(c41681s6);
        int resourceId = 0;
        ColorStateList colorStateListA00 = null;
        int dimensionPixelSize = 0;
        int dimensionPixelSize2 = 0;
        int dimensionPixelSize3 = 0;
        int dimensionPixelSize4 = 0;
        int dimensionPixelSize5 = 0;
        int dimensionPixelSize6 = 0;
        int[] iArrA00 = AbstractC41551JjT.A00(AbstractC41551JjT.A00, i);
        int i2 = 0;
        do {
            TypedArray typedArrayObtainStyledAttributes = contextA00.obtainStyledAttributes(iArrA00[i2], AbstractC43441vY.A1I);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 7) {
                    dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 9) {
                    dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 0) {
                    resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == 8) {
                    colorStateListA00 = AbstractC125445vO.A00(contextA00, typedArrayObtainStyledAttributes, index);
                } else if (index == 1) {
                    dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            i2++;
        } while (i2 < 2);
        C94094an c94094anA05 = C94084am.A05(c41681s6);
        C94084am c94084am = c94094anA05.A00;
        c94084am.A09 = drawable;
        c94084am.A02 = dimensionPixelSize;
        c94084am.A06 = colorStateListA00;
        if (transformation != null) {
            transformation = ((C5EU) c271918dA00.get()).getTransformation(transformation, null);
        }
        C94084am c94084am2 = c94094anA05.A00;
        c94084am2.A0G = transformation;
        c94084am2.A05 = dimensionPixelSize6;
        c94084am2.A01 = dimensionPixelSize2;
        c94084am2.A08 = A05;
        c94094anA05.A1a(c89744Gn);
        c94094anA05.A19(dimensionPixelSize3);
        c94094anA05.A16(resourceId);
        c94094anA05.A20(AnonymousClass277.START, dimensionPixelSize5);
        c94094anA05.A20(AnonymousClass277.END, dimensionPixelSize4);
        c94094anA05.A2A("com.facebook.fig.components.button.FigButtonComponentSpec");
        c94094anA05.A0D();
        C94084am c94084am3 = c94094anA05.A00;
        C24750yX.A0C(c94084am3);
        return c94084am3;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{AnonymousClass001.A0K(), this.A03, 0, false, this.A02, this.A01, this.A04, Integer.valueOf(this.A00)};
    }
}
