package p000X;

import android.os.Build;
import android.os.Bundle;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.p055ui.music.fragment.MusicStickerViewerPopupBottomSheetFragment;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dn5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29096Dn5 extends C0RQ implements Function0 {
    public final /* synthetic */ MusicStickerViewerPopupBottomSheetFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29096Dn5(MusicStickerViewerPopupBottomSheetFragment musicStickerViewerPopupBottomSheetFragment) {
        super(0);
        this.this$0 = musicStickerViewerPopupBottomSheetFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016 A[RETURN] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Object parcelable;
        int i = Build.VERSION.SDK_INT;
        Bundle bundle = this.this$0.mArguments;
        if (i >= 33) {
            if (bundle != null) {
                parcelable = bundle.getParcelable("montage_music_sticker_key", MontageMusicSticker.class);
                if (parcelable != null) {
                    return parcelable;
                }
            }
        } else if (bundle != null) {
            parcelable = bundle.getParcelable("montage_music_sticker_key");
            if (parcelable != null) {
            }
        }
        throw AnonymousClass001.A0O();
    }
}
