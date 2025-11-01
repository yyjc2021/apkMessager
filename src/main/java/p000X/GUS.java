package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.interfaces.GraphQLConsistency;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.accountpassword.AccountPasswordSetupActivity;
import com.facebook.messaging.accountswitch.pagereply.PageAccountSwitchActivity;
import com.facebook.messaging.blocking.AskToUnblockDialogFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.fragment.MuteCommunityNotificationDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.unpausechatthreadsettingrow.UnpauseChatThreadSettingRowImplementation;
import com.facebook.messaging.customthreads.threadsettings.nicknames.SetNicknameLiveDialogFragment;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.groups.threadactions.AdminActionDialogFragment;
import com.facebook.messaging.ignore.IgnoreMessagesDialogFragment;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.integrity.frx.selectmessages.ReviewSelectedMessagesFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.blocking.HideMontageDialogFragment;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.messaging.publicchats.plugins.threadlist.removefrominboxthreadmenuitem.RemoveFromInboxThreadMenuItemImplementation;
import com.facebook.messaging.search.edithistory.SearchClearAllHistoryDialogFragment;
import com.facebook.messaging.sharedcontent.plugins.files.tabcontent.DownloadFileDialogFragment;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.notify.mute.MuteNotificationsDialogFragment;
import com.facebook.orca.threadview.DownloadAttachmentDialogFragment;
import com.facebook.payments.dialog.PaymentsConfirmDialogFragment;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GUS implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1767$t;
    public final Object A00;

    public GUS(Object obj, int i) {
        this.f1767$t = i;
        this.A00 = obj;
    }

    public static GUS A00(Object obj, int i) {
        return new GUS(obj, i);
    }

    public static void A01(HT8 ht8, CharSequence charSequence, Object obj, int i) {
        ht8.A0G(new GUS(obj, i), charSequence);
    }

    public static void A02(HT8 ht8, Object obj, int i, int i2) {
        ht8.A0D(new GUS(obj, i), i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1116:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:1232:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:1234:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:1366:? A[RETURN, SYNTHETIC] */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        C09Z c09z;
        GE3 ge3;
        C34445GSt c34445GSt;
        F2j f2j;
        ComponentActivity componentActivity;
        String str;
        SetNicknameLiveDialogFragment setNicknameLiveDialogFragment;
        MutableLiveData mutableLiveDataA00;
        InterfaceC36284HMk interfaceC36284HMk;
        C09Z c09z2;
        EnumC113315Th enumC113315ThA00;
        C62112rg c62112rgA0A;
        Boolean boolValueOf;
        String str2;
        AdditionalActionsPage additionalActionsPage;
        Integer numA00;
        MontageMetadata montageMetadata;
        String str3;
        switch (this.f1767$t) {
            case 0:
                ((DialogInterface.OnClickListener) this.A00).onClick(dialogInterface, i);
                return;
            case 1:
                Context context = (Context) this.A00;
                Intent intentA0E = C18N.A0E(context, AccountPasswordSetupActivity.class);
                intentA0E.putExtra("funnel_start_action", "started_feature_from_accountsettings");
                AbstractC10200Or.A09(context, intentA0E);
                return;
            case 2:
            case 24:
                Context context2 = (Context) this.A00;
                Intent intentA0E2 = C18N.A0E(context2, AccountPasswordSetupActivity.class);
                intentA0E2.putExtra("funnel_start_action", "started_feature_from_accountswitching");
                AbstractC10200Or.A09(context2, intentA0E2);
                return;
            case 3:
                AbstractC22357AkI.A18(dialogInterface);
                PageAccountSwitchActivity pageAccountSwitchActivity = (PageAccountSwitchActivity) this.A00;
                pageAccountSwitchActivity.A0T.A06().A0B(pageAccountSwitchActivity, pageAccountSwitchActivity.A0R.A00());
                componentActivity = pageAccountSwitchActivity;
                componentActivity.finish();
                return;
            case 4:
                PageAccountSwitchActivity pageAccountSwitchActivity2 = (PageAccountSwitchActivity) this.A00;
                pageAccountSwitchActivity2.A0I.A01(pageAccountSwitchActivity2);
                componentActivity = pageAccountSwitchActivity2;
                componentActivity.finish();
                return;
            case 5:
                AbstractC22357AkI.A18(dialogInterface);
                ((AbstractC25831CFz) this.A00).A1b();
                return;
            case 6:
            case 17:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 80:
                c09z = (C09Z) this.A00;
                c09z.A0z();
                return;
            case 7:
                AskToUnblockDialogFragment askToUnblockDialogFragment = (AskToUnblockDialogFragment) this.A00;
                Preconditions.checkNotNull(askToUnblockDialogFragment.A01);
                String str4 = askToUnblockDialogFragment.A01.A00.f3830id;
                Object objA0l = AbstractC22356AkH.A0l(askToUnblockDialogFragment, 49309);
                FbUserSession fbUserSession = askToUnblockDialogFragment.A00;
                Preconditions.checkNotNull(fbUserSession);
                GLE gle = (GLE) C1C7.A04(fbUserSession, 82105);
                C31762EsC c31762EsCA00 = AbstractC33420FpL.A00(null, FNA.A0A, str4, false);
                FbUserSession fbUserSession2 = askToUnblockDialogFragment.A00;
                Preconditions.checkNotNull(fbUserSession2);
                gle.A05(fbUserSession2, c31762EsCA00, new GvW(objA0l, askToUnblockDialogFragment, 0));
                return;
            case 8:
                F4L f4l = (F4L) this.A00;
                F4L.A02(f4l);
                f4l.A01 = C18N.A0g();
                return;
            case 9:
                F4L f4l2 = (F4L) this.A00;
                A2P a2p = (A2P) f4l2.A0G.get();
                Preconditions.checkNotNull(f4l2.A00);
                String strA0y = ECI.A0y(f4l2);
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93734aB.A0J(a2p.A00), "page_rtc_setting_intervention_dialog_cancel");
                if (c62112rgA0A2.isSampled()) {
                    AbstractC165617oR.A12(c62112rgA0A2, strA0y);
                }
                f4l2.A01 = C18N.A0g();
                return;
            case 10:
                dialogInterface.cancel();
                return;
            case 11:
            case 29:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 85:
                dialogInterface.dismiss();
                return;
            case 12:
                C30604EVu c30604EVu = (C30604EVu) this.A00;
                str = "viewDataModel";
                if (C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_invite")) {
                    C30604EVu.A0I(c30604EVu, false);
                    C34558GbV c34558GbV = c30604EVu.A05;
                    if (c34558GbV != null) {
                        c34558GbV.A09();
                        if (C30604EVu.A0N(c30604EVu)) {
                            C30604EVu.A0B(c30604EVu);
                            return;
                        }
                        c30604EVu.mFragmentManager.A0v();
                        return;
                    }
                    C24750yX.A0O(str);
                } else {
                    C30604EVu.A0A(c30604EVu);
                    C30604EVu.A09(c30604EVu);
                    C34558GbV c34558GbV2 = c30604EVu.A05;
                    if (c34558GbV2 != null) {
                        Integer num = C0RG.A00;
                        C24750yX.A0G(num, 0);
                        c34558GbV2.A0V = num;
                        C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(c30604EVu.A0J);
                        C34558GbV c34558GbV3 = c30604EVu.A05;
                        if (c34558GbV3 != null) {
                            c34441GSb.A07(c34558GbV3.A0V);
                            c30604EVu.mFragmentManager.A0v();
                            return;
                        }
                    }
                    C24750yX.A0O(str);
                }
                throw C0RU.createAndThrow();
            case 13:
                C30604EVu c30604EVu2 = (C30604EVu) this.A00;
                str = "viewDataModel";
                if (C24750yX.areEqual(c30604EVu2.mTag, "OmnipickerInviteToChannelFragment_invite")) {
                    C30604EVu.A0I(c30604EVu2, false);
                    C34558GbV c34558GbV4 = c30604EVu2.A05;
                    if (c34558GbV4 != null) {
                        c34558GbV4.A09();
                        if (!C30604EVu.A0L(new C35035GjS(c30604EVu2, 2), c30604EVu2) || C30604EVu.A0O(c30604EVu2)) {
                            return;
                        }
                        C30604EVu.A0H(c30604EVu2, c30604EVu2.mTag, true);
                        return;
                    }
                    C24750yX.A0O(str);
                } else {
                    C30604EVu.A0A(c30604EVu2);
                    C30604EVu.A09(c30604EVu2);
                    C34558GbV c34558GbV5 = c30604EVu2.A05;
                    if (c34558GbV5 != null) {
                        Integer num2 = C0RG.A00;
                        C24750yX.A0G(num2, 0);
                        c34558GbV5.A0V = num2;
                        C34441GSb c34441GSb2 = (C34441GSb) C273418w.A0D(c30604EVu2.A0J);
                        C34558GbV c34558GbV6 = c30604EVu2.A05;
                        if (c34558GbV6 != null) {
                            c34441GSb2.A07(c34558GbV6.A0V);
                            if (C30604EVu.A0L(new C35035GjS(c30604EVu2, 2), c30604EVu2)) {
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                    C24750yX.A0O(str);
                }
                throw C0RU.createAndThrow();
            case 14:
                C24750yX.A0F(dialogInterface);
                MuteCommunityNotificationDialogFragment.A06(dialogInterface);
                return;
            case 15:
                PauseChatThreadSettingRowImplementation pauseChatThreadSettingRowImplementation = (PauseChatThreadSettingRowImplementation) this.A00;
                C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(pauseChatThreadSettingRowImplementation.A02, 65699);
                C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                ThreadSummary threadSummary = pauseChatThreadSettingRowImplementation.A04;
                if (threadSummary == null) {
                    throw AnonymousClass001.A0O();
                }
                ThreadKey threadKey = threadSummary.A0i;
                long j = threadKey.A04;
                c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, null, null, C18O.A0g(threadKey), null, "pause_button", "pause_chat_confirmation_dialog", "pause_upgraded_group_chat", "thread_settings", null, null));
                c52742Wq.A03(C2MT.A05.value, j);
                return;
            case 16:
                UnpauseChatThreadSettingRowImplementation unpauseChatThreadSettingRowImplementation = (UnpauseChatThreadSettingRowImplementation) this.A00;
                long j2 = unpauseChatThreadSettingRowImplementation.A03.A0i.A04;
                C52742Wq c52742Wq2 = (C52742Wq) AbstractC29061Hl.A06(unpauseChatThreadSettingRowImplementation.A01, 65699);
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, null, null, String.valueOf(j2), null, "resume_button", "resume_chat_confirmation_dialog", "resume_upgraded_group_chat", "thread_settings", null, null));
                c52742Wq2.A03(C2MT.A03.value, j2);
                return;
            case 18:
                dialogInterface.dismiss();
                c09z = (C09Z) this.A00;
                c09z.A0z();
                return;
            case 19:
                setNicknameLiveDialogFragment = (SetNicknameLiveDialogFragment) this.A00;
                ThreadSummary threadSummary2 = setNicknameLiveDialogFragment.A05;
                C24750yX.A0F(threadSummary2);
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary2);
                InterfaceC36342HOr interfaceC36342HOr = setNicknameLiveDialogFragment.A03;
                if (interfaceC36342HOr != null) {
                    interfaceC36342HOr.CHd(threadKeyA0b);
                }
                C32900FeM c32900FeM = setNicknameLiveDialogFragment.A04;
                if (c32900FeM != null) {
                    FbUserSession fbUserSession3 = setNicknameLiveDialogFragment.A01;
                    if (fbUserSession3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    User user = setNicknameLiveDialogFragment.A06;
                    if (user != null) {
                        mutableLiveDataA00 = c32900FeM.A00(fbUserSession3, ECF.A1H(user), null);
                        interfaceC36284HMk = setNicknameLiveDialogFragment.A02;
                        if (interfaceC36284HMk == null) {
                            interfaceC36284HMk.DIQ(mutableLiveDataA00);
                            return;
                        }
                        return;
                    }
                    str = "viewer";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 20:
                setNicknameLiveDialogFragment = (SetNicknameLiveDialogFragment) this.A00;
                EditText editText = setNicknameLiveDialogFragment.A00;
                if (editText == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0p = AbstractC22356AkH.A0p(editText);
                ThreadSummary threadSummary3 = setNicknameLiveDialogFragment.A05;
                C24750yX.A0F(threadSummary3);
                ThreadKey threadKeyA0b2 = AbstractC22352AkD.A0b(threadSummary3);
                InterfaceC36342HOr interfaceC36342HOr2 = setNicknameLiveDialogFragment.A03;
                if (interfaceC36342HOr2 != null) {
                    interfaceC36342HOr2.CHe(threadKeyA0b2, strA0p);
                }
                C32900FeM c32900FeM2 = setNicknameLiveDialogFragment.A04;
                if (c32900FeM2 != null) {
                    FbUserSession fbUserSession4 = setNicknameLiveDialogFragment.A01;
                    if (fbUserSession4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    User user2 = setNicknameLiveDialogFragment.A06;
                    if (user2 != null) {
                        mutableLiveDataA00 = c32900FeM2.A00(fbUserSession4, ECF.A1H(user2), strA0p);
                        interfaceC36284HMk = setNicknameLiveDialogFragment.A02;
                        if (interfaceC36284HMk == null) {
                        }
                    }
                    str = "viewer";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 21:
                ((ConfirmActionDialogFragment) this.A00).A1S();
                return;
            case 22:
                ConfirmActionDialogFragment confirmActionDialogFragment = (ConfirmActionDialogFragment) this.A00;
                if (confirmActionDialogFragment instanceof PaymentsConfirmDialogFragment) {
                    HQK hqk = ((PaymentsConfirmDialogFragment) confirmActionDialogFragment).A00;
                    if (hqk != null) {
                        hqk.CH8();
                        return;
                    }
                    return;
                }
                if ((confirmActionDialogFragment instanceof DownloadAttachmentDialogFragment) || (confirmActionDialogFragment instanceof DownloadFileDialogFragment) || (confirmActionDialogFragment instanceof com.facebook.messaging.sharedcontent.plugins.advancedcryptofiles.tabcontent.DownloadFileDialogFragment)) {
                    confirmActionDialogFragment.A10();
                    return;
                }
                if (confirmActionDialogFragment instanceof DeleteThreadDialogFragment) {
                    DeleteThreadDialogFragment deleteThreadDialogFragment = (DeleteThreadDialogFragment) confirmActionDialogFragment;
                    C32939FfX c32939FfX = deleteThreadDialogFragment.A07;
                    if (c32939FfX == null) {
                        str = "reportThreadHelper";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    FbUserSession fbUserSession5 = deleteThreadDialogFragment.A00;
                    if (fbUserSession5 != null) {
                        if (c32939FfX.A00(fbUserSession5)) {
                            DeleteThreadDialogFragment.A06(deleteThreadDialogFragment);
                            return;
                        } else {
                            if (deleteThreadDialogFragment.A06 != null) {
                                InterfaceC36376HQb interfaceC36376HQb = deleteThreadDialogFragment.A05;
                                if (interfaceC36376HQb != null) {
                                    interfaceC36376HQb.Bzi();
                                }
                                deleteThreadDialogFragment.A0z();
                                return;
                            }
                            return;
                        }
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
            case 23:
                ((ConfirmActionDialogFragment) this.A00).A1R();
                return;
            case 25:
                ((C34178GAz) this.A00).A00();
                dialogInterface.dismiss();
                return;
            case 26:
                C273418w.A06(((C34178GAz) this.A00).A03.A03).DBR(C34678GdW.__redex_internal_original_name, "onAdminPromotionDeclined callback inappropriately called");
                dialogInterface.dismiss();
                return;
            case 27:
                DialogInterface.OnCancelListener onCancelListener = (DialogInterface.OnCancelListener) this.A00;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(dialogInterface);
                    return;
                }
                return;
            case 28:
                EVq eVq = (EVq) this.A00;
                EVq.A04(eVq);
                eVq.A06.close();
                return;
            case 30:
                InterfaceC36348HOz interfaceC36348HOz = ((C34118G7t) this.A00).A00;
                if (interfaceC36348HOz != null) {
                    interfaceC36348HOz.CPW();
                    return;
                }
                return;
            case 31:
                InterfaceC36348HOz interfaceC36348HOz2 = ((C34118G7t) this.A00).A00;
                if (interfaceC36348HOz2 != null) {
                    interfaceC36348HOz2.CPV();
                    return;
                }
                return;
            case 32:
                C33774FvV c33774FvV = (C33774FvV) this.A00;
                Integer num3 = C0RG.A00;
                if (i != AbstractC22358AkJ.A1Z(num3.intValue())) {
                    num3 = C0RG.A01;
                    if (i != AbstractC22358AkJ.A1Z(num3.intValue())) {
                        return;
                    }
                }
                EWI.A08(c33774FvV.A00, num3);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AdminActionDialogFragment adminActionDialogFragment = (AdminActionDialogFragment) this.A00;
                ThreadKey threadKey2 = adminActionDialogFragment.A04;
                c09z = adminActionDialogFragment;
                if (threadKey2 != null) {
                    c09z = adminActionDialogFragment;
                    if (threadKey2.A11()) {
                        C32145Ezl c32145Ezl = (C32145Ezl) C273418w.A0D(adminActionDialogFragment.A0E);
                        c32145Ezl.A03(AbstractC93744aC.A0O(c32145Ezl.A00), CancelReason.USER_CANCELLED);
                        c09z = adminActionDialogFragment;
                    }
                }
                c09z.A0z();
                return;
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c09z2 = (C09Z) this.A00;
                if (c09z2.mFragmentManager == null) {
                    return;
                }
                c09z2.A10();
                return;
            case 36:
                AdminActionDialogFragment.A06((AdminActionDialogFragment) this.A00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                IgnoreMessagesDialogFragment ignoreMessagesDialogFragment = (IgnoreMessagesDialogFragment) this.A00;
                AbstractC93744aC.A0O(ignoreMessagesDialogFragment.A0A).flowEndCancel(ignoreMessagesDialogFragment.A00, CancelReason.USER_CANCELLED);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ge3 = ((C34445GSt) this.A00).A0D;
                ge3.A03("report_canceled");
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c34445GSt = (C34445GSt) this.A00;
                FLF flf = FLF.A0J;
                c34445GSt.A0D.A03("report_started");
                if (c34445GSt.A0G.A15()) {
                    C34445GSt.A05(c34445GSt, flf, true);
                    return;
                } else {
                    C34445GSt.A03(c34445GSt, flf);
                    return;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C24750yX.A0G(dialogInterface, 0);
                dialogInterface.cancel();
                C34445GSt c34445GSt2 = (C34445GSt) this.A00;
                C135286Vy c135286Vy = c34445GSt2.A07;
                FbUserSession fbUserSession6 = c34445GSt2.A01;
                ThreadKey threadKey3 = c34445GSt2.A0G;
                FRXParams fRXParams = c34445GSt2.A0A;
                EnumC113335Tj enumC113335Tj = fRXParams.A00;
                C24750yX.A0C(enumC113335Tj);
                UserKey userKey = c34445GSt2.A0A.A08;
                String str5 = userKey == null ? null : userKey.f3830id;
                EnumC113315Th enumC113315Th = fRXParams.A09;
                C24750yX.A0C(enumC113315Th);
                c135286Vy.A07(fbUserSession6, enumC113335Tj, threadKey3, enumC113315Th, str5);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ReviewSelectedMessagesFragment reviewSelectedMessagesFragment = (ReviewSelectedMessagesFragment) this.A00;
                F0g f0g = reviewSelectedMessagesFragment.A02;
                if (f0g == null) {
                    str = "presenter";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                FbUserSession fbUserSession7 = reviewSelectedMessagesFragment.A00;
                if (fbUserSession7 != null) {
                    F0g.A00(fbUserSession7, f0g, true);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                FeedbackReportFragment feedbackReportFragment = (FeedbackReportFragment) this.A00;
                C34445GSt c34445GSt3 = feedbackReportFragment.A07;
                if (c34445GSt3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FbUserSession fbUserSession8 = feedbackReportFragment.A00;
                if (fbUserSession8 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FeedbackReportFragment feedbackReportFragment2 = c34445GSt3.A0E;
                if (feedbackReportFragment2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                UserKey userKey2 = ECH.A0i(c34445GSt3.A03).A0n;
                C24750yX.A0C(userKey2);
                ThreadKey threadKey4 = feedbackReportFragment2.A0M;
                if (threadKey4 != null) {
                    LL8 ll8A00 = AbstractC33110Fk6.A00(feedbackReportFragment2.getParentFragmentManager(), "remove_member");
                    C32843FdA c32843FdA = feedbackReportFragment2.A05;
                    if (c32843FdA == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Bundle bundleA00 = c32843FdA.A00(threadKey4, userKey2, "remove_member");
                    ll8A00.A00 = new C30625EYk(threadKey4, feedbackReportFragment2, 1);
                    FbUserSession fbUserSession9 = feedbackReportFragment2.A00;
                    if (fbUserSession9 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ll8A00.A1R(bundleA00, fbUserSession9, "remove_member");
                }
                C135286Vy c135286Vy2 = c34445GSt3.A07;
                ThreadKey threadKey5 = c34445GSt3.A0G;
                EnumC113335Tj enumC113335Tj2 = c34445GSt3.A09;
                enumC113315ThA00 = C34445GSt.A00(c34445GSt3);
                c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(enumC113335Tj2, 2), "frx_messenger_feedback_leave_group_confirmation_tapped");
                if (!c62112rgA0A.isSampled() || threadKey5 == null) {
                    return;
                }
                AbstractC34432GRn.A02(c62112rgA0A, fbUserSession8, enumC113335Tj2, threadKey5);
                boolValueOf = Boolean.valueOf(c135286Vy2.A00.A01(fbUserSession8));
                str2 = "is_viewer_mo";
                c62112rgA0A.A5N(str2, boolValueOf);
                AbstractC93734aB.A1M(c62112rgA0A, enumC113315ThA00.serverEntryPoint);
                c62112rgA0A.Beo();
                return;
            case 44:
            case 58:
                c09z2 = (C09Z) this.A00;
                c09z2.A10();
                return;
            case 45:
                C34445GSt c34445GSt4 = ((FeedbackReportFragment) this.A00).A07;
                if (c34445GSt4 == null) {
                    throw AnonymousClass001.A0O();
                }
                c34445GSt4.A0A(FLF.A0J);
                return;
            case 46:
            case 47:
                ge3 = (GE3) C273418w.A0D(((FeedbackReportFragment) this.A00).A0j);
                ge3.A03("report_canceled");
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c34445GSt = ((FeedbackReportFragment) this.A00).A07;
                if (c34445GSt == null) {
                    throw AnonymousClass001.A0O();
                }
                FLF flf2 = FLF.A0J;
                c34445GSt.A0D.A03("report_started");
                if (c34445GSt.A0G.A15()) {
                }
                break;
            case 49:
                C34445GSt c34445GSt5 = ((FeedbackReportFragment) this.A00).A07;
                if (c34445GSt5 == null) {
                    throw AnonymousClass001.A0O();
                }
                c34445GSt5.A08();
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C32051EyB.A05((C41681s6) ((C35946H8k) this.A00).A00, C18N.A0g());
                return;
            case 51:
                ((FbFragmentActivity) this.A00).onBackPressed();
                return;
            case 52:
            case 53:
                AbstractC22357AkI.A18(dialogInterface);
                ((InterfaceC44278Ktz) this.A00).CIF();
                return;
            case 54:
            case 55:
                componentActivity = ((GLL) this.A00).A08.A00;
                componentActivity.finish();
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C30606EVx c30606EVx = (C30606EVx) this.A00;
                GLL gll = c30606EVx.A05;
                if (gll != null) {
                    gll.A02();
                }
                FragmentActivity activity = c30606EVx.getActivity();
                if (activity == null) {
                    throw AnonymousClass001.A0O();
                }
                activity.finish();
                return;
            case 57:
                C33786Fvh c33786Fvh = ((HideMontageDialogFragment) this.A00).A00;
                if (c33786Fvh != null) {
                    C34445GSt c34445GSt6 = c33786Fvh.A00.A07;
                    if (c34445GSt6 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    FeedbackReportFragment feedbackReportFragment3 = c34445GSt6.A0E;
                    if (feedbackReportFragment3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    UserKey userKey3 = c34445GSt6.A0P;
                    if (userKey3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c34445GSt6.A0I.A00(userKey3);
                    FRXPage fRXPageA06 = FeedbackReportFragment.A06(feedbackReportFragment3);
                    if (fRXPageA06 != null && (additionalActionsPage = fRXPageA06.A01) != null) {
                        GSC gsc = feedbackReportFragment3.A0E;
                        if (gsc == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (feedbackReportFragment3.A00 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        FeedbackReportFragment.A0B(gsc.A06(additionalActionsPage, FLF.A0D), feedbackReportFragment3);
                    }
                    C135286Vy c135286Vy3 = c34445GSt6.A07;
                    FbUserSession fbUserSession10 = c34445GSt6.A01;
                    ThreadKey threadKey6 = c34445GSt6.A0G;
                    EnumC113335Tj enumC113335Tj3 = c34445GSt6.A09;
                    String str6 = c34445GSt6.A0Q;
                    enumC113315ThA00 = C34445GSt.A00(c34445GSt6);
                    AbstractC93754aD.A1K(fbUserSession10, enumC113335Tj3);
                    c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_mute_story_confirmed");
                    if (!c62112rgA0A.isSampled() || threadKey6 == null || str6 == null) {
                        return;
                    }
                    AbstractC34432GRn.A03(c62112rgA0A, fbUserSession10, enumC113335Tj3, threadKey6);
                    C135286Vy.A01(c62112rgA0A, fbUserSession10, c135286Vy3);
                    c62112rgA0A.A6X("other_user_id", AbstractC34432GRn.A01(threadKey6, str6));
                    boolValueOf = C135286Vy.A00(fbUserSession10, threadKey6, str6);
                    str2 = "is_other_user_mo";
                    c62112rgA0A.A5N(str2, boolValueOf);
                    AbstractC93734aB.A1M(c62112rgA0A, enumC113315ThA00.serverEntryPoint);
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            case 59:
                ((C33935FyP) this.A00).A00.A0F.CvI();
                dialogInterface.dismiss();
                return;
            case 60:
                F4I f4i = (F4I) this.A00;
                if (f4i.A04 != null) {
                    GRg gRg = (GRg) C273418w.A0D(f4i.A0T);
                    FbUserSession fbUserSession11 = f4i.A02;
                    if (fbUserSession11 != null) {
                        gRg.A04(f4i.A01, fbUserSession11, "STORY_PRIVACY", "");
                        String str7 = f4i.A04;
                        if (str7 == null) {
                            numA00 = C0RG.A00;
                        } else {
                            try {
                                numA00 = AbstractC28071Cf.A00(str7);
                            } catch (IllegalArgumentException unused) {
                                numA00 = C0RG.A00;
                            }
                        }
                        Context context3 = f4i.getContext();
                        C0M4 c0m4 = f4i.A0L.A00;
                        Integer numA002 = ((C34640Gcq) c0m4.get()).A00();
                        if (context3 == null || numA002 == null) {
                            return;
                        }
                        GmG gmG = new GmG(f4i, numA00);
                        C34640Gcq c34640Gcq = (C34640Gcq) c0m4.get();
                        FbUserSession fbUserSession12 = f4i.A02;
                        if (fbUserSession12 != null) {
                            c34640Gcq.A01(context3, fbUserSession12, gmG, numA00);
                            return;
                        }
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                return;
            case 61:
                final EGJ egj = (EGJ) this.A00;
                View view = egj.mView;
                C32638FSn c32638FSn = (C32638FSn) egj.A1g.get();
                FbUserSession fbUserSession13 = egj.A0E;
                Preconditions.checkNotNull(fbUserSession13);
                MontageCard montageCard = egj.A0T;
                G8A g8a = new G8A(this);
                C24750yX.A0G(fbUserSession13, 0);
                if (montageCard == null || (montageMetadata = montageCard.A0A) == null || (str3 = montageMetadata.A0I) == null) {
                    g8a.A00(ECF.A1I("No montage metadata found for deleteStoryMessage"));
                } else {
                    String strValueOf = String.valueOf(montageCard.A03);
                    GraphQLConsistency graphQLConsistencyA00 = AbstractC33002Fhd.A00((Context) AbstractC93744aC.A0f(c32638FSn.A00, 66026), fbUserSession13);
                    C24750yX.A0C(graphQLConsistencyA00);
                    C30641EZa c30641EZa = new C30641EZa();
                    ArrayList arrayListA15 = ECG.A15(str3);
                    EZI ezi = new EZI(57);
                    ezi.A0B("story_ids", arrayListA15);
                    c30641EZa.A02(ezi, "input");
                    c30641EZa.A06("use_server_thumbnail", true);
                    c30641EZa.A06("should_fetch_reshare_to_sfv_fields", false);
                    c30641EZa.A07("fbstory_tray_preview_width", 0);
                    c30641EZa.A07("fbstory_tray_preview_height", 0);
                    c30641EZa.A08("fbstory_tray_sizing_type", "");
                    C99824lL c99824lL = new C99824lL(c30641EZa);
                    String strA00 = AbstractC56223RyW.A00(61);
                    Object obj = HTY.A01;
                    C64Z c64zA0R = ECF.A0R(C58482jf.A00(), strA00, -928367788);
                    ECF.A1O(c64zA0R, strValueOf);
                    c64zA0R.A0A("local_is_delete_in_progress", true);
                    graphQLConsistencyA00.publishWithFullConsistency(c64zA0R.getResult(C58462jc.class, -928367788));
                    C1E6.A0E(EDM.A00(g8a, 50), ECI.A0p(C1O9.A02(fbUserSession13), c99824lL, 1567251216773138L), C26G.A01);
                }
                dialogInterface.dismiss();
                EGJ.A0n(egj);
                if (view != null) {
                    ECF.A0M(egj.A1M).A04(new Runnable() { // from class: X.HAO
                        public static final String __redex_internal_original_name = "MontageViewerPageFragment$$ExternalSyntheticLambda27";

                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC165617oR.A1T(ECF.A10(egj.A1p), 2132027367);
                        }
                    });
                    return;
                }
                return;
            case 62:
                EGJ egj2 = (EGJ) this.A00;
                MontageCard montageCard2 = egj2.A0T;
                if (montageCard2 != null && montageCard2.A0G != null) {
                    FZG fzg = (FZG) egj2.A1Z.get();
                    FbUserSession fbUserSession14 = egj2.A0E;
                    Preconditions.checkNotNull(fbUserSession14);
                    String str8 = egj2.A0T.A0G;
                    C33829FwV c33829FwV = new C33829FwV(this);
                    if (str8 != null && fbUserSession14 != null) {
                        EZI ezi2 = new EZI(45);
                        ezi2.A0B("story_ids", C24750yX.A07(str8));
                        ezi2.A07("delete_cloned_cards", true);
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        graphQlQueryParamSetA0U.A01(ezi2, "input");
                        C1E6.A0E(ED8.A00(fzg, c33829FwV, 35), ECI.A0p(C1O9.A02(fbUserSession14), C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31101Eh4.class, "MontageArchiveDeletionMutation", null, "input", "fbandroid", 1804994690, 96, 794883354L, 794883354L, false, true)), 1567251216773138L), fzg.A03);
                    }
                }
                dialogInterface.dismiss();
                FhG fhG = egj2.A0c;
                if (fhG != null) {
                    fhG.A03();
                    return;
                }
                return;
            case 64:
            case 65:
            case 75:
            case 76:
            case 84:
            default:
                return;
            case 66:
                GBW gbw = (GBW) this.A00;
                C24750yX.A0F(dialogInterface);
                FbUserSession fbUserSession15 = gbw.A02;
                GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U2.A03("input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U2, new C84803wu(C31097Eh0.class, "NewFriendBumpNotificationSettingMutation", null, null, "fbandroid", 1214431447, 0, 2904971089L, 2904971089L, false, true));
                AbstractC93734aB.A1N(c99824lLA02, 1773484126856201L);
                C1E6.A0E(ED8.A00(gbw, fbUserSession15, 49), AbstractC22359AkK.A0t(fbUserSession15, c99824lLA02), gbw.A06);
                dialogInterface.dismiss();
                C82653sT.A02(gbw.A01, fbUserSession15, gbw.A05);
                return;
            case 67:
                GBW gbw2 = (GBW) this.A00;
                C24750yX.A0F(dialogInterface);
                dialogInterface.dismiss();
                C82653sT.A01(gbw2.A01, gbw2.A02, gbw2.A05);
                return;
            case 68:
                f2j = (F2j) this.A00;
                F2j.A04(f2j);
                return;
            case 69:
                f2j = (F2j) this.A00;
                C32795Fc2 c32795Fc2 = (C32795Fc2) f2j.A0F.get();
                Preconditions.checkNotNull(f2j.A00);
                AbstractC22359AkK.A1Q(C18P.A0V(c32795Fc2.A02), C1DM.A1i);
                F2j.A04(f2j);
                return;
            case 70:
                F2j f2j2 = (F2j) this.A00;
                C32795Fc2 c32795Fc22 = (C32795Fc2) f2j2.A0F.get();
                Preconditions.checkNotNull(f2j2.A00);
                AbstractC22359AkK.A1Q(C18P.A0V(c32795Fc22.A02), C1DM.A1i);
                return;
            case 71:
                F2m f2m = (F2m) this.A00;
                ECG.A1H((D8Q) f2m.A0r.get(), 39);
                HR1 hr1 = ((EVP) f2m).A00;
                if (hr1 != null) {
                    hr1.onFinish();
                    return;
                }
                return;
            case 72:
                ECG.A1H((D8Q) ((F2m) this.A00).A0r.get(), 38);
                return;
            case 73:
            case 74:
                ((C30607EVz) this.A00).A1Z(true);
                return;
            case 77:
                RemoveFromInboxThreadMenuItemImplementation removeFromInboxThreadMenuItemImplementation = (RemoveFromInboxThreadMenuItemImplementation) this.A00;
                ((SJ0) AbstractC29061Hl.A06(removeFromInboxThreadMenuItemImplementation.A01, 68617)).A00("PERSONAL_INBOX_THREAD_MENU", removeFromInboxThreadMenuItemImplementation.A02.A0i.A0x());
                return;
            case 78:
                AbstractC93754aD.A1J(dialogInterface);
                dialogInterface.dismiss();
                return;
            case 79:
                F32 f32 = (F32) this.A00;
                C8JM c8jm = (C8JM) C273418w.A0D(f32.A0R);
                String strA09 = AbstractC165627oS.A0j(f32.A0P).A09();
                String strA002 = AbstractC165597oP.A00(602);
                C8JM.A09(c8jm, strA002, strA09, "halo_drawer");
                AbstractC165627oS.A1P(C78343kV.A03, strA002, strA09);
                C8BY c8byA0v = AbstractC165627oS.A0v(f32.A07);
                ImmutableList immutableListAdH = ((C4FH) C273418w.A0D(f32.A0K)).AdH();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it = immutableListAdH.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    C8MC c8mc = (C8MC) next;
                    if (C8MF.A03(c8mc)) {
                        C273418w.A0G(f32.A0Q);
                        FbUserSession fbUserSession16 = f32.A01;
                        String str9 = c8mc.A03.A03;
                        C24750yX.A0C(str9);
                        if (GS8.A03(fbUserSession16, str9)) {
                            arrayListA0t.add(next);
                        }
                    }
                }
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                Iterator it2 = arrayListA0t.iterator();
                while (it2.hasNext()) {
                    arrayListA1R.add(((C8MC) it2.next()).A03.A03);
                }
                c8byA0v.A0a(arrayListA1R);
                ((C176318La) C273418w.A0D(f32.A0N)).A04();
                AbstractC165627oS.A0v(f32.A07).A0e(1, "meetup_kicked_all_participants");
                return;
            case 81:
                SearchClearAllHistoryDialogFragment searchClearAllHistoryDialogFragment = (SearchClearAllHistoryDialogFragment) this.A00;
                searchClearAllHistoryDialogFragment.A0z();
                C33889Fxe c33889Fxe = searchClearAllHistoryDialogFragment.A00;
                if (c33889Fxe != null) {
                    EVm eVm = c33889Fxe.A00;
                    EVm.A03(eVm, eVm.A03);
                    return;
                }
                return;
            case 82:
                EW4 ew4 = (EW4) this.A00;
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                    EW4.A06(ew4);
                    return;
                }
                return;
            case 83:
                ((InterfaceC36312HNn) this.A00).AGJ();
                return;
            case 86:
                F4G f4g = (F4G) this.A00;
                FbUserSession fbUserSession17 = f4g.A00;
                if (fbUserSession17 != null) {
                    FbUserSession fbUserSession18 = ((C34417GQj) C1C7.A02(null, fbUserSession17, 99643)).A00;
                    C62112rg c62112rgA0A3 = C18O.A0A(AbstractC187008qz.A00(), "msgr_odml_scam_safety_check_client_events");
                    if (c62112rgA0A3.isSampled()) {
                        c62112rgA0A3.A5q(FOA.TURN_OFF_CLICK, TraceFieldType.AdhocEventName);
                        c62112rgA0A3.A5q(C2KN.A0L, "trigger");
                        AbstractC34393GLu.A02(FOB.TURN_OFF_SCAM_DETECTION_DIALOG, c62112rgA0A3, fbUserSession18);
                        ECJ.A0z(c62112rgA0A3);
                    }
                    F4G.A01(f4g, false);
                    return;
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            case 87:
                FbUserSession fbUserSession19 = ((F4G) this.A00).A00;
                if (fbUserSession19 != null) {
                    FbUserSession fbUserSession20 = ((C34417GQj) C1C7.A02(null, fbUserSession19, 99643)).A00;
                    C62112rg c62112rgA0A4 = C18O.A0A(AbstractC187008qz.A00(), "msgr_odml_scam_safety_check_client_events");
                    if (c62112rgA0A4.isSampled()) {
                        c62112rgA0A4.A5q(FOA.DISMISS, TraceFieldType.AdhocEventName);
                        c62112rgA0A4.A5q(C2KN.A0L, "trigger");
                        AbstractC34393GLu.A02(FOB.TURN_OFF_SCAM_DETECTION_DIALOG, c62112rgA0A4, fbUserSession20);
                        ECJ.A0z(c62112rgA0A4);
                        return;
                    }
                    return;
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            case 88:
                componentActivity = (FbFragmentActivity) this.A00;
                componentActivity.finish();
                return;
            case 89:
                GJ8 gj8 = (GJ8) this.A00;
                int i2 = gj8.A00;
                if (i2 >= 0 && i2 < GJ8.A08) {
                    C33987FzQ c33987FzQ = gj8.A06;
                    if (c33987FzQ != null) {
                        EnumC32452FKu enumC32452FKu = ((C35510GtZ) gj8.A07.get(i2)).A00;
                        C24750yX.A0G(enumC32452FKu, 0);
                        MuteNotificationsDialogFragment muteNotificationsDialogFragment = c33987FzQ.A00;
                        ThreadKey threadKey7 = muteNotificationsDialogFragment.A03;
                        if (threadKey7 == null) {
                            str = "threadKey";
                        } else {
                            FL9 fl9 = muteNotificationsDialogFragment.A04;
                            if (fl9 == null) {
                                str = "muteEntryPoint";
                            } else {
                                String str10 = muteNotificationsDialogFragment.A0B;
                                if (str10 == null) {
                                    str = "requestId";
                                } else {
                                    String str11 = muteNotificationsDialogFragment.A0A;
                                    String str12 = muteNotificationsDialogFragment.A08;
                                    String str13 = muteNotificationsDialogFragment.A09;
                                    MigColorScheme migColorScheme = muteNotificationsDialogFragment.A07;
                                    EnumC28011By enumC28011By = muteNotificationsDialogFragment.A02;
                                    MuteNotificationsDialogFragment muteNotificationsDialogFragment2 = new MuteNotificationsDialogFragment();
                                    Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey7);
                                    bundleA0A.putSerializable("mute_type", enumC32452FKu);
                                    bundleA0A.putSerializable("mute_entry_point", fl9);
                                    bundleA0A.putBoolean("is_mute_type_chooser_flow", true);
                                    bundleA0A.putString(TraceFieldType.RequestID, str10);
                                    bundleA0A.putString("message", str11);
                                    bundleA0A.putString("community_id", str12);
                                    bundleA0A.putString("group_id", str13);
                                    bundleA0A.putParcelable("color_scheme", migColorScheme);
                                    bundleA0A.putSerializable("folder_name", enumC28011By);
                                    muteNotificationsDialogFragment2.setArguments(bundleA0A);
                                    muteNotificationsDialogFragment2.A0x(muteNotificationsDialogFragment.getParentFragmentManager(), muteNotificationsDialogFragment.mTag);
                                    muteNotificationsDialogFragment.A0z();
                                }
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    dialogInterface.dismiss();
                    return;
                }
                dialogInterface.cancel();
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                ECG.A1S(((C38950Icu) this.A00).A04, false);
                return;
        }
    }
}
