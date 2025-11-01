package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.aibot.promptsheet.event.MetaAiAutoSendPromptSheetEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AddAiBotCommandsWithNux;
import com.facebook.xapp.messaging.composer.text.event.ClearTextEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.AOk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21482AOk implements InterfaceC44492KxZ {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C137236bs A02;
    public final /* synthetic */ AnonymousClass715 A03;
    public final /* synthetic */ EBO A04;

    public C21482AOk(FbUserSession fbUserSession, C273418w c273418w, C137236bs c137236bs, AnonymousClass715 anonymousClass715, EBO ebo) {
        this.A00 = fbUserSession;
        this.A01 = c273418w;
        this.A02 = c137236bs;
        this.A04 = ebo;
        this.A03 = anonymousClass715;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
    }

    @Override // p000X.InterfaceC44492KxZ
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        JAI jai = (JAI) obj;
        C24750yX.A0G(jai, 0);
        C273418w.A0G(this.A01);
        if (C18N.A1X(C1CO.A0B(this.A00, 0), 36324368078493195L) && jai.A00 == C0RG.A0C) {
            C137236bs c137236bs = this.A02;
            String str = jai.A03;
            C24750yX.A0G(str, 1);
            MetaAiAutoSendPromptSheetEvent metaAiAutoSendPromptSheetEvent = new MetaAiAutoSendPromptSheetEvent();
            metaAiAutoSendPromptSheetEvent.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, metaAiAutoSendPromptSheetEvent);
            return;
        }
        CharSequence text = this.A04.getText();
        C137236bs c137236bs2 = this.A02;
        AbstractC167517se.A02(c137236bs2, ClearTextEvent.A00);
        AbstractC167517se.A02(c137236bs2, new AddAiBotCommandsWithNux(jai.A00 == C0RG.A0C ? jai.A03 : null, C24750yX.A07(new C22571Anq(EnumC134246Ry.A03))));
        if (text.length() > 0) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(' ');
            AbstractC167517se.A02(c137236bs2, C7VS.A00(AnonymousClass001.A0b(text, sbA0k)));
        }
        this.A03.A00 = true;
    }
}
