package com.facebook.user.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29281Ij;
import p000X.C18P;
import p000X.C61592qo;

@AutoGenJsonSerializer
@JsonDeserialize(using = NameDeserializer.class)
@JsonSerialize(using = NameSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes2.dex */
public class Name implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(72);

    @JsonIgnore
    public String A00;

    @JsonProperty("displayName")
    public final String displayName;

    @JsonProperty("firstName")
    public final String firstName;

    @JsonProperty("lastName")
    public final String lastName;

    @NeverInline
    public Name(Parcel parcel) {
        this.firstName = parcel.readString();
        this.lastName = parcel.readString();
        this.displayName = parcel.readString();
    }

    @JsonIgnore
    public String A00() {
        String str = this.displayName;
        return str == null ? A02() : str;
    }

    @JsonIgnore
    public String A01() {
        String str = this.lastName;
        return str.length() > 0 ? AbstractC10760Rg.A0k(this.firstName, " ", str.substring(0, 1)) : this.firstName;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0024  */
    @JsonIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A02() {
        String str = this.A00;
        if (str != null) {
            return str;
        }
        String strA0k = this.firstName;
        String str2 = this.lastName;
        if (strA0k == null) {
            strA0k = (str2 == null || str2.length() <= 0) ? "" : str2;
        } else {
            int length = strA0k.length();
            if (length > 0 && str2 != null && str2.length() > 0) {
                strA0k = AbstractC10760Rg.A0k(strA0k, " ", str2);
            } else if (length <= 0) {
            }
        }
        this.A00 = strA0k;
        return strA0k;
    }

    @JsonIgnore
    public String A03() {
        String str = this.firstName;
        return AbstractC29281Ij.A0A(str) ? A00() : str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                Name name = (Name) obj;
                if (!Objects.equal(this.displayName, name.displayName) || !Objects.equal(this.firstName, name.firstName) || !Objects.equal(this.lastName, name.lastName)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = ((C18P.A06(this.firstName) * 31) + C18P.A06(this.lastName)) * 31;
        String str = this.displayName;
        return iA06 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return A02();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.firstName);
        parcel.writeString(this.lastName);
        parcel.writeString(this.displayName);
    }

    public Name(String str) {
        this(null, null, str);
    }

    public Name(String str, String str2, String str3) {
        this.firstName = Platform.stringIsNullOrEmpty(str) ? null : str;
        this.lastName = Platform.stringIsNullOrEmpty(str2) ? null : str2;
        this.displayName = Platform.stringIsNullOrEmpty(str3) ? null : str3;
    }

    public Name() {
        this.firstName = null;
        this.lastName = null;
        this.displayName = null;
    }
}
