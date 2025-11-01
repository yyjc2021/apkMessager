package p000X;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Avn */
/* loaded from: classes6.dex */
public final class C23034Avn extends ClickableSpan {
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC881248q A02;
    public final /* synthetic */ C25196Bs1 A03;
    public final /* synthetic */ C140926iV A04;

    public C23034Avn(Uri uri, FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C25196Bs1 c25196Bs1, C140926iV c140926iV) {
        this.A04 = c140926iV;
        this.A01 = fbUserSession;
        this.A02 = interfaceC881248q;
        this.A00 = uri;
        this.A03 = c25196Bs1;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) throws NumberFormatException {
        this.A04.A0M(AbstractC480329m.A00(this.A02), this.A00, this.A01, "GroupInviteLinkSettingsComponent.ResourcesScope.getDescription");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(this.A03.A01.CsG(C29V.A09));
    }
}
