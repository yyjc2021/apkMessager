package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.genai.GenAiSearchSuggestedRow;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.Tkg */
/* loaded from: classes11.dex */
public final class C59237Tkg implements InterfaceC44342Kv3 {
    public final /* synthetic */ TFW A00;
    public final /* synthetic */ GenAiSearchSuggestedRow A01;

    public C59237Tkg(TFW tfw, GenAiSearchSuggestedRow genAiSearchSuggestedRow) {
        this.A00 = tfw;
        this.A01 = genAiSearchSuggestedRow;
    }

    @Override // p000X.InterfaceC44342Kv3
    public void CWr(Sticker sticker, EnumC39902Iwl enumC39902Iwl, String str, int i) {
        String str2 = str;
        C24750yX.A0G(enumC39902Iwl, 3);
        TFW tfw = this.A00;
        GenAiSearchSuggestedRow genAiSearchSuggestedRow = this.A01;
        ThreadKey threadKey = genAiSearchSuggestedRow.A07;
        int i2 = genAiSearchSuggestedRow.A00;
        if (str == null) {
            str2 = "";
        }
        SIP.A00(tfw.A00).A01(threadKey, sticker, enumC39902Iwl, Boolean.valueOf(genAiSearchSuggestedRow.A0J), str2, i2, 0, i);
    }
}
