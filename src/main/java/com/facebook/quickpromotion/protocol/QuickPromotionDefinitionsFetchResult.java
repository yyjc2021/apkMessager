package com.facebook.quickpromotion.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;
import p000X.C24750yX;
import p000X.C44839L7x;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
@JsonDeserialize(using = QuickPromotionDefinitionsFetchResultDeserializer.class)
/* loaded from: classes2.dex */
public final class QuickPromotionDefinitionsFetchResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(29);

    @JsonProperty("promotions")
    public List<QuickPromotionDefinition> quickPromotionDefinitions = null;

    public QuickPromotionDefinitionsFetchResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList(this.quickPromotionDefinitions);
    }
}
