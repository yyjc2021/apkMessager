package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.stickerhint.StickerHintSuggestedRow;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.Tkh */
/* loaded from: classes11.dex */
public final class C59238Tkh implements InterfaceC44342Kv3 {
    public final /* synthetic */ TFW A00;
    public final /* synthetic */ StickerHintSuggestedRow A01;

    public C59238Tkh(TFW tfw, StickerHintSuggestedRow stickerHintSuggestedRow) {
        this.A00 = tfw;
        this.A01 = stickerHintSuggestedRow;
    }

    @Override // p000X.InterfaceC44342Kv3
    public void CWr(Sticker sticker, EnumC39902Iwl enumC39902Iwl, String str, int i) {
        String str2 = str;
        C24750yX.A0G(enumC39902Iwl, 3);
        TFW tfw = this.A00;
        StickerHintSuggestedRow stickerHintSuggestedRow = this.A01;
        ThreadKey threadKey = stickerHintSuggestedRow.A05;
        int i2 = stickerHintSuggestedRow.A00;
        if (str == null) {
            str2 = "";
        }
        SIP.A00(tfw.A00).A01(threadKey, sticker, enumC39902Iwl, null, str2, i2, 0, i);
    }
}
