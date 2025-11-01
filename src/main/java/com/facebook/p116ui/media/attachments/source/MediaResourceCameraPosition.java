package com.facebook.p116ui.media.attachments.source;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.C51T;
import p000X.EnumC113705Vb;

/* loaded from: classes4.dex */
public final class MediaResourceCameraPosition implements Parcelable {
    public static final MediaResourceCameraPosition A01 = new MediaResourceCameraPosition(EnumC113705Vb.A04);
    public static final Parcelable.Creator CREATOR = new C186178pZ(95);
    public final EnumC113705Vb A00;

    public MediaResourceCameraPosition(Parcel parcel) {
        Enum enumA06 = C51T.A06(parcel, EnumC113705Vb.class);
        if (enumA06 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = (EnumC113705Vb) enumA06;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof MediaResourceCameraPosition) && ((MediaResourceCameraPosition) obj).A00 == this.A00;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00});
    }

    public String toString() {
        return this.A00.analyticsName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C51T.A0F(parcel, this.A00);
    }

    public MediaResourceCameraPosition(EnumC113705Vb enumC113705Vb) {
        this.A00 = enumC113705Vb;
    }
}
