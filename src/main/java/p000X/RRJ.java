package p000X;

import android.content.Intent;
import android.os.Parcelable;
import com.facebook.smartcapture.docauth.DocumentType;
import com.facebook.smartcapture.flow.IdCaptureConfig;
import com.facebook.smartcapture.logging.IdCaptureStep;
import com.facebook.smartcapture.logging.SelfieCaptureLogger;
import com.facebook.smartcapture.view.IdCaptureActivity;
import com.facebook.smartcapture.view.IdCaptureBaseActivity;
import com.facebook.smartcapture.view.PhotoReviewActivity;

/* loaded from: classes10.dex */
public final class RRJ implements Runnable {
    public static final String __redex_internal_original_name = "IdCaptureActivity$onMoveToReview$1";
    public final /* synthetic */ EnumC52163Pdr A00;
    public final /* synthetic */ IdCaptureActivity A01;

    public RRJ(EnumC52163Pdr enumC52163Pdr, IdCaptureActivity idCaptureActivity) {
        this.A01 = idCaptureActivity;
        this.A00 = enumC52163Pdr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IdCaptureStep idCaptureStep;
        IdCaptureStep idCaptureStep2;
        IdCaptureActivity idCaptureActivity = this.A01;
        EnumC52163Pdr enumC52163Pdr = this.A00;
        int iOrdinal = enumC52163Pdr.ordinal();
        if (iOrdinal == 0) {
            idCaptureStep = IdCaptureStep.FIRST_PHOTO_CAPTURE;
            idCaptureStep2 = IdCaptureStep.FIRST_PHOTO_CONFIRMATION;
        } else {
            if (iOrdinal != 1) {
                IllegalArgumentException illegalArgumentExceptionA05 = AnonymousClass002.A05(enumC52163Pdr, "Unsupported stage: ", AnonymousClass001.A0k());
                idCaptureActivity.A2f().logError("Camera initialization error", illegalArgumentExceptionA05);
                throw illegalArgumentExceptionA05;
            }
            idCaptureStep = IdCaptureStep.SECOND_PHOTO_CAPTURE;
            idCaptureStep2 = IdCaptureStep.SECOND_PHOTO_CONFIRMATION;
        }
        if (idCaptureActivity.A06) {
            ((IdCaptureBaseActivity) idCaptureActivity).A05 = idCaptureStep2;
            idCaptureActivity.A00 = AbstractC50864Ofz.A0S(Q7Z.A00(enumC52163Pdr, idCaptureActivity.A2e()));
            R8C r8c = idCaptureActivity.A03;
            if (r8c == null) {
                AbstractC165607oQ.A1C();
                throw C0RU.createAndThrow();
            }
            r8c.A04();
            return;
        }
        IdCaptureConfig idCaptureConfigA2e = idCaptureActivity.A2e();
        DocumentType documentType = ((IdCaptureBaseActivity) idCaptureActivity).A01;
        Boolean boolValueOf = Boolean.valueOf(idCaptureActivity.A05);
        Intent intent = new Intent(idCaptureActivity, (Class<?>) PhotoReviewActivity.class);
        intent.putExtra("capture_stage", enumC52163Pdr);
        intent.putExtra("id_capture_config", idCaptureConfigA2e);
        intent.putExtra("preset_document_type", documentType);
        intent.putExtra(SelfieCaptureLogger.ARG_PREVIOUS_STEP, idCaptureStep);
        intent.putExtra("skewed_crop_points", (Parcelable[]) null);
        intent.putExtra("is_cancel_confirmation_action_sheet_enabled", boolValueOf);
        ((IdCaptureBaseActivity) idCaptureActivity).A05 = idCaptureStep2;
        idCaptureActivity.startActivityForResult(intent, 1);
    }
}
