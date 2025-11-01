package com.facebook.ipc.media.data;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.location.platform.api.Location;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Throwables;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes10.dex */
public class MediaDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public MediaDataDeserializer() {
        this.A00 = MediaData.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (MediaDataDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -1439978388:
                        if (str.equals(Location.LATITUDE)) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, Location.LATITUDE);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1439500848:
                        if (str.equals("orientation")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "orientation");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1221029593:
                        if (str.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, Property.ICON_TEXT_FIT_HEIGHT);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -934799816:
                        if (str.equals("video_description")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "videoDescription");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -930302381:
                        if (str.equals("original_media_data")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "originalMediaData");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -899626890:
                        if (str.equals("meta_gallery_metadata")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "metaGalleryMetadata");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -853798513:
                        if (str.equals("date_taken_ms")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "dateTakenMs");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -587226959:
                        if (str.equals("remote_thumbnail_path")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "_remoteThumbnailPath");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -482270773:
                        if (str.equals("device_serial_number")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "deviceSerialNumber");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -196041627:
                        if (str.equals("mime_type")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "mimeType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -115006108:
                        if (str.equals("aspect_ratio")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "aspectRatio");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (str.equals("id")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "id");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 116076:
                        if (str.equals(TraceFieldType.Uri)) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "_uri");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3575610:
                        if (str.equals("type")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "type");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 113126854:
                        if (str.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, Property.ICON_TEXT_FIT_WIDTH);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 137365935:
                        if (str.equals("longitude")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "longitude");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 226484026:
                        if (str.equals("photo_maker_note")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "photoMakerNote");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 311680621:
                        if (str.equals("video_duration_ms")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "videoDurationMs");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 315759889:
                        if (str.equals("is_favorite")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "isFavorite");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 491600456:
                        if (str.equals("creation_media_entry_point")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "creationMediaEntryPoint");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 510388409:
                        if (str.equals("spherical_photo_data")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "sphericalPhotoData");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 623413397:
                        if (str.equals("video_overlay_image_uri")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "_videoOverlayImageUri");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 806176272:
                        if (str.equals("generation_modified")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "generationModified");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 816585339:
                        if (str.equals("has_depth_map")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "_hasDepthMap");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1183148598:
                        if (str.equals("creation_media_source")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "creationMediaSource");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1294536168:
                        if (str.equals("media_size_bytes")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "mediaSizeBytes");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1340220804:
                        if (str.equals("date_added_second")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "dateAddedSecond");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1407525684:
                        if (str.equals("media_store_id")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "mediaStoreId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1515838927:
                        if (str.equals("unified_stories_media_source")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "unifiedStoriesMediaSource");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1615086568:
                        if (str.equals("display_name")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "displayName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1724285077:
                        if (str.equals("spherical_video_metadata")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "sphericalVideoMetadata");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1825632153:
                        if (str.equals("thumbnail_uri")) {
                            fbJsonFieldA0B = C18Q.A0A(MediaData.class, "_thumbnailUri");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
