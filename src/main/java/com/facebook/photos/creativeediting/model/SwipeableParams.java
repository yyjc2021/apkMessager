package com.facebook.photos.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes9.dex */
public final class SwipeableParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(71);
    public Integer A00;
    public String A01;
    public String A02;
    public List A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof SwipeableParams) {
                SwipeableParams swipeableParams = (SwipeableParams) obj;
                if (C24750yX.areEqual(this.A02, swipeableParams.A02) && this.A00 == swipeableParams.A00) {
                    ImmutableList immutableListA0d = C18N.A0d(this.A03);
                    ImmutableList immutableListA0d2 = C18N.A0d(swipeableParams.A03);
                    if (immutableListA0d.size() == immutableListA0d2.size()) {
                        int size = immutableListA0d.size();
                        for (int i = 0; i < size; i++) {
                            if (((StickerParams) immutableListA0d.get(i)).A02((StickerParams) immutableListA0d2.get(i))) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04 = AnonymousClass001.A04(this.A02, 527);
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                str = "FRAME";
                break;
            case 2:
                str = "MASK";
                break;
            case 3:
                str = "PARTICLE_EFFECT";
                break;
            default:
                str = "FILTER";
                break;
        }
        return iA04 + str.hashCode() + iIntValue;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeTypedArray((Parcelable[]) this.A03.toArray(new StickerParams[0]), i);
        parcel.writeString(this.A02);
        AbstractC44814L6t.A16(parcel, this.A00);
        parcel.writeString(this.A01);
    }
}
