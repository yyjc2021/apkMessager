package p000X;

import android.view.View;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.widget.text.BetterTextView;

/* loaded from: classes7.dex */
public final class EPE extends C44C {
    public final BetterTextView A00;
    public final GlyphView A01;
    public final /* synthetic */ EOu A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EPE(View view, EOu eOu, MigColorScheme migColorScheme) {
        super(view);
        C24750yX.A0G(migColorScheme, 3);
        this.A02 = eOu;
        GlyphView glyphView = (GlyphView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0817);
        this.A01 = glyphView;
        BetterTextView betterTextView = (BetterTextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b1681);
        this.A00 = betterTextView;
        AbstractC165617oR.A11(view, migColorScheme.AlR());
        glyphView.A00(migColorScheme.BCP());
        ECG.A1B(betterTextView, migColorScheme);
    }
}
