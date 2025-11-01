package p000X;

import android.view.View;
import android.widget.TextView;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* loaded from: classes7.dex */
public final class EPF extends C44C {
    public final TextView A00;
    public final GlyphView A01;
    public final GlyphView A02;
    public final /* synthetic */ EOu A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EPF(View view, EOu eOu, MigColorScheme migColorScheme) {
        super(view);
        C24750yX.A0G(migColorScheme, 3);
        this.A03 = eOu;
        GlyphView glyphView = (GlyphView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b07fa);
        this.A02 = glyphView;
        TextView textView = (TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b1707);
        this.A00 = textView;
        GlyphView glyphView2 = (GlyphView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0480);
        this.A01 = glyphView2;
        glyphView2.setOnClickListener(new ViewOnClickListenerC34478Ga8(eOu));
        AbstractC165617oR.A11(view, migColorScheme.AlR());
        glyphView.A00(migColorScheme.B7P());
        AbstractC22355AkG.A16(textView, migColorScheme);
        glyphView2.A00(migColorScheme.B7P());
    }
}
