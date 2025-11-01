package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.graphql.model.GraphQLStoryAttachment;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C54143QqF;
import p000X.NQ3;
import p000X.SDB;
import p000X.SDC;

@AutoGenJsonSerializer
@JsonDeserialize(using = ComposerShareParamsDeserializer.class)
@JsonSerialize(using = ComposerShareParamsSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes11.dex */
public final class ComposerShareParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54143QqF(2);

    @JsonProperty("accessibility_label")
    public final String accessibilityLabel;

    @JsonProperty("allow_music_attachment")
    public final boolean allowMusicAttachment;

    @JsonProperty("share_attachment_preview")
    public final GraphQLStoryAttachment attachmentPreview;

    @JsonProperty("background_color_gradient")
    public final ComposerBackgroundGradientColor backgroundGradientColor;

    @JsonProperty("confirmation_dialog_config")
    public final SDB confirmationDialogConfig;

    @JsonProperty("gif_id")
    public final String gifId;

    @JsonProperty("gif_source")
    public final String gifSource;

    @JsonProperty("internal_linkable_id")
    public final String internalLinkableId;

    @JsonProperty("is_gif_picker_share")
    public final boolean isGifPickerShare;

    @JsonProperty("is_reshare")
    public final boolean isReshare;

    @JsonProperty("is_ticketing_share")
    public final boolean isTicketingShare;

    @JsonProperty("link_for_share")
    public final String linkForShare;

    @JsonProperty("music_platform_share_entity_uri")
    public final String musicPlatformShareEntityUri;

    @JsonProperty("nt_attachment_preview")
    public final SDC nativeTemplatePreview;

    @JsonProperty("quote_text")
    public final String quoteText;

    @JsonProperty("reshare_context")
    public final ComposerReshareContext reshareContext;

    @JsonProperty("share_scrape_data")
    public final String shareScrapeData;

    @JsonProperty("share_tracking")
    public final String shareTracking;

    @JsonProperty("share_tracking_type")
    public final String shareTrackingType;

    @JsonProperty("shareable")
    public final ComposerShareableData shareable;

    @JsonProperty("shared_from_post_id")
    public final String sharedFromPostId;

    @JsonProperty("shared_story_title")
    public final String sharedStoryTitle;

    public ComposerShareParams(GraphQLStoryAttachment graphQLStoryAttachment, ComposerBackgroundGradientColor composerBackgroundGradientColor, ComposerReshareContext composerReshareContext, ComposerShareableData composerShareableData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, boolean z2, boolean z3, boolean z4) {
        this.attachmentPreview = graphQLStoryAttachment;
        this.shareable = composerShareableData;
        this.linkForShare = str;
        this.accessibilityLabel = str2;
        this.shareTracking = str3;
        this.shareTrackingType = str4;
        this.quoteText = str5;
        this.reshareContext = composerReshareContext;
        this.isReshare = z;
        this.isTicketingShare = z2;
        this.isGifPickerShare = z3;
        this.gifSource = str6;
        this.gifId = str7;
        this.internalLinkableId = str8;
        this.shareScrapeData = str9;
        this.confirmationDialogConfig = null;
        this.sharedFromPostId = str10;
        this.sharedStoryTitle = str11;
        this.backgroundGradientColor = composerBackgroundGradientColor;
        this.nativeTemplatePreview = null;
        this.musicPlatformShareEntityUri = str12;
        this.allowMusicAttachment = z4;
        if (str != null) {
            if (composerShareableData != null) {
                throw AnonymousClass001.A0L("A story can have only one type of attachment: Can't share both a link and a shareable entity");
            }
        } else if (z3) {
            throw AnonymousClass001.A0L("A story with a gif from gif picker can't have an empty link");
        }
    }

    @Override // android.os.Parcelable
    @JsonIgnore
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof ComposerShareParams)) {
                return false;
            }
            ComposerShareParams composerShareParams = (ComposerShareParams) obj;
            if (!C24750yX.areEqual(this.shareable, composerShareParams.shareable) || !C24750yX.areEqual(this.linkForShare, composerShareParams.linkForShare) || !C24750yX.areEqual(this.accessibilityLabel, composerShareParams.accessibilityLabel) || !C24750yX.areEqual(this.shareTracking, composerShareParams.shareTracking) || !C24750yX.areEqual(this.shareTrackingType, composerShareParams.shareTrackingType) || !C24750yX.areEqual(this.quoteText, composerShareParams.quoteText) || !C24750yX.areEqual(this.reshareContext, composerShareParams.reshareContext) || this.isReshare != composerShareParams.isReshare || this.isTicketingShare != composerShareParams.isTicketingShare || this.isGifPickerShare != composerShareParams.isGifPickerShare || !C24750yX.areEqual(this.gifSource, composerShareParams.gifSource) || !C24750yX.areEqual(this.gifId, composerShareParams.gifId) || !C24750yX.areEqual(this.internalLinkableId, composerShareParams.internalLinkableId) || !C24750yX.areEqual(this.shareScrapeData, composerShareParams.shareScrapeData) || !C24750yX.areEqual(this.sharedFromPostId, composerShareParams.sharedFromPostId) || !C24750yX.areEqual(this.sharedStoryTitle, composerShareParams.sharedStoryTitle) || !C24750yX.areEqual(this.backgroundGradientColor, composerShareParams.backgroundGradientColor) || !C24750yX.areEqual(this.musicPlatformShareEntityUri, composerShareParams.musicPlatformShareEntityUri)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.attachmentPreview, this.shareable, this.linkForShare, this.accessibilityLabel, this.shareTracking, this.shareTrackingType, this.quoteText, this.reshareContext, Boolean.valueOf(this.isReshare), Boolean.valueOf(this.isTicketingShare), Boolean.valueOf(this.isGifPickerShare), this.gifSource, this.gifId, this.internalLinkableId, this.shareScrapeData, null, this.sharedFromPostId, this.sharedStoryTitle, this.backgroundGradientColor, null, this.musicPlatformShareEntityUri, Boolean.valueOf(this.allowMusicAttachment)});
    }

    @Override // android.os.Parcelable
    @JsonIgnore
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        NQ3.A09(parcel, this.attachmentPreview);
        parcel.writeParcelable(this.shareable, i);
        parcel.writeString(this.linkForShare);
        parcel.writeString(this.accessibilityLabel);
        parcel.writeString(this.gifId);
        parcel.writeString(this.gifSource);
        parcel.writeString(this.shareTracking);
        parcel.writeString(this.shareTrackingType);
        parcel.writeString(this.quoteText);
        parcel.writeParcelable(this.reshareContext, i);
        parcel.writeInt(this.isReshare ? 1 : 0);
        parcel.writeInt(this.isTicketingShare ? 1 : 0);
        parcel.writeInt(this.isGifPickerShare ? 1 : 0);
        parcel.writeString(this.internalLinkableId);
        parcel.writeString(this.shareScrapeData);
        parcel.writeInt(-1);
        parcel.writeString(this.sharedFromPostId);
        parcel.writeString(this.sharedStoryTitle);
        parcel.writeParcelable(this.backgroundGradientColor, i);
        parcel.writeInt(-1);
        parcel.writeString(this.musicPlatformShareEntityUri);
        parcel.writeInt(this.allowMusicAttachment ? 1 : 0);
    }

    @JsonIgnore
    public ComposerShareParams() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false);
    }
}
