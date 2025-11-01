package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.7om, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165827om implements InterfaceC22058Aeu {
    public static final C165827om A00 = new C165827om();

    @Override // p000X.InterfaceC22058Aeu
    public Drawable AWd(Context context, InterfaceC22208Ahj interfaceC22208Ahj, boolean z) {
        C24750yX.A0G(interfaceC22208Ahj, 2);
        Drawable drawable = context.getDrawable(C01903.reactions_pile_thin_outline_background);
        if (drawable == null) {
            C24750yX.A0K(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            throw C0RU.createAndThrow();
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int iB8n = interfaceC22208Ahj.B8n(context, C0RG.A00, z);
        C24750yX.A0G(layerDrawable, 0);
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id._name_removed__res_0x7f0b117e);
        if (drawableFindDrawableByLayerId != null) {
            drawableFindDrawableByLayerId.setColorFilter(iB8n, PorterDuff.Mode.SRC_IN);
        }
        int iB8o = interfaceC22208Ahj.B8o(context);
        Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id._name_removed__res_0x7f0b1180);
        if (drawableFindDrawableByLayerId2 != null) {
            drawableFindDrawableByLayerId2.setColorFilter(iB8o, PorterDuff.Mode.SRC_IN);
        }
        return layerDrawable;
    }
}
