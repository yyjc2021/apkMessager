package com.facebook.p116ui.media.attachments.source;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.C51T;
import p000X.C5VY;
import p000X.C5VZ;

/* loaded from: classes4.dex */
public final class MediaResourceSendSource implements Parcelable {
    public static final MediaResourceSendSource A03 = new MediaResourceSendSource(C5VY.A0q, C5VZ.A08);
    public static final Parcelable.Creator CREATOR = new C186178pZ(96);
    public final C5VY A00;
    public final C5VZ A01;
    public final String A02;

    public MediaResourceSendSource(Parcel parcel) {
        Enum enumA06 = C51T.A06(parcel, C5VY.class);
        if (enumA06 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A00 = (C5VY) enumA06;
        Enum enumA062 = C51T.A06(parcel, C5VZ.class);
        if (enumA062 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A01 = (C5VZ) enumA062;
        this.A02 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MediaResourceSendSource)) {
            return false;
        }
        MediaResourceSendSource mediaResourceSendSource = (MediaResourceSendSource) obj;
        return this.A00 == mediaResourceSendSource.A00 && this.A01 == mediaResourceSendSource.A01 && C24750yX.areEqual(this.A02, mediaResourceSendSource.A02);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A01, this.A02});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A00.analyticsName);
        String str = this.A02;
        if (str != null) {
            sbA0k.append("#");
            sbA0k.append(str);
        }
        C5VZ c5vz = this.A01;
        if (c5vz != C5VZ.A08) {
            sbA0k.append('_');
            sbA0k.append(c5vz.analyticsName);
        }
        return C24750yX.A03(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C51T.A0F(parcel, this.A00);
        C51T.A0F(parcel, this.A01);
        parcel.writeString(this.A02);
    }

    public MediaResourceSendSource(C5VY c5vy, C5VZ c5vz, String str) {
        this.A00 = c5vy;
        this.A01 = c5vz;
        this.A02 = str;
    }

    public MediaResourceSendSource(C5VY c5vy, C5VZ c5vz) {
        this(c5vy, c5vz, null);
    }
}
