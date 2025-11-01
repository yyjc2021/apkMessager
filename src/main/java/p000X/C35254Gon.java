package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.widget.PopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.bottomsheet.ProfileBottomSheetFragment;
import com.facebook.messaging.profile.common.ProfileBottomSheetFragmentParams;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.messaging.util.launchtimeline.LaunchTimelineHelper$ProfileParam;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.base.Preconditions;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* renamed from: X.Gon */
/* loaded from: classes7.dex */
public final class C35254Gon implements EBN {

    /* renamed from: $t */
    public final int f1900$t;
    public final Object A00;

    public C35254Gon(Object obj, int i) {
        this.f1900$t = i;
        this.A00 = obj;
    }

    @Override // p000X.EBN
    public void Bs0(C4H4 c4h4) throws NumberFormatException {
        User userA00;
        ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams;
        EnumC28011By enumC28011By;
        switch (this.f1900$t) {
            case 2:
                EVt eVt = (EVt) this.A00;
                C34225GDi c34225GDiA01 = GPY.A01(eVt);
                c34225GDiA01.A02 = "block_user_dialog_open";
                C34225GDi.A00(eVt, c34225GDiA01);
                EVt.A05(eVt, "block_user_dialog");
                C34424GQq c34424GQq = (C34424GQq) AbstractC272018e.A07(eVt.A01, 99573);
                if (eVt.A06 == null) {
                    ProfileFragmentParams profileFragmentParamsA01 = EVt.A01(eVt);
                    Preconditions.checkNotNull(profileFragmentParamsA01, "profileFragmentParams should never be null");
                    if (profileFragmentParamsA01.A00 == EnumC28011By.A0F) {
                        User userA02 = EVt.A02(eVt);
                        FNA fna = FNA.A0R;
                        EnumC32520FNw enumC32520FNw = EnumC32520FNw.CMSG;
                        C0X0 c0x0 = eVt.requireParentFragment().mFragmentManager;
                        c0x0.getClass();
                        FbUserSession fbUserSession = eVt.A04;
                        Preconditions.checkNotNull(fbUserSession);
                        c34424GQq.A03(c0x0, enumC32520FNw, fbUserSession, null, fna, c4h4, userA02);
                        return;
                    }
                }
                FbUserSession fbUserSession2 = eVt.A04;
                Preconditions.checkNotNull(fbUserSession2);
                User userA022 = EVt.A02(eVt);
                FNA fna2 = FNA.A0R;
                C0X0 c0x02 = eVt.requireParentFragment().mFragmentManager;
                c0x02.getClass();
                c34424GQq.A05(c0x02, fbUserSession2, eVt.A06, fna2, null, null, null, null, c4h4, userA022, false);
                return;
            case 3:
                ProfileBottomSheetFragment profileBottomSheetFragment = (ProfileBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C34424GQq c34424GQq2 = (C34424GQq) AbstractC165617oR.A0l(profileBottomSheetFragment, 99573);
                if (profileBottomSheetFragment.A01 != null || (profileBottomSheetFragmentParams = profileBottomSheetFragment.A02) == null || (enumC28011By = profileBottomSheetFragmentParams.A01) == null || enumC28011By != EnumC28011By.A0F) {
                    FbUserSession fbUserSession3 = profileBottomSheetFragment.fbUserSession;
                    ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams2 = profileBottomSheetFragment.A02;
                    if (profileBottomSheetFragmentParams2 == null || (userA00 = profileBottomSheetFragmentParams2.A00()) == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c34424GQq2.A05(profileBottomSheetFragment.getParentFragmentManager(), fbUserSession3, profileBottomSheetFragment.A01, FNA.A0R, null, null, null, null, c4h4, userA00, false);
                } else {
                    User userA002 = profileBottomSheetFragmentParams.A00();
                    if (userA002 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c34424GQq2.A03(profileBottomSheetFragment.getParentFragmentManager(), EnumC32520FNw.CMSG, profileBottomSheetFragment.fbUserSession, null, FNA.A0R, c4h4, userA002);
                }
                profileBottomSheetFragment.A0z();
                return;
            default:
                return;
        }
    }

    @Override // p000X.EBN
    public void Bve(String str) {
        if (2 - this.f1900$t == 0) {
            EVt eVt = (EVt) this.A00;
            String str2 = EVt.A02(eVt).A17;
            FbUserSession fbUserSession = eVt.A04;
            Preconditions.checkNotNull(fbUserSession);
            String str3 = ((FbUserSessionImpl) fbUserSession).A02;
            eVt.A0I.get();
            Context context = eVt.A01;
            String str4 = EVt.A02(eVt).A17;
            ProfileFragmentParams profileFragmentParamsA01 = EVt.A01(eVt);
            Preconditions.checkNotNull(profileFragmentParamsA01, "profileFragmentParams should never be null");
            C34225GDi c34225GDiA00 = GPY.A00(context, profileFragmentParamsA01.A01(), "profile_in_messenger_link_click", str4);
            c34225GDiA00.A02 = "link_to_about";
            c34225GDiA00.A03 = str;
            C34225GDi.A00(eVt, c34225GDiA00);
            G8N g8n = eVt.A09;
            Preconditions.checkNotNull(g8n);
            FbUserSession fbUserSession2 = eVt.A04;
            Preconditions.checkNotNull(fbUserSession2);
            g8n.A01(eVt.A01, fbUserSession2, str2, str3, AbstractC29281Ij.A06("_", AbstractC22351AkC.A00(620), str3, str2));
            EVt.A05(eVt, "exit_to_fb4a");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x01f8 A[PHI: r17
      0x01f8: PHI (r17v1 java.lang.String) = (r17v0 java.lang.String), (r17v3 java.lang.String) binds: [B:136:0x01f4, B:116:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.EBN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bvf(ParcelableSecondaryData parcelableSecondaryData, String str, String str2) throws NumberFormatException {
        ThreadKey threadKey;
        String strValueOf;
        String str3;
        User userA00;
        switch (this.f1900$t) {
            case 2:
                EVt eVt = (EVt) this.A00;
                FbUserSession fbUserSession = eVt.A04;
                Preconditions.checkNotNull(fbUserSession);
                String str4 = ((FbUserSessionImpl) fbUserSession).A00;
                if (EVt.A02(eVt).A2E) {
                    return;
                }
                C0M4 c0m4 = eVt.A0I;
                GPY gpy = (GPY) c0m4.get();
                FbUserSession fbUserSession2 = eVt.A04;
                Preconditions.checkNotNull(fbUserSession2);
                Context context = eVt.A01;
                String str5 = EVt.A02(eVt).A17;
                ProfileFragmentParams profileFragmentParamsA01 = EVt.A01(eVt);
                Preconditions.checkNotNull(profileFragmentParamsA01, "profileFragmentParams should never be null");
                EnumC28011By enumC28011By = profileFragmentParamsA01.A00;
                ThreadSummary threadSummary = eVt.A06;
                String string = threadSummary != null ? Long.toString(threadSummary.A0i.A04) : null;
                ProfileFragmentParams profileFragmentParamsA012 = EVt.A01(eVt);
                Preconditions.checkNotNull(profileFragmentParamsA012, "profileFragmentParams should never be null");
                ContextualProfileLoggingData contextualProfileLoggingDataA01 = profileFragmentParamsA012.A01();
                boolean zA0Q = C24750yX.A0Q(0, fbUserSession2, context);
                AbstractC22360AkL.A1O(str5, str2);
                C24750yX.A0G(contextualProfileLoggingDataA01, 9);
                boolean z = true;
                boolean z2 = enumC28011By != null && (enumC28011By == EnumC28011By.A0F || enumC28011By == EnumC28011By.A0E);
                if (!str2.equals("mini_profile_picture") && !str2.equals("view_profile_button")) {
                    z = false;
                }
                if (z2 && z) {
                    C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                    if ((parcelableSecondaryData != null ? ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null) : null) != null) {
                        Parcelable parcelableA01 = ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                        if (parcelableA01 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        strValueOf = String.valueOf(((CommunityExtraData) parcelableA01).A00);
                    } else {
                        strValueOf = null;
                        if (parcelableSecondaryData == null) {
                            str3 = null;
                            c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, null, string, str5, "view_fb_profile_button", AbstractC22351AkC.A00(80), "render_fb_profile", str3, null, null));
                        }
                    }
                    if (ParcelableSecondaryData.A01(parcelableSecondaryData, AdminActionsLoggingExtras.class, null) != null) {
                        Parcelable parcelableA012 = ParcelableSecondaryData.A01(parcelableSecondaryData, AdminActionsLoggingExtras.class, null);
                        if (parcelableA012 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        str3 = ((AdminActionsLoggingExtras) parcelableA012).A01;
                    }
                    c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, null, string, str5, "view_fb_profile_button", AbstractC22351AkC.A00(80), "render_fb_profile", str3, null, null));
                }
                if (C2TH.A08(threadSummary)) {
                    C272118f.A01(100340);
                    C30185ECc.A0A(fbUserSession2, Long.valueOf((threadSummary == null || (threadKey = threadSummary.A0i) == null) ? 0L : threadKey.A04), null, AbstractC22360AkL.A0u(Long.parseLong(str5)), ECL.A0D(ECI.A1a(gpy.A00, threadSummary)), 69, 2, 36, 14, zA0Q ? 1 : 0);
                }
                GQA gqa = (GQA) C273418w.A0D(gpy.A01);
                long j = Long.parseLong(str4);
                String strA01 = A22.A01.A01(C0RG.A00);
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                GQA.A01(gqa, null, jSONObjectA15, new String[]{"com.facebook.katana", "com.facebook.lite"});
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(gqa.A01), C18M.A00(1953));
                if (c62112rgA0A.isSampled()) {
                    ECJ.A11(c62112rgA0A, Long.valueOf(j), jSONObjectA15, strA01, "messenger_launch_timeline");
                    GLz.A00(gqa.A00, c62112rgA0A);
                    c62112rgA0A.A0E("is_app_enabled_in_oxygen");
                    c62112rgA0A.Beo();
                }
                c0m4.get();
                Context context2 = eVt.A01;
                String str6 = EVt.A02(eVt).A17;
                ProfileFragmentParams profileFragmentParamsA013 = EVt.A01(eVt);
                Preconditions.checkNotNull(profileFragmentParamsA013, "profileFragmentParams should never be null");
                C34225GDi c34225GDiA00 = GPY.A00(context2, profileFragmentParamsA013.A01(), "profile_in_messenger_link_click", str6);
                c34225GDiA00.A02 = "link_to_profile";
                c34225GDiA00.A03 = str2;
                C34225GDi.A00(eVt, c34225GDiA00);
                C34410GQa c34410GQa = eVt.A0B;
                Preconditions.checkNotNull(c34410GQa);
                Preconditions.checkNotNull(eVt.A04);
                c34410GQa.A09.A0A(eVt.mFragmentManager, LaunchTimelineHelper$ProfileParam.A00(null, new ContextualProfileLoggingData(null, RegularImmutableMap.A03, "", "", false), str, ""), C18M.A00(37));
                EVt.A05(eVt, "exit_to_fb4a");
                return;
            case 3:
                ProfileBottomSheetFragment profileBottomSheetFragment = (ProfileBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams = profileBottomSheetFragment.A02;
                if (profileBottomSheetFragmentParams == null || (userA00 = profileBottomSheetFragmentParams.A00()) == null) {
                    throw AnonymousClass001.A0O();
                }
                if (userA00.A2E) {
                    return;
                }
                ((C34410GQa) AbstractC22356AkH.A0l(profileBottomSheetFragment, 100121)).A03(profileBottomSheetFragment.mFragmentManager, profileBottomSheetFragment.fbUserSession, userA00);
                profileBottomSheetFragment.A0z();
                ((C34218GDb) C273418w.A0D(profileBottomSheetFragment.A06)).A01(profileBottomSheetFragment.fbUserSession, "VIEW_PROFILE_ON_FACEBOOK");
                return;
            default:
                return;
        }
    }

    @Override // p000X.EBN
    public void C13(String str) {
        switch (this.f1900$t) {
            case 0:
                C30603EVs c30603EVs = (C30603EVs) this.A00;
                PopupWindow.OnDismissListener onDismissListener = c30603EVs.A00;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss();
                }
                C34076G3n c34076G3n = c30603EVs.A03;
                if (c34076G3n != null) {
                    c34076G3n.A00.onDismiss();
                    break;
                }
                break;
            case 1:
            default:
                ((C09Z) this.A00).A0z();
                break;
            case 2:
                EVt.A05((EVt) this.A00, str);
                break;
        }
    }

    @Override // p000X.EBN
    public void C1F(ThreadKey threadKey, String str) {
        SettableFuture settableFutureA00;
        EJ7 ej7;
        Object objA0D;
        switch (this.f1900$t) {
            case 2:
                EVt eVt = (EVt) this.A00;
                Fh9 fh9 = (Fh9) eVt.A0J.get();
                FbUserSession fbUserSession = eVt.A04;
                Preconditions.checkNotNull(fbUserSession);
                ThreadSummary threadSummary = eVt.A06;
                ProfileFragmentParams profileFragmentParamsA01 = EVt.A01(eVt);
                settableFutureA00 = fh9.A00(eVt.A01, fbUserSession, threadSummary, profileFragmentParamsA01 == null ? null : profileFragmentParamsA01.A00());
                ej7 = new EJ7(eVt, threadKey, str, 4);
                objA0D = eVt.A0H.get();
                break;
            case 3:
                ProfileBottomSheetFragment profileBottomSheetFragment = (ProfileBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                ((C34218GDb) C273418w.A0D(profileBottomSheetFragment.A06)).A01(profileBottomSheetFragment.fbUserSession, "MESSAGE");
                Fh9 fh92 = (Fh9) C273418w.A0D(profileBottomSheetFragment.A08);
                FbUserSession fbUserSession2 = profileBottomSheetFragment.fbUserSession;
                ThreadSummary threadSummary2 = profileBottomSheetFragment.A01;
                ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams = profileBottomSheetFragment.A02;
                settableFutureA00 = fh92.A00(profileBottomSheetFragment.requireContext(), fbUserSession2, threadSummary2, profileBottomSheetFragmentParams != null ? profileBottomSheetFragmentParams.A00() : null);
                ej7 = new EJ7(threadKey, profileBottomSheetFragment, str, 5);
                objA0D = C273418w.A0D(profileBottomSheetFragment.A07);
                break;
            default:
                return;
        }
        C1E6.A0E(ej7, settableFutureA00, (Executor) objA0D);
    }
}
