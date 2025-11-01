package p000X;

import com.facebook.fbui.widget.glyph.GlyphView;

/* renamed from: X.IhS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39152IhS extends AbstractC36482HUz {
    public GlyphView A00;

    public static final void A00(C39152IhS c39152IhS) {
        boolean zA00;
        L6Q l6q = ((AbstractC36482HUz) c39152IhS).A08;
        if (l6q == null || ((AbstractC36482HUz) c39152IhS).A07 == null) {
            GlyphView glyphView = c39152IhS.A00;
            C24750yX.A0F(glyphView);
            glyphView.setVisibility(8);
            return;
        }
        if (l6q.B6L() != null) {
            L6Q l6q2 = ((AbstractC36482HUz) c39152IhS).A08;
            C24750yX.A0F(l6q2);
            C6IX c6ixB6L = l6q2.B6L();
            C24750yX.A0F(c6ixB6L);
            zA00 = c6ixB6L.A00();
        } else {
            zA00 = false;
        }
        GlyphView glyphView2 = c39152IhS.A00;
        C24750yX.A0F(glyphView2);
        glyphView2.setVisibility(zA00 ? 0 : 8);
        GlyphView glyphView3 = c39152IhS.A00;
        C24750yX.A0F(glyphView3);
        L6R l6r = ((AbstractC36482HUz) c39152IhS).A07;
        C24750yX.A0F(l6r);
        glyphView3.setSelected(l6r.BZT());
    }
}
