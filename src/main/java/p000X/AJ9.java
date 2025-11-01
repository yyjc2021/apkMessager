package p000X;

import com.facebook.messaging.msys.thread.customization.emoji.fragment.EmojiCustomizationPickerFragment;
import com.facebook.xapp.messaging.composer.hotlike.model.LikeIconCustomizationPickerParams;

/* loaded from: classes5.dex */
public final class AJ9 implements InterfaceC30105E8r {
    public final /* synthetic */ EmojiCustomizationPickerFragment A00;
    public final /* synthetic */ LikeIconCustomizationPickerParams A01;

    public AJ9(EmojiCustomizationPickerFragment emojiCustomizationPickerFragment, LikeIconCustomizationPickerParams likeIconCustomizationPickerParams) {
        this.A00 = emojiCustomizationPickerFragment;
        this.A01 = likeIconCustomizationPickerParams;
    }

    @Override // p000X.InterfaceC30105E8r
    public final void C1D() {
        EmojiCustomizationPickerFragment emojiCustomizationPickerFragment = this.A00;
        emojiCustomizationPickerFragment.A10();
        if (this.A01.A06) {
            C273418w.A0G(emojiCustomizationPickerFragment.A00);
            C27713D0y.A00(emojiCustomizationPickerFragment.mParentFragment);
        }
    }
}
