package com.facebook.messaging.communitymessaging.chatcaptain.p036ui;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.nux.MigNuxBottomSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165627oS;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC50862Ofx;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C1289265n;
import p000X.C177708Wo;
import p000X.C18O;
import p000X.C22724AqU;
import p000X.C24750yX;
import p000X.D8d;

/* loaded from: classes6.dex */
public final class ChatCaptainInviteBottomSheetFragment extends MigNuxBottomSheet {
    public C177708Wo A00;
    public D8d A01;
    public ThreadKey A02;
    public C1289265n A03;
    public MigColorScheme A04;
    public String A05;
    public boolean A06;
    public C22724AqU A07;
    public String A08;
    public String A09;

    public static final void A06(ChatCaptainInviteBottomSheetFragment chatCaptainInviteBottomSheetFragment, String str, String str2, String str3) {
        String str4;
        C22724AqU c22724AqU = chatCaptainInviteBottomSheetFragment.A07;
        if (c22724AqU == null) {
            str4 = "communityMessagingLogger";
        } else {
            String str5 = chatCaptainInviteBottomSheetFragment.A08;
            if (str5 == null) {
                str4 = "communityId";
            } else {
                String str6 = chatCaptainInviteBottomSheetFragment.A09;
                if (str6 == null) {
                    str4 = "groupId";
                } else {
                    ThreadKey threadKey = chatCaptainInviteBottomSheetFragment.A02;
                    if (threadKey != null) {
                        c22724AqU.A02(new CommunityMessagingLoggerModel(null, null, str5, str6, C18O.A0g(threadKey), null, null, str, str3, str2, null, C18O.A0x("entrypoint", chatCaptainInviteBottomSheetFragment.A06 ? "messenger:notification" : AbstractC50862Ofx.A00(36))));
                        return;
                    }
                    str4 = "threadKey";
                }
            }
        }
        C24750yX.A0O(str4);
        throw C0RU.createAndThrow();
    }

    public static final void A0B(ChatCaptainInviteBottomSheetFragment chatCaptainInviteBottomSheetFragment, String str, String str2, String str3) {
        String str4;
        C22724AqU c22724AqU = chatCaptainInviteBottomSheetFragment.A07;
        if (c22724AqU == null) {
            str4 = "communityMessagingLogger";
        } else {
            String str5 = chatCaptainInviteBottomSheetFragment.A08;
            if (str5 == null) {
                str4 = "communityId";
            } else {
                String str6 = chatCaptainInviteBottomSheetFragment.A09;
                if (str6 == null) {
                    str4 = "groupId";
                } else {
                    ThreadKey threadKey = chatCaptainInviteBottomSheetFragment.A02;
                    if (threadKey != null) {
                        c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, str5, str6, C18O.A0g(threadKey), null, str2, str, str3, "channel_list", null, C18O.A0x("entrypoint", chatCaptainInviteBottomSheetFragment.A06 ? "messenger:notification" : AbstractC50862Ofx.A00(36))));
                        return;
                    }
                    str4 = "threadKey";
                }
            }
        }
        C24750yX.A0O(str4);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-1976710291);
        super.onCreate(bundle);
        this.A04 = AbstractC22362AkN.A0k(this);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("threadKey");
        if (parcelable != null) {
            this.A02 = (ThreadKey) parcelable;
            String string = bundleRequireArguments.getString("threadName");
            if (string != null) {
                this.A05 = string;
                String string2 = bundleRequireArguments.getString("communityId");
                if (string2 == null) {
                    string2 = "";
                }
                this.A08 = string2;
                String string3 = bundleRequireArguments.getString("groupId");
                this.A09 = string3 != null ? string3 : "";
                this.A06 = bundleRequireArguments.getBoolean("from_notification");
                this.A00 = (C177708Wo) AbstractC22353AkE.A0r(this, 67866);
                this.A01 = AbstractC22359AkK.A0X();
                this.A07 = AbstractC165627oS.A0a();
                this.A03 = (C1289265n) AbstractC22356AkH.A0l(this, 68269);
                C0DX.A08(1741123077, iA02);
                return;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1353638329;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1469127055;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }
}
