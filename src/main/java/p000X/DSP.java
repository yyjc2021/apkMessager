package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.adminactions.mutedmemberbanner.MutedMemberBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.adminactions.promotetomoderatorinvitationbanner.PromoteToModeratorInvitationBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitymessagingdisabling.communitymessagingdisablingbanner.CommunityMessagingDisablingBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitymessagingdisabling.communitymessagingdisablingbottomsheet.CommunityMessagingDisablingBottomSheetDialogFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.activity.PinReminderV2Activity;
import com.facebook.messaging.encryptedbackups.plugins.pinremindersinboxbanner.EbPinReminderInboxBanner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolviewbinder.FilterSegmentedControlViewBinderImplementation;
import com.facebook.messaging.storagemanagement.upsells.plugins.upsellbanner.impl.StorageManagementUpsellBanner;
import com.facebook.quicklog.reliability.CancelReason;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DSP implements EAL {

    /* renamed from: $t */
    public final int f1314$t;
    public final Object A00;

    public DSP(Object obj, int i) {
        this.f1314$t = i;
        this.A00 = obj;
    }

    @Override // p000X.EAL
    public void C19(View view) {
        switch (this.f1314$t) {
            case 4:
                EbPinReminderInboxBanner ebPinReminderInboxBanner = ((C33C) this.A00).A01.A00;
                ebPinReminderInboxBanner.A06.Br8(C18M.A00(707));
                AbstractC22358AkJ.A0M(ebPinReminderInboxBanner.A03).A0H(2, false);
                C27645CzG c27645CzG = ebPinReminderInboxBanner.A05;
                if (c27645CzG != null) {
                    c27645CzG.A01("HIGH_FRICTION_QP_DISMISS");
                    C27645CzG c27645CzG2 = ebPinReminderInboxBanner.A05;
                    if (c27645CzG2 != null) {
                        c27645CzG2.A03("HIGH", "DISMISSAL");
                        return;
                    }
                }
                C24750yX.A0O("logger");
                throw C0RU.createAndThrow();
            case 5:
                ((C24376Ben) this.A00).A02.invoke();
                return;
            case 6:
            case 7:
            case 10:
            default:
                return;
            case 8:
                C48c c48cA0A = C273418w.A0A(((C27502CwF) C273418w.A0D(((FilterSegmentedControlViewBinderImplementation) this.A00).A04)).A00);
                C28051Cd c28051Cd = C23A.A0S;
                C24750yX.A0D(c28051Cd);
                AbstractC22359AkK.A1Q(c48cA0A, c28051Cd);
                return;
            case 9:
                StorageManagementUpsellBanner storageManagementUpsellBanner = ((C33K) this.A00).A01.A00;
                C0M4 c0m4 = storageManagementUpsellBanner.A05.A00;
                ((C27585Cy6) c0m4.get()).A00(C0RG.A01);
                ((C27585Cy6) c0m4.get()).A01("STORAGE_UPSELL_IMPRESSION");
                ((C27585Cy6) c0m4.get()).A01("STORAGE_UPSELL_DISMISSED");
                C27585Cy6 c27585Cy6 = (C27585Cy6) c0m4.get();
                Long l = c27585Cy6.A00;
                if (l != null) {
                    AbstractC93744aC.A0O(c27585Cy6.A01).flowEndCancel(l.longValue(), CancelReason.USER_CANCELLED);
                }
                storageManagementUpsellBanner.A06.Br8(C18M.A00(839));
                ((C22M) C273418w.A0D(storageManagementUpsellBanner.A03)).A03(false);
                return;
            case 11:
                ((C24652BjF) this.A00).A02.A00.A01();
                return;
        }
    }

    @Override // p000X.EAL
    public void CML(View view) {
        Context context;
        Intent intentA0E;
        C070909i c070909iA0M;
        switch (this.f1314$t) {
            case 2:
                PromoteToModeratorInvitationBannerImplementation promoteToModeratorInvitationBannerImplementation = (PromoteToModeratorInvitationBannerImplementation) this.A00;
                ThreadKey threadKey = promoteToModeratorInvitationBannerImplementation.A08.A01;
                if (threadKey != null) {
                    MutableLiveData mutableLiveDataA04 = ((C177708Wo) C273418w.A0D(promoteToModeratorInvitationBannerImplementation.A06)).A04(promoteToModeratorInvitationBannerImplementation.A00, 2, threadKey.A0w());
                    promoteToModeratorInvitationBannerImplementation.A03 = mutableLiveDataA04;
                    DGL.A00(promoteToModeratorInvitationBannerImplementation.A01, mutableLiveDataA04, new C29969E3k(13, view, promoteToModeratorInvitationBannerImplementation), 30);
                    return;
                }
                return;
            case 3:
            case 7:
            case 8:
            default:
                return;
            case 4:
                EbPinReminderInboxBanner ebPinReminderInboxBanner = ((C33C) this.A00).A01.A00;
                C27645CzG c27645CzG = ebPinReminderInboxBanner.A05;
                if (c27645CzG != null) {
                    c27645CzG.A01("HIGH_FRICTION_QP_CONTINUE_TAP");
                    context = ebPinReminderInboxBanner.A00;
                    C24750yX.A0G(context, 0);
                    intentA0E = C18N.A0E(context, PinReminderV2Activity.class);
                    intentA0E.putExtra("is_forgot_pin", true);
                    intentA0E.putExtra("pr_entrypoint", "banner");
                    intentA0E.putExtra("RESET_ENTRY_POINT", "HIGH_FRICTION_QP");
                    c070909iA0M = C18O.A0M();
                    break;
                } else {
                    C24750yX.A0O("logger");
                    throw C0RU.createAndThrow();
                }
            case 5:
                ((C24376Ben) this.A00).A03.invoke();
                return;
            case 6:
                Function1 function1 = ((C154757Km) this.A00).A06;
                if (view == null) {
                    throw AnonymousClass001.A0O();
                }
                function1.invoke(view);
                return;
            case 9:
                StorageManagementUpsellBanner storageManagementUpsellBanner = ((C33K) this.A00).A01.A00;
                C0M4 c0m4 = storageManagementUpsellBanner.A05.A00;
                C27585Cy6 c27585Cy6 = (C27585Cy6) c0m4.get();
                Integer num = C0RG.A01;
                c27585Cy6.A00(num);
                ((C27585Cy6) c0m4.get()).A01("STORAGE_UPSELL_IMPRESSION");
                ((C27585Cy6) c0m4.get()).A01("STORAGE_UPSELL_PRIMARY_CTA_CLICKED");
                C27585Cy6 c27585Cy62 = (C27585Cy6) c0m4.get();
                Long l = c27585Cy62.A00;
                if (l != null) {
                    AbstractC22360AkL.A1A(c27585Cy62.A01, l.longValue());
                }
                context = storageManagementUpsellBanner.A00;
                intentA0E = AbstractC26517Ceq.A00(context, num);
                ((C22M) C273418w.A0D(storageManagementUpsellBanner.A03)).A03(false);
                c070909iA0M = AbstractC93754aD.A0c(storageManagementUpsellBanner.A04);
                break;
        }
        c070909iA0M.A0B(context, intentA0E);
    }

    @Override // p000X.EAL
    public void CSS(View view) throws NumberFormatException {
        switch (this.f1314$t) {
            case 0:
                C25239Bsr c25239Bsr = (C25239Bsr) this.A00;
                int[] iArr = C25239Bsr.A0O;
                AbstractC27651CzM abstractC27651CzM = c25239Bsr.A0A;
                C22456Alw c22456Alw = c25239Bsr.A06;
                String str = c22456Alw != null ? c22456Alw.A0G : null;
                C0C c0c = (C0C) abstractC27651CzM;
                C56332fO c56332fOA01 = D9Z.A01(c0c.A07);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22356AkH.A18(c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, "settings_main_screen_create_profile_upsell_button_clicked", str));
                }
                if (str != null) {
                    C0C.A05(c0c, str);
                    break;
                }
                break;
            case 1:
                AbstractC272018e.A05(83068);
                MutedMemberBannerImplementation mutedMemberBannerImplementation = (MutedMemberBannerImplementation) this.A00;
                D00.A00(mutedMemberBannerImplementation.A04, mutedMemberBannerImplementation.A02);
                break;
            case 2:
                PromoteToModeratorInvitationBannerImplementation promoteToModeratorInvitationBannerImplementation = (PromoteToModeratorInvitationBannerImplementation) this.A00;
                ThreadKey threadKey = promoteToModeratorInvitationBannerImplementation.A08.A01;
                if (threadKey != null) {
                    ((C177708Wo) C273418w.A0D(promoteToModeratorInvitationBannerImplementation.A06)).A04(promoteToModeratorInvitationBannerImplementation.A00, 3, threadKey.A0w());
                }
                promoteToModeratorInvitationBannerImplementation.A07.Br8("cm_channel_list_moderator_invite_banner");
                break;
            case 3:
                CommunityMessagingDisablingBannerImplementation communityMessagingDisablingBannerImplementation = (CommunityMessagingDisablingBannerImplementation) this.A00;
                AbstractC22357AkI.A0S(communityMessagingDisablingBannerImplementation.A06).A03(new CommunityMessagingLoggerModel(null, null, communityMessagingDisablingBannerImplementation.A0B, communityMessagingDisablingBannerImplementation.A0D, null, null, "learn_more_button", "cm_offboarding_channel_list_banner", null, "channel_list", null, null));
                C26335Cbm c26335Cbm = CommunityMessagingDisablingBottomSheetDialogFragment.A06;
                String str2 = communityMessagingDisablingBannerImplementation.A0B;
                String str3 = communityMessagingDisablingBannerImplementation.A0D;
                String str4 = communityMessagingDisablingBannerImplementation.A0C;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("COMMUNITY_ID", str2);
                bundleA0G.putString("GROUP_ID", str3);
                bundleA0G.putString("DISABLE_DATE", str4);
                CommunityMessagingDisablingBottomSheetDialogFragment communityMessagingDisablingBottomSheetDialogFragment = new CommunityMessagingDisablingBottomSheetDialogFragment();
                communityMessagingDisablingBottomSheetDialogFragment.setArguments(bundleA0G);
                C0X0 c0x0 = communityMessagingDisablingBannerImplementation.A01;
                C24750yX.A0G(c0x0, 0);
                if (C0A8.A01(c0x0)) {
                    communityMessagingDisablingBottomSheetDialogFragment.A0x(c0x0, "CommunityMessagingDisablingBottomSheetDialogFragment");
                    break;
                }
                break;
            case 7:
            case 10:
                View.OnClickListener onClickListener = ((C31726ErR) this.A00).A01;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
        }
    }
}
