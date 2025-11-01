package com.facebook.photos.base.analytics.upload.images;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes10.dex */
public class ImageUploadRecordSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new ImageUploadRecordSerializer(), ImageUploadRecord.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        ImageUploadRecord imageUploadRecord = (ImageUploadRecord) obj;
        if (imageUploadRecord == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "source_uri", imageUploadRecord.sourceUri);
        AbstractC39481nm.A0E(c4mk, "experiment_tag", imageUploadRecord.experimentTag);
        boolean z = imageUploadRecord.originalInputFileExists;
        c4mk.A16("original_input_file_exists");
        c4mk.A1D(z);
        boolean z2 = imageUploadRecord.originalInputFileCanBeRead;
        c4mk.A16("original_input_file_can_be_read");
        c4mk.A1D(z2);
        boolean z3 = imageUploadRecord.usingPersistedInputFile;
        c4mk.A16("using_persisted_input_file");
        c4mk.A1D(z3);
        long j = imageUploadRecord.recordStart;
        c4mk.A16("record_start");
        c4mk.A0u(j);
        AbstractC39481nm.A0D(c4mk, imageUploadRecord.recordEnd, "record_end");
        AbstractC39481nm.A0D(c4mk, imageUploadRecord.uploadStart, "upload_start");
        AbstractC39481nm.A0D(c4mk, imageUploadRecord.uploadEnd, "upload_end");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, imageUploadRecord.uploadStage, "upload_stage");
        AbstractC39481nm.A0E(c4mk, "upload_failure_reason", imageUploadRecord.uploadFailureReason);
        boolean z4 = imageUploadRecord.uploadFailed;
        c4mk.A16("upload_failed");
        c4mk.A1D(z4);
        boolean z5 = imageUploadRecord.infraFailure;
        c4mk.A16("infra_failure");
        c4mk.A1D(z5);
        boolean z6 = imageUploadRecord.uploadCancelled;
        c4mk.A16("upload_cancelled");
        c4mk.A1D(z6);
        AbstractC39481nm.A0D(c4mk, imageUploadRecord.transcodeStart, "transcode_start");
        AbstractC39481nm.A0D(c4mk, imageUploadRecord.transcodeEnd, "transcode_end");
        boolean z7 = imageUploadRecord.transcodeFailed;
        c4mk.A16("transcode_failed");
        c4mk.A1D(z7);
        AbstractC39481nm.A0E(c4mk, "transcode_failure_reason", imageUploadRecord.transcodeFailureReason);
        AbstractC39481nm.A0E(c4mk, "msssim_failure_reason", imageUploadRecord.msSsimFailureReason);
        int i = imageUploadRecord.transcodeQuality;
        c4mk.A16("transcode_quality");
        c4mk.A0q(i);
        AbstractC39481nm.A0E(c4mk, "transcode_sampling_pattern", imageUploadRecord.transcodeSamplingPattern);
        AbstractC39481nm.A0D(c4mk, imageUploadRecord.transferStart, "transfer_start");
        AbstractC39481nm.A0D(c4mk, imageUploadRecord.transferEnd, "transfer_end");
        boolean z8 = imageUploadRecord.transferFailed;
        c4mk.A16("transfer_failed");
        c4mk.A1D(z8);
        AbstractC39481nm.A0E(c4mk, "transfer_failure_reason", imageUploadRecord.transferFailureReason);
        int i2 = imageUploadRecord.confirmedUploadBytes;
        c4mk.A16("confirmed_upload_bytes");
        c4mk.A0q(i2);
        int i3 = imageUploadRecord.transferStatusCode;
        c4mk.A16("transfer_status_code");
        c4mk.A0q(i3);
        AbstractC39481nm.A0E(c4mk, "transfer_response_headers", imageUploadRecord.transferResponseHeaders);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, imageUploadRecord.source, "source_image");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, imageUploadRecord.upload, "uploaded_image");
        AbstractC39481nm.A0E(c4mk, "analytics_tag", imageUploadRecord.analyticsTag);
        AbstractC39481nm.A0E(c4mk, "analytics_modole", imageUploadRecord.analyticsModuleTag);
        AbstractC39481nm.A0E(c4mk, "analytics_feature_tag", imageUploadRecord.featureTag);
        AbstractC39481nm.A0E(c4mk, "uploader", imageUploadRecord.uploader);
        AbstractC39481nm.A0E(c4mk, "multistep_disabled_reason", imageUploadRecord.multiStepDisabledReason);
        int i4 = imageUploadRecord.persistedRetryCount;
        c4mk.A16("persisted_retry_count");
        c4mk.A0q(i4);
        boolean z9 = imageUploadRecord.isFallback;
        c4mk.A16("fallback");
        c4mk.A1D(z9);
        float f = imageUploadRecord.scaleCropFactor;
        c4mk.A16("scale_crop_factor");
        c4mk.A0p(f);
        boolean z10 = imageUploadRecord.spherical;
        c4mk.A16("is_spherical");
        c4mk.A1D(z10);
        boolean z11 = imageUploadRecord.finalResolution;
        c4mk.A16("is_final_resolution");
        c4mk.A1D(z11);
        AbstractC39481nm.A0E(c4mk, "client_media_id", imageUploadRecord.clientMediaId);
        AbstractC39481nm.A0E(c4mk, "waterfall_id", imageUploadRecord.waterfallId);
        int i5 = imageUploadRecord.batchSize;
        c4mk.A16("batch_size");
        c4mk.A0q(i5);
        int i6 = imageUploadRecord.batchIndex;
        c4mk.A16("batch_index");
        c4mk.A0q(i6);
        AbstractC39481nm.A0E(c4mk, "upload_color_profile", imageUploadRecord.uploadColorProfile);
        boolean z12 = imageUploadRecord.hdrFormatSignal;
        c4mk.A16("hdr_format_signal");
        c4mk.A1D(z12);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, imageUploadRecord.provenanceInfo, "provenance_info");
        c4mk.A0j();
    }
}
