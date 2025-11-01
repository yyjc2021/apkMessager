package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.common.base.Preconditions;

/* renamed from: X.Hdz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36830Hdz extends View {
    public final Drawable A00;

    public C36830Hdz(Context context, float[] fArr, float f, int i) {
        super(context);
        HVA hva = new HVA(i, fArr);
        this.A00 = hva;
        setLayerType(2, null);
        setAlpha(f);
        setBackground(hva);
    }

    public static int A00(boolean z, boolean z2) {
        int iA02 = HY6.A02((z2 || z) ? S2E.A2z : S2E.A0A, z);
        Preconditions.checkNotNull(Integer.valueOf(iA02));
        return iA02;
    }

    public void A01(int i, int i2) {
        setMeasuredDimension(i, i2);
    }
}
