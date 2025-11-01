package com.facebook.messaging.montage.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECK;
import p000X.EIV;
import p000X.GAt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MontageTagSticker implements Parcelable {
    public static volatile MontageStickerOverlayBounds A05;
    public static final Parcelable.Creator CREATOR = EIV.A00(10);
    public MontageStickerOverlayBounds A00;
    public String A01;
    public String A02;
    public String A03;
    public Set A04;

    public MontageTagSticker(GAt gAt) {
        this.A00 = gAt.A00;
        this.A01 = gAt.A01;
        String str = gAt.A02;
        C2N6.A07(str, "tagId");
        this.A02 = str;
        String str2 = gAt.A03;
        C2N6.A07(str2, "type");
        this.A03 = str2;
        this.A04 = Collections.unmodifiableSet(gAt.A04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public MontageStickerOverlayBounds A00() {
        if (this.A04.contains("montageStickerOverlayBounds")) {
            return this.A00;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = ECK.A0Z();
                }
            }
        }
        return A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageTagSticker) {
                MontageTagSticker montageTagSticker = (MontageTagSticker) obj;
                if (!C24750yX.areEqual(A00(), montageTagSticker.A00()) || !C24750yX.areEqual(this.A01, montageTagSticker.A01) || !C24750yX.areEqual(this.A02, montageTagSticker.A02) || !C24750yX.areEqual(this.A03, montageTagSticker.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(A00()))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ECK.A1M(parcel, this.A00, i);
        C18P.A10(parcel, this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
