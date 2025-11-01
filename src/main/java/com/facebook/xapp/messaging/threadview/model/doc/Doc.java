package com.facebook.xapp.messaging.threadview.model.doc;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC165647oU;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class Doc implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(68);
    public int A00;
    public long A01;
    public Uri A02;
    public String A03;
    public String A04;
    public String A05;

    @NeverInline
    public Doc(Uri uri, String str, String str2, String str3, int i, long j) {
        this.A02 = uri;
        C2N6.A07(str, "docName");
        this.A03 = str;
        this.A01 = j;
        C2N6.A07(str2, "id");
        this.A04 = str2;
        this.A00 = i;
        C2N6.A07(str3, "mimeType");
        this.A05 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Doc) {
                Doc doc = (Doc) obj;
                if (!C24750yX.areEqual(this.A02, doc.A02) || !C24750yX.areEqual(this.A03, doc.A03) || this.A01 != doc.A01 || !C24750yX.areEqual(this.A04, doc.A04) || this.A00 != doc.A00 || !C24750yX.areEqual(this.A05, doc.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, (C2N6.A04(this.A04, C2N6.A01(C2N6.A04(this.A03, C2N6.A03(this.A02)), this.A01)) * 31) + this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Doc{contentUri=");
        sbA0k.append(this.A02);
        sbA0k.append(", docName=");
        sbA0k.append(this.A03);
        sbA0k.append(", docSize=");
        sbA0k.append(this.A01);
        sbA0k.append(", id=");
        sbA0k.append(this.A04);
        sbA0k.append(", interventionType=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC93724aA.A00(18));
        return AbstractC165647oU.A0b(this.A05, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A03);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A05);
    }
}
