package com.facebook.stories.model;

import X.UnI;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.messenger.plugins.msysopenmessagingattachmentdeletionplugin.MsysOpenMessagingAttachmentDeletionPluginPostmailbox;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Comparator;
import kotlin.Deprecated;
import p000X.AbstractC52334Pkr;
import p000X.AbstractC52335Pks;
import p000X.C0RU;
import p000X.RX1;

@JsonIgnoreProperties(ignoreUnknown = true)
@AutoGenJsonSerializer
/* loaded from: classes10.dex */
public abstract class StoryCard extends AbstractC52335Pks {
    public static final Comparator A00 = RX1.A00;

    public StoryCard() {
        throw C0RU.createAndThrow();
    }

    @JsonProperty("cache_id")
    public abstract String getCacheId();

    @JsonProperty("id")
    public abstract String getId();

    @Deprecated(message = "")
    @JsonProperty("media")
    public abstract AbstractC52334Pkr getMedia();

    @JsonProperty(MsysOpenMessagingAttachmentDeletionPluginPostmailbox.PREVIEW_URL)
    public abstract String getPreviewUrl();

    @JsonProperty("story_card_id_unencoded")
    public abstract String getStoryCardIdUnencoded();

    @JsonProperty("timestamp")
    public abstract long getTimestamp();

    @JsonProperty("upload_state")
    public abstract UnI getUploadState();
}
