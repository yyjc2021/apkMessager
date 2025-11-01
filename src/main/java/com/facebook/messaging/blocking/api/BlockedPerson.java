package com.facebook.messaging.blocking.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.stringformat.StringFormatUtil;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Arrays;
import p000X.C18N;
import p000X.FKE;
import p000X.HVy;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
/* loaded from: classes7.dex */
public class BlockedPerson implements Comparable, Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(52);

    @JsonProperty("fbid")
    public String mFbid = null;

    @JsonProperty("name")
    public String mName = null;

    @JsonProperty("block_type")
    public FKE mBlockedType = null;

    @JsonProperty("block_time")
    public String mBlockedDate = null;

    @JsonProperty("username")
    public String mUserName = null;

    public BlockedPerson() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        String str = ((BlockedPerson) obj).mBlockedDate;
        if (str == null) {
            return -1;
        }
        return str.compareTo(this.mBlockedDate);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BlockedPerson) {
                BlockedPerson blockedPerson = (BlockedPerson) obj;
                if (!this.mBlockedDate.equals(blockedPerson.mBlockedDate) || !this.mFbid.equals(blockedPerson.mFbid) || !this.mBlockedType.equals(blockedPerson.mBlockedType) || !this.mName.equals(blockedPerson.mName)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.mFbid, this.mBlockedDate, this.mBlockedType, this.mName});
    }

    public String toString() {
        return StringFormatUtil.formatStrLocaleSafe("fbid %s, name %s, block_type %s, block_date %s, username %s", this.mFbid, this.mName, this.mBlockedType, this.mBlockedDate, this.mUserName);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mFbid);
        parcel.writeString(this.mName);
        C18N.A1D(parcel, this.mBlockedType);
        parcel.writeString(this.mBlockedDate);
        parcel.writeString(this.mUserName);
    }
}
