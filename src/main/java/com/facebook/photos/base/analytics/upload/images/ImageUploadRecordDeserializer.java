package com.facebook.photos.base.analytics.upload.images;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes10.dex */
public class ImageUploadRecordDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ImageUploadRecordDeserializer() {
        this.A00 = ImageUploadRecord.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ImageUploadRecordDeserializer.class) {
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
                    case -2143190393:
                        if (str.equals("transfer_end")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "transferEnd");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2109385996:
                        if (str.equals("record_start")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "recordStart");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2054230889:
                        if (str.equals("upload_failure_reason")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "uploadFailureReason");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2000992244:
                        if (str.equals("provenance_info")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "provenanceInfo");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1886916243:
                        if (str.equals("transfer_failure_reason")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "transferFailureReason");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1761970340:
                        if (str.equals("transfer_response_headers")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "transferResponseHeaders");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1676353640:
                        if (str.equals("analytics_feature_tag")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "featureTag");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1349993885:
                        if (str.equals("original_input_file_can_be_read")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "originalInputFileCanBeRead");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1345392832:
                        if (str.equals("upload_stage")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "uploadStage");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1345392476:
                        if (str.equals("upload_start")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "uploadStart");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1344383135:
                        if (str.equals("analytics_tag")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "analyticsTag");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1337035901:
                        if (str.equals("transcode_failure_reason")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "transcodeFailureReason");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1214236133:
                        if (str.equals("infra_failure")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "infraFailure");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1167347656:
                        if (str.equals("transcode_start")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "transcodeStart");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1111107768:
                        if (str.equals("source_uri")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "sourceUri");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -905229370:
                        if (str.equals("transfer_status_code")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "transferStatusCode");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -808882020:
                        if (str.equals("original_input_file_exists")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "originalInputFileExists");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -736559710:
                        if (str.equals("transcode_sampling_pattern")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "transcodeSamplingPattern");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -703159316:
                        if (str.equals("persisted_retry_count")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "persistedRetryCount");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -537610870:
                        if (str.equals("is_final_resolution")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "finalResolution");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -277555832:
                        if (str.equals("is_spherical")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "spherical");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -268093978:
                        if (str.equals("batch_size")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "batchSize");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -242754147:
                        if (str.equals("upload_end")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "uploadEnd");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -241559793:
                        if (str.equals("upload_color_profile")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "uploadColorProfile");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -212310893:
                        if (str.equals("upload_cancelled")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "uploadCancelled");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -135393601:
                        if (str.equals("analytics_modole")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "analyticsModuleTag");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -49498802:
                        if (str.equals("msssim_failure_reason")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "msSsimFailureReason");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 92083373:
                        if (str.equals("multistep_disabled_reason")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "multiStepDisabledReason");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 269913997:
                        if (str.equals("batch_index")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "batchIndex");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 301194855:
                        if (str.equals("hdr_format_signal")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "hdrFormatSignal");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 708272828:
                        if (str.equals("uploaded_image")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "upload");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 735220717:
                        if (str.equals("record_end")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "recordEnd");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 761243362:
                        if (str.equals("fallback")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "isFallback");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 808372072:
                        if (str.equals("waterfall_id")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "waterfallId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 811795049:
                        if (str.equals("scale_crop_factor")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "scaleCropFactor");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 853012539:
                        if (str.equals("upload_failed")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "uploadFailed");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1215703825:
                        if (str.equals("transfer_failed")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "transferFailed");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1236759089:
                        if (str.equals("transcode_end")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "transcodeEnd");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1563991662:
                        if (str.equals("uploader")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "uploader");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1635752266:
                        if (str.equals("client_media_id")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "clientMediaId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1661056055:
                        if (str.equals("source_image")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, Property.SYMBOL_Z_ORDER_SOURCE);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1713770325:
                        if (str.equals("transcode_quality")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "transcodeQuality");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1807861133:
                        if (str.equals("confirmed_upload_bytes")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "confirmedUploadBytes");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1850686456:
                        if (str.equals("using_persisted_input_file")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "usingPersistedInputFile");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1991443214:
                        if (str.equals("transfer_start")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "transferStart");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2057208920:
                        if (str.equals("experiment_tag")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "experimentTag");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2077434663:
                        if (str.equals("transcode_failed")) {
                            fbJsonFieldA0B = C18Q.A0A(ImageUploadRecord.class, "transcodeFailed");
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
