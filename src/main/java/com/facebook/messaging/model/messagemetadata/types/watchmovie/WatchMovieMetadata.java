package com.facebook.messaging.model.messagemetadata.types.watchmovie;

import android.os.Parcel;
import com.facebook.messaging.model.messagemetadata.common.MessageMetadata;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C2L6;
import p000X.C38941mF;
import p000X.C58578TWi;
import p000X.EnumC56745SUd;
import p000X.InterfaceC60155UBk;

/* loaded from: classes11.dex */
public final class WatchMovieMetadata implements MessageMetadata {
    public static final InterfaceC60155UBk CREATOR = new C58578TWi(3);
    public int A00;

    @Override // com.facebook.messaging.model.messagemetadata.common.MessageMetadata
    public C2L6 AIV() {
        C2L6 c2l6 = new C2L6(C38941mF.A00);
        c2l6.A0r("name", EnumC56745SUd.A07.value);
        c2l6.A0n("confidence", this.A00);
        return c2l6;
    }

    @Override // com.facebook.messaging.model.messagemetadata.common.MessageMetadata
    public EnumC56745SUd BLO() {
        return EnumC56745SUd.A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof WatchMovieMetadata) && this.A00 == ((WatchMovieMetadata) obj).A00;
    }

    public int hashCode() {
        return Arrays.hashCode(AnonymousClass001.A1Z(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
    }
}
