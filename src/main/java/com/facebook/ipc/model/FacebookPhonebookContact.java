package com.facebook.ipc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.Arrays;
import java.util.List;
import p000X.C18N;
import p000X.C54143QqF;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = FacebookPhonebookContactDeserializer.class)
/* loaded from: classes10.dex */
public class FacebookPhonebookContact implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(94);
    public List A00;
    public List A01;

    @JsonProperty("email")
    public String email;

    @JsonProperty("is_friend")
    public boolean isFriend;

    @JsonProperty("name")
    public String name;

    @JsonProperty("native_name")
    public String nativeName;

    @JsonProperty("ordinal")
    public long ordinal;

    @JsonProperty("cell")
    public String phone;

    @JsonProperty("record_id")
    public long recordId;

    @JsonProperty("uid")
    public long userId;

    public FacebookPhonebookContact(String str, List list, List list2, long j) {
        this.name = str;
        this.recordId = j;
        this.A00 = list;
        if (list.size() > 0) {
            this.email = C18N.A0w(this.A00, 0);
        } else {
            this.email = null;
        }
        this.A01 = list2;
        if (list2.size() > 0) {
            this.phone = C18N.A0w(this.A01, 0);
        } else {
            this.phone = null;
        }
        this.userId = -1L;
        this.isFriend = false;
        this.ordinal = 0L;
        this.nativeName = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                FacebookPhonebookContact facebookPhonebookContact = (FacebookPhonebookContact) obj;
                if (this.isFriend != facebookPhonebookContact.isFriend || this.ordinal != facebookPhonebookContact.ordinal || this.recordId != facebookPhonebookContact.recordId || this.userId != facebookPhonebookContact.userId || !this.A00.equals(facebookPhonebookContact.A00) || !this.name.equals(facebookPhonebookContact.name) || !this.A01.equals(facebookPhonebookContact.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, Long.valueOf(this.recordId), Long.valueOf(this.userId), Boolean.valueOf(this.isFriend), Long.valueOf(this.ordinal), this.A01, this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeLong(this.recordId);
        parcel.writeInt(this.isFriend ? 1 : 0);
        parcel.writeLong(this.userId);
        parcel.writeString(this.phone);
        parcel.writeList(this.A01);
        parcel.writeString(this.email);
        parcel.writeList(this.A00);
        parcel.writeLong(this.ordinal);
        parcel.writeString(this.nativeName);
    }

    public FacebookPhonebookContact() {
        this.name = null;
        this.recordId = -1L;
        this.isFriend = false;
        this.userId = -1L;
        this.phone = null;
        this.A01 = null;
        this.email = null;
        this.A00 = null;
        this.ordinal = 0L;
        this.nativeName = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
