package com.facebook.messaging.business.agent.plugins.biim.takeoverbottomsheet;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC08260Ek;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C62112rg;

/* loaded from: classes6.dex */
public final class AiAgentTakeOverBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public AiAgentTakeOverBottomSheetDialogModel A00;

    public static final void A06(AiAgentTakeOverBottomSheetDialogFragment aiAgentTakeOverBottomSheetDialogFragment, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "bm_genai_agent_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event_type", str);
            c62112rgA0A.A7f("ui_component", str2);
            c62112rgA0A.A7f("ui_surface", "business_takeover_nux");
            AiAgentTakeOverBottomSheetDialogModel aiAgentTakeOverBottomSheetDialogModel = aiAgentTakeOverBottomSheetDialogFragment.A00;
            if (aiAgentTakeOverBottomSheetDialogModel == null) {
                C24750yX.A0O("model");
                throw C0RU.createAndThrow();
            }
            c62112rgA0A.A7f("consumer_id", aiAgentTakeOverBottomSheetDialogModel.A02);
            c62112rgA0A.Beo();
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(201000563);
        super.onCreate(bundle);
        Parcelable parcelable = requireArguments().getParcelable("AiAgentTakeOverBottomSheetDialogModel");
        Parcelable.Creator creator = AiAgentTakeOverBottomSheetDialogModel.CREATOR;
        C24750yX.A0D(creator);
        Parcelable parcelable2 = (Parcelable) AbstractC08260Ek.A01(creator, parcelable, AiAgentTakeOverBottomSheetDialogModel.class);
        if (parcelable2 != null) {
            this.A00 = (AiAgentTakeOverBottomSheetDialogModel) parcelable2;
            C0DX.A08(746264449, iA02);
        } else {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-684032752, iA02);
            throw illegalStateExceptionA0O;
        }
    }
}
