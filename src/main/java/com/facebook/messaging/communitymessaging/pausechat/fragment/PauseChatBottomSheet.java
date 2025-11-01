package com.facebook.messaging.communitymessaging.pausechat.fragment;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.channels.pause.model.PauseDuration;
import com.facebook.messaging.channels.pause.model.PausedReasonEnum;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.proxygen.TraceFieldType;
import java.util.Map;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C26331Cbi;

/* loaded from: classes6.dex */
public final class PauseChatBottomSheet extends MigBottomSheetDialogFragment {
    public static final C26331Cbi A05 = new C26331Cbi();
    public PauseDuration A00;
    public PauseChatBottomSheetParams A01;
    public PauseDurationController A02;
    public PauseReasonController A03;
    public PausedReasonData A04;

    public static final void A06(PauseChatBottomSheetParams pauseChatBottomSheetParams, String str, String str2, String str3, Map map) {
        AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, pauseChatBottomSheetParams.A02, String.valueOf(pauseChatBottomSheetParams.A00), C18O.A0g(pauseChatBottomSheetParams.A01), null, str2, str, str3, pauseChatBottomSheetParams.A03, null, map));
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        Parcelable parcelable;
        int iA02 = C0DX.A02(1919253502);
        super.onCreate(bundle);
        if (bundle == null) {
            this.A00 = PauseDuration.A02;
            this.A04 = new PausedReasonData(PausedReasonEnum.A04, "");
            PauseDurationController pauseDurationController = new PauseDurationController();
            pauseDurationController.A00 = null;
            this.A02 = pauseDurationController;
            PauseReasonController pauseReasonController = new PauseReasonController();
            pauseReasonController.A00 = null;
            this.A03 = pauseReasonController;
            parcelable = requireArguments().getParcelable("bottom_sheet_params");
            if (parcelable == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -554092015;
                C0DX.A08(i, iA02);
                throw illegalStateExceptionA0P;
            }
            this.A01 = (PauseChatBottomSheetParams) parcelable;
            C0DX.A08(-1700948011, iA02);
            return;
        }
        Parcelable parcelable2 = bundle.getParcelable(TraceFieldType.Duration);
        if (parcelable2 != null) {
            this.A00 = (PauseDuration) parcelable2;
            Parcelable parcelable3 = bundle.getParcelable("reason");
            if (parcelable3 != null) {
                this.A04 = (PausedReasonData) parcelable3;
                Parcelable parcelable4 = bundle.getParcelable("duration_controller");
                if (parcelable4 != null) {
                    this.A02 = (PauseDurationController) parcelable4;
                    Parcelable parcelable5 = bundle.getParcelable("reason_controller");
                    if (parcelable5 != null) {
                        this.A03 = (PauseReasonController) parcelable5;
                        parcelable = bundle.getParcelable("bottom_sheet_params");
                        if (parcelable == null) {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i = -1869837192;
                        }
                        this.A01 = (PauseChatBottomSheetParams) parcelable;
                        C0DX.A08(-1700948011, iA02);
                        return;
                    }
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = -1341053876;
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 448080344;
                }
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -894005069;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -801058331;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        PauseDuration pauseDuration = this.A00;
        if (pauseDuration == null) {
            str = "currentDuration";
        } else {
            bundle.putParcelable(TraceFieldType.Duration, pauseDuration);
            PausedReasonData pausedReasonData = this.A04;
            if (pausedReasonData == null) {
                str = "currentReason";
            } else {
                bundle.putParcelable("reason", pausedReasonData);
                PauseDurationController pauseDurationController = this.A02;
                if (pauseDurationController == null) {
                    str = "pauseDurationController";
                } else {
                    bundle.putParcelable("duration_controller", pauseDurationController);
                    PauseReasonController pauseReasonController = this.A03;
                    if (pauseReasonController == null) {
                        str = "pauseReasonController";
                    } else {
                        bundle.putParcelable("reason_controller", pauseReasonController);
                        PauseChatBottomSheetParams pauseChatBottomSheetParams = this.A01;
                        if (pauseChatBottomSheetParams != null) {
                            bundle.putParcelable("bottom_sheet_params", pauseChatBottomSheetParams);
                            super.onSaveInstanceState(bundle);
                            return;
                        }
                        str = "pauseChatBottomSheetParams";
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
