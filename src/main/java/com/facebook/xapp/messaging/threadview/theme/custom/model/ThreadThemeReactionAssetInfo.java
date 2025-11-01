package com.facebook.xapp.messaging.threadview.theme.custom.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.ECE;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ThreadThemeReactionAssetInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(88);
    public Uri A00;
    public Uri A01;
    public Uri A02;
    public String A03;
    public String A04;

    public ThreadThemeReactionAssetInfo(Uri uri, Uri uri2, Uri uri3, String str, String str2) {
        C2N6.A07(str, "id");
        this.A03 = str;
        this.A00 = uri;
        this.A01 = uri2;
        C2N6.A07(str2, ECE.A00(658));
        this.A04 = str2;
        this.A02 = uri3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadThemeReactionAssetInfo) {
                ThreadThemeReactionAssetInfo threadThemeReactionAssetInfo = (ThreadThemeReactionAssetInfo) obj;
                if (!C24750yX.areEqual(this.A03, threadThemeReactionAssetInfo.A03) || !C24750yX.areEqual(this.A00, threadThemeReactionAssetInfo.A00) || !C24750yX.areEqual(this.A01, threadThemeReactionAssetInfo.A01) || !C24750yX.areEqual(this.A04, threadThemeReactionAssetInfo.A04) || !C24750yX.areEqual(this.A02, threadThemeReactionAssetInfo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A04, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(this.A03)))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadThemeReactionAssetInfo{id=");
        sbA0k.append(this.A03);
        sbA0k.append(", keyframeAssetUri=");
        sbA0k.append(this.A00);
        sbA0k.append(", largeStaticAssetUri=");
        sbA0k.append(this.A01);
        sbA0k.append(", reactionEmoji=");
        sbA0k.append(this.A04);
        sbA0k.append(", smallStaticAssetUri=");
        return AbstractC165637oT.A0v(this.A02, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A01, i);
        parcel.writeString(this.A04);
        Uri uri = this.A02;
        if (uri == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(uri, i);
        }
    }
}
