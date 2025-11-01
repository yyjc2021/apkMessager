package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.ContextThemeWrapper;
import com.facebook.orca.R$style.C01942;

/* renamed from: X.Mcf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47119Mcf {
    public static final int A00(Context context, SXB sxb, InterfaceC44388Kvr interfaceC44388Kvr) {
        int color;
        C24750yX.A0G(interfaceC44388Kvr, 1);
        boolean zBWL = interfaceC44388Kvr.BWL();
        int i = C01942._name_removed__res_0x7f1f00e6;
        if (zBWL) {
            i = C01942._name_removed__res_0x7f1f00e5;
        }
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                typedArrayObtainStyledAttributes = new ContextThemeWrapper(context, i).obtainStyledAttributes(new int[]{sxb.attr});
                color = typedArrayObtainStyledAttributes.getColor(0, sxb.lightModeFallBackColorInt);
            } catch (Resources.NotFoundException unused) {
                color = sxb.lightModeFallBackColorInt;
                if (typedArrayObtainStyledAttributes != null) {
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            return color;
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }
}
