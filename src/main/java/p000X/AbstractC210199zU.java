package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9zU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC210199zU {
    public static final ShapeDrawable A00(C41681s6 c41681s6, MigColorScheme migColorScheme, float f) {
        C24750yX.A0G(migColorScheme, 1);
        float fA00 = C0CS.A00(C41681s6.A00(c41681s6), f);
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = fA00;
            i++;
        } while (i < 8);
        ShapeDrawable shapeDrawableA0E = AbstractC165637oT.A0E(fArr);
        shapeDrawableA0E.setColorFilter(AbstractC53852aZ.A00(migColorScheme, migColorScheme.AlR()), PorterDuff.Mode.SRC_ATOP);
        return shapeDrawableA0E;
    }

    public static final C29X A01(InterfaceC881248q interfaceC881248q, float f) {
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C80U.A00(C61692qy.A01(AbstractC165637oT.A0J(C61692qy.A01(C61682qx.A00(null, C0RG.A08, 0, AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f190004)), C0RG.A01, "android.widget.Button", 0), f, 0), C0RG.A0N, false, 2), C0RG.A1O, AbstractC480029j.A05(interfaceC881248q, 2132344911));
        int iA00 = C0CS.A00(C41681s6.A00(interfaceC881248q.AgU()), f);
        return C61692qy.A01(c29xA00, C0RG.A05, iA00 == 0 ? C2OD.A00() : C2OD.A02(iA00), 2);
    }
}
