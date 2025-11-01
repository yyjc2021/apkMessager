package com.facebook.ipc.media.data;

import com.facebook.location.platform.api.Location;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes10.dex */
public class MediaDataSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new MediaDataSerializer(), MediaData.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        MediaData mediaData = (MediaData) obj;
        if (mediaData == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "id", mediaData.f3526id);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaData.type, "type");
        AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, mediaData._uri);
        AbstractC39481nm.A0E(c4mk, "thumbnail_uri", mediaData._thumbnailUri);
        AbstractC39481nm.A0E(c4mk, "remote_thumbnail_path", mediaData._remoteThumbnailPath);
        AbstractC39481nm.A0E(c4mk, "video_overlay_image_uri", mediaData._videoOverlayImageUri);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaData.mimeType, "mime_type");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaData.sphericalPhotoData, "spherical_photo_data");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaData.sphericalVideoMetadata, "spherical_video_metadata");
        int i = mediaData.orientation;
        c4mk.A16("orientation");
        c4mk.A0q(i);
        int i2 = mediaData.width;
        c4mk.A16(Property.ICON_TEXT_FIT_WIDTH);
        c4mk.A0q(i2);
        int i3 = mediaData.height;
        c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
        c4mk.A0q(i3);
        float f = mediaData.aspectRatio;
        c4mk.A16("aspect_ratio");
        c4mk.A0p(f);
        double d = mediaData.latitude;
        c4mk.A16(Location.LATITUDE);
        c4mk.A0o(d);
        double d2 = mediaData.longitude;
        c4mk.A16("longitude");
        c4mk.A0o(d2);
        AbstractC39481nm.A0E(c4mk, "unified_stories_media_source", mediaData.unifiedStoriesMediaSource);
        AbstractC39481nm.A0E(c4mk, "creation_media_source", mediaData.creationMediaSource);
        AbstractC39481nm.A0E(c4mk, "creation_media_entry_point", mediaData.creationMediaEntryPoint);
        int i4 = mediaData._hasDepthMap;
        c4mk.A16("has_depth_map");
        c4mk.A0q(i4);
        long j = mediaData.videoDurationMs;
        c4mk.A16("video_duration_ms");
        c4mk.A0u(j);
        long j2 = mediaData.mediaSizeBytes;
        c4mk.A16("media_size_bytes");
        c4mk.A0u(j2);
        AbstractC39481nm.A0E(c4mk, "display_name", mediaData.displayName);
        long j3 = mediaData.dateTakenMs;
        c4mk.A16("date_taken_ms");
        c4mk.A0u(j3);
        long j4 = mediaData.dateAddedSecond;
        c4mk.A16("date_added_second");
        c4mk.A0u(j4);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaData.originalMediaData, "original_media_data");
        long j5 = mediaData.mediaStoreId;
        c4mk.A16("media_store_id");
        c4mk.A0u(j5);
        AbstractC39481nm.A0E(c4mk, "video_description", mediaData.videoDescription);
        AbstractC39481nm.A0E(c4mk, "photo_maker_note", mediaData.photoMakerNote);
        int i5 = mediaData.isFavorite;
        c4mk.A16("is_favorite");
        c4mk.A0q(i5);
        int i6 = mediaData.generationModified;
        c4mk.A16("generation_modified");
        c4mk.A0q(i6);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaData.metaGalleryMetadata, "meta_gallery_metadata");
        AbstractC39481nm.A0E(c4mk, "device_serial_number", mediaData.deviceSerialNumber);
        c4mk.A0j();
    }
}
