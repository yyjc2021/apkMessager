package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatar.AvatarSearchSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.sticker.StickerSearchSuggestionRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.stickerhint.StickerHintSuggestedRow;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.Tke */
/* loaded from: classes11.dex */
public final class C59235Tke implements InterfaceC44601KzL {

    /* renamed from: $t */
    public final int f3412$t;
    public final Object A00;
    public final Object A01;

    public C59235Tke(Object obj, Object obj2, int i) {
        this.f3412$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44601KzL
    public ThreadKey Ai0() {
        switch (this.f3412$t) {
            case 0:
                return ((AvatarSearchSuggestedRow) this.A01).A05;
            case 1:
                return ((StickerSearchSuggestionRow) this.A01).A04;
            default:
                return ((StickerHintSuggestedRow) this.A01).A05;
        }
    }

    @Override // p000X.InterfaceC44601KzL
    public void CCK() {
    }

    @Override // p000X.InterfaceC44601KzL
    public void CCc() {
    }

    @Override // p000X.InterfaceC44601KzL
    public void CCi(int i) {
        switch (this.f3412$t) {
            case 0:
                ((AvatarSearchSuggestedRow) this.A01).A00 = i;
                break;
            case 1:
                ((StickerSearchSuggestionRow) this.A01).A00 = i;
                break;
            default:
                ((StickerHintSuggestedRow) this.A01).A00 = i;
                break;
        }
    }

    @Override // p000X.InterfaceC44601KzL
    public void CER(MediaResource mediaResource) {
        if (mediaResource != null) {
            ((TFW) this.A00).A01(mediaResource);
        }
    }

    @Override // p000X.InterfaceC44601KzL
    public void CWg(Sticker sticker, EnumC39902Iwl enumC39902Iwl, String str, int i) {
        int i2;
        int i3 = this.f3412$t;
        C24750yX.A0G(enumC39902Iwl, 3);
        TFW tfw = (TFW) this.A00;
        Object obj = this.A01;
        switch (i3) {
            case 0:
                i2 = ((AvatarSearchSuggestedRow) obj).A00;
                break;
            case 1:
                i2 = ((StickerSearchSuggestionRow) obj).A00;
                break;
            default:
                i2 = ((StickerHintSuggestedRow) obj).A00;
                break;
        }
        if (str == null) {
            str = "";
        }
        SIP.A00(tfw.A00).A03(sticker, str, i2, i);
    }

    @Override // p000X.InterfaceC44601KzL
    public void CWk(Sticker sticker, C5VY c5vy, EnumC39902Iwl enumC39902Iwl, String str, int i) {
        SIP sip;
        String str2 = str;
        switch (this.f3412$t) {
            case 0:
                AbstractC93764aE.A0k(0, sticker, enumC39902Iwl, c5vy);
                TFW tfw = (TFW) this.A00;
                AvatarSearchSuggestedRow avatarSearchSuggestedRow = (AvatarSearchSuggestedRow) this.A01;
                ThreadKey threadKey = avatarSearchSuggestedRow.A05;
                int i2 = avatarSearchSuggestedRow.A00;
                if (str == null) {
                    str2 = "";
                }
                sip = tfw.A00;
                TEZ tez = sip.A0D;
                if (tez != null) {
                    tez.A00(sticker);
                }
                C273418w.A0G(sip.A0B);
                if (!C174048Ar.A01(sticker)) {
                    N0N n0n = (N0N) C273418w.A0D(sip.A0A);
                    FbUserSession fbUserSession = sip.A02;
                    if (fbUserSession != null) {
                        n0n.A00(fbUserSession, sticker, new C59172Tja(sip));
                    }
                }
                SIP.A00(sip).A02(threadKey, sticker, enumC39902Iwl, null, str2, i2, i2, i);
                sip.A0h();
                return;
            case 1:
                C18O.A1L(sticker, 0, enumC39902Iwl);
                StickerSearchSuggestionRow stickerSearchSuggestionRow = (StickerSearchSuggestionRow) this.A01;
                ThreadKey threadKey2 = stickerSearchSuggestionRow.A04;
                int i3 = stickerSearchSuggestionRow.A00;
                if (str == null) {
                    str2 = "";
                }
                sip = ((TFW) this.A00).A00;
                TEZ tez2 = sip.A0D;
                if (tez2 != null) {
                    tez2.A00(sticker);
                }
                C273418w.A0G(sip.A0B);
                if (!C174048Ar.A01(sticker)) {
                    N0N n0n2 = (N0N) C273418w.A0D(sip.A0A);
                    FbUserSession fbUserSession2 = sip.A02;
                    if (fbUserSession2 != null) {
                        n0n2.A00(fbUserSession2, sticker, new C59172Tja(sip));
                    }
                }
                SIP.A00(sip).A02(threadKey2, sticker, enumC39902Iwl, null, str2, i3, 0, i);
                sip.A0h();
                return;
            default:
                AbstractC93764aE.A0k(0, sticker, enumC39902Iwl, c5vy);
                StickerHintSuggestedRow stickerHintSuggestedRow = (StickerHintSuggestedRow) this.A01;
                C171717zs c171717zs = ((StickerSuggestionsController) C273418w.A0D(stickerHintSuggestedRow.A04)).A02;
                if (c171717zs != null) {
                    C171737zu c171737zu = c171717zs.A01;
                    if (c171737zu != null) {
                        c171737zu.A03 = 0;
                        c171737zu.A04 = 0;
                    }
                    c171717zs.A00();
                }
                TFW tfw2 = (TFW) this.A00;
                ThreadKey threadKey3 = stickerHintSuggestedRow.A05;
                int i4 = stickerHintSuggestedRow.A00;
                if (str == null) {
                    str2 = "";
                }
                sip = tfw2.A00;
                TEZ tez3 = sip.A0D;
                if (tez3 != null) {
                    tez3.A00(sticker);
                }
                C273418w.A0G(sip.A0B);
                if (!C174048Ar.A01(sticker)) {
                    N0N n0n3 = (N0N) C273418w.A0D(sip.A0A);
                    FbUserSession fbUserSession3 = sip.A02;
                    if (fbUserSession3 != null) {
                        n0n3.A00(fbUserSession3, sticker, new C59172Tja(sip));
                    }
                }
                SIP.A00(sip).A02(threadKey3, sticker, enumC39902Iwl, null, str2, i4, 0, i);
                sip.A0h();
                return;
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }
}
