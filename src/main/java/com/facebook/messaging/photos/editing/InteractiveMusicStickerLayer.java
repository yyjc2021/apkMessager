package com.facebook.messaging.photos.editing;

import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import p000X.C4c;
import p000X.CL0;

/* loaded from: classes8.dex */
public final class InteractiveMusicStickerLayer extends InteractiveStickerLayer {
    public C4c A00;

    public MontageMusicSticker A0B() {
        MusicStickerPickerUiState musicStickerPickerUiState = (MusicStickerPickerUiState) this.A00.A01.getValue();
        if (musicStickerPickerUiState == null) {
            return null;
        }
        CL0 cl0 = musicStickerPickerUiState.A03;
        MusicData musicData = musicStickerPickerUiState.A04;
        long j = musicStickerPickerUiState.A01;
        return new MontageMusicSticker(musicStickerPickerUiState.A02, cl0, musicData, "", "", null, "", "", musicStickerPickerUiState.A00, j);
    }
}
