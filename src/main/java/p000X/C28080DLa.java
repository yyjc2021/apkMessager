package p000X;

import com.facebook.messaging.composer.ComposerKeyboardManager;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.stickers.keyboardopenparams.StickerLSKeyboardOpenParams;
import com.google.common.base.Preconditions;

/* renamed from: X.DLa */
/* loaded from: classes6.dex */
public final class C28080DLa implements InterfaceC36389HQo {
    public final /* synthetic */ C137426cG A00;

    public C28080DLa(C137426cG c137426cG) {
        this.A00 = c137426cG;
    }

    @Override // p000X.InterfaceC36389HQo
    public void Bwt() {
        C136646ar c136646ar = this.A00.A00;
        if (C136646ar.A0d(c136646ar)) {
            ComposerKeyboardManager composerKeyboardManager = c136646ar.A0A;
            C27797D4s c27797D4s = new C27797D4s();
            Integer num = C0RG.A0j;
            C2N6.A07(num, "openTab");
            ComposerKeyboardManager.A02(composerKeyboardManager, C27797D4s.A00(new StickerLSKeyboardOpenParams(num), c27797D4s), AbstractC76793hO.A00(43), null);
        }
    }

    @Override // p000X.InterfaceC36389HQo
    public void C2M(Message message) {
        C137426cG c137426cG = this.A00;
        Preconditions.checkNotNull(message);
        String str = message.A0F().A00;
        C866241k c866241kA0U = AbstractC93754aD.A0U(c137426cG.A00);
        c866241kA0U.A05(str == null ? "" : str);
        c866241kA0U.A03(AbstractC22358AkJ.A06(str));
        c866241kA0U.A02.requestFocus();
    }

    @Override // p000X.InterfaceC36389HQo
    public void CFl(ThreadKey threadKey) {
        C7n9 c7n9 = this.A00.A00.A0G;
        if (c7n9 != null) {
            c7n9.CFl(threadKey);
        }
    }

    @Override // p000X.InterfaceC36389HQo
    public void CTS(C5QV c5qv, Message message) {
        C24750yX.A0G(c5qv, 1);
        this.A00.A00.A1n(c5qv, message);
    }

    @Override // p000X.InterfaceC36389HQo
    public void CUT() {
        C136646ar.A0N(this.A00.A00, 12, true, true);
    }
}
