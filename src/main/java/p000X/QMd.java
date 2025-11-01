package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.photos.base.analytics.upload.images.ImageData;
import com.facebook.photos.base.analytics.upload.images.ImageUploadRecord;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.meta.images.metadata.gen_ai.model.ImageUploadProvenanceMetadata;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class QMd {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public final void A00(ImageUploadRecord imageUploadRecord, Long l) {
        List listA0w;
        String[] strArrA1b;
        String str = imageUploadRecord.sourceUri;
        int iHashCode = str != null ? str.hashCode() : 1;
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A00);
        long j = imageUploadRecord.recordStart;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        quickPerformanceLoggerA0C.markerStart(49807361, iHashCode, j, timeUnit);
        ImageData imageData = imageUploadRecord.source;
        if (imageData != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "source_bytes", imageData.bytes);
            QuickPerformanceLogger quickPerformanceLoggerA0C2 = C273418w.A0C(this.A00);
            String str2 = imageData.format;
            if (str2 == null) {
                str2 = XplatRemoteAsset.UNKNOWN;
            }
            quickPerformanceLoggerA0C2.markerAnnotate(49807361, iHashCode, "source_format", str2);
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "source_width", imageData.width);
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "source_height", imageData.height);
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "source_rotation", imageData.rotation);
        }
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "original_input_file_exists", imageUploadRecord.originalInputFileExists);
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "original_input_file_can_be_read", imageUploadRecord.originalInputFileCanBeRead);
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "using_persisted_input_file", imageUploadRecord.usingPersistedInputFile);
        ImageData imageData2 = imageUploadRecord.upload;
        if (imageData2 != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "upload_bytes", imageData2.bytes);
            QuickPerformanceLogger quickPerformanceLoggerA0C3 = C273418w.A0C(this.A00);
            String str3 = imageData2.format;
            if (str3 == null) {
                str3 = XplatRemoteAsset.UNKNOWN;
            }
            quickPerformanceLoggerA0C3.markerAnnotate(49807361, iHashCode, "upload_format", str3);
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "upload_width", imageData2.width);
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "upload_height", imageData2.height);
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "upload_rotation", imageData2.rotation);
            Double d = imageData2.msSsim;
            if (d != null) {
                double dDoubleValue = d.doubleValue();
                if (!Double.isNaN(dDoubleValue)) {
                    C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "msssim", dDoubleValue);
                }
            }
            if (imageUploadRecord.msSsimFailureReason != null) {
                C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "msssim_failure_reason", imageUploadRecord.msSsimFailureReason);
            }
        }
        Long l2 = imageUploadRecord.uploadStart;
        Long l3 = imageUploadRecord.uploadEnd;
        if (l2 != null) {
            C273418w.A0C(this.A00).markerPoint(49807361, iHashCode, "upload_0_start", l2.longValue(), timeUnit);
        }
        if (l3 != null) {
            C273418w.A0C(this.A00).markerPoint(49807361, iHashCode, "upload_0_end", l3.longValue(), timeUnit);
        }
        if (imageUploadRecord.uploadFailureReason != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, AnonymousClass000.A00(299), imageUploadRecord.uploadFailureReason);
        }
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "upload_failed", imageUploadRecord.uploadFailed);
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "infra_failure", imageUploadRecord.infraFailure);
        if (imageUploadRecord.confirmedUploadBytes > 0) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "confirmed_upload_bytes", imageUploadRecord.confirmedUploadBytes);
        }
        ImageUploadProvenanceMetadata imageUploadProvenanceMetadata = imageUploadRecord.provenanceInfo;
        if (imageUploadProvenanceMetadata != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "iptc_confirms_ai", imageUploadProvenanceMetadata.A09);
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "iptc_source_type", imageUploadProvenanceMetadata.A03);
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "c2pa_present", imageUploadProvenanceMetadata.A07);
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "c2pa_confirms_ai", imageUploadProvenanceMetadata.A06);
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "c2pa_source_ai", imageUploadProvenanceMetadata.A02);
            String str4 = imageUploadProvenanceMetadata.A01;
            if (str4 != null && (listA0w = C18O.A0w(str4, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) != null && (strArrA1b = C18N.A1b(listA0w, 0)) != null) {
                C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "c2pa_action_names_ai", strArrA1b);
            }
            String str5 = imageUploadProvenanceMetadata.A00;
            if (str5 != null) {
                C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "c2pa_actions_data", str5);
            }
        }
        Long l4 = imageUploadRecord.transcodeStart;
        Long l5 = imageUploadRecord.transcodeEnd;
        if (l4 != null) {
            C273418w.A0C(this.A00).markerPoint(49807361, iHashCode, "transcoder_0_start", l4.longValue(), timeUnit);
        }
        if (l5 != null) {
            C273418w.A0C(this.A00).markerPoint(49807361, iHashCode, "transcoder_0_end", l5.longValue(), timeUnit);
        }
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "scale_crop", imageUploadRecord.scaleCropFactor);
        if (imageUploadRecord.transcodeFailureReason != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "transcode_failure_reason", imageUploadRecord.transcodeFailureReason);
        }
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "transcode_failed", imageUploadRecord.transcodeFailed);
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "transcode_quality", imageUploadRecord.transcodeQuality);
        String str6 = imageUploadRecord.transcodeSamplingPattern;
        if (str6 != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "transcode_sampling_pattern", str6);
        }
        String str7 = imageUploadRecord.uploadColorProfile;
        if (str7 != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "upload_color_profile", str7);
        }
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "hdr_format_signal", imageUploadRecord.hdrFormatSignal);
        Long l6 = imageUploadRecord.transferStart;
        Long l7 = imageUploadRecord.transferEnd;
        if (l6 != null) {
            C273418w.A0C(this.A00).markerPoint(49807361, iHashCode, "transfer_0_start", l6.longValue(), timeUnit);
        }
        if (l7 != null) {
            C273418w.A0C(this.A00).markerPoint(49807361, iHashCode, "transfer_0_end", l7.longValue(), timeUnit);
        }
        if (imageUploadRecord.transferFailureReason != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "transfer_failure_reason", imageUploadRecord.transferFailureReason);
        }
        if (imageUploadRecord.transferStatusCode != 0) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "transfer_status_code", imageUploadRecord.transferStatusCode);
        }
        if (imageUploadRecord.transferResponseHeaders != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "transfer_response_headers", imageUploadRecord.transferResponseHeaders);
        }
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "transfer_failed", imageUploadRecord.transferFailed);
        if (l != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "photo_id", l.longValue());
        }
        short s = 2;
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "upload_stage", imageUploadRecord.uploadStage == PeE.A04 ? 2 : 1);
        if (imageUploadRecord.analyticsTag != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "analytics_tag", imageUploadRecord.analyticsTag);
        }
        if (imageUploadRecord.analyticsModuleTag != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "analytics_module_tag", imageUploadRecord.analyticsModuleTag);
        }
        if (imageUploadRecord.featureTag != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, C18M.A00(185), imageUploadRecord.featureTag);
        }
        if (imageUploadRecord.uploader != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "uploader", imageUploadRecord.uploader);
        }
        if (imageUploadRecord.experimentTag != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "experiment_tag", imageUploadRecord.experimentTag);
        }
        if (imageUploadRecord.multiStepDisabledReason != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "multistep_disabled_reason", imageUploadRecord.multiStepDisabledReason);
        }
        if (imageUploadRecord.clientMediaId != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "client_media_id", imageUploadRecord.clientMediaId);
        }
        if (imageUploadRecord.waterfallId != null) {
            C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "waterfall_id", imageUploadRecord.waterfallId);
        }
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "batch_size", imageUploadRecord.batchSize);
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "batch_index", imageUploadRecord.batchIndex);
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "spherical", imageUploadRecord.spherical);
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "final_resolution", imageUploadRecord.finalResolution);
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "persisted_retry_count", imageUploadRecord.persistedRetryCount);
        C273418w.A0C(this.A00).markerAnnotate(49807361, iHashCode, "fallback", imageUploadRecord.isFallback);
        if (imageUploadRecord.uploadFailed) {
            s = 3;
        } else if (imageUploadRecord.uploadCancelled) {
            s = 4;
        }
        Long l8 = imageUploadRecord.recordEnd;
        if (l8 != null) {
            C273418w.A0C(this.A00).markerEnd(49807361, iHashCode, s, l8.longValue(), timeUnit);
        } else {
            AbstractC17300kB.A06("ImageUploadLogger", "Missing record end point, falling back to current time");
            C273418w.A0C(this.A00).markerEnd(49807361, iHashCode, s);
        }
    }
}
