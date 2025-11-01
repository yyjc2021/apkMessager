package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.montage.forked.viewer.overlays.slider.model.FbSliderVotesModel;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECK;
import p000X.EIV;
import p000X.EJK;
import p000X.NQ3;

/* loaded from: classes7.dex */
public final class MontageSliderSticker implements Parcelable {
    public static volatile MontageStickerOverlayBounds A09;
    public static final Parcelable.Creator CREATOR = EIV.A00(8);
    public EJK A00;
    public FbSliderVotesModel A01;
    public MontageStickerOverlayBounds A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public Set A08;

    public MontageStickerOverlayBounds A00() {
        if (this.A08.contains("stickerBounds")) {
            return this.A02;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = ECK.A0Z();
                }
            }
        }
        return A09;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageSliderSticker) {
                MontageSliderSticker montageSliderSticker = (MontageSliderSticker) obj;
                if (!C24750yX.areEqual(this.A03, montageSliderSticker.A03) || !C24750yX.areEqual(this.A04, montageSliderSticker.A04) || !C24750yX.areEqual(this.A05, montageSliderSticker.A05) || !C24750yX.areEqual(this.A00, montageSliderSticker.A00) || !C24750yX.areEqual(A00(), montageSliderSticker.A00()) || !C24750yX.areEqual(this.A06, montageSliderSticker.A06) || !C24750yX.areEqual(this.A07, montageSliderSticker.A07) || !C24750yX.areEqual(this.A01, montageSliderSticker.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(A00(), C2N6.A04(this.A00, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A03(this.A03))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        EJK ejk = this.A00;
        if (ejk == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, ejk);
        }
        ECK.A1M(parcel, this.A02, i);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        FbSliderVotesModel fbSliderVotesModel = this.A01;
        if (fbSliderVotesModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            fbSliderVotesModel.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A08);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
