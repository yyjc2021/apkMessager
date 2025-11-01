package com.facebook.messaging.montage.p055ui.music.uistate;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes6.dex */
public final class MusicStickerViewerPopupUiState extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EIV(19);
    public final String A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public MusicStickerViewerPopupUiState(String str, String str2, String str3, boolean z) {
        C18Q.A0W(str, str2, str3);
        this.A02 = str;
        this.A01 = str2;
        this.A00 = str3;
        this.A03 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MusicStickerViewerPopupUiState) {
                MusicStickerViewerPopupUiState musicStickerViewerPopupUiState = (MusicStickerViewerPopupUiState) obj;
                if (!C24750yX.areEqual(this.A02, musicStickerViewerPopupUiState.A02) || !C24750yX.areEqual(this.A01, musicStickerViewerPopupUiState.A01) || !C24750yX.areEqual(this.A00, musicStickerViewerPopupUiState.A00) || this.A03 != musicStickerViewerPopupUiState.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02))), this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A03 ? 1 : 0);
    }

    public MusicStickerViewerPopupUiState() {
        this("", "", "", false);
    }
}
