package p000X;

import android.text.TextPaint;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.9W5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9W5 extends AbstractC30254EFd {
    public C1926896s A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9W5) {
            return C24750yX.areEqual(this.A01, ((C9W5) obj).A01);
        }
        return false;
    }

    public int hashCode() {
        return this.A01.hashCode();
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        C1926896s c1926896s = this.A00;
        FbUserSession fbUserSession = c1926896s.A00;
        C9ZT c9zt = C9ZT.IN_THREAD_PROFILE_SECTION;
        long jA0A = AbstractC93754aD.A0A(AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession).A02));
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ucd_msgr_persistent_disclosure_open_click");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("consumer_id", Long.valueOf(jA0A));
            c62112rgA0A.A5q(c9zt, "entry_point");
            c62112rgA0A.Beo();
        }
        C273418w.A0G(c1926896s.A01);
        C44827L7j.A07(AbstractC93734aB.A0B(view), null, AbstractC76803hP.A06(), AbstractC165607oQ.A0D("com.bloks.www.messenger.ucd.business.chats.privacy.disclosure").A00(), AbstractC44921yC.A00(view), 90, 48);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
