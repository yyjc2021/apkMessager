package com.facebook.user.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.Objects;
import java.util.Collection;
import p000X.AbstractC10760Rg;
import p000X.C36721iF;
import p000X.C61592qo;
import p000X.C62682sc;
import p000X.EnumC27841Bf;

@AutoGenJsonDeserializer
@JsonDeserialize(using = UserKeyDeserializer.class)
/* loaded from: classes2.dex */
public class UserKey implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(76);

    @JsonIgnore
    public String A00;

    /* renamed from: id */
    @JsonProperty("id")
    public final String f3830id;

    @JsonProperty("type")
    public final EnumC27841Bf type;

    public UserKey(EnumC27841Bf enumC27841Bf, String str) {
        this.type = enumC27841Bf;
        this.f3830id = str;
    }

    public static UserKey A00(Long l) {
        return new UserKey(EnumC27841Bf.FACEBOOK, l == null ? null : Long.toString(l.longValue()));
    }

    public static UserKey A01(String str) {
        return new UserKey(EnumC27841Bf.FACEBOOK, str);
    }

    public static UserKey A02(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(":", 2);
        if (strArrSplit.length == 2) {
            return new UserKey(EnumC27841Bf.valueOf(strArrSplit[0]), strArrSplit[1]);
        }
        throw AbstractC10760Rg.A04("Cannot parse user key: ", str);
    }

    public static C36721iF A03(Collection collection) {
        return new C36721iF(new C62682sc(10), collection);
    }

    public String A04() {
        String str;
        String str2 = this.A00;
        if (str2 != null || (str = this.f3830id) == null) {
            return str2;
        }
        String strA0k = AbstractC10760Rg.A0k(this.type.name(), ":", str);
        this.A00 = strA0k;
        return strA0k;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                UserKey userKey = (UserKey) obj;
                if (!Objects.equal(this.f3830id, userKey.f3830id) || this.type != userKey.type) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f3830id;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.type.hashCode();
    }

    public String toString() {
        return String.valueOf(A04());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.type.name());
        parcel.writeString(this.f3830id);
    }
}
