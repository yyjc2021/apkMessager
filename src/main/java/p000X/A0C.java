package p000X;

import android.R;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes5.dex */
public abstract class A0C {
    public static final int[] A00;
    public static final int[] A01 = {R.attr.state_pressed};

    static {
        int[] iArr = StateSet.WILD_CARD;
        C24750yX.A0D(iArr);
        A00 = iArr;
    }

    public static final StateListDrawable A00(Context context, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        int iAeB = migColorScheme.AeB();
        int iAbE = migColorScheme.AbE();
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = A01;
        int iA01 = C0DG.A01(iAbE, iAeB);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(context.getResources().getDimension(C01882._name_removed__res_0x7f19000a));
        gradientDrawable.setColor(iA01);
        stateListDrawable.addState(iArr, gradientDrawable);
        int[] iArr2 = A00;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(context.getResources().getDimension(C01882._name_removed__res_0x7f19000a));
        gradientDrawable2.setColor(iAeB);
        stateListDrawable.addState(iArr2, gradientDrawable2);
        return stateListDrawable;
    }
}
