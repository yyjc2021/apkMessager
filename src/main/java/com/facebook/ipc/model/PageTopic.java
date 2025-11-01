package com.facebook.ipc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C54143QqF;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PageTopicDeserializer.class)
/* loaded from: classes10.dex */
public class PageTopic implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(99);

    /* renamed from: id */
    @JsonProperty("id")
    public long f3527id = -1;

    @JsonProperty("name")
    public String displayName = null;

    @JsonProperty("pic_square")
    public String pic = null;

    @JsonProperty("parent_ids")
    public List<Long> parentIds = AnonymousClass001.A0t();

    @JsonProperty("count")
    public int pageCount = -1;

    public PageTopic() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof PageTopic) && this.f3527id == ((PageTopic) obj).f3527id;
    }

    public int hashCode() {
        return (int) this.f3527id;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f3527id);
        parcel.writeString(this.displayName);
        parcel.writeString(this.pic);
        parcel.writeList(this.parentIds);
        parcel.writeInt(this.pageCount);
    }
}
