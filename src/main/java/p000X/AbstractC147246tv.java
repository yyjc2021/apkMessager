package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.draft.event.MessageDraftLoggingEvent;
import com.facebook.xapp.messaging.composer.draft.event.MessageDraftSavingEvent;
import com.facebook.xapp.messaging.composer.text.event.TextFieldStateChangedEvent;
import com.facebook.xapp.messaging.composer.typingindicator.event.UserCancelTypingEvent;
import com.facebook.xapp.messaging.composer.typingindicator.event.UserTypingEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.6tv */
/* loaded from: classes4.dex */
public abstract class AbstractC147246tv {
    public static final InterfaceC22133AgJ A00 = C147256tw.A00;

    public static final void A00(Handler handler, FbUserSession fbUserSession, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, AnonymousClass705 anonymousClass705, EBO ebo, Runnable runnable) {
        C18Q.A0J(0, c137236bs, fbUserSession, ebo, anonymousClass705);
        AbstractC93754aD.A1M(handler, runnable);
        handler.removeCallbacks(runnable);
        boolean zA1T = C18O.A1T(ebo.getText().length());
        boolean zA0Q = AbstractC18130li.A0Q(ebo.getText());
        C1510871g c1510871g = new C1510871g(anonymousClass705);
        c1510871g.A03 = !zA0Q;
        c1510871g.A05 = zA1T;
        interfaceC1518978u.Cvj(new AnonymousClass705(c1510871g));
        boolean zA1X = C18N.A1X(C1CO.A08(), 36315833979513150L);
        if (anonymousClass705.A05 != zA1T && zA1X) {
            TextFieldStateChangedEvent textFieldStateChangedEvent = new TextFieldStateChangedEvent();
            textFieldStateChangedEvent.A00 = zA1T;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, textFieldStateChangedEvent);
        }
        AbstractC167517se.A02(c137236bs, !zA0Q ? UserTypingEvent.A03 : UserCancelTypingEvent.A03);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Handler handler, ThreadKey threadKey, C137236bs c137236bs, InterfaceC162987ji interfaceC162987ji, C1509270l c1509270l, C146906tL c146906tL, EBO ebo, Runnable runnable, String str) {
        Integer num;
        C24750yX.A0G(c137236bs, 0);
        AbstractC93764aE.A0j(1, interfaceC162987ji, threadKey, ebo);
        AbstractC93764aE.A14(handler, runnable, str);
        C24750yX.A0G(c146906tL, 9);
        if (c1509270l == null || !c1509270l.A03) {
            C146906tL.A01(c146906tL, false);
            CharSequence charSequenceA03 = AbstractC29281Ij.A03(ebo.getText(), true);
            interfaceC162987ji.AH1(threadKey, charSequenceA03);
            AbstractC167517se.A02(c137236bs, MessageDraftSavingEvent.A03);
            if (str.length() > 0) {
                C24750yX.A0F(charSequenceA03);
                if (charSequenceA03.length() == 0) {
                    num = C0RG.A00;
                } else if (str.equals(charSequenceA03.toString())) {
                    return;
                } else {
                    num = C0RG.A01;
                }
            }
            C24750yX.A0G(num, 0);
            MessageDraftLoggingEvent messageDraftLoggingEvent = new MessageDraftLoggingEvent();
            messageDraftLoggingEvent.A00 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, messageDraftLoggingEvent);
        }
    }

    public static final void A02(InterfaceC1518978u interfaceC1518978u, AnonymousClass705 anonymousClass705, EBO ebo) {
        ebo.D5M("");
        ebo.D4U(0, 0);
        CharSequence charSequenceA00 = anonymousClass705.A00();
        C24750yX.A0C(charSequenceA00);
        if (charSequenceA00.length() > 0) {
            C1510871g c1510871g = new C1510871g(anonymousClass705);
            c1510871g.A00("");
            interfaceC1518978u.Cvj(new AnonymousClass705(c1510871g));
        }
    }

    public static final boolean A03(InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, AnonymousClass705 anonymousClass705, boolean z) {
        if (anonymousClass705.A05 == z) {
            return false;
        }
        C1510871g c1510871g = new C1510871g(anonymousClass705);
        c1510871g.A05 = z;
        interfaceC1518978u.Cvj(new AnonymousClass705(c1510871g));
        if (!C18N.A1X(C1CO.A08(), 36315833979513150L)) {
            return true;
        }
        TextFieldStateChangedEvent textFieldStateChangedEvent = new TextFieldStateChangedEvent();
        textFieldStateChangedEvent.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, textFieldStateChangedEvent);
        return true;
    }
}
