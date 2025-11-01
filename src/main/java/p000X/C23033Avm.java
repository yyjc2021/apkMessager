package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Avm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23033Avm extends ClickableSpan {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ MigColorScheme A03;
    public final /* synthetic */ String A04;

    public C23033Avm(FbUserSession fbUserSession, C273418w c273418w, MigColorScheme migColorScheme, String str, long j) {
        this.A01 = fbUserSession;
        this.A04 = str;
        this.A00 = j;
        this.A02 = c273418w;
        this.A03 = migColorScheme;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) throws NumberFormatException {
        C24750yX.A0G(view, 0);
        long j = Long.parseLong(this.A04);
        long j2 = this.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "rai_ux_messenger_click");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("viewer_fbid", Long.valueOf(j));
            c62112rgA0A.A7f("surface", "ai_agent_thread");
            c62112rgA0A.A7f("component", "genai_prompt");
            c62112rgA0A.A6X("author_id", Long.valueOf(j2));
            c62112rgA0A.A7f(AnonymousClass000.A00(45), "learn_more");
            c62112rgA0A.Beo();
        }
        ((C168847uw) C273418w.A0D(this.A02)).A00(view);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.A03.AwF());
    }
}
