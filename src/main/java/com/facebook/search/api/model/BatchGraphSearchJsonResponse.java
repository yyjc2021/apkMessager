package com.facebook.search.api.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;
import java.util.Map;

@AutoGenJsonDeserializer
@JsonDeserialize(using = BatchGraphSearchJsonResponseDeserializer.class)
/* loaded from: classes8.dex */
public final class BatchGraphSearchJsonResponse {

    @JsonProperty("data")
    public final List<GraphSearchTypeaheadJsonResult> data;

    @JsonProperty("summary")
    public final Map<String, String> numTopResultsToShow;
}
