package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;

/* loaded from: classes5.dex */
public final class ALK implements InterfaceC22058Aeu {
    public static final ALK A00 = new ALK();

    @Override // p000X.InterfaceC22058Aeu
    public Drawable AWd(Context context, InterfaceC22208Ahj interfaceC22208Ahj, boolean z) {
        C24750yX.A0G(interfaceC22208Ahj, 2);
        Drawable drawable = context.getDrawable(C01903.reactions_pile_basic_background);
        C24750yX.A0K(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int iB8n = interfaceC22208Ahj.B8n(context, C0RG.A00, z);
        C24750yX.A0G(layerDrawable, 0);
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id._name_removed__res_0x7f0b117e);
        if (drawableFindDrawableByLayerId != null) {
            drawableFindDrawableByLayerId.setColorFilter(iB8n, PorterDuff.Mode.SRC_IN);
        }
        return layerDrawable;
    }
}
