package com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.C4GG;
import p000X.InterfaceC30059E6w;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MessengerExternalMediaResource implements Parcelable, InterfaceC30059E6w {
    public static final Parcelable.Creator CREATOR = new C36455HTq(42);
    public long A00;
    public Uri A01;
    public MediaResource A02;
    public ImmutableList A03;
    public String A04;
    public String A05;
    public String A06;

    public MessengerExternalMediaResource(Uri uri, MediaResource mediaResource, ImmutableList immutableList, String str, String str2, String str3) {
        C2N6.A07(str, "appId");
        this.A04 = str;
        this.A05 = str2;
        this.A00 = 0L;
        C2N6.A07(immutableList, "mediaItems");
        this.A03 = immutableList;
        C2N6.A07(str3, "resultId");
        this.A06 = str3;
        this.A02 = mediaResource;
        this.A01 = uri;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerExternalMediaResource) {
                MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) obj;
                if (!C24750yX.areEqual(this.A04, messengerExternalMediaResource.A04) || !C24750yX.areEqual(this.A05, messengerExternalMediaResource.A05) || this.A00 != messengerExternalMediaResource.A00 || !C24750yX.areEqual(this.A03, messengerExternalMediaResource.A03) || !C24750yX.areEqual(this.A06, messengerExternalMediaResource.A06) || !C24750yX.areEqual(this.A02, messengerExternalMediaResource.A02) || !C24750yX.areEqual(this.A01, messengerExternalMediaResource.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A04(this.A06, C2N6.A04(this.A03, C2N6.A01(C2N6.A04(this.A05, C2N6.A03(this.A04)), this.A00)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeLong(this.A00);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            ((MediaResource) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.A06);
        MediaResource mediaResource = this.A02;
        if (mediaResource == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaResource.writeToParcel(parcel, i);
        }
        Uri uri = this.A01;
        if (uri == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(uri, i);
        }
    }
}
