package com.facebook.stickers.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.TriState;
import p000X.AnonymousClass001;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.EnumC147146tj;

/* loaded from: classes4.dex */
public final class StickerCapabilities implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(91);
    public final TriState A00;
    public final TriState A01;
    public final TriState A02;
    public final TriState A03;
    public final TriState A04;
    public final TriState A05;
    public final TriState A06;

    public StickerCapabilities(Parcel parcel) {
        this.A00 = TriState.fromDbValue(parcel.readInt());
        this.A01 = TriState.fromDbValue(parcel.readInt());
        this.A02 = TriState.fromDbValue(parcel.readInt());
        this.A06 = TriState.fromDbValue(parcel.readInt());
        this.A05 = TriState.fromDbValue(parcel.readInt());
        this.A04 = TriState.fromDbValue(parcel.readInt());
        this.A03 = TriState.fromDbValue(parcel.readInt());
    }

    public final boolean A00() {
        TriState triState = this.A00;
        TriState triState2 = TriState.UNSET;
        return (triState == triState2 || this.A01 == triState2 || this.A02 == triState2 || this.A06 == triState2 || this.A05 == triState2 || this.A04 == triState2 || this.A03 == triState2) ? false : true;
    }

    public final boolean A01(EnumC147146tj enumC147146tj) {
        TriState triState;
        switch (enumC147146tj == null ? -1 : enumC147146tj.ordinal()) {
            case 0:
            case 1:
                triState = this.A02;
                break;
            case 2:
            case 8:
            case 9:
            case 10:
                triState = this.A00;
                break;
            case 3:
                triState = this.A01;
                break;
            case 4:
                triState = this.A05;
                break;
            case 5:
                triState = this.A06;
                break;
            case 6:
                triState = this.A04;
                break;
            case 7:
                triState = this.A03;
                break;
            default:
                return false;
        }
        return triState.asBoolean(false);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StickerCapabilities) {
                StickerCapabilities stickerCapabilities = (StickerCapabilities) obj;
                if (this.A00 != stickerCapabilities.A00 || this.A01 != stickerCapabilities.A01 || this.A02 != stickerCapabilities.A02 || this.A06 != stickerCapabilities.A06 || this.A05 != stickerCapabilities.A05 || this.A04 != stickerCapabilities.A04 || this.A03 != stickerCapabilities.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("StickerCapabilities{isCommentsCapable=");
        sbA0k.append(this.A00);
        sbA0k.append(", isComposerCapable=");
        sbA0k.append(this.A01);
        sbA0k.append(", isMessengerCapable=");
        sbA0k.append(this.A02);
        sbA0k.append(", isSmsCapable=");
        sbA0k.append(this.A06);
        sbA0k.append(", isPostsCapable=");
        sbA0k.append(this.A05);
        sbA0k.append(", isMontageCapable=");
        sbA0k.append(this.A04);
        sbA0k.append(", isMessengerKidsCapable=");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0f(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00.getDbValue());
        parcel.writeInt(this.A01.getDbValue());
        parcel.writeInt(this.A02.getDbValue());
        parcel.writeInt(this.A06.getDbValue());
        parcel.writeInt(this.A05.getDbValue());
        parcel.writeInt(this.A04.getDbValue());
        parcel.writeInt(this.A03.getDbValue());
    }

    public StickerCapabilities(TriState triState, TriState triState2, TriState triState3, TriState triState4, TriState triState5, TriState triState6, TriState triState7) {
        if (triState != null) {
            this.A00 = triState;
            if (triState2 != null) {
                this.A01 = triState2;
                if (triState3 != null) {
                    this.A02 = triState3;
                    if (triState4 != null) {
                        this.A06 = triState4;
                        if (triState5 != null) {
                            this.A05 = triState5;
                            if (triState6 != null) {
                                this.A04 = triState6;
                                if (triState7 != null) {
                                    this.A03 = triState7;
                                    return;
                                }
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                throw AnonymousClass001.A0P("Required value was null.");
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }
}
