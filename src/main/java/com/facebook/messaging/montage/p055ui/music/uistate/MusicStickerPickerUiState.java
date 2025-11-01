package com.facebook.messaging.montage.p055ui.music.uistate;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.CL0;
import p000X.EIV;

/* loaded from: classes6.dex */
public final class MusicStickerPickerUiState extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EIV(18);
    public final long A00;
    public final long A01;
    public final MontageStickerOverlayBounds A02;
    public final CL0 A03;
    public final MusicData A04;
    public final boolean A05;

    public MusicStickerPickerUiState(MontageStickerOverlayBounds montageStickerOverlayBounds, CL0 cl0, MusicData musicData, long j, long j2, boolean z) {
        C18P.A1I(cl0, musicData);
        this.A03 = cl0;
        this.A04 = musicData;
        this.A01 = j;
        this.A00 = j2;
        this.A02 = montageStickerOverlayBounds;
        this.A05 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MusicStickerPickerUiState) {
                MusicStickerPickerUiState musicStickerPickerUiState = (MusicStickerPickerUiState) obj;
                if (this.A03 != musicStickerPickerUiState.A03 || !C24750yX.areEqual(this.A04, musicStickerPickerUiState.A04) || this.A01 != musicStickerPickerUiState.A01 || this.A00 != musicStickerPickerUiState.A00 || !C24750yX.areEqual(this.A02, musicStickerPickerUiState.A02) || this.A05 != musicStickerPickerUiState.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass002.A01(this.A00, AnonymousClass002.A01(this.A01, AnonymousClass002.A03(this.A04, C18N.A06(this.A03)))) + AnonymousClass001.A00(this.A02)) * 31, this.A05);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A03);
        parcel.writeParcelable(this.A04, i);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
