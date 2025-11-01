package p000X;

import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.genai.GenAiSearchSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.sticker.StickerSearchSuggestionRow;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.TjV */
/* loaded from: classes11.dex */
public final class C59167TjV implements HOP {

    /* renamed from: $t */
    public final int f3410$t;
    public final Object A00;

    public C59167TjV(Object obj, int i) {
        this.f3410$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HOP
    public void C7b(Sticker sticker, String str, int i, boolean z) {
        int i2 = this.f3410$t;
        AbstractC93754aD.A1K(sticker, str);
        if (i2 != 0) {
            ((StickerSearchSuggestionRow) this.A00).A06.CWk(sticker, C5VY.A0R, EnumC39902Iwl.GENERATED_STICKER, str, i);
        } else {
            ((GenAiSearchSuggestedRow) this.A00).A08.CWk(sticker, C5VY.A0R, EnumC39902Iwl.GENERATED_STICKER, str, i);
        }
    }
}
