package com.facebook.messaging.communitymessaging.threadfull.bottomsheet;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.threadfull.model.CommunityMessagingThreadFullData;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.InterfaceC875145m;

/* loaded from: classes6.dex */
public final class CommunityMessagingThreadFullBottomSheetFragment extends MigBottomSheetDialogFragment {
    public InterfaceC875145m A00;
    public CommunityMessagingThreadFullData A01;

    @Override // p000X.C4C1
    public void A17() {
        String str;
        String str2;
        if (getContext() != null) {
            CommunityMessagingThreadFullData communityMessagingThreadFullData = this.A01;
            if (communityMessagingThreadFullData == null) {
                C24750yX.A0O("threadFullData");
                throw C0RU.createAndThrow();
            }
            boolean z = communityMessagingThreadFullData.A05;
            if (z || communityMessagingThreadFullData.A06) {
                str = "chat_full_bottom_sheet";
                if (z) {
                    str2 = "create_chat_bottom_sheet_rendered";
                }
                AbstractC165627oS.A0a().A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(communityMessagingThreadFullData.A00), String.valueOf(communityMessagingThreadFullData.A01), null, null, str, "channel_list", str2, "messenger", null, null));
            }
            str = "chat_full_bottom_sheet_for_members";
            str2 = communityMessagingThreadFullData.A06 ? "suggest_chat_bottom_sheet_rendered" : "chat_full_bottom_sheet_rendered";
            AbstractC165627oS.A0a().A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(communityMessagingThreadFullData.A00), String.valueOf(communityMessagingThreadFullData.A01), null, null, str, "channel_list", str2, "messenger", null, null));
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-2118834343);
        super.onCreate(bundle);
        Parcelable parcelable = requireArguments().getParcelable("arg_data");
        if (parcelable != null) {
            this.A01 = (CommunityMessagingThreadFullData) parcelable;
            C0DX.A08(2026776257, iA02);
        } else {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-145609562, iA02);
            throw illegalStateExceptionA0O;
        }
    }
}
