package com.facebook.xapp.messaging.gallery.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18O;
import p000X.C22535AnF;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.EBJ;

/* loaded from: classes6.dex */
public final class GalleryMediaItem implements Parcelable, EBJ {
    public static volatile Integer A0C;
    public static final Parcelable.Creator CREATOR = new C36455HTq(45);
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final Uri A06;
    public final Integer A07;
    public final String A08;
    public final String A09;
    public final Set A0A;
    public final boolean A0B;

    /* JADX WARN: Multi-variable type inference failed */
    public GalleryMediaItem(C22535AnF c22535AnF) {
        String str = c22535AnF.A08;
        String str2 = "bucketDisplayName";
        String str3 = str;
        if (str != null) {
            this.A08 = str;
            this.A03 = c22535AnF.A03;
            this.A04 = c22535AnF.A04;
            this.A05 = c22535AnF.A05;
            this.A00 = c22535AnF.A00;
            this.A0B = c22535AnF.A0B;
            this.A07 = c22535AnF.A07;
            String str4 = c22535AnF.A09;
            str2 = "mimeType";
            str3 = str4;
            if (str4 != null) {
                this.A09 = str4;
                this.A01 = c22535AnF.A01;
                Uri uri = c22535AnF.A06;
                str2 = TraceFieldType.Uri;
                str3 = uri;
                if (uri != 0) {
                    this.A06 = uri;
                    this.A02 = c22535AnF.A02;
                    this.A0A = Collections.unmodifiableSet(c22535AnF.A0A);
                    boolean z = this.A0B;
                    int i = this.A01;
                    if (z) {
                        if (i < 0) {
                            throw AnonymousClass001.A0L("If the model is selected, the selectedPositionIndex must be >= 0.");
                        }
                        return;
                    } else {
                        if (i != -1) {
                            throw AnonymousClass001.A0L("If the model is not selected, its selectedPositionIndex should be set to -1.");
                        }
                        return;
                    }
                }
            }
        }
        C2N6.A07(str3, str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EBJ
    public Integer Aul() {
        if (this.A0A.contains("itemType")) {
            return this.A07;
        }
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    A0C = C0RG.A00;
                }
            }
        }
        return A0C;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GalleryMediaItem) {
                GalleryMediaItem galleryMediaItem = (GalleryMediaItem) obj;
                if (!C24750yX.areEqual(this.A08, galleryMediaItem.A08) || this.A03 != galleryMediaItem.A03 || this.A04 != galleryMediaItem.A04 || this.A05 != galleryMediaItem.A05 || this.A00 != galleryMediaItem.A00 || this.A0B != galleryMediaItem.A0B || Aul() != galleryMediaItem.Aul() || !C24750yX.areEqual(this.A09, galleryMediaItem.A09) || this.A01 != galleryMediaItem.A01 || !C24750yX.areEqual(this.A06, galleryMediaItem.A06) || this.A02 != galleryMediaItem.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A06, (C2N6.A04(this.A09, (C2N6.A02((C2N6.A01(C2N6.A01(C2N6.A01(C2N6.A03(this.A08), this.A03), this.A04), this.A05) * 31) + this.A00, this.A0B) * 31) + AbstractC165647oU.A09(Aul())) * 31) + this.A01) * 31) + this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A08);
        parcel.writeLong(this.A03);
        parcel.writeLong(this.A04);
        parcel.writeLong(this.A05);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(AbstractC22364AkP.A01(parcel, this.A07));
        parcel.writeString(this.A09);
        parcel.writeInt(this.A01);
        parcel.writeParcelable(this.A06, i);
        parcel.writeInt(this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0A);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }

    public GalleryMediaItem(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A08 = parcel.readString();
        this.A03 = parcel.readLong();
        this.A04 = parcel.readLong();
        this.A05 = parcel.readLong();
        this.A00 = parcel.readInt();
        int iA02 = 0;
        this.A0B = AbstractC93754aD.A1R(parcel.readInt());
        this.A07 = parcel.readInt() == 0 ? null : AbstractC22359AkK.A0u(parcel, 3);
        this.A09 = parcel.readString();
        this.A01 = parcel.readInt();
        this.A06 = (Uri) parcel.readParcelable(classLoaderA0Q);
        this.A02 = parcel.readInt();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        while (iA02 < i) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A0A = Collections.unmodifiableSet(hashSetA0x);
    }
}
