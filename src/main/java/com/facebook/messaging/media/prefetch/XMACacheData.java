package com.facebook.messaging.media.prefetch;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import p000X.AbstractC93734aB;
import p000X.C18N;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class XMACacheData implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = ELt.A00(97);
    public static final long serialVersionUID = 2;
    public String dashManifest;
    public String progressiveUrl;
    public long timeStamp = System.currentTimeMillis();

    public XMACacheData(String str, String str2) {
        this.dashManifest = str;
        this.progressiveUrl = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof XMACacheData)) {
            if (obj != this) {
                XMACacheData xMACacheData = (XMACacheData) obj;
                String str = this.progressiveUrl;
                String str2 = xMACacheData.progressiveUrl;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.dashManifest;
                    String str4 = xMACacheData.dashManifest;
                    if (str3 == null) {
                        if (str4 == null) {
                        }
                    } else if (str3.equals(str4) && this.timeStamp == xMACacheData.timeStamp) {
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.progressiveUrl;
        int iHashCode = str == null ? 1 : str.hashCode();
        String str2 = this.dashManifest;
        if (str2 != null) {
            iHashCode = AbstractC93734aB.A05(str2, iHashCode * 31);
        }
        return C18N.A07(Long.valueOf(this.timeStamp), iHashCode * 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.dashManifest);
        parcel.writeString(this.progressiveUrl);
        parcel.writeLong(this.timeStamp);
    }
}
