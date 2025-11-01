package p000X;

import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C4c extends AbstractC26041CPk {
    public C0WC A00;
    public C0WF A01;

    public C4c() {
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A00 = c0vwA00;
        this.A01 = AbstractC22352AkD.A0z(c0vwA00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final void A00(MontageMusicSticker montageMusicSticker, MusicData musicData) {
        C0WC c0wc = this.A00;
        MusicStickerPickerUiState musicStickerPickerUiState = (MusicStickerPickerUiState) c0wc.getValue();
        boolean z = false;
        if (musicStickerPickerUiState != null && musicStickerPickerUiState.A05) {
            z = true;
        }
        CL0 cl0 = montageMusicSticker.A04;
        if (cl0 == null) {
            cl0 = CL0.A04;
        }
        long j = montageMusicSticker.A02;
        long j2 = montageMusicSticker.A01;
        if (j2 == 0) {
            j2 = musicData.A00;
        }
        AbstractC22356AkH.A1U(c0wc, new MusicStickerPickerUiState(montageMusicSticker.A03, cl0, musicData, j, j2, z));
    }
}
