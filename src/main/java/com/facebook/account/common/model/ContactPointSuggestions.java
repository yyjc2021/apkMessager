package com.facebook.account.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C48760NRu;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = ContactPointSuggestionsDeserializer.class)
/* loaded from: classes9.dex */
public final class ContactPointSuggestions implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(52);

    @JsonProperty("prefill")
    public List<ContactPointSuggestion> prefillContactPoints = AnonymousClass001.A0t();

    @JsonProperty("autocomplete")
    public List<ContactPointSuggestion> autocompleteContactPoints = AnonymousClass001.A0t();

    public ContactPointSuggestions() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeTypedList(this.prefillContactPoints);
        parcel.writeTypedList(this.autocompleteContactPoints);
    }
}
