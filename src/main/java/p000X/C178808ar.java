package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.8ar */
/* loaded from: classes5.dex */
public final class C178808ar {
    public static final C178818as A01 = new C178818as();
    public final C273418w A00 = C273518x.A00(69215);

    public final int A00(Context context, boolean z) {
        C273418w.A0G(this.A00);
        int i = Resources.getSystem().getDisplayMetrics().widthPixels;
        Resources resourcesA0F = C18N.A0F(context);
        int dimensionPixelSize = i - (!z ? C18N.A0F(context).getDimensionPixelSize(C01882._name_removed__res_0x7f190043) : AbstractC165637oT.A00(resourcesA0F) + resourcesA0F.getDimensionPixelSize(C01882._name_removed__res_0x7f190002));
        Resources resourcesA0F2 = C18N.A0F(context);
        return dimensionPixelSize - (z ? resourcesA0F2.getDimensionPixelSize(C01882._name_removed__res_0x7f190009) : AbstractC165637oT.A00(resourcesA0F2));
    }
}
