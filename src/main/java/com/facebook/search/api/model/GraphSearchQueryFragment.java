package com.facebook.search.api.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.MoreObjects;
import p000X.AbstractC93744aC;
import p000X.C24750yX;

@AutoGenJsonDeserializer
@JsonDeserialize(using = GraphSearchQueryFragmentDeserializer.class)
/* loaded from: classes8.dex */
public final class GraphSearchQueryFragment {

    @JsonProperty("text")
    public final String text = null;

    @JsonProperty("is_matched")
    public final boolean isMatched = false;

    public boolean equals(Object obj) {
        if (!(obj instanceof GraphSearchQueryFragment)) {
            return false;
        }
        GraphSearchQueryFragment graphSearchQueryFragment = (GraphSearchQueryFragment) obj;
        return C24750yX.areEqual(this.text, graphSearchQueryFragment.text) && this.isMatched == graphSearchQueryFragment.isMatched;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.text, Boolean.valueOf(this.isMatched));
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(GraphSearchQueryFragment.class);
        stringHelper.add("text", this.text);
        stringHelper.add("isMatched", this.isMatched);
        return C24750yX.A03(stringHelper);
    }
}
