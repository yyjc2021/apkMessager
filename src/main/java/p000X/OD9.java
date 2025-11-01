package p000X;

import com.facebook.browser.lite.chrome.container.BondiBrowserHeader;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.litho.LithoView;

/* loaded from: classes9.dex */
public final class OD9 implements Runnable {
    public static final String __redex_internal_original_name = "BondiBrowserHeader$setHeaderStaticAction$1";
    public final /* synthetic */ InterfaceC44638Kzx A00;
    public final /* synthetic */ BondiBrowserHeader A01;
    public final /* synthetic */ GlyphButton A02;

    public OD9(InterfaceC44638Kzx interfaceC44638Kzx, BondiBrowserHeader bondiBrowserHeader, GlyphButton glyphButton) {
        this.A00 = interfaceC44638Kzx;
        this.A01 = bondiBrowserHeader;
        this.A02 = glyphButton;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC44638Kzx interfaceC44638Kzx = this.A00;
        boolean z = interfaceC44638Kzx instanceof InterfaceC50580Oaw;
        BondiBrowserHeader bondiBrowserHeader = this.A01;
        GlyphButton glyphButton = this.A02;
        if (!z) {
            LithoView lithoView = bondiBrowserHeader.A0J;
            if (lithoView != null) {
                lithoView.setVisibility(4);
            }
            glyphButton.setVisibility(0);
        } else if (bondiBrowserHeader.A09 == null) {
            C24750yX.A0O("browserMobileConfig");
            throw C0RU.createAndThrow();
        }
        AbstractC44815L6u.A12(bondiBrowserHeader, glyphButton, interfaceC44638Kzx);
    }
}
