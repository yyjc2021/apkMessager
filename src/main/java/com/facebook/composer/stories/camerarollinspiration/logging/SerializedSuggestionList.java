package com.facebook.composer.stories.camerarollinspiration.logging;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.composer.stories.camerarollinspiration.suggestions.model.SuggestionModel;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;

@AutoGenJsonSerializer
@JsonDeserialize(using = SerializedSuggestionListDeserializer.class)
@JsonSerialize(using = SerializedSuggestionListSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes10.dex */
public abstract class SerializedSuggestionList {
    @JsonProperty("number_of_recommendations")
    public abstract int getNumberOfRecommendations();

    @JsonProperty("recommendations_data")
    public abstract ImmutableList<SuggestionModel> getRecommendationsData();
}
