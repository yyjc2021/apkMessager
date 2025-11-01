package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC42004Jtc;
import p000X.AbstractC57470So1;
import p000X.C24750yX;
import p000X.C54145QqH;
import p000X.I8G;
import p000X.JD5;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = InspirationGraphQLTextWithEntitiesDeserializer.class)
@JsonSerialize(using = InspirationGraphQLTextWithEntitiesSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes10.dex */
public final class InspirationGraphQLTextWithEntities implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(36);

    @JsonProperty("text_with_entities")
    public GraphQLTextWithEntities textWithEntities;

    public InspirationGraphQLTextWithEntities() {
        GraphQLTextWithEntities graphQLTextWithEntitiesA00 = AbstractC57470So1.A00("");
        C24750yX.A0G(graphQLTextWithEntitiesA00, 1);
        this.textWithEntities = graphQLTextWithEntitiesA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InspirationGraphQLTextWithEntities) {
            return AbstractC42004Jtc.A04((I8G) JD5.A00(this.textWithEntities, I8G.class, 750394272), (I8G) JD5.A00(((InspirationGraphQLTextWithEntities) obj).textWithEntities, I8G.class, 750394272));
        }
        return false;
    }

    public int hashCode() {
        return AbstractC42004Jtc.A00((I8G) JD5.A00(this.textWithEntities, I8G.class, 750394272)) + 31;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        NQ3.A09(parcel, this.textWithEntities);
    }
}
