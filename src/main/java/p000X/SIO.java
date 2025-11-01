package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.composer.VoiceClipKeyboardView;
import com.facebook.messaging.audio.plugins.voiceclip.keyboard.VoiceClipComposerKeyboardFactoryImplementation;
import com.facebook.messaging.avatar.avatartab.plugins.keyboard.AvatarStickerLSKeyboardFactoryImplementation;
import com.facebook.messaging.emoji.plugins.expression.keyboard.EmojiComposerKeyboardFactoryImplementation;
import com.facebook.messaging.stickers.plugins.core.keyboardls.StickerLSKeyboardFactoryImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SIO extends C7TS {

    /* renamed from: $t */
    public final int f3327$t;
    public final Object A00;

    public SIO(Object obj, int i) {
        this.f3327$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ InterfaceC164997nA A00() {
        FbUserSession fbUserSession;
        U8M c59170TjY;
        C17 c17;
        switch (this.f3327$t) {
            case 0:
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(((VoiceClipComposerKeyboardFactoryImplementation) this.A00).A00);
                C24750yX.A0C(layoutInflaterFrom);
                SIV siv = new SIV();
                siv.A00 = layoutInflaterFrom;
                c17 = siv;
                break;
            case 1:
                fbUserSession = ((AvatarStickerLSKeyboardFactoryImplementation) this.A00).A02;
                c59170TjY = C59171TjZ.A00;
                SIX six = new SIX();
                six.A00 = fbUserSession;
                six.A01 = c59170TjY;
                c17 = six;
                break;
            case 2:
                EmojiComposerKeyboardFactoryImplementation emojiComposerKeyboardFactoryImplementation = (EmojiComposerKeyboardFactoryImplementation) this.A00;
                FbUserSession fbUserSession2 = emojiComposerKeyboardFactoryImplementation.A01;
                Context context = emojiComposerKeyboardFactoryImplementation.A00;
                AbstractC90674Kz abstractC90674Kz = emojiComposerKeyboardFactoryImplementation.A02;
                C136706ay c136706ay = emojiComposerKeyboardFactoryImplementation.A05;
                AbstractC22363AkO.A1U(fbUserSession2, context, abstractC90674Kz, c136706ay);
                C17 c172 = new C17(context, abstractC90674Kz);
                c172.A00 = fbUserSession2;
                c172.A03 = c136706ay;
                c172.A01 = C273518x.A00(66287);
                c17 = c172;
                break;
            default:
                StickerLSKeyboardFactoryImplementation stickerLSKeyboardFactoryImplementation = (StickerLSKeyboardFactoryImplementation) this.A00;
                fbUserSession = stickerLSKeyboardFactoryImplementation.A02;
                c59170TjY = new C59170TjY(stickerLSKeyboardFactoryImplementation);
                SIX six2 = new SIX();
                six2.A00 = fbUserSession;
                six2.A01 = c59170TjY;
                c17 = six2;
                break;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c17;
    }

    @Override // p000X.C7TS
    public String A01() {
        switch (this.f3327$t) {
            case 1:
                return AbstractC165597oP.A00(((MobileConfigUnsafeContext) C1CO.A08()).AxI(36598958224249576L) == 0 ? 279 : 280);
            case 2:
                return AbstractC180398e1.A00(AbstractC180388e0.A00());
            case 3:
                return "STICKERS";
            default:
                return null;
        }
    }

    @Override // p000X.C7TS
    public String A02() {
        switch (this.f3327$t) {
            case 0:
                return "audio_popup";
            case 1:
                return AbstractC22351AkC.A00(452);
            case 2:
                return AbstractC22351AkC.A00(146);
            default:
                return "sticker_keyboard_ls";
        }
    }

    @Override // p000X.C7TS
    public String A03() {
        switch (this.f3327$t) {
            case 1:
            case 2:
            case 3:
                return "expression";
            default:
                return null;
        }
    }

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ void A04(InterfaceC164997nA interfaceC164997nA) {
        switch (this.f3327$t) {
            case 0:
                AbstractC42536KBi abstractC42536KBi = (AbstractC42536KBi) interfaceC164997nA;
                C24750yX.A0G(abstractC42536KBi, 0);
                TAR tar = new TAR((VoiceClipComposerKeyboardFactoryImplementation) this.A00);
                View view = abstractC42536KBi.A00;
                if (view == null) {
                    throw AnonymousClass001.A0O();
                }
                ((VoiceClipKeyboardView) view).A07 = tar;
                return;
            case 1:
                SIX six = (SIX) interfaceC164997nA;
                C24750yX.A0G(six, 0);
                AvatarStickerLSKeyboardFactoryImplementation avatarStickerLSKeyboardFactoryImplementation = (AvatarStickerLSKeyboardFactoryImplementation) this.A00;
                AbstractC56224RyX.A0c(six).A0O = new C59168TjW(avatarStickerLSKeyboardFactoryImplementation);
                six.A02(avatarStickerLSKeyboardFactoryImplementation.A01);
                C0X0 c0x0 = avatarStickerLSKeyboardFactoryImplementation.A00;
                SIQ siqA0c = AbstractC56224RyX.A0c(six);
                siqA0c.A01 = c0x0;
                C4GG it = siqA0c.A0V.iterator();
                while (it.hasNext()) {
                    ((AbstractC57340Slf) it.next()).A0H(c0x0);
                }
                InterfaceC165107nL interfaceC165107nL = avatarStickerLSKeyboardFactoryImplementation.A05;
                SIQ siqA0c2 = AbstractC56224RyX.A0c(six);
                siqA0c2.A0N = interfaceC165107nL;
                C4GG it2 = siqA0c2.A0V.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
                SIQ siq = (SIQ) ((AbstractC42536KBi) six).A00;
                if (siq != null) {
                    siq.A0I.setVisibility(8);
                    siq.A0M.setVisibility(8);
                    return;
                }
                return;
            case 2:
                return;
            default:
                SIX six2 = (SIX) interfaceC164997nA;
                C24750yX.A0G(six2, 0);
                StickerLSKeyboardFactoryImplementation stickerLSKeyboardFactoryImplementation = (StickerLSKeyboardFactoryImplementation) this.A00;
                AbstractC56224RyX.A0c(six2).A0O = new C59169TjX(stickerLSKeyboardFactoryImplementation);
                six2.A02(stickerLSKeyboardFactoryImplementation.A01);
                C0X0 c0x02 = stickerLSKeyboardFactoryImplementation.A00;
                SIQ siqA0c3 = AbstractC56224RyX.A0c(six2);
                siqA0c3.A01 = c0x02;
                C4GG it3 = siqA0c3.A0V.iterator();
                while (it3.hasNext()) {
                    ((AbstractC57340Slf) it3.next()).A0H(c0x02);
                }
                InterfaceC165107nL interfaceC165107nL2 = stickerLSKeyboardFactoryImplementation.A06;
                SIQ siqA0c4 = AbstractC56224RyX.A0c(six2);
                siqA0c4.A0N = interfaceC165107nL2;
                C4GG it4 = siqA0c4.A0V.iterator();
                while (it4.hasNext()) {
                    it4.next();
                }
                return;
        }
    }
}
