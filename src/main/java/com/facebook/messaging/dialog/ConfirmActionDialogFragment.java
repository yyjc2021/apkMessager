package com.facebook.messaging.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.authapplock.setting.SendToSettingsDialogFragment;
import com.facebook.messaging.bubbles.dialogs.NotificationPermissionAlertDialog;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUnsendMessageUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.categorydeletion.DeleteCategoryDialogFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.deletemessage.p040ui.DeleteMessagesDialogFragment;
import com.facebook.messaging.deletemessage.p040ui.UnsendMessageDialogFragment;
import com.facebook.messaging.messengerprefs.OrcaNotificationPreferenceActivity;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.messaging.service.model.DeleteMessagesParams;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptofiles.tabcontent.DownloadFileDialogFragment;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.core.markreadmenuitem.ConfirmReadDialog;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.threadview.DownloadAttachmentDialogFragment;
import com.facebook.payments.dialog.PaymentsConfirmDialogFragment;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import p000X.AbstractC10200Or;
import p000X.AbstractC18130li;
import p000X.AbstractC29281Ij;
import p000X.AbstractC48312Ay;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C03H;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C113325Ti;
import p000X.C117575fp;
import p000X.C1289065j;
import p000X.C135276Vx;
import p000X.C181048fV;
import p000X.C181058fW;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1D3;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C32878Fds;
import p000X.C32939FfX;
import p000X.C33836Fwe;
import p000X.C35161Glb;
import p000X.C35682Gyf;
import p000X.C52712Wn;
import p000X.C52742Wq;
import p000X.C79Y;
import p000X.CHG;
import p000X.ECF;
import p000X.ECH;
import p000X.EnumC113315Th;
import p000X.EnumC113335Tj;
import p000X.EnumC22730Aqb;
import p000X.G4E;
import p000X.GUS;
import p000X.HNI;
import p000X.HQK;
import p000X.HRJ;
import p000X.InterfaceC36376HQb;
import p000X.InterfaceExecutorC879147r;
import p000X.LL8;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class ConfirmActionDialogFragment extends AbstractC48312Ay {
    public ConfirmActionParams A00;

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Preconditions.checkNotNull(this.A00);
        ConfirmActionParams confirmActionParams = this.A00;
        String str = confirmActionParams.A06;
        String str2 = confirmActionParams.A03;
        String str3 = confirmActionParams.A05;
        String str4 = confirmActionParams.A04;
        String str5 = confirmActionParams.A02;
        boolean z = confirmActionParams.A07;
        C23061AwO c23061AwOA04 = ECH.A0U().A04(getContext());
        if (AbstractC29281Ij.A0A(str2)) {
            c23061AwOA04.A0J(str);
        } else {
            c23061AwOA04.A0P(str);
            c23061AwOA04.A0J(str2);
        }
        GUS.A01(c23061AwOA04, str3, this, 21);
        if (str4 != null) {
            c23061AwOA04.A0F(GUS.A00(this, 22), str4);
        }
        GUS gusA00 = GUS.A00(this, 23);
        if (str5 != null) {
            c23061AwOA04.A0E(gusA00, str5);
        } else if (!z) {
            c23061AwOA04.A07(gusA00);
        }
        return c23061AwOA04.A0L();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A1R() {
        UserFlowLogger userFlowLoggerA0O;
        long j;
        DeleteMessagesDialogFragment deleteMessagesDialogFragment;
        DeleteMessagesDialogFragment deleteMessagesDialogFragment2;
        HRJ hrjA0J;
        int i;
        if (this instanceof PaymentsConfirmDialogFragment) {
            PaymentsConfirmDialogFragment paymentsConfirmDialogFragment = (PaymentsConfirmDialogFragment) this;
            paymentsConfirmDialogFragment.A0z();
            HQK hqk = paymentsConfirmDialogFragment.A00;
            if (hqk != null) {
                hqk.BtE();
                return;
            }
            return;
        }
        if (this instanceof DeleteThreadDialogFragment) {
            DeleteThreadDialogFragment deleteThreadDialogFragment = (DeleteThreadDialogFragment) this;
            C0X0 c0x0 = deleteThreadDialogFragment.mFragmentManager;
            C32939FfX c32939FfX = deleteThreadDialogFragment.A07;
            if (c32939FfX != null) {
                FbUserSession fbUserSession = deleteThreadDialogFragment.A00;
                String str = "fbUserSession";
                if (fbUserSession != null) {
                    if (!c32939FfX.A00(fbUserSession) || c0x0 == null) {
                        HNI hni = deleteThreadDialogFragment.A06;
                        if (hni == null) {
                            InterfaceC36376HQb interfaceC36376HQb = deleteThreadDialogFragment.A05;
                            deleteMessagesDialogFragment2 = deleteThreadDialogFragment;
                            if (interfaceC36376HQb != null) {
                                interfaceC36376HQb.Bzi();
                                deleteMessagesDialogFragment2 = deleteThreadDialogFragment;
                            }
                        } else {
                            if (deleteThreadDialogFragment.A02 != null) {
                                hni.CH7();
                                return;
                            }
                            str = "dialogBasedProgressIndicator";
                        }
                    } else {
                        C32939FfX c32939FfX2 = deleteThreadDialogFragment.A07;
                        if (c32939FfX2 != null) {
                            FbUserSession fbUserSession2 = deleteThreadDialogFragment.A00;
                            if (fbUserSession2 != null) {
                                C33836Fwe c33836Fwe = new C33836Fwe(deleteThreadDialogFragment);
                                String str2 = ((FbUserSessionImpl) fbUserSession2).A00;
                                ImmutableList immutableList = c32939FfX2.A06;
                                if (immutableList.size() == 1) {
                                    ThreadKey threadKey = (ThreadKey) immutableList.get(0);
                                    ThreadSummary threadSummaryA0p = ECF.A0p(threadKey, C1C7.A02(null, fbUserSession2, 16671));
                                    if (threadSummaryA0p != null) {
                                        MarketplaceThreadData marketplaceThreadData = threadSummaryA0p.A0l;
                                        if (marketplaceThreadData != null) {
                                            MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData.A01;
                                            String str3 = marketplaceThreadUserData != null ? marketplaceThreadUserData.A08 : null;
                                            MarketplaceThreadUserData marketplaceThreadUserData2 = marketplaceThreadData.A00;
                                            String str4 = marketplaceThreadUserData2 != null ? marketplaceThreadUserData2.A08 : null;
                                            if (str3 == null || !str2.equalsIgnoreCase(str3)) {
                                                if (str4 != null && str2.equalsIgnoreCase(str4) && str3 != null) {
                                                    HRJ hrjA0J2 = ECH.A0J(c32939FfX2.A02);
                                                    EnumC113335Tj enumC113335Tj = EnumC113335Tj.A0Y;
                                                    EnumC113315Th enumC113315Th = EnumC113315Th.A07;
                                                    C24750yX.A0F(threadKey);
                                                    C24750yX.A0G(threadKey, 4);
                                                    C135276Vx.A04(c0x0, fbUserSession2, enumC113335Tj, (C135276Vx) hrjA0J2, threadKey, threadSummaryA0p, enumC113315Th, C0RG.A00, str3);
                                                    hrjA0J = ECH.A0J(c32939FfX2.A02);
                                                    i = 6;
                                                    hrjA0J.A5R(new C35161Glb(c33836Fwe, i));
                                                    return;
                                                }
                                            } else if (str4 != null) {
                                                HRJ hrjA0J3 = ECH.A0J(c32939FfX2.A02);
                                                EnumC113335Tj enumC113335Tj2 = EnumC113335Tj.A0O;
                                                EnumC113315Th enumC113315Th2 = EnumC113315Th.A07;
                                                C24750yX.A0F(threadKey);
                                                C24750yX.A0G(threadKey, 4);
                                                C135276Vx.A04(c0x0, fbUserSession2, enumC113335Tj2, (C135276Vx) hrjA0J3, threadKey, threadSummaryA0p, enumC113315Th2, C0RG.A00, str4);
                                                hrjA0J = ECH.A0J(c32939FfX2.A02);
                                                i = 5;
                                                hrjA0J.A5R(new C35161Glb(c33836Fwe, i));
                                                return;
                                            }
                                        } else {
                                            EnumC113335Tj enumC113335TjA00 = ((C113325Ti) C273418w.A0D(c32939FfX2.A03)).A00(fbUserSession2, threadSummaryA0p, C0RG.A00);
                                            if (enumC113335TjA00 != null) {
                                                ECH.A0J(c32939FfX2.A02).DA0(c0x0, fbUserSession2, enumC113335TjA00, threadSummaryA0p, EnumC113315Th.A07);
                                                hrjA0J = ECH.A0J(c32939FfX2.A02);
                                                i = 7;
                                                hrjA0J.A5R(new C35161Glb(c33836Fwe, i));
                                                return;
                                            }
                                        }
                                    }
                                    C18960nH.A0G("ReportThreadHelper", "Failed to start FRX for thread delete");
                                }
                                DeleteThreadDialogFragment.A06(c33836Fwe.A00);
                                return;
                            }
                        }
                        C24750yX.A0O("reportThreadHelper");
                    }
                }
                C24750yX.A0O(str);
            } else {
                C24750yX.A0O("reportThreadHelper");
            }
            throw C0RU.createAndThrow();
        }
        if (this instanceof UnsendMessageDialogFragment) {
            UnsendMessageDialogFragment unsendMessageDialogFragment = (UnsendMessageDialogFragment) this;
            UnsendMessageDialogFragment.A06(unsendMessageDialogFragment, true);
            C181058fW c181058fW = unsendMessageDialogFragment.A02;
            deleteMessagesDialogFragment2 = unsendMessageDialogFragment;
            if (c181058fW != null) {
                C181048fV c181048fV = c181058fW.A00;
                userFlowLoggerA0O = AbstractC93744aC.A0O(c181048fV.A0D);
                j = c181048fV.A01;
                deleteMessagesDialogFragment = unsendMessageDialogFragment;
                userFlowLoggerA0O.flowEndCancel(j, CancelReason.USER_CANCELLED);
                deleteMessagesDialogFragment2 = deleteMessagesDialogFragment;
            }
        } else {
            if (!(this instanceof DeleteMessagesDialogFragment)) {
                if (this instanceof DeleteCategoryDialogFragment) {
                    DeleteCategoryDialogFragment.A06((DeleteCategoryDialogFragment) this, false);
                    return;
                } else {
                    A0z();
                    return;
                }
            }
            DeleteMessagesDialogFragment deleteMessagesDialogFragment3 = (DeleteMessagesDialogFragment) this;
            G4E g4e = deleteMessagesDialogFragment3.A04;
            deleteMessagesDialogFragment2 = deleteMessagesDialogFragment3;
            if (g4e != null) {
                userFlowLoggerA0O = AbstractC93744aC.A0O(g4e.A04.A0I);
                j = g4e.A00;
                deleteMessagesDialogFragment = deleteMessagesDialogFragment3;
                userFlowLoggerA0O.flowEndCancel(j, CancelReason.USER_CANCELLED);
                deleteMessagesDialogFragment2 = deleteMessagesDialogFragment;
            }
        }
        deleteMessagesDialogFragment2.A0z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:275:0x012d A[Catch: all -> 0x024c, TryCatch #1 {all -> 0x024c, blocks: (B:261:0x0101, B:263:0x0105, B:265:0x0109, B:266:0x010c, B:267:0x0110, B:268:0x0111, B:272:0x0121, B:271:0x011b, B:273:0x0128, B:275:0x012d, B:276:0x012f, B:278:0x0133, B:280:0x0139, B:284:0x0141, B:285:0x0143, B:287:0x0149, B:289:0x014d, B:291:0x015c, B:293:0x0173, B:295:0x017b, B:297:0x0183), top: B:350:0x0101 }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0133 A[Catch: all -> 0x024c, TryCatch #1 {all -> 0x024c, blocks: (B:261:0x0101, B:263:0x0105, B:265:0x0109, B:266:0x010c, B:267:0x0110, B:268:0x0111, B:272:0x0121, B:271:0x011b, B:273:0x0128, B:275:0x012d, B:276:0x012f, B:278:0x0133, B:280:0x0139, B:284:0x0141, B:285:0x0143, B:287:0x0149, B:289:0x014d, B:291:0x015c, B:293:0x0173, B:295:0x017b, B:297:0x0183), top: B:350:0x0101 }] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0139 A[Catch: all -> 0x024c, TryCatch #1 {all -> 0x024c, blocks: (B:261:0x0101, B:263:0x0105, B:265:0x0109, B:266:0x010c, B:267:0x0110, B:268:0x0111, B:272:0x0121, B:271:0x011b, B:273:0x0128, B:275:0x012d, B:276:0x012f, B:278:0x0133, B:280:0x0139, B:284:0x0141, B:285:0x0143, B:287:0x0149, B:289:0x014d, B:291:0x015c, B:293:0x0173, B:295:0x017b, B:297:0x0183), top: B:350:0x0101 }] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S() {
        String str;
        FbUserSession fbUserSession;
        Object objA0D;
        DownloadFileDialogFragment downloadFileDialogFragment;
        C79Y c79y;
        String strA00;
        C0X0 parentFragmentManager;
        String str2;
        if (this instanceof DeleteThreadDialogFragment) {
            DeleteThreadDialogFragment deleteThreadDialogFragment = (DeleteThreadDialogFragment) this;
            C32939FfX c32939FfX = deleteThreadDialogFragment.A07;
            if (c32939FfX == null) {
                str = "reportThreadHelper";
            } else {
                FbUserSession fbUserSession2 = deleteThreadDialogFragment.A00;
                if (fbUserSession2 != null) {
                    if (!c32939FfX.A00(fbUserSession2)) {
                        DeleteThreadDialogFragment.A06(deleteThreadDialogFragment);
                        return;
                    }
                    InterfaceC36376HQb interfaceC36376HQb = deleteThreadDialogFragment.A05;
                    if (interfaceC36376HQb != null) {
                        interfaceC36376HQb.Bzi();
                    }
                    deleteThreadDialogFragment.A0z();
                    return;
                }
                str = "fbUserSession";
            }
        } else if (this instanceof DeleteMessagesDialogFragment) {
            DeleteMessagesDialogFragment deleteMessagesDialogFragment = (DeleteMessagesDialogFragment) this;
            ReqContext reqContextA04 = C03H.A04("DeleteMessagesDialogFragment", 0);
            try {
                C32878Fds c32878Fds = deleteMessagesDialogFragment.A01;
                if (c32878Fds == null) {
                    str2 = "messageDeleteHelper";
                } else {
                    FbUserSession fbUserSession3 = deleteMessagesDialogFragment.A00;
                    if (fbUserSession3 == null) {
                        str2 = "localFbUserSession";
                    } else {
                        ImmutableSet immutableSet = deleteMessagesDialogFragment.A05;
                        if (immutableSet == null) {
                            str2 = "messageIdsToDelete";
                        } else {
                            ImmutableSet immutableSet2 = deleteMessagesDialogFragment.A06;
                            if (immutableSet2 == null) {
                                str2 = "messageOtidsToDelete";
                            } else {
                                ThreadKey threadKey = deleteMessagesDialogFragment.A03;
                                if (threadKey != null) {
                                    LL8 ll8 = c32878Fds.A01;
                                    if (ll8 != null && !ll8.A1T()) {
                                        Bundle bundleA0G = C18N.A0G();
                                        Integer num = C0RG.A00;
                                        DeleteMessagesParams deleteMessagesParams = new DeleteMessagesParams();
                                        deleteMessagesParams.A01 = immutableSet;
                                        deleteMessagesParams.A02 = immutableSet2;
                                        deleteMessagesParams.A03 = num;
                                        deleteMessagesParams.A00 = threadKey;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        bundleA0G.putParcelable("DeleteMessagesParams", deleteMessagesParams);
                                        ll8.A1R(bundleA0G, fbUserSession3, "delete_messages");
                                    }
                                    if (reqContextA04 != null) {
                                        reqContextA04.close();
                                        return;
                                    }
                                    return;
                                }
                                str2 = "threadKey";
                            }
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            } finally {
            }
        } else {
            if (this instanceof PaymentsConfirmDialogFragment) {
                HQK hqk = ((PaymentsConfirmDialogFragment) this).A00;
                if (hqk != null) {
                    hqk.CIE();
                    return;
                }
                return;
            }
            if (this instanceof DownloadAttachmentDialogFragment) {
                DownloadAttachmentDialogFragment downloadAttachmentDialogFragment = (DownloadAttachmentDialogFragment) this;
                if (downloadAttachmentDialogFragment.A03 == null) {
                    String str3 = downloadAttachmentDialogFragment.A0A;
                    str = "zeroDialogController";
                    if (str3 == null) {
                        c79y = downloadAttachmentDialogFragment.A05;
                        if (c79y != null) {
                            strA00 = "download_attachment_interstitial";
                            parentFragmentManager = downloadAttachmentDialogFragment.mFragmentManager;
                        }
                    } else {
                        C1D3 c1d3 = downloadAttachmentDialogFragment.A02;
                        if (c1d3 == null) {
                            str = "locales";
                        } else if (AbstractC18130li.A0V(AbstractC93734aB.A1B(c1d3.A04(), str3), "video", false)) {
                            c79y = downloadAttachmentDialogFragment.A05;
                            if (c79y != null) {
                                strA00 = C18M.A00(51);
                                parentFragmentManager = downloadAttachmentDialogFragment.mFragmentManager;
                            }
                        }
                    }
                    c79y.A05(parentFragmentManager, strA00);
                    return;
                }
                return;
            }
            if (!(this instanceof ConfirmReadDialog)) {
                if (this instanceof com.facebook.messaging.sharedcontent.plugins.files.tabcontent.DownloadFileDialogFragment) {
                    com.facebook.messaging.sharedcontent.plugins.files.tabcontent.DownloadFileDialogFragment downloadFileDialogFragment2 = (com.facebook.messaging.sharedcontent.plugins.files.tabcontent.DownloadFileDialogFragment) this;
                    C0M4 c0m4 = downloadFileDialogFragment2.A03;
                    if (c0m4 == null) {
                        str = "zeroDialogController";
                    } else {
                        objA0D = c0m4.get();
                        downloadFileDialogFragment = downloadFileDialogFragment2;
                        c79y = (C79Y) objA0D;
                        strA00 = "download_attachment_interstitial";
                        parentFragmentManager = downloadFileDialogFragment.getParentFragmentManager();
                    }
                } else if (this instanceof DownloadFileDialogFragment) {
                    DownloadFileDialogFragment downloadFileDialogFragment3 = (DownloadFileDialogFragment) this;
                    objA0D = C273418w.A0D(downloadFileDialogFragment3.A04);
                    downloadFileDialogFragment = downloadFileDialogFragment3;
                    c79y = (C79Y) objA0D;
                    strA00 = "download_attachment_interstitial";
                    parentFragmentManager = downloadFileDialogFragment.getParentFragmentManager();
                } else if (this instanceof UnsendMessageDialogFragment) {
                    UnsendMessageDialogFragment unsendMessageDialogFragment = (UnsendMessageDialogFragment) this;
                    UnsendMessageDialogFragment.A06(unsendMessageDialogFragment, false);
                    Message message = unsendMessageDialogFragment.A03;
                    if (unsendMessageDialogFragment.A02 == null || message == null) {
                        return;
                    }
                    ReqContext reqContextA042 = C03H.A04("UnsendMessageDialogFragment", 0);
                    try {
                        C181058fW c181058fW = unsendMessageDialogFragment.A02;
                        if (c181058fW == null) {
                            Message message2 = unsendMessageDialogFragment.A03;
                            ParticipantInfo participantInfo = message2 == null ? message2.A0L : null;
                            fbUserSession = unsendMessageDialogFragment.A00;
                            if (fbUserSession == null) {
                                Community community = unsendMessageDialogFragment.A01;
                                if (community != null && participantInfo != null) {
                                    if (ThreadKey.A0a(message2 != null ? message2.A0V : null) && !unsendMessageDialogFragment.A05 && !C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, participantInfo.A0G.f3830id)) {
                                        C52712Wn c52712Wn = (C52712Wn) C1C7.A05(fbUserSession, 67855);
                                        String str4 = community.A0U;
                                        if (c52712Wn.A00(9, AbstractC93734aB.A09(str4)) && community.A01() == EnumC22730Aqb.A03) {
                                            String str5 = community.A0T;
                                            if (!C1289065j.A02(str5)) {
                                                CHG chg = MigBottomSheetDialogFragment.A00;
                                                C0X0 parentFragmentManager2 = unsendMessageDialogFragment.getParentFragmentManager();
                                                C24750yX.A0C(str5);
                                                Bundle bundleA0G2 = C18N.A0G();
                                                bundleA0G2.putString("community_id", str4);
                                                bundleA0G2.putString("group_id", str5);
                                                AdminAssistUnsendMessageUpsellBottomSheet adminAssistUnsendMessageUpsellBottomSheet = new AdminAssistUnsendMessageUpsellBottomSheet();
                                                adminAssistUnsendMessageUpsellBottomSheet.setArguments(bundleA0G2);
                                                adminAssistUnsendMessageUpsellBottomSheet.A0x(parentFragmentManager2, "AdminAssistUnsendMessageUpsellBottomSheet");
                                            }
                                        }
                                    }
                                }
                                if (reqContextA042 != null) {
                                    reqContextA042.close();
                                    return;
                                }
                                return;
                            }
                            C18N.A1A();
                        } else {
                            FbUserSession fbUserSession4 = unsendMessageDialogFragment.A00;
                            if (fbUserSession4 == null) {
                                C18N.A1A();
                            } else {
                                Context contextRequireContext = unsendMessageDialogFragment.requireContext();
                                Bundle bundle = unsendMessageDialogFragment.mArguments;
                                c181058fW.A00.A02(contextRequireContext, fbUserSession4, message, bundle == null ? false : bundle.getBoolean("isCutoverThread", false), unsendMessageDialogFragment.A05);
                                Message message22 = unsendMessageDialogFragment.A03;
                                if (message22 == null) {
                                }
                                fbUserSession = unsendMessageDialogFragment.A00;
                                if (fbUserSession == null) {
                                }
                            }
                        }
                        throw C0RU.createAndThrow();
                    } finally {
                    }
                } else {
                    if (!(this instanceof DeleteCategoryDialogFragment)) {
                        if (this instanceof NotificationPermissionAlertDialog) {
                            AbstractC10200Or.A09(getContext(), C18N.A0E(getContext(), OrcaNotificationPreferenceActivity.class));
                            return;
                        } else {
                            if (this instanceof SendToSettingsDialogFragment) {
                                AbstractC10200Or.A0B(getContext(), AnonymousClass001.A08("android.settings.SECURITY_SETTINGS"));
                                return;
                            }
                            return;
                        }
                    }
                    DeleteCategoryDialogFragment deleteCategoryDialogFragment = (DeleteCategoryDialogFragment) this;
                    DeleteCategoryDialogFragment.A06(deleteCategoryDialogFragment, true);
                    FbUserSession fbUserSession5 = deleteCategoryDialogFragment.A01;
                    if (fbUserSession5 != null) {
                        C52742Wq c52742Wq = (C52742Wq) C1C7.A05(fbUserSession5, 65699);
                        ThreadKey threadKey2 = deleteCategoryDialogFragment.A02;
                        if (threadKey2 != null) {
                            long jA0w = threadKey2.A0w();
                            long j = deleteCategoryDialogFragment.A00;
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35682Gyf(c52742Wq, mailboxFutureImplA04, 1, jA0w, j), false);
                            return;
                        }
                        str = "folderThreadKey";
                    } else {
                        str = "fbUserSession";
                    }
                }
                c79y.A05(parentFragmentManager, strA00);
                return;
            }
            ConfirmReadDialog confirmReadDialog = (ConfirmReadDialog) this;
            C117575fp c117575fp = confirmReadDialog.A01;
            if (c117575fp == null) {
                str = "readThreadManager";
            } else {
                ThreadSummary threadSummary = confirmReadDialog.A00;
                if (threadSummary != null) {
                    c117575fp.A03.get();
                    C117575fp.A01(threadSummary, c117575fp, true, true);
                    return;
                }
                str = "threadSummary";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1977348381);
        super.onCreate(bundle);
        C0DX.A08(913647864, iA02);
    }
}
