package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.8Uv */
/* loaded from: classes5.dex */
public final class C8Uv {
    public final HT1 A01 = (HT1) C272118f.A01(65574);
    public final C183708kg A02 = (C183708kg) C272118f.A01(100166);
    public final C0M4 A00 = new C271918d(68314);

    public LayerDrawable A00(InterfaceC187048r6 interfaceC187048r6) {
        int i;
        int i2;
        ThreadViewColorScheme threadViewColorSchemeA00 = ((C135306Wa) this.A00.get()).A00(interfaceC187048r6);
        ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r6 != null ? interfaceC187048r6.BIk() : null;
        if (!((Boolean) this.A02.A00.A00.get()).booleanValue()) {
            LayerDrawable layerDrawable = (LayerDrawable) this.A01.getDrawable(C01903.message_reactions_updated_reactions_view_background);
            int iB6y = interfaceC187048r6 != null ? interfaceC187048r6.B6y(C0RG.A01) : threadViewColorSchemeA00.A05;
            if (threadThemeInfoBIk != null && (i2 = threadThemeInfoBIk.A0L) != 0) {
                iB6y = i2;
            }
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id._name_removed__res_0x7f0b0e00);
            if (drawableFindDrawableByLayerId != null) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                drawableFindDrawableByLayerId.setColorFilter(iB6y, mode);
                int iBJE = interfaceC187048r6 != null ? interfaceC187048r6.BJE() : threadViewColorSchemeA00.A0E.BHB();
                drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id._name_removed__res_0x7f0b0e02);
                if (drawableFindDrawableByLayerId != null) {
                    drawableFindDrawableByLayerId.setColorFilter(iBJE, mode);
                    return layerDrawable;
                }
            }
            AnonymousClass066.A00(drawableFindDrawableByLayerId);
        } else {
            int i3 = threadViewColorSchemeA00.A04;
            if (threadThemeInfoBIk != null && (i = threadThemeInfoBIk.A0L) != 0) {
                i3 = i;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) this.A01.getDrawable(C01903.message_reactions_reactions_view_background);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id._name_removed__res_0x7f0b0e01);
            if (drawableFindDrawableByLayerId2 != null) {
                drawableFindDrawableByLayerId2.setColorFilter(i3, PorterDuff.Mode.SRC_IN);
                return layerDrawable2;
            }
            AnonymousClass066.A00(drawableFindDrawableByLayerId2);
        }
        throw C0RU.createAndThrow();
    }
}
