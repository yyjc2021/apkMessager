package com.facebook.messaging.communitymessaging.plugins.takedowns.bottomsheet;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BBL;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C1E6;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C22724AqU;
import p000X.C24486BgZ;
import p000X.C24750yX;
import p000X.C27225Cqu;
import p000X.C273418w;
import p000X.C28534DcO;
import p000X.C84783ws;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ChatTakedownBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public ChatTakedownBottomSheetModel A00;

    public static final C24486BgZ A06(ChatTakedownBottomSheetDialogFragment chatTakedownBottomSheetDialogFragment, boolean z) {
        Context contextRequireContext = chatTakedownBottomSheetDialogFragment.requireContext();
        C273418w c273418wA0S = AbstractC22354AkF.A0S();
        FbUserSession fbUserSession = chatTakedownBottomSheetDialogFragment.fbUserSession;
        MigColorScheme migColorSchemeA1U = chatTakedownBottomSheetDialogFragment.A1U();
        C27225Cqu c27225Cqu = new C27225Cqu(contextRequireContext, c273418wA0S, chatTakedownBottomSheetDialogFragment);
        ChatTakedownBottomSheetModel chatTakedownBottomSheetModel = chatTakedownBottomSheetDialogFragment.A00;
        if (chatTakedownBottomSheetModel == null) {
            C24750yX.A0O("model");
            throw C0RU.createAndThrow();
        }
        String str = chatTakedownBottomSheetModel.A04;
        C18P.A1I(fbUserSession, migColorSchemeA1U);
        C24486BgZ c24486BgZ = new C24486BgZ();
        c24486BgZ.A00 = fbUserSession;
        c24486BgZ.A02 = migColorSchemeA1U;
        c24486BgZ.A01 = c27225Cqu;
        c24486BgZ.A03 = str;
        c24486BgZ.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24486BgZ;
    }

    @Override // p000X.C4C1
    public void A17() {
        String str;
        FbUserSession fbUserSession = this.fbUserSession;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        requireContext();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        ChatTakedownBottomSheetModel chatTakedownBottomSheetModel = this.A00;
        if (chatTakedownBottomSheetModel == null) {
            str = "model";
        } else {
            String str2 = chatTakedownBottomSheetModel.A03;
            C24750yX.A0C(str2);
            graphQlQueryParamSetA0U.A06("thread_id", str2);
            C1E6.A0E(C28534DcO.A00(this, 22), c1obA02.A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BBL.class, null, "ChatTakedownBottomSheetQuery", null, "fbandroid", null, -475208986, 0, 2207287670L, 2207287670L, false, true))), AbstractC93734aB.A1F(16398));
            C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
            ChatTakedownBottomSheetModel chatTakedownBottomSheetModel2 = this.A00;
            str = "model";
            if (chatTakedownBottomSheetModel2 != null) {
                c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, chatTakedownBottomSheetModel2.A00, chatTakedownBottomSheetModel2.A02, chatTakedownBottomSheetModel2.A03, null, null, "chat_takedown_bottom_sheet", "takedown_bottom_sheet_rendered", "channel_list", null, null));
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(2008437923);
        super.onCreate(bundle);
        Parcelable parcelable = requireArguments().getParcelable("ChatTakedownBottomSheetModel");
        if (parcelable != null) {
            this.A00 = (ChatTakedownBottomSheetModel) parcelable;
            C0DX.A08(-631397456, iA02);
        } else {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-503745387, iA02);
            throw illegalStateExceptionA0O;
        }
    }
}
