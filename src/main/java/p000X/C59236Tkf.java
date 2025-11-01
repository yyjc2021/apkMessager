package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatar.AvatarSearchSuggestedRow;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.Tkf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59236Tkf implements InterfaceC44342Kv3 {
    public final /* synthetic */ TFW A00;
    public final /* synthetic */ AvatarSearchSuggestedRow A01;

    public C59236Tkf(TFW tfw, AvatarSearchSuggestedRow avatarSearchSuggestedRow) {
        this.A00 = tfw;
        this.A01 = avatarSearchSuggestedRow;
    }

    @Override // p000X.InterfaceC44342Kv3
    public void CWr(Sticker sticker, EnumC39902Iwl enumC39902Iwl, String str, int i) {
        String str2 = str;
        C24750yX.A0G(enumC39902Iwl, 3);
        TFW tfw = this.A00;
        AvatarSearchSuggestedRow avatarSearchSuggestedRow = this.A01;
        ThreadKey threadKey = avatarSearchSuggestedRow.A05;
        int i2 = avatarSearchSuggestedRow.A00;
        if (str == null) {
            str2 = "";
        }
        SIP.A00(tfw.A00).A01(threadKey, sticker, enumC39902Iwl, null, str2, i2, i2, i);
    }
}
