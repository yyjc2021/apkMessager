package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes7.dex */
public final class EIE {
    public final Context A00;
    public final FbUserSession A01;
    public final GlyphView A02;
    public final C273418w A03;
    public final C273418w A04;
    public final FbTextView A05;

    public EIE(FbUserSession fbUserSession, GlyphView glyphView, FbTextView fbTextView) {
        C24750yX.A0J(glyphView, fbTextView);
        this.A01 = fbUserSession;
        this.A02 = glyphView;
        this.A05 = fbTextView;
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A00 = contextA0H;
        this.A03 = AbstractC165607oQ.A0M();
        this.A04 = C273518x.A00(101113);
    }
}
