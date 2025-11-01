package com.facebook.messaging.montage.forked.model.hcontroller;

import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Deprecated;
import p000X.EH0;

@Deprecated(message = "")
@AutoGenJsonSerializer
/* loaded from: classes7.dex */
public abstract class ControllerParams {
    @JsonProperty("card_index_in_bucket")
    public abstract int getCardIndex();

    @JsonProperty("bucket_initial_card_index")
    public abstract int getCardIndexFirstActivatedInBucket();

    @JsonProperty("bucket")
    public abstract EH0 getCurrentBucket();

    @JsonProperty("viewer_session_initial_bucket_index")
    public abstract int getIndexOfFirstBucketActivatedInSession();
}
