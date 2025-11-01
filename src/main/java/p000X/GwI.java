package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.URLUtil;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.integrity.frx.model.CustomButton;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.messengerprefs.OrcaNotificationPreferenceActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseAttachmentModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.facebook.messaging.rtc.links.api.VideoChatLinkRingableParticipant;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class GwI implements S2B {

    /* renamed from: $t */
    public final int f1945$t;
    public final Object A00;
    public final Object A01;

    public GwI(Object obj, Object obj2, int i) {
        this.f1945$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:241:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02d5  */
    @Override // p000X.S2B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        String str;
        ImmutableList immutableListM410of;
        String str2;
        String str3;
        C40852JVe c40852JVe;
        Integer num;
        SavedReplyItem savedReplyItem;
        switch (this.f1945$t) {
            case 0:
                AdditionalAction additionalAction = (AdditionalAction) this.A00;
                C33789Fvk c33789Fvk = (C33789Fvk) this.A01;
                if (additionalAction.A09) {
                    c33789Fvk.A00.A09(additionalAction);
                    return;
                }
                return;
            case 1:
                C34445GSt c34445GSt = (C34445GSt) this.A01;
                String strA0Z = ((CustomButton) this.A00).A01;
                C24750yX.A0C(strA0Z);
                FeedbackReportFragment feedbackReportFragment = c34445GSt.A0E;
                if (feedbackReportFragment == null) {
                    throw AnonymousClass001.A0O();
                }
                if (URLUtil.isHttpUrl(strA0Z) || URLUtil.isHttpsUrl(strA0Z)) {
                    strA0Z = AbstractC10760Rg.A0Z(C33651cP.A0E, strA0Z);
                }
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(strA0Z);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                feedbackReportFragment.A1S();
                if (uriA04 != null) {
                    AbstractC10200Or.A09(feedbackReportFragment.getContext(), AbstractC93734aB.A0D(uriA04));
                    return;
                }
                return;
            case 2:
                GQK gqk = (GQK) this.A00;
                FeedbackReportFragment feedbackReportFragment2 = gqk.A07;
                if (feedbackReportFragment2 == null) {
                    throw AnonymousClass001.A0O();
                }
                gqk.A06.A03("victim_search_started");
                feedbackReportFragment2.A1f(null, false);
                return;
            case 3:
                F4K f4k = (F4K) this.A01;
                GE2 ge2 = f4k.A01;
                if (ge2 == null) {
                    str = "faqLogger";
                } else {
                    String str4 = f4k.A06;
                    if (str4 != null) {
                        FbUserSession fbUserSession = ge2.A00;
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1652));
                        if (c62112rgA0A.isSampled()) {
                            C62112rg.A06(c62112rgA0A, "business_inbox_faq");
                            C30535ERo c30535ERo = new C30535ERo();
                            c30535ERo.A07("entrypoint", GE2.A00(str4));
                            C62112rg.A03(c30535ERo, c62112rgA0A, fbUserSession);
                        }
                        C179398by c179398by = f4k.A03;
                        str = "faqDetailsStorageHandler";
                        if (c179398by != null) {
                            AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = c179398by.A00().A00;
                            if (automatedResponseCustomQuestionListModel == null || (immutableListM410of = automatedResponseCustomQuestionListModel.A00) == null) {
                                immutableListM410of = ImmutableList.m410of();
                            }
                            C179398by c179398by2 = f4k.A03;
                            if (c179398by2 != null) {
                                if (C24750yX.areEqual(((C32987Fgk) AbstractC29061Hl.A06(c179398by2.A00, 100674)).A06, "success")) {
                                    String str5 = f4k.A07;
                                    str = "mode";
                                    if (str5 != null) {
                                        if (str5.equals("edit")) {
                                            C24750yX.A0F(immutableListM410of);
                                            AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel = f4k.A02;
                                            if (automatedResponseCustomQuestionModel != null) {
                                                str3 = F4K.A04(f4k, automatedResponseCustomQuestionModel, immutableListM410of) ? "Disable update FAQ list since fetching faq details status is not success" : "Disable update FAQ list since editing faq is no valid";
                                                str2 = f4k.A04;
                                                if (str2 != null) {
                                                    str = "editingQuestion";
                                                } else {
                                                    String str6 = f4k.A05;
                                                    if (str6 == null) {
                                                        str = "editingResponse";
                                                    } else {
                                                        boolean z = f4k.A08;
                                                        AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel2 = f4k.A02;
                                                        if (automatedResponseCustomQuestionModel2 != null) {
                                                            ImmutableList.m410of();
                                                            AutomatedResponseAttachmentModel automatedResponseAttachmentModel = automatedResponseCustomQuestionModel2.A01;
                                                            ImmutableList immutableList = automatedResponseCustomQuestionModel2.A02;
                                                            C2N6.A07(immutableList, "buttons");
                                                            AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel3 = new AutomatedResponseCustomQuestionModel(automatedResponseAttachmentModel, immutableList, str2, str6, automatedResponseCustomQuestionModel2.A00, z);
                                                            C24750yX.A0F(immutableListM410of);
                                                            String str7 = f4k.A07;
                                                            if (str7 != null) {
                                                                F4K.A02(f4k, f4k.A0F, automatedResponseCustomQuestionModel3, immutableListM410of, str7);
                                                                return;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            C24750yX.A0O("editingFAQModel");
                                        } else {
                                            str2 = f4k.A04;
                                            if (str2 != null) {
                                            }
                                        }
                                    }
                                }
                                F4K.A03(f4k, str3);
                                return;
                            }
                        }
                        throw C0RU.createAndThrow();
                    }
                    str = "entryPoint";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 4:
                G5I g5i = (G5I) this.A00;
                C34419GQl c34419GQl = (C34419GQl) g5i.A03.get();
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                c34419GQl.A00 = "bottom_sheet_nav";
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_save_reply_creation_bottom_sheet_nav_bar_button_click");
                if (c62112rgA0A2.isSampled()) {
                    C62112rg.A06(c62112rgA0A2, "business__inbox__saved__replies");
                    C34419GQl.A01(new C30546ERz(), c62112rgA0A2, fbUserSession2);
                }
                g5i.A02.get();
                if (!GFJ.A00(fbUserSession2)) {
                    c40852JVe = g5i.A05;
                    num = C0RG.A01;
                    savedReplyItem = null;
                    break;
                } else {
                    g5i.A01.get();
                    C34389GLm.A00(view.getContext(), fbUserSession2, "bottom_sheet_nav");
                    return;
                }
            case 5:
                C34406GPw c34406GPw = (C34406GPw) this.A00;
                c34406GPw.A05.get();
                FbUserSession fbUserSession3 = c34406GPw.A02;
                C24750yX.A0G(fbUserSession3, 0);
                if (!C18P.A1O() || !C18N.A1X(C1CO.A08(), 36315245568665174L)) {
                    ((C27506CwL) c34406GPw.A08.get()).A00();
                    c40852JVe = c34406GPw.A0C;
                    num = C0RG.A0C;
                    savedReplyItem = (SavedReplyItem) this.A01;
                    break;
                } else {
                    c34406GPw.A04.get();
                    C34389GLm.A01(view.getContext(), fbUserSession3, String.valueOf(((SavedReplyItem) this.A01).A00), null, null);
                    return;
                }
            case 6:
                C273418w c273418w = (C273418w) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C273418w.A0G(c273418w);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A01;
                C62112rg c62112rgA0A3 = C18O.A0A(ECK.A0F(baseMigBottomSheetDialogFragment.fbUserSession), C18M.A00(99));
                if (c62112rgA0A3.isSampled()) {
                    AbstractC22352AkD.A1D(c62112rgA0A3, "new_friend_bump_education_sheet_ok_button_click");
                    c62112rgA0A3.Beo();
                }
                baseMigBottomSheetDialogFragment.A0z();
                C18O.A0M().A0B(baseMigBottomSheetDialogFragment.getContext(), C18N.A0E(baseMigBottomSheetDialogFragment.getContext(), OrcaNotificationPreferenceActivity.class));
                return;
            case 7:
                ListenableFuture listenableFutureDFK = ((HR4) this.A00).DFK();
                LobbyRootView lobbyRootView = (LobbyRootView) this.A01;
                EDM.A02(listenableFutureDFK, lobbyRootView, C273418w.A0E(lobbyRootView.A0P), 62);
                C8JM.A06(LobbyRootView.A01(lobbyRootView), "rooms_lobby_toggle_audio");
                return;
            case 8:
                ((HQB) this.A00).Cd7(ECF.A1H(((VideoChatLinkRingableParticipant) this.A01).A00));
                return;
            case 9:
                GBA gba = (GBA) this.A01;
                ((G8R) C273418w.A0D(gba.A01)).A00(gba.A00, (AbstractC34804Gfb) this.A00, C0RG.A01);
                return;
            case 10:
                C33890Fxf c33890Fxf = ((C35347GqU) this.A00).A0B;
                if (c33890Fxf != null) {
                    EVm.A03(c33890Fxf.A00, AbstractC93734aB.A0y(this.A01));
                    return;
                }
                return;
            case 11:
                ((HR3) this.A00).AEF((ThreadKey) this.A01);
                return;
            case 12:
                G4D g4d = (G4D) C272118f.A01(99797);
                g4d.A02++;
                C273418w.A0C(g4d.A04).markerPoint(908402127, g4d.A00, "undo_click");
                ((HR3) this.A00).DGU((ThreadKey) this.A01);
                return;
            case 13:
                AbstractC272018e.A05(99845);
                Context context = (Context) this.A00;
                FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                GBJ gbj = new GBJ(fbUserSession4, context);
                GRK grk = (GRK) AbstractC272018e.A05(99841);
                AbstractC272018e.A05(67970);
                EnumC183418kA enumC183418kAA00 = new C183408k9(fbUserSession4).A00();
                if (enumC183418kAA00 != null) {
                    C62112rg c62112rgA0A4 = C18O.A0A(AbstractC187008qz.A01(), "mwb_ef_fwd_limit_disabled_send_clicked");
                    int iA00 = GRK.A00(enumC183418kAA00);
                    if (c62112rgA0A4.isSampled()) {
                        GRK.A02(c62112rgA0A4, grk);
                        C62112rg.A07(c62112rgA0A4, "violation_type", iA00);
                        c62112rgA0A4.Beo();
                    }
                }
                gbj.A00(context);
                return;
            default:
                C24750yX.A0G(view, 0);
                ((C6Y4) this.A01).A00();
                ((C27334Css) this.A00).A01.onClick(view);
                return;
        }
        c40852JVe.A00(savedReplyItem, num);
    }

    public GwI(C30246EEu c30246EEu, C35347GqU c35347GqU) {
        this.f1945$t = 10;
        this.A00 = c35347GqU;
        this.A01 = c30246EEu;
    }
}
