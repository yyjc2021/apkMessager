package p000X;

import android.text.Editable;
import android.text.NoCopySpan;
import android.text.TextWatcher;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.genai.GenAiSearchSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.recentemoji.RecentEmojiSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.stickerhint.StickerHintSuggestedRow;

/* loaded from: classes11.dex */
public final class TXi implements NoCopySpan, TextWatcher {

    /* renamed from: $t */
    public final int f3340$t;
    public final Object A00;

    public TXi(Object obj, int i) {
        this.f3340$t = i;
        this.A00 = obj;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        switch (this.f3340$t) {
            case 0:
                ((GenAiSearchSuggestedRow) this.A00).A0J = false;
                break;
            case 1:
                RecentEmojiSuggestedRow.A00((RecentEmojiSuggestedRow) this.A00);
                break;
            default:
                StickerHintSuggestedRow.A00((StickerHintSuggestedRow) this.A00);
                break;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
