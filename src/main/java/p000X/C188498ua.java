package p000X;

import android.text.TextPaint;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.notificationmessages.model.NotificationMessageManageParam;
import com.facebook.messaging.business.plugins.marketingmessaging.ctmoptin.hintcard.MMCTMComposerDefaultOptInHintCardImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.8ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188498ua extends AbstractC30254EFd {

    /* renamed from: $t */
    public final int f568$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C188498ua(Object obj, Object obj2, int i) {
        super(null, null);
        this.f568$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) throws NumberFormatException {
        if (this.f568$t != 0) {
            C24750yX.A0G(view, 0);
            ((InterfaceC22036AeY) this.A00).BPl(AbstractC93734aB.A0B(view), (InterfaceC1519178w) this.A01);
            return;
        }
        int iA00 = FiL.A00(C0RG.A01);
        if (this.A00 == EnumC182828j0.POST_OPT_OUT) {
            iA00 = FiL.A00(C0RG.A00);
        }
        NotificationMessageManageParam notificationMessageManageParam = new NotificationMessageManageParam(null, iA00);
        MMCTMComposerDefaultOptInHintCardImplementation mMCTMComposerDefaultOptInHintCardImplementation = (MMCTMComposerDefaultOptInHintCardImplementation) this.A01;
        C6UH c6uh = (C6UH) C273418w.A0D(mMCTMComposerDefaultOptInHintCardImplementation.A04);
        FbUserSession fbUserSession = mMCTMComposerDefaultOptInHintCardImplementation.A02;
        ThreadSummary threadSummary = mMCTMComposerDefaultOptInHintCardImplementation.A05;
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        c6uh.A00(mMCTMComposerDefaultOptInHintCardImplementation.A00, mMCTMComposerDefaultOptInHintCardImplementation.A01, fbUserSession, notificationMessageManageParam, threadKey, threadSummary, AnonymousClass001.A0K(), new C29673DwS(mMCTMComposerDefaultOptInHintCardImplementation, 25));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
