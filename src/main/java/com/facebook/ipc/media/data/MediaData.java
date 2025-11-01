package com.facebook.ipc.media.data;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.LruCache;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.ipc.media.data.metaverse.MetaGalleryMetadata;
import com.facebook.location.platform.api.Location;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.spherical.photo.metadata.SphericalPhotoData;
import com.facebook.videocodec.base.SphericalMetadata;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Arrays;
import java.util.Locale;
import p000X.AbstractC18140lj;
import p000X.AbstractC57752iI;
import p000X.AnonymousClass001;
import p000X.C0C4;
import p000X.C0CP;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C54143QqF;
import p000X.ECH;
import p000X.PeB;
import p000X.QlH;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = MediaDataDeserializer.class)
@JsonSerialize(using = MediaDataSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes10.dex */
public final class MediaData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(86);

    @JsonProperty("has_depth_map")
    public int _hasDepthMap;

    @JsonProperty("remote_thumbnail_path")
    public String _remoteThumbnailPath;

    @JsonProperty("thumbnail_uri")
    public String _thumbnailUri;

    @JsonProperty(required = true, value = TraceFieldType.Uri)
    public String _uri;

    @JsonProperty("video_overlay_image_uri")
    public String _videoOverlayImageUri;

    @JsonProperty("aspect_ratio")
    public float aspectRatio;

    @JsonProperty("creation_media_entry_point")
    public String creationMediaEntryPoint;

    @JsonProperty("creation_media_source")
    public String creationMediaSource;

    @JsonProperty("date_added_second")
    public long dateAddedSecond;

    @JsonProperty("date_taken_ms")
    public long dateTakenMs;

    @JsonProperty("device_serial_number")
    public String deviceSerialNumber;

    @JsonProperty("display_name")
    public String displayName;

    @JsonProperty("generation_modified")
    public int generationModified;

    @JsonProperty(Property.ICON_TEXT_FIT_HEIGHT)
    public int height;

    /* renamed from: id */
    @JsonProperty(required = true, value = "id")
    public String f3526id;

    @JsonProperty("is_favorite")
    public int isFavorite;

    @JsonProperty(Location.LATITUDE)
    public double latitude;

    @JsonProperty("longitude")
    public double longitude;

    @JsonProperty("media_size_bytes")
    public long mediaSizeBytes;

    @JsonProperty("media_store_id")
    public long mediaStoreId;

    @JsonProperty("meta_gallery_metadata")
    public MetaGalleryMetadata metaGalleryMetadata;

    @JsonProperty("mime_type")
    public MimeType mimeType;

    @JsonProperty("orientation")
    public int orientation;

    @JsonProperty("original_media_data")
    public OriginalMediaData originalMediaData;

    @JsonProperty("photo_maker_note")
    public String photoMakerNote;

    @JsonProperty("spherical_photo_data")
    public SphericalPhotoData sphericalPhotoData;

    @JsonProperty("spherical_video_metadata")
    public SphericalMetadata sphericalVideoMetadata;

    @JsonProperty(required = true, value = "type")
    public PeB type;

    @JsonProperty("unified_stories_media_source")
    public String unifiedStoriesMediaSource;

    @JsonProperty("video_description")
    public String videoDescription;

    @JsonProperty("video_duration_ms")
    public long videoDurationMs;

    @JsonProperty(Property.ICON_TEXT_FIT_WIDTH)
    public int width;

    public MediaData(QlH qlH) {
        String str = qlH.A0O;
        if (str == null) {
            throw AnonymousClass001.A0R("Required field id is null");
        }
        this.f3526id = str;
        PeB peB = qlH.A0E;
        if (peB == null) {
            throw AnonymousClass001.A0R("Required field type is null");
        }
        this.type = peB;
        String str2 = qlH.A0T;
        if (str2 == null) {
            throw AnonymousClass001.A0R("Required field uri is null");
        }
        this._uri = str2;
        this._thumbnailUri = qlH.A0R;
        this._remoteThumbnailPath = qlH.A0Q;
        this._videoOverlayImageUri = qlH.A0V;
        this.mimeType = qlH.A0F;
        this.sphericalPhotoData = qlH.A0I;
        this.sphericalVideoMetadata = qlH.A0J;
        this.orientation = qlH.A07;
        this.width = qlH.A08;
        this.height = qlH.A05;
        this.aspectRatio = qlH.A02;
        this.latitude = qlH.A00;
        this.longitude = qlH.A01;
        this.unifiedStoriesMediaSource = qlH.A0S;
        this.creationMediaSource = qlH.A0L;
        this.creationMediaEntryPoint = qlH.A0K;
        this._hasDepthMap = qlH.A04;
        this.videoDurationMs = qlH.A0D;
        this.mediaSizeBytes = qlH.A0B;
        this.displayName = qlH.A0N;
        this.dateTakenMs = qlH.A0A;
        this.dateAddedSecond = qlH.A09;
        this.originalMediaData = qlH.A0G;
        this.mediaStoreId = qlH.A0C;
        this.videoDescription = qlH.A0U;
        this.photoMakerNote = qlH.A0P;
        this.isFavorite = qlH.A06;
        this.generationModified = qlH.A03;
        this.metaGalleryMetadata = qlH.A0H;
        this.deviceSerialNumber = qlH.A0M;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final int A00() {
        int i = this.orientation;
        return (i == 90 || i == 270) ? this.width : this.height;
    }

    public final int A01() {
        int i = this.orientation;
        return (i == 90 || i == 270) ? this.height : this.width;
    }

    public final Uri A02() {
        String str = this._remoteThumbnailPath;
        if (str == null || str.length() == 0) {
            return null;
        }
        return C0C4.A04(str);
    }

    public final Uri A03() {
        String str = this._uri;
        LruCache lruCache = C0C4.A00;
        Uri uri = Uri.parse(str);
        C24750yX.A0C(uri);
        return uri;
    }

    public final PeB A04() {
        if (AbstractC18140lj.A0d(this.mimeType.rawType, "image/", false)) {
            return PeB.A03;
        }
        if (AbstractC18140lj.A0d(this.mimeType.rawType, "video/", false)) {
            return PeB.A04;
        }
        return null;
    }

    public final String A05() {
        if (C24750yX.areEqual(Uri.EMPTY, A03())) {
            return null;
        }
        boolean zA04 = C0CP.A04(A03());
        Uri uriA03 = A03();
        return zA04 ? uriA03.toString() : uriA03.getPath();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(obj, this)) {
                MediaData mediaData = (MediaData) obj;
                if (!C24750yX.areEqual(this.f3526id, mediaData.f3526id) || this.type != mediaData.type || !C24750yX.areEqual(this._uri, mediaData._uri) || !C24750yX.areEqual(this._thumbnailUri, mediaData._thumbnailUri) || !C24750yX.areEqual(this._remoteThumbnailPath, mediaData._remoteThumbnailPath) || !C24750yX.areEqual(this._videoOverlayImageUri, mediaData._videoOverlayImageUri) || !C24750yX.areEqual(this.mimeType, mediaData.mimeType) || !C24750yX.areEqual(this.sphericalPhotoData, mediaData.sphericalPhotoData) || !C24750yX.areEqual(this.sphericalVideoMetadata, mediaData.sphericalVideoMetadata) || this.orientation != mediaData.orientation || this.width != mediaData.width || this.height != mediaData.height || !AbstractC57752iI.A00(Float.valueOf(this.aspectRatio), Float.valueOf(mediaData.aspectRatio)) || !AbstractC57752iI.A00(Double.valueOf(this.latitude), Double.valueOf(mediaData.latitude)) || !AbstractC57752iI.A00(Double.valueOf(this.longitude), Double.valueOf(mediaData.longitude)) || !C24750yX.areEqual(this.unifiedStoriesMediaSource, mediaData.unifiedStoriesMediaSource) || !C24750yX.areEqual(this.creationMediaSource, mediaData.creationMediaSource) || !C24750yX.areEqual(this.creationMediaEntryPoint, mediaData.creationMediaEntryPoint) || this._hasDepthMap != mediaData._hasDepthMap || this.videoDurationMs != mediaData.videoDurationMs || this.mediaSizeBytes != mediaData.mediaSizeBytes || !C24750yX.areEqual(this.displayName, mediaData.displayName) || this.dateTakenMs != mediaData.dateTakenMs || this.dateAddedSecond != mediaData.dateAddedSecond || !C24750yX.areEqual(this.originalMediaData, mediaData.originalMediaData) || this.mediaStoreId != mediaData.mediaStoreId || !C24750yX.areEqual(this.videoDescription, mediaData.videoDescription) || !C24750yX.areEqual(this.photoMakerNote, mediaData.photoMakerNote) || this.isFavorite != mediaData.isFavorite || this.generationModified != mediaData.generationModified || !C24750yX.areEqual(this.metaGalleryMetadata, mediaData.metaGalleryMetadata) || !C24750yX.areEqual(this.deviceSerialNumber, mediaData.deviceSerialNumber)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object[] objArr = new Object[32];
        ECH.A1X(new Object[]{this.photoMakerNote, Integer.valueOf(this.isFavorite), Integer.valueOf(this.generationModified), this.metaGalleryMetadata, this.deviceSerialNumber}, C18O.A1X(new Object[]{this.f3526id, this.type, this._uri, this._thumbnailUri, this._remoteThumbnailPath, this._videoOverlayImageUri, this.mimeType, this.sphericalPhotoData, this.sphericalVideoMetadata, Integer.valueOf(this.orientation), Integer.valueOf(this.width), Integer.valueOf(this.height), Float.valueOf(this.aspectRatio), Double.valueOf(this.latitude), Double.valueOf(this.longitude), this.unifiedStoriesMediaSource, this.creationMediaSource, this.creationMediaEntryPoint, Integer.valueOf(this._hasDepthMap), Long.valueOf(this.videoDurationMs), Long.valueOf(this.mediaSizeBytes), this.displayName, Long.valueOf(this.dateTakenMs), Long.valueOf(this.dateAddedSecond), this.originalMediaData, Long.valueOf(this.mediaStoreId), this.videoDescription}, objArr) ? 1 : 0, objArr);
        return Arrays.hashCode(objArr);
    }

    public String toString() {
        return C18N.A0x(Locale.US, "{MediaData: %s %s %s}", Arrays.copyOf(new Object[]{this.type, this.f3526id, this._uri}, 3));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.f3526id);
        parcel.writeString(this.type.toString());
        parcel.writeString(this._uri);
        parcel.writeString(this._thumbnailUri);
        parcel.writeString(this._remoteThumbnailPath);
        parcel.writeString(this._videoOverlayImageUri);
        parcel.writeParcelable(this.mimeType, i);
        parcel.writeParcelable(this.sphericalPhotoData, i);
        parcel.writeParcelable(this.sphericalVideoMetadata, i);
        parcel.writeInt(this.orientation);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeFloat(this.aspectRatio);
        parcel.writeDouble(this.latitude);
        parcel.writeDouble(this.longitude);
        parcel.writeString(this.unifiedStoriesMediaSource);
        parcel.writeString(this.creationMediaSource);
        parcel.writeString(this.creationMediaEntryPoint);
        parcel.writeInt(this._hasDepthMap);
        parcel.writeLong(this.videoDurationMs);
        parcel.writeLong(this.mediaSizeBytes);
        parcel.writeString(this.displayName);
        parcel.writeLong(this.dateTakenMs);
        parcel.writeLong(this.dateAddedSecond);
        parcel.writeParcelable(this.originalMediaData, i);
        parcel.writeLong(this.mediaStoreId);
        parcel.writeString(this.videoDescription);
        parcel.writeString(this.photoMakerNote);
        parcel.writeInt(this.isFavorite);
        parcel.writeInt(this.generationModified);
        parcel.writeParcelable(this.metaGalleryMetadata, i);
        parcel.writeString(this.deviceSerialNumber);
    }

    public MediaData() {
        this.f3526id = "INVALID_ID";
        this.type = PeB.A03;
        this._uri = "";
        this._thumbnailUri = null;
        this._remoteThumbnailPath = null;
        this._videoOverlayImageUri = null;
        this.mimeType = MimeType.A02;
        this.sphericalPhotoData = null;
        this.sphericalVideoMetadata = null;
        this.orientation = 0;
        this.width = 0;
        this.height = 0;
        this.aspectRatio = Float.NaN;
        this.latitude = Double.NaN;
        this.longitude = Double.NaN;
        this.unifiedStoriesMediaSource = null;
        this.creationMediaSource = null;
        this.creationMediaEntryPoint = null;
        this._hasDepthMap = -1;
        this.videoDurationMs = -1L;
        this.mediaSizeBytes = -1L;
        this.displayName = "";
        this.dateTakenMs = 0L;
        this.dateAddedSecond = 0L;
        this.originalMediaData = null;
        this.mediaStoreId = -1L;
        this.videoDescription = null;
        this.photoMakerNote = null;
        this.isFavorite = 0;
        this.generationModified = 0;
        this.metaGalleryMetadata = null;
        this.deviceSerialNumber = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
