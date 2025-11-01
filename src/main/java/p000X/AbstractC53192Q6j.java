package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.Q6j, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53192Q6j {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 5:
                return "MEDIA_UPLOAD_FLOW_START";
            case 6:
                return "MEDIA_UPLOAD_FLOW_SUCCESS";
            case 7:
                return "MEDIA_UPLOAD_FLOW_CANCEL";
            case 8:
                return "MEDIA_UPLOAD_FLOW_GIVEUP";
            case 9:
                return "MEDIA_UPLOAD_FLOW_FATAL";
            case 10:
                return "MEDIA_UPLOAD_FLOW_REQUEST_CANCEL";
            case 11:
                return "MEDIA_UPLOAD_STORY_FETCH_SUCCESS";
            case 12:
                return "MEDIA_UPLOAD_STORY_FETCH_FAILED";
            case 13:
                return "MEDIA_UPLOAD_STORY_FETCH_TIMEDOUT";
            case 14:
                return "MEDIA_UPLOAD_APPLICATION_DID_ENTER_BACKGROUND";
            case 15:
                return "MEDIA_UPLOAD_APPLICATION_WILL_ENTER_FOREGROUND";
            case 16:
                return "MEDIA_UPLOAD_ATTEMPT_FAILURE";
            case 17:
                return "MEDIA_UPLOAD_ATTEMPT_INCOMPLETE";
            case 18:
                return "MEDIA_UPLOAD_ATTEMPT_RETRY";
            case 19:
                return "MEDIA_UPLOAD_RETRY_QUEUE_CHECK";
            case 20:
                return "MEDIA_UPLOAD_BATCH_START";
            case 21:
                return "MEDIA_UPLOAD_START";
            case 22:
                return "MEDIA_UPLOAD_HASH_COMPUTE_START";
            case 23:
                return "MEDIA_UPLOAD_HASH_COMPUTE_END";
            case 24:
                return "MEDIA_UPLOAD_HASH_COMPUTE_SKIPPED";
            case 25:
                return "MEDIA_UPLOAD_ATTEMPT_PRESERVE_SPHERICAL_METADATA";
            case 26:
                return "MEDIA_UPLOAD_ATTEMPT_GET_METADATA_FAILURE";
            case 27:
                return "MEDIA_UPLOAD_ATTEMPT_VIDEO_RESIZE_CHECK_START";
            case 28:
                return "MEDIA_UPLOAD_ATTEMPT_VIDEO_RESIZE_CHECK_SUCCESS";
            case 29:
                return "MEDIA_UPLOAD_ATTEMPT_VIDEO_RESIZE_CHECK_FAILURE";
            case 30:
                return "MEDIA_UPLOAD_ATTEMPT_VIDEO_RESIZE_CHECK_SKIPPED";
            case 31:
                return "MEDIA_UPLOAD_PROCESS_START";
            case 32:
                return "MEDIA_UPLOAD_PROCESS_SUCCESS";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "MEDIA_UPLOAD_PROCESS_FAILURE";
            case 34:
                return "MEDIA_UPLOAD_PROCESS_CANCEL";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return "MEDIA_UPLOAD_PROCESS_SKIPPED";
            case 36:
                return "MEDIA_UPLOAD_PROCESS_OMITTED_TOO_MANY_FAILURES";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return "MEDIA_UPLOAD_PROCESS_FOUND_EXISTING_FILE";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return "MEDIA_UPLOAD_PROCESS_MISSING_EXISTING_FILE";
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return "MEDIA_UPLOAD_PROCESS_READ_PERSISTED_TRANSCODE_INFO";
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return "MEDIA_UPLOAD_PROCESS_CHECKPOINT_PERSISTED_TRANSCODE_INFO";
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return "MEDIA_UPLOAD_PROCESS_ENHANCEMENT";
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return "MEDIA_UPLOAD_SEGMENTED_TRANSCODE_START";
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return "MEDIA_UPLOAD_SEGMENTED_TRANSCODE_CANCEL";
            case 44:
                return "MEDIA_UPLOAD_SEGMENTED_TRANSCODE_FAILURE";
            case 45:
                return "MEDIA_UPLOAD_SEGMENTED_TRANSCODE_SUCCESS";
            case 46:
                return "MEDIA_UPLOAD_TRANSFER_SKIP";
            case 47:
                return "MEDIA_UPLOAD_TRANSFER_START";
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return "MEDIA_UPLOAD_TRANSFER_FAILURE";
            case 49:
                return "MEDIA_UPLOAD_TRANSFER_SUCCESS";
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return "MEDIA_UPLOAD_TRANSFER_CANCEL";
            case 51:
                return "MEDIA_POST_START";
            case 52:
                return "MEDIA_POST_SUCCESS";
            case 53:
                return "MEDIA_POST_FAILURE";
            case 54:
                return "MEDIA_UPLOAD_CANCEL_REQUEST_START";
            case 55:
                return "MEDIA_UPLOAD_CANCEL_REQUEST_SUCCESS";
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return "MEDIA_UPLOAD_CANCEL_REQUEST_FAILURE";
            case 57:
                return "MEDIA_UPLOAD_SUCCESS";
            case 58:
                return "MEDIA_UPLOAD_FAILURE";
            case 59:
                return "MEDIA_UPLOAD_CANCEL";
            case 60:
                return "MEDIA_UPLOAD_RESTART";
            case 61:
                return "MEDIA_UPLOAD_RESTART_FAILURE";
            case 62:
                return "MEDIA_UPLOAD_INIT_CONTEXT";
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return "MEDIA_UPLOAD_BATCH_SUCCESS";
            case 64:
                return "MEDIA_UPLOAD_BATCH_FAILURE";
            case 65:
                return "MEDIA_UPLOAD_BATCH_CANCEL";
            case 66:
                return "MEDIA_PUBLISH_START";
            case 67:
                return "MEDIA_PUBLISH_SENT";
            case 68:
                return "MEDIA_PUBLISH_RECEIVED";
            case 69:
                return "MEDIA_PUBLISH_SUCCESS";
            default:
                return "MEDIA_PUBLISH_FAILURE";
        }
    }
}
