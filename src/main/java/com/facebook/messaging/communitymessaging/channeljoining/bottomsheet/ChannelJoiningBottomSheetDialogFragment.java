package com.facebook.messaging.communitymessaging.channeljoining.bottomsheet;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Map;
import p000X.AbstractC165627oS;
import p000X.AbstractC26311CbK;
import p000X.AbstractC26312CbL;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C22724AqU;
import p000X.C24750yX;
import p000X.C27323Csd;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2P5;
import p000X.DSI;
import p000X.S2B;

/* loaded from: classes6.dex */
public final class ChannelJoiningBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public ChannelJoiningBottomSheetModel A00;
    public C27323Csd A01;
    public ThreadSummary A02;
    public final C273418w A03 = C273318u.A02(this, 82745);
    public final S2B A04 = DSI.A01(this, 37);

    public static final CommunityMessagingLoggerModel A06(ChannelJoiningBottomSheetDialogFragment channelJoiningBottomSheetDialogFragment, String str, String str2, String str3, Map map) {
        ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel = channelJoiningBottomSheetDialogFragment.A00;
        if (channelJoiningBottomSheetModel != null) {
            return new CommunityMessagingLoggerModel(null, null, channelJoiningBottomSheetModel.A04, channelJoiningBottomSheetModel.A05, channelJoiningBottomSheetModel.A08, null, str3, str2, str, channelJoiningBottomSheetModel.A07, null, map);
        }
        C24750yX.A0O("model");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    @Override // p000X.AbstractC48312Ay, p000X.C4C1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1F(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        char c;
        String str;
        String str2;
        ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel;
        CommunityMessagingLoggerModel communityMessagingLoggerModelA06;
        String str3;
        C24750yX.A0G(layoutInflater, 0);
        super.A1F(bundle, layoutInflater, view, viewGroup);
        if (this.A01 != null) {
            C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
            FbUserSession fbUserSessionA0L = C18P.A0L(this);
            ThreadSummary threadSummary = this.A02;
            if (threadSummary == null) {
                str3 = "threadSummary";
            } else {
                if (C2P5.A0B(threadSummary)) {
                    c = '\f';
                    str = "accept_invitation_bottom_sheet_rendered";
                    str2 = "accept_invitation_bottom_sheet";
                } else {
                    c = '\b';
                    str = "chat_join_sheet_rendered";
                    str2 = "chat_join_sheet";
                }
                String strA04 = null;
                if ((c & 4) == 0) {
                    c22724AqUA0a.A02(A06(this, str, str2, strA04, null));
                    channelJoiningBottomSheetModel = this.A00;
                    if (channelJoiningBottomSheetModel != null) {
                        int iIntValue = AbstractC26311CbK.A00(fbUserSessionA0L, channelJoiningBottomSheetModel).intValue();
                        if (iIntValue == 1 || iIntValue == 2) {
                            communityMessagingLoggerModelA06 = A06(this, "request_to_participate_bottom_sheet_rendered", "request_to_participate_bottom_sheet", null, C18O.A0x("member_join_request_enabled", ConstantsKt.CAMERA_ID_BACK));
                        } else if (iIntValue != 3) {
                            return;
                        } else {
                            communityMessagingLoggerModelA06 = A06(this, "cancel_request_button_rendered", "chat_join_sheet", null, null);
                        }
                        c22724AqUA0a.A02(communityMessagingLoggerModelA06);
                        return;
                    }
                    str3 = "model";
                } else {
                    ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel2 = this.A00;
                    if (channelJoiningBottomSheetModel2 != null) {
                        Integer num = channelJoiningBottomSheetModel2.A02;
                        if (num != null) {
                            strA04 = C24750yX.A04(AbstractC26312CbL.A00(num));
                        }
                        c22724AqUA0a.A02(A06(this, str, str2, strA04, null));
                        channelJoiningBottomSheetModel = this.A00;
                        if (channelJoiningBottomSheetModel != null) {
                        }
                    }
                    str3 = "model";
                }
            }
            C24750yX.A0O(str3);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-1348067936);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("model");
        if (parcelable != null) {
            this.A00 = (ChannelJoiningBottomSheetModel) parcelable;
            Parcelable parcelable2 = bundleRequireArguments.getParcelable("thread_summary");
            if (parcelable2 != null) {
                this.A02 = (ThreadSummary) parcelable2;
                C0DX.A08(759850067, iA02);
                return;
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 1143911345;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1408623347;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1200738151);
        super.onPause();
        C0DX.A08(354588124, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(629380625);
        super.onResume();
        if (this.A01 == null) {
            A10();
        }
        C0DX.A08(512581455, iA02);
    }
}
