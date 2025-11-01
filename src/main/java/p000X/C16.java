package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.emoji.plugins.expression.keyboard.EmojiComposerKeyboardFactoryImplementation;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C16 extends C7TS {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EmojiComposerKeyboardFactoryImplementation A01;

    public C16(FbUserSession fbUserSession, EmojiComposerKeyboardFactoryImplementation emojiComposerKeyboardFactoryImplementation) {
        this.A01 = emojiComposerKeyboardFactoryImplementation;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ InterfaceC164997nA A00() {
        return (AbstractC42536KBi) C273418w.A0D(this.A01.A03);
    }

    @Override // p000X.C7TS
    public String A01() {
        return AbstractC180398e1.A00(AbstractC180388e0.A00());
    }

    @Override // p000X.C7TS
    public String A02() {
        return "emoji_popup";
    }

    @Override // p000X.C7TS
    public String A03() {
        return "expression";
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ void A04(InterfaceC164997nA interfaceC164997nA) {
        AbstractC42536KBi abstractC42536KBi = (AbstractC42536KBi) interfaceC164997nA;
        C24750yX.A0G(abstractC42536KBi, 0);
        EmojiComposerKeyboardFactoryImplementation emojiComposerKeyboardFactoryImplementation = this.A01;
        C4MP c4mp = (C4MP) C273418w.A0D(emojiComposerKeyboardFactoryImplementation.A04);
        FbUserSession fbUserSession = this.A00;
        EBB ebb = emojiComposerKeyboardFactoryImplementation.A08;
        C137026bV c137026bV = emojiComposerKeyboardFactoryImplementation.A06;
        InterfaceC161447h8 interfaceC161447h8 = emojiComposerKeyboardFactoryImplementation.A07;
        AbstractC272018e.A0F(c4mp);
        try {
            AbstractC22363AkO.A1U(fbUserSession, ebb, c137026bV, interfaceC161447h8);
            C26147CUc c26147CUc = new C26147CUc();
            c26147CUc.A00 = fbUserSession;
            c26147CUc.A04 = ebb;
            c26147CUc.A02 = c137026bV;
            c26147CUc.A03 = interfaceC161447h8;
            c26147CUc.A01 = C273518x.A00(131187);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            View view = abstractC42536KBi.A00;
            C06D.A02(view);
            ((C39224Ijo) view).A0R = c26147CUc;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
