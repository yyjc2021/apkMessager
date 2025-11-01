package com.facebook.platform.opengraph.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C44888LAh;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class OpenGraphActionRobotext implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44888LAh(81);
    public String A00;
    public List A01;

    @AutoGenJsonDeserializer
    /* loaded from: classes9.dex */
    public final class Span implements Parcelable {
        public static final Parcelable.Creator CREATOR = C44888LAh.A00(82);

        @JsonProperty("offset")
        public int start = 0;

        @JsonProperty("length")
        public int length = 0;

        public Span() {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeInt(this.start);
            parcel.writeInt(this.length);
        }
    }

    public OpenGraphActionRobotext(String str, List list) {
        this.A01 = AnonymousClass001.A0t();
        setRobotext(str);
        this.A01 = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setRobotext(String str) {
        this.A00 = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeList(this.A01);
    }

    public OpenGraphActionRobotext() {
        this(null, AnonymousClass001.A0t());
    }
}
