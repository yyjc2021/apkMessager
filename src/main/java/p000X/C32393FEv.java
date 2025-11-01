package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.FEv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32393FEv extends H08 {
    public static final C58942lE A03 = ECF.A0z("deltaAdminAddedToGroupThread", (byte) 12, 1);
    public static final C58942lE A05 = ECK.A0v("deltaAdminRemovedFromGroupThread", (byte) 12);
    public static final C58942lE A0T = ECK.A0w("deltaJoinableMode", (byte) 12);
    public static final C58942lE A07 = ECH.A0X("deltaApprovalMode", (byte) 12);
    public static final C58942lE A08 = ECH.A0Y("deltaApprovalQueue", (byte) 12);
    public static final C58942lE A1U = ECH.A0Z("deltaRtcCallData", (byte) 12);
    public static final C58942lE A0N = ECH.A0a("deltaGroupThreadDescription", (byte) 12);
    public static final C58942lE A22 = ECK.A0x("liveLocationData", (byte) 12);
    public static final C58942lE A1G = ECH.A0b("deltaPaymentPinProtectionStatusData", (byte) 12);
    public static final C58942lE A0a = ECF.A0z("deltaMessageReaction", (byte) 12, 10);
    public static final C58942lE A1R = ECF.A0z("deltaRoomDiscoverableMode", (byte) 12, 11);
    public static final C58942lE A1d = new C58942lE("deltaThreadSnapshot", (byte) 12, 12);
    public static final C58942lE A0X = ECH.A0c("deltaMediaUpdatesData", (byte) 12);
    public static final C58942lE A0y = ECK.A0y("deltaMuteThreadReactions", (byte) 12);
    public static final C58942lE A0x = ECF.A0z("deltaMuteThreadMentions", (byte) 12, 15);
    public static final C58942lE A12 = ECK.A0z("deltaOmniMDirectives", (byte) 12);
    public static final C58942lE A0r = ECK.A10("deltaMontageParticipantsUpdate", (byte) 12);
    public static final C58942lE A20 = ECF.A0z("deltaVideoRoomMode", (byte) 12, 18);
    public static final C58942lE A1Q = ECF.A0z("deltaRoomAssociatedObjectUpdate", (byte) 12, 19);
    public static final C58942lE A1J = ECF.A0z("deltaPlatformUpdatesData", (byte) 12, 20);
    public static final C58942lE A0R = ECF.A0z("deltaInboxUnitUpdate", (byte) 12, 21);
    public static final C58942lE A1N = ECF.A0z("deltaReadReceipt", (byte) 12, 22);
    public static final C58942lE A0q = ECF.A0z("deltaMontageMessageReactions", (byte) 12, 23);
    public static final C58942lE A10 = ECF.A0z("deltaNewMontageMessage", (byte) 12, 24);
    public static final C58942lE A0p = ECF.A0z("deltaMontageMessageDelete", (byte) 12, 25);
    public static final C58942lE A0t = ECF.A0z("deltaMontageThreadDelete", (byte) 12, 26);
    public static final C58942lE A0u = ECF.A0z("deltaMontageThreadForcedFetch", (byte) 12, 27);
    public static final C58942lE A0s = ECF.A0z("deltaMontageReadReceipt", (byte) 12, 28);
    public static final C58942lE A0o = ECF.A0z("deltaMontageMarkRead", (byte) 12, 29);
    public static final C58942lE A1s = ECF.A0z("deltaUpdatePrivateGroupJoinableLink", (byte) 12, 30);
    public static final C58942lE A02 = ECF.A0z("deltaActivityTabUpdatesData", (byte) 12, 31);
    public static final C58942lE A06 = ECF.A0z("deltaAdContext", (byte) 12, 32);
    public static final C58942lE A1e = ECF.A0z("deltaThreadStreak", (byte) 12, 33);
    public static final C58942lE A0E = ECF.A0z("deltaChangeViewerStatus", (byte) 12, 34);
    public static final C58942lE A1k = ECF.A0z("deltaUpdateGroupEventRSVPStatus", (byte) 12, 35);
    public static final C58942lE A19 = ECF.A0z("deltaPageThreadFollowUpData", (byte) 12, 36);
    public static final C58942lE A0n = ECF.A0z("deltaMontageDirectOpen", (byte) 12, 37);
    public static final C58942lE A0l = ECF.A0z("deltaMontageDirectExpire", (byte) 12, 38);
    public static final C58942lE A1a = ECF.A0z("deltaThreadActivityNotification", (byte) 12, 39);
    public static final C58942lE A0m = ECF.A0z("deltaMontageDirectKeep", (byte) 12, 40);
    public static final C58942lE A0w = ECF.A0z("deltaMuteThreadGames", (byte) 12, 41);
    public static final C58942lE A1A = ECF.A0z("deltaPageThreadSubtitleUpdate", (byte) 12, 42);
    public static final C58942lE A1o = ECF.A0z("deltaUpdateNotifiedChatsReadTimestamp", (byte) 12, 43);
    public static final C58942lE A1I = ECF.A0z("deltaPeopleTabUpdatesData", (byte) 12, 44);
    public static final C58942lE A1g = ECF.A0z("deltaUpdateEmojiStatus", (byte) 12, 45);
    public static final C58942lE A1h = ECF.A0z("deltaUpdateFirstUnopenedMontageDirect", (byte) 12, 46);
    public static final C58942lE A1j = ECF.A0z("deltaUpdateGroupsSyncStatus", (byte) 12, 47);
    public static final C58942lE A1i = ECF.A0z("deltaUpdateGroupsSyncMetadata", (byte) 12, 48);
    public static final C58942lE A0M = ECF.A0z("deltaGroupApprovalMuteSetting", (byte) 12, 49);
    public static final C58942lE A1H = ECF.A0z("deltaPendingFolderCountChange", (byte) 12, 50);
    public static final C58942lE A13 = ECF.A0z("deltaOmniMDirectivesV2", (byte) 12, 51);
    public static final C58942lE A1C = ECF.A0z("deltaParticipantsSubscribeMetadata", (byte) 12, 52);
    public static final C58942lE A04 = ECF.A0z("deltaAdminModelStatusUpdate", (byte) 12, 53);
    public static final C58942lE A0i = ECF.A0z("deltaMessengerCYMKData", (byte) 12, 54);
    public static final C58942lE A0b = ECF.A0z("deltaMessageReply", (byte) 12, 55);
    public static final C58942lE A1z = ECF.A0z("deltaUpdateVideoChatLink", (byte) 12, 56);
    public static final C58942lE A1y = ECF.A0z("deltaUpdateThreadTheme", (byte) 12, 57);
    public static final C58942lE A1r = ECF.A0z("deltaUpdatePinnedThread", (byte) 12, 58);
    public static final C58942lE A1T = ECF.A0z("deltaRTCSignalingMessage", (byte) 12, 59);
    public static final C58942lE A16 = ECF.A0z("deltaPageThreadAssignedAdminUpdate", (byte) 12, 60);
    public static final C58942lE A1L = ECF.A0z("deltaPromoteGroupThreadAdmin", (byte) 12, 61);
    public static final C58942lE A0c = ECF.A0z("deltaMessageTranslation", (byte) 12, 62);
    public static final C58942lE A0e = ECF.A0z("deltaMessagingFolderSettingUpdate", (byte) 12, 63);
    public static final C58942lE A1b = ECF.A0z("deltaThreadConnectivityStatusUpdate", (byte) 12, 64);
    public static final C58942lE A0k = ECF.A0z("deltaMessengerThreadActivityBannerUpdate", (byte) 12, 65);
    public static final C58942lE A0W = ECF.A0z("deltaLivingRoomStatusUpdate", (byte) 12, 66);
    public static final C58942lE A1O = ECF.A0z("deltaRecallMessageData", (byte) 12, 67);
    public static final C58942lE A0Y = ECF.A0z("deltaMentorshipUpdate", (byte) 12, 68);
    public static final C58942lE A1B = ECF.A0z("deltaPageUnSubscribeStatus", (byte) 12, 69);
    public static final C58942lE A1S = ECF.A0z("deltaRTCMultiwayMessage", (byte) 12, 70);
    public static final C58942lE A0j = ECF.A0z("deltaMessengerRelationshipEventEligibilityUpdate", (byte) 12, 71);
    public static final C58942lE A1W = ECF.A0z("deltaSchoolChatShouldShowInviteScreenUpdate", (byte) 12, 72);
    public static final C58942lE A0g = ECF.A0z("deltaMessengerAdsConversionUpdate", (byte) 12, 73);
    public static final C58942lE A1t = ECF.A0z("deltaUpdateSavedMessage", (byte) 12, 74);
    public static final C58942lE A1f = ECF.A0z("deltaTweensAnswerWouldYouRather", (byte) 12, 75);
    public static final C58942lE A0d = ECF.A0z("deltaMessageVoiceTranscription", (byte) 12, 76);
    public static final C58942lE A14 = ECF.A0z("deltaPageBlurredImageStatus", (byte) 12, 77);
    public static final C58942lE A0P = ECF.A0z("deltaHideMessageForMessengerKidsData", (byte) 12, 78);
    public static final C58942lE A21 = ECF.A0z("deltaWorkChatSuggestions", (byte) 12, 79);
    public static final C58942lE A1q = ECF.A0z("deltaUpdatePinnedMessage", (byte) 12, 80);
    public static final C58942lE A0I = ECF.A0z("deltaGlobalMute", (byte) 12, 81);
    public static final C58942lE A1Z = ECF.A0z("deltaSwitchAccountBadgingUpdated", (byte) 12, 82);
    public static final C58942lE A1v = ECF.A0z("deltaUpdateThreadDisappearingMode", (byte) 12, 83);
    public static final C58942lE A1K = ECF.A0z("deltaPolicyViolation", (byte) 12, 84);
    public static final C58942lE A0h = ECF.A0z("deltaMessengerBusinessSuggestedReplyUpdate", (byte) 12, 85);
    public static final C58942lE A0v = ECF.A0z("deltaMuteCallsFromThread", (byte) 12, 86);
    public static final C58942lE A11 = ECF.A0z("deltaNewRavenMessage", (byte) 12, 87);
    public static final C58942lE A1M = ECF.A0z("deltaRavenAction", (byte) 12, 88);
    public static final C58942lE A0z = ECF.A0z("deltaNewFriendBumpSeen", (byte) 12, 89);
    public static final C58942lE A1w = ECF.A0z("deltaUpdateThreadEmoji", (byte) 12, 90);
    public static final C58942lE A0K = ECF.A0z("deltaGlobalNotificationSettingControl", (byte) 12, 91);
    public static final C58942lE A0J = ECF.A0z("deltaGlobalNewFriendBumpSetting", (byte) 12, 92);
    public static final C58942lE A0f = ECF.A0z("deltaMessagingReachabilitySettingUpdate", (byte) 12, 93);
    public static final C58942lE A0L = ECF.A0z("deltaGlobalReplyReminderSetting", (byte) 12, 94);
    public static final C58942lE A0Z = ECF.A0z("deltaMessagePowerUp", (byte) 12, 95);
    public static final C58942lE A1V = ECF.A0z("deltaRtcRoomData", (byte) 12, 96);
    public static final C58942lE A0B = ECF.A0z("deltaBiiMSavedRepliesData", (byte) 12, 97);
    public static final C58942lE A0H = ECF.A0z("deltaGlobalMessageReminderSetting", (byte) 12, 98);
    public static final C58942lE A1x = ECF.A0z("deltaUpdateThreadSnippet", (byte) 12, 99);
    public static final C58942lE A1m = ECF.A0z("deltaUpdateMagicWords", (byte) 12, 100);
    public static final C58942lE A1X = ECF.A0z("deltaSecondaryLanguageBody", (byte) 12, 101);
    public static final C58942lE A1Y = ECF.A0z("deltaSoundBite", (byte) 12, 102);
    public static final C58942lE A0O = ECF.A0z("deltaGroupThreadNotifSettings", (byte) 12, 103);
    public static final C58942lE A0U = ECF.A0z("deltaLastMissedCallData", (byte) 12, 105);
    public static final C58942lE A01 = ECF.A0z("deltaAcceptGroupThread", (byte) 12, 106);
    public static final C58942lE A0A = ECF.A0z("deltaBiiMPageMessageNotification", (byte) 12, 107);
    public static final C58942lE A1D = ECF.A0z("deltaParticipantSpecialThreadRole", (byte) 12, 109);
    public static final C58942lE A1p = ECF.A0z("deltaUpdatePinnedMessagesV2", (byte) 12, 110);
    public static final C58942lE A0S = ECF.A0z("deltaIsAllUnreadMessageMissedCallXma", (byte) 12, 111);
    public static final C58942lE A1c = ECF.A0z("deltaThreadCutoverData", (byte) 12, 112);
    public static final C58942lE A0Q = ECF.A0z("deltaInboxPageMessageNotification", (byte) 12, 113);
    public static final C58942lE A1l = ECF.A0z("deltaUpdateLearningSpaceThreadData", (byte) 12, 114);
    public static final C58942lE A1P = ECF.A0z("deltaRemoveMessage", (byte) 12, 115);
    public static final C58942lE A1E = ECF.A0z("deltaPauseState", (byte) 12, 116);
    public static final C58942lE A15 = ECF.A0z("deltaPageHMPSState", (byte) 12, 117);
    public static final C58942lE A09 = ECF.A0z("deltaBackfillThreadRecipientEdges", (byte) 12, 118);
    public static final C58942lE A0C = ECF.A0z("deltaBiiMUpdateReengagementThreadState", (byte) 12, 119);
    public static final C58942lE A18 = ECF.A0z("deltaPageThreadBizInboxTagsUpdate", (byte) 12, 120);
    public static final C58942lE A1n = ECF.A0z("DeltaUpdateMessageTakedownState", (byte) 12, 121);
    public static final C58942lE A1F = ECF.A0z("deltaPaymentMessagingCommerceDetectionData", (byte) 12, 122);
    public static final C58942lE A1u = ECF.A0z("deltaUpdateThreadAvatarStickerInstructionKey", (byte) 12, 124);
    public static final C58942lE A0G = ECF.A0z("deltaGlobalAutomaticCallReminderEnabledSetting", (byte) 12, 126);
    public static final C58942lE A0F = ECF.A0z("deltaGlobalAutomaticCallReminderDeliveryTimeSetting", (byte) 12, 127);
    public static final C58942lE A17 = ECF.A0z("deltaPageThreadBizInboxSuggestedReplyUpdate", (byte) 12, 136);
    public static final C58942lE A0V = ECF.A0z("deltaLeadIntentData", (byte) 12, 137);
    public static final C58942lE A0D = ECF.A0z("deltaBusinessMessagingAIAgentData", (byte) 12, 140);
    public static final Map A00 = AnonymousClass001.A0w();

    public static Object A00(C32393FEv c32393FEv, int i) {
        int i2 = c32393FEv.setField_;
        if (i2 == i) {
            return c32393FEv.value_;
        }
        throw AnonymousClass001.A0T(AbstractC10760Rg.A0x("Cannot get field '", c32393FEv.getFieldDesc(i).A01, "' because union is currently set to ", c32393FEv.getFieldDesc(i2).A01));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1614:0x189b, code lost:
    
        r20.A0p();
        r6 = new p000X.H2D();
        r6.addedRoles = r5;
        r6.removedRoles = r3;
        r6.overwriteRoles = r8;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r4.put(r9, r6);
        r10 = r10 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc, int i) {
        C35782H1y c35782H1y;
        H0P h0p;
        switch (i) {
            case 52:
                if (c58942lE.A00 == A1C.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA00 = null;
                    ArrayList arrayListA1F = null;
                    while (true) {
                        C58942lE c58942lEA0h = abstractC30253EFc.A0h();
                        byte b = c58942lEA0h.A00;
                        if (b == 0) {
                            abstractC30253EFc.A0p();
                            H1L h1l = new H1L();
                            h1l.threadKey = c35827H3rA00;
                            h1l.participantsSubscribeMetadadta = arrayListA1F;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (c35827H3rA00 == null) {
                                throw FEj.A00(h1l);
                            }
                            if (arrayListA1F != null) {
                                return h1l;
                            }
                            throw FEj.A02(h1l, "Required field 'participantsSubscribeMetadadta' was not present! Struct: ");
                        }
                        short s = c58942lEA0h.A03;
                        if (s != 1) {
                            if (s == 2 && b == 15) {
                                int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1F = ECK.A1F(iA07);
                                if (iA07 < 0) {
                                    break;
                                } else {
                                    for (int i2 = 0; i2 < iA07; i2++) {
                                        abstractC30253EFc.A0o();
                                        Long lA0C = null;
                                        Long lA0C2 = null;
                                        FP6 fp6 = null;
                                        Long lA0C3 = null;
                                        while (true) {
                                            C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                                            byte b2 = c58942lEA0h2.A00;
                                            if (b2 == 0) {
                                                break;
                                            }
                                            short s2 = c58942lEA0h2.A03;
                                            if (s2 != 1) {
                                                if (s2 != 2) {
                                                    if (s2 != 3) {
                                                        if (s2 == 4 && b2 == 10) {
                                                            lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b2);
                                                        }
                                                    } else if (b2 == 8) {
                                                        int iA0f = abstractC30253EFc.A0f();
                                                        fp6 = iA0f != 0 ? iA0f != 1 ? null : FP6.JOIN_THROUGH_LINK : FP6.ADD;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b2);
                                                    }
                                                } else if (b2 == 10) {
                                                    lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b2);
                                                }
                                            } else if (b2 == 10) {
                                                lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b2);
                                            }
                                        }
                                        abstractC30253EFc.A0p();
                                        H4Q h4q = new H4Q();
                                        h4q.participantFbId = lA0C;
                                        h4q.subscribeActorFbid = lA0C2;
                                        h4q.subscribeSource = fp6;
                                        h4q.subscribeTime = lA0C3;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        H4Q.A00(h4q);
                                        arrayListA1F.add(h4q);
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 12) {
                            c35827H3rA00 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 53:
                if (c58942lE.A00 == A04.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA002 = null;
                    String strA0l = null;
                    while (true) {
                        C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                        byte b3 = c58942lEA0h3.A00;
                        if (b3 == 0) {
                            abstractC30253EFc.A0p();
                            C35752H0u c35752H0u = new C35752H0u();
                            c35752H0u.threadKey = c35827H3rA002;
                            c35752H0u.groupAdminModelStatus = strA0l;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (c35827H3rA002 == null) {
                                throw FEj.A00(c35752H0u);
                            }
                            if (strA0l != null) {
                                return c35752H0u;
                            }
                            throw FEj.A02(c35752H0u, "Required field 'groupAdminModelStatus' was not present! Struct: ");
                        }
                        short s3 = c58942lEA0h3.A03;
                        if (s3 != 1) {
                            if (s3 == 2 && b3 == 11) {
                                strA0l = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b3);
                            }
                        } else if (b3 == 12) {
                            c35827H3rA002 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b3);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 54:
                if (c58942lE.A00 == A0i.A00) {
                    abstractC30253EFc.A0o();
                    while (true) {
                        EnumC32540FOq enumC32540FOq = null;
                        while (true) {
                            C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                            byte b4 = c58942lEA0h4.A00;
                            if (b4 == 0) {
                                abstractC30253EFc.A0p();
                                H0P h0p2 = new H0P();
                                h0p2.action = enumC32540FOq;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                h0p = h0p2;
                                if (enumC32540FOq == null) {
                                    throw FEj.A01(h0p2, "Required field 'action' was not present! Struct: ");
                                }
                            } else if (c58942lEA0h4.A03 != 1 || b4 != 8) {
                                TIF.A00(abstractC30253EFc, b4);
                            } else if (abstractC30253EFc.A0f() == 0) {
                                enumC32540FOq = EnumC32540FOq.A01;
                            }
                        }
                        return h0p;
                        break;
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 55:
                if (c58942lE.A00 == A0b.A00) {
                    return H4F.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                if (c58942lE.A00 == A1z.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA003 = null;
                    String strA0l2 = null;
                    while (true) {
                        C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                        byte b5 = c58942lEA0h5.A00;
                        if (b5 == 0) {
                            abstractC30253EFc.A0p();
                            H1Y h1y = new H1Y();
                            h1y.threadKey = c35827H3rA003;
                            h1y.videoChatLink = strA0l2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (c35827H3rA003 == null) {
                                throw FEj.A00(h1y);
                            }
                            if (strA0l2 != null) {
                                return h1y;
                            }
                            throw FEj.A02(h1y, "Required field 'videoChatLink' was not present! Struct: ");
                        }
                        short s4 = c58942lEA0h5.A03;
                        if (s4 != 1) {
                            if (s4 == 2 && b5 == 11) {
                                strA0l2 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b5);
                            }
                        } else if (b5 == 12) {
                            c35827H3rA003 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b5);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 57:
                if (c58942lE.A00 == A1y.A00) {
                    return H5M.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 58:
                if (c58942lE.A00 == A1r.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA004 = null;
                    Boolean boolA09 = null;
                    Long lA0C4 = null;
                    while (true) {
                        C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                        byte b6 = c58942lEA0h6.A00;
                        if (b6 == 0) {
                            abstractC30253EFc.A0p();
                            H23 h23 = new H23();
                            h23.threadKey = c35827H3rA004;
                            h23.isPinned = boolA09;
                            h23.timestamp = lA0C4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (c35827H3rA004 == null) {
                                throw FEj.A00(h23);
                            }
                            if (boolA09 != null) {
                                return h23;
                            }
                            throw FEj.A02(h23, "Required field 'isPinned' was not present! Struct: ");
                        }
                        short s5 = c58942lEA0h6.A03;
                        if (s5 != 1) {
                            if (s5 != 2) {
                                if (s5 == 3 && b6 == 10) {
                                    lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b6);
                                }
                            } else if (b6 == 2) {
                                boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b6);
                            }
                        } else if (b6 == 12) {
                            c35827H3rA004 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b6);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 59:
                if (c58942lE.A00 == A1T.A00) {
                    abstractC30253EFc.A0o();
                    C35838H4c c35838H4cA00 = null;
                    String strA0l3 = null;
                    Long lA0C5 = null;
                    Long lA0C6 = null;
                    String strA0l4 = null;
                    H4C h4cA00 = null;
                    while (true) {
                        C58942lE c58942lEA0h7 = abstractC30253EFc.A0h();
                        byte b7 = c58942lEA0h7.A00;
                        if (b7 == 0) {
                            abstractC30253EFc.A0p();
                            C35841H4f c35841H4f = new C35841H4f();
                            c35841H4f.payload = strA0l3;
                            c35841H4f.ttlMilliseconds = lA0C5;
                            c35841H4f.firstServerTimeMilliseconds = lA0C6;
                            c35841H4f.msgType = strA0l4;
                            c35841H4f.sessionFilter = h4cA00;
                            c35841H4f.messageInfo = c35838H4cA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C35841H4f.A00(c35841H4f);
                            return c35841H4f;
                        }
                        switch (c58942lEA0h7.A03) {
                            case 1:
                                if (b7 == 11) {
                                    strA0l3 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                    break;
                                }
                            case 2:
                                if (b7 == 10) {
                                    lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                    break;
                                }
                            case 3:
                                if (b7 == 10) {
                                    lA0C6 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                    break;
                                }
                            case 4:
                                if (b7 == 11) {
                                    strA0l4 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                    break;
                                }
                            case 5:
                                if (b7 == 12) {
                                    h4cA00 = H4C.A00(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                    break;
                                }
                            case 6:
                                if (b7 == 12) {
                                    c35838H4cA00 = C35838H4c.A00(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                    break;
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b7);
                                break;
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 60:
                if (c58942lE.A00 == A16.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA005 = null;
                    String strA0l5 = null;
                    String strA0l6 = null;
                    while (true) {
                        C58942lE c58942lEA0h8 = abstractC30253EFc.A0h();
                        byte b8 = c58942lEA0h8.A00;
                        if (b8 == 0) {
                            abstractC30253EFc.A0p();
                            H40 h40 = new H40();
                            h40.threadKey = c35827H3rA005;
                            h40.assignedAdminId = strA0l5;
                            h40.assignedAdminPictureUri = strA0l6;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H40.A00(h40);
                            return h40;
                        }
                        short s6 = c58942lEA0h8.A03;
                        if (s6 != 1) {
                            if (s6 != 2) {
                                if (s6 == 3 && b8 == 11) {
                                    strA0l6 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                }
                            } else if (b8 == 11) {
                                strA0l5 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b8);
                            }
                        } else if (b8 == 12) {
                            c35827H3rA005 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b8);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 61:
                if (c58942lE.A00 == A1L.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA006 = null;
                    ArrayList arrayListA1F2 = null;
                    while (true) {
                        C58942lE c58942lEA0h9 = abstractC30253EFc.A0h();
                        byte b9 = c58942lEA0h9.A00;
                        if (b9 == 0) {
                            abstractC30253EFc.A0p();
                            H1O h1o = new H1O();
                            h1o.threadKey = c35827H3rA006;
                            h1o.promotedAdmins = arrayListA1F2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (c35827H3rA006 == null) {
                                throw FEj.A00(h1o);
                            }
                            if (arrayListA1F2 != null) {
                                return h1o;
                            }
                            throw FEj.A02(h1o, "Required field 'promotedAdmins' was not present! Struct: ");
                        }
                        short s7 = c58942lEA0h9.A03;
                        if (s7 != 1) {
                            if (s7 == 2 && b9 == 15) {
                                int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1F2 = ECK.A1F(iA072);
                                if (iA072 < 0) {
                                    break;
                                } else {
                                    for (int i3 = 0; i3 < iA072; i3++) {
                                        abstractC30253EFc.A0o();
                                        Long lA0C7 = null;
                                        Long lA0C8 = null;
                                        while (true) {
                                            C58942lE c58942lEA0h10 = abstractC30253EFc.A0h();
                                            byte b10 = c58942lEA0h10.A00;
                                            if (b10 == 0) {
                                                abstractC30253EFc.A0p();
                                                C35758H1a c35758H1a = new C35758H1a();
                                                c35758H1a.adminFbId = lA0C7;
                                                c35758H1a.adminType = lA0C8;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                if (lA0C7 == null) {
                                                    throw FEj.A02(c35758H1a, "Required field 'adminFbId' was not present! Struct: ");
                                                }
                                                if (lA0C8 == null) {
                                                    throw FEj.A02(c35758H1a, "Required field 'adminType' was not present! Struct: ");
                                                }
                                                arrayListA1F2.add(c35758H1a);
                                            } else {
                                                short s8 = c58942lEA0h10.A03;
                                                if (s8 != 1) {
                                                    if (s8 == 2 && b10 == 10) {
                                                        lA0C8 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b10);
                                                    }
                                                } else if (b10 == 10) {
                                                    lA0C7 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b10);
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b9);
                            }
                        } else if (b9 == 12) {
                            c35827H3rA006 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b9);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 62:
                if (c58942lE.A00 == A0c.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA007 = null;
                    String strA0l7 = null;
                    H4Y h4y = null;
                    while (true) {
                        C58942lE c58942lEA0h11 = abstractC30253EFc.A0h();
                        byte b11 = c58942lEA0h11.A00;
                        if (b11 == 0) {
                            abstractC30253EFc.A0p();
                            C35833H3x c35833H3x = new C35833H3x();
                            c35833H3x.threadKey = c35827H3rA007;
                            c35833H3x.messageId = strA0l7;
                            c35833H3x.translation = h4y;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C35833H3x.A00(c35833H3x);
                            return c35833H3x;
                        }
                        short s9 = c58942lEA0h11.A03;
                        if (s9 != 1) {
                            if (s9 != 2) {
                                if (s9 == 3 && b11 == 12) {
                                    abstractC30253EFc.A0o();
                                    Double dValueOf = null;
                                    String strA0l8 = null;
                                    String strA0l9 = null;
                                    String strA0l10 = null;
                                    String strA0l11 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h12 = abstractC30253EFc.A0h();
                                        byte b12 = c58942lEA0h12.A00;
                                        if (b12 == 0) {
                                            abstractC30253EFc.A0p();
                                            h4y = new H4Y();
                                            h4y.translatedText = strA0l8;
                                            h4y.sourceLanguage = strA0l9;
                                            h4y.targetLanguage = strA0l10;
                                            h4y.translationId = strA0l11;
                                            h4y.confidence = dValueOf;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            H4Y.A00(h4y);
                                        } else {
                                            short s10 = c58942lEA0h12.A03;
                                            if (s10 != 1) {
                                                if (s10 != 2) {
                                                    if (s10 != 3) {
                                                        if (s10 != 4) {
                                                            if (s10 == 5 && b12 == 4) {
                                                                dValueOf = Double.valueOf(abstractC30253EFc.A0d());
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b12);
                                                            }
                                                        } else if (b12 == 11) {
                                                            strA0l11 = abstractC30253EFc.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b12);
                                                        }
                                                    } else if (b12 == 11) {
                                                        strA0l10 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b12);
                                                    }
                                                } else if (b12 == 11) {
                                                    strA0l9 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b12);
                                                }
                                            } else if (b12 == 11) {
                                                strA0l8 = abstractC30253EFc.A0l();
                                            } else {
                                                TIF.A00(abstractC30253EFc, b12);
                                            }
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b11);
                                }
                            } else if (b11 == 11) {
                                strA0l7 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b11);
                            }
                        } else if (b11 == 12) {
                            c35827H3rA007 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b11);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                if (c58942lE.A00 == A0e.A00) {
                    abstractC30253EFc.A0o();
                    Boolean boolA092 = null;
                    ArrayList arrayListA1F3 = null;
                    String strA0l12 = null;
                    while (true) {
                        C58942lE c58942lEA0h13 = abstractC30253EFc.A0h();
                        byte b13 = c58942lEA0h13.A00;
                        if (b13 == 0) {
                            abstractC30253EFc.A0p();
                            C35782H1y c35782H1y2 = new C35782H1y();
                            c35782H1y2.smartSettingEnabled = boolA092;
                            c35782H1y2.customSettings = arrayListA1F3;
                            c35782H1y2.infoText = strA0l12;
                            c35782H1y = c35782H1y2;
                        } else {
                            short s11 = c58942lEA0h13.A03;
                            if (s11 != 1) {
                                if (s11 != 2) {
                                    if (s11 == 3 && b13 == 11) {
                                        strA0l12 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                    }
                                } else if (b13 == 15) {
                                    int iA073 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F3 = ECK.A1F(iA073);
                                    if (iA073 < 0) {
                                        break;
                                    } else {
                                        for (int i4 = 0; i4 < iA073; i4++) {
                                            abstractC30253EFc.A0o();
                                            String strA0l13 = null;
                                            Boolean boolA093 = null;
                                            String strA0l14 = null;
                                            while (true) {
                                                C58942lE c58942lEA0h14 = abstractC30253EFc.A0h();
                                                byte b14 = c58942lEA0h14.A00;
                                                if (b14 == 0) {
                                                    abstractC30253EFc.A0p();
                                                    H27 h27 = new H27();
                                                    h27.name = strA0l13;
                                                    h27.enabled = boolA093;
                                                    h27.title = strA0l14;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    if (strA0l13 == null) {
                                                        throw FEj.A02(h27, "Required field 'name' was not present! Struct: ");
                                                    }
                                                    if (boolA093 == null) {
                                                        throw FEj.A02(h27, "Required field 'enabled' was not present! Struct: ");
                                                    }
                                                    arrayListA1F3.add(h27);
                                                } else {
                                                    short s12 = c58942lEA0h14.A03;
                                                    if (s12 != 1) {
                                                        if (s12 != 2) {
                                                            if (s12 == 3 && b14 == 11) {
                                                                strA0l14 = abstractC30253EFc.A0l();
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b14);
                                                            }
                                                        } else if (b14 == 2) {
                                                            boolA093 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b14);
                                                        }
                                                    } else if (b14 == 11) {
                                                        strA0l13 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b14);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b13);
                                }
                            } else if (b13 == 2) {
                                boolA092 = AbstractC30253EFc.A09(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b13);
                            }
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c35782H1y;
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 64:
                if (c58942lE.A00 == A1b.A00) {
                    abstractC30253EFc.A0o();
                    HashMap mapA1H = null;
                    C35827H3r c35827H3rA008 = null;
                    Long lA0C9 = null;
                    Long lA0C10 = null;
                    String strA0l15 = null;
                    String strA0l16 = null;
                    while (true) {
                        C58942lE c58942lEA0h15 = abstractC30253EFc.A0h();
                        byte b15 = c58942lEA0h15.A00;
                        if (b15 == 0) {
                            abstractC30253EFc.A0p();
                            C35796H2m c35796H2m = new C35796H2m();
                            c35796H2m.threadKey = c35827H3rA008;
                            c35796H2m.threadConnectivityStatus = lA0C9;
                            c35796H2m.firstSenderID = lA0C10;
                            c35796H2m.subtitleType = strA0l15;
                            c35796H2m.subtitleParamsPayload = strA0l16;
                            c35796H2m.subtitleParams = mapA1H;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            h0p = c35796H2m;
                            if (c35827H3rA008 == null) {
                                throw FEj.A01(c35796H2m, "Required field 'threadKey' was not present! Struct: ");
                            }
                        } else {
                            switch (c58942lEA0h15.A03) {
                                case 1:
                                    if (b15 == 12) {
                                        c35827H3rA008 = C35827H3r.A00(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b15);
                                    }
                                case 2:
                                    if (b15 == 10) {
                                        lA0C9 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b15);
                                    }
                                case 3:
                                    if (b15 == 10) {
                                        lA0C10 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b15);
                                    }
                                case 4:
                                    if (b15 == 11) {
                                        strA0l15 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b15);
                                    }
                                case 5:
                                    if (b15 == 11) {
                                        strA0l16 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b15);
                                    }
                                case 6:
                                    if (b15 == 13) {
                                        int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                                        mapA1H = ECK.A1H(iA06 * 2);
                                        if (iA06 < 0) {
                                            break;
                                        } else {
                                            for (int i5 = 0; i5 < iA06; i5++) {
                                                AbstractC30253EFc.A0M(abstractC30253EFc, mapA1H);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b15);
                                    }
                                default:
                                    TIF.A00(abstractC30253EFc, b15);
                            }
                        }
                    }
                    AbstractC30253EFc.A0E();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 65:
                if (c58942lE.A00 == A0k.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l17 = null;
                    C35827H3r c35827H3rA009 = null;
                    String strA0l18 = null;
                    C35860H4y c35860H4y = null;
                    Long lA0C11 = null;
                    while (true) {
                        C58942lE c58942lEA0h16 = abstractC30253EFc.A0h();
                        byte b16 = c58942lEA0h16.A00;
                        if (b16 == 0) {
                            abstractC30253EFc.A0p();
                            H4T h4t = new H4T();
                            h4t.threadKey = c35827H3rA009;
                            h4t.bannerType = strA0l18;
                            h4t.singleViewData = c35860H4y;
                            h4t.banner_visible_end_time = lA0C11;
                            h4t.aggregatedTitle = strA0l17;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H4T.A00(h4t);
                            return h4t;
                        }
                        short s13 = c58942lEA0h16.A03;
                        if (s13 != 1) {
                            if (s13 != 2) {
                                if (s13 != 3) {
                                    if (s13 != 4) {
                                        if (s13 == 5 && b16 == 11) {
                                            strA0l17 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b16);
                                        }
                                    } else if (b16 == 10) {
                                        lA0C11 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b16);
                                    }
                                } else if (b16 == 12) {
                                    abstractC30253EFc.A0o();
                                    String strA0l19 = null;
                                    String strA0l20 = null;
                                    String strA0l21 = null;
                                    String strA0l22 = null;
                                    String strA0l23 = null;
                                    String strA0l24 = null;
                                    Long lA0C12 = null;
                                    Long lA0C13 = null;
                                    Long lA0C14 = null;
                                    C35766H1i c35766H1i = null;
                                    C35763H1f c35763H1f = null;
                                    while (true) {
                                        C58942lE c58942lEA0h17 = abstractC30253EFc.A0h();
                                        byte b17 = c58942lEA0h17.A00;
                                        if (b17 == 0) {
                                            abstractC30253EFc.A0p();
                                            c35860H4y = new C35860H4y();
                                            c35860H4y.f2009id = strA0l20;
                                            c35860H4y.icon_uri = strA0l21;
                                            c35860H4y.name = strA0l22;
                                            c35860H4y.action_uri = strA0l23;
                                            c35860H4y.primary_line = strA0l24;
                                            c35860H4y.end_time = lA0C12;
                                            c35860H4y.completed_steps = lA0C13;
                                            c35860H4y.total_steps = lA0C14;
                                            c35860H4y.button = c35766H1i;
                                            c35860H4y.phone_banner_data = c35763H1f;
                                            c35860H4y.max_app_version = strA0l19;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C35860H4y.A00(c35860H4y);
                                        } else {
                                            switch (c58942lEA0h17.A03) {
                                                case 1:
                                                    if (b17 == 11) {
                                                        strA0l20 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b17);
                                                    }
                                                case 2:
                                                    if (b17 == 11) {
                                                        strA0l21 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b17);
                                                    }
                                                case 3:
                                                    if (b17 == 11) {
                                                        strA0l22 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b17);
                                                    }
                                                case 4:
                                                    if (b17 == 11) {
                                                        strA0l23 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b17);
                                                    }
                                                case 5:
                                                    if (b17 == 11) {
                                                        strA0l24 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b17);
                                                    }
                                                case 6:
                                                    if (b17 == 10) {
                                                        lA0C12 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b17);
                                                    }
                                                case 7:
                                                    if (b17 == 10) {
                                                        lA0C13 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b17);
                                                    }
                                                case 8:
                                                    if (b17 == 10) {
                                                        lA0C14 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b17);
                                                    }
                                                case 9:
                                                    if (b17 == 12) {
                                                        abstractC30253EFc.A0o();
                                                        String strA0l25 = null;
                                                        String strA0l26 = null;
                                                        while (true) {
                                                            C58942lE c58942lEA0h18 = abstractC30253EFc.A0h();
                                                            byte b18 = c58942lEA0h18.A00;
                                                            if (b18 == 0) {
                                                                abstractC30253EFc.A0p();
                                                                c35766H1i = new C35766H1i();
                                                                c35766H1i.title = strA0l25;
                                                                c35766H1i.message_on_action = strA0l26;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                if (strA0l25 == null) {
                                                                    throw FEj.A01(c35766H1i, "Required field 'title' was not present! Struct: ");
                                                                }
                                                            } else {
                                                                short s14 = c58942lEA0h18.A03;
                                                                if (s14 != 1) {
                                                                    if (s14 == 2 && b18 == 11) {
                                                                        strA0l26 = abstractC30253EFc.A0l();
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b18);
                                                                    }
                                                                } else if (b18 == 11) {
                                                                    strA0l25 = abstractC30253EFc.A0l();
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b18);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b17);
                                                    }
                                                    break;
                                                case 10:
                                                    if (b17 == 12) {
                                                        abstractC30253EFc.A0o();
                                                        String strA0l27 = null;
                                                        String strA0l28 = null;
                                                        while (true) {
                                                            C58942lE c58942lEA0h19 = abstractC30253EFc.A0h();
                                                            byte b19 = c58942lEA0h19.A00;
                                                            if (b19 == 0) {
                                                                abstractC30253EFc.A0p();
                                                                c35763H1f = new C35763H1f();
                                                                c35763H1f.phone_number = strA0l27;
                                                                c35763H1f.page_name = strA0l28;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                if (strA0l27 == null) {
                                                                    throw FEj.A02(c35763H1f, "Required field 'phone_number' was not present! Struct: ");
                                                                }
                                                                if (strA0l28 == null) {
                                                                    throw FEj.A02(c35763H1f, "Required field 'page_name' was not present! Struct: ");
                                                                }
                                                            } else {
                                                                short s15 = c58942lEA0h19.A03;
                                                                if (s15 != 1) {
                                                                    if (s15 == 2 && b19 == 11) {
                                                                        strA0l28 = abstractC30253EFc.A0l();
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b19);
                                                                    }
                                                                } else if (b19 == 11) {
                                                                    strA0l27 = abstractC30253EFc.A0l();
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b19);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b17);
                                                    }
                                                    break;
                                                case 11:
                                                    if (b17 == 11) {
                                                        strA0l19 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b17);
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b17);
                                            }
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b16);
                                }
                            } else if (b16 == 11) {
                                strA0l18 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b16);
                            }
                        } else if (b16 == 12) {
                            c35827H3rA009 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b16);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 66:
                if (c58942lE.A00 == A0W.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0010 = null;
                    Long lA0C15 = null;
                    FP7 fp7 = null;
                    while (true) {
                        C58942lE c58942lEA0h20 = abstractC30253EFc.A0h();
                        byte b20 = c58942lEA0h20.A00;
                        if (b20 == 0) {
                            abstractC30253EFc.A0p();
                            C35832H3w c35832H3w = new C35832H3w();
                            c35832H3w.threadKey = c35827H3rA0010;
                            c35832H3w.livingRoomId = lA0C15;
                            c35832H3w.event = fp7;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C35832H3w.A00(c35832H3w);
                            return c35832H3w;
                        }
                        short s16 = c58942lEA0h20.A03;
                        if (s16 != 1) {
                            if (s16 != 2) {
                                if (s16 == 3 && b20 == 8) {
                                    int iA0f2 = abstractC30253EFc.A0f();
                                    fp7 = iA0f2 != 0 ? iA0f2 != 1 ? null : FP7.END : FP7.CREATE;
                                } else {
                                    TIF.A00(abstractC30253EFc, b20);
                                }
                            } else if (b20 == 10) {
                                lA0C15 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b20);
                            }
                        } else if (b20 == 12) {
                            c35827H3rA0010 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b20);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 67:
                if (c58942lE.A00 == A1O.A00) {
                    abstractC30253EFc.A0o();
                    Boolean boolA094 = null;
                    C35827H3r c35827H3rA0011 = null;
                    String strA0l29 = null;
                    Long lA0C16 = null;
                    Long lA0C17 = null;
                    Long lA0C18 = null;
                    String strA0l30 = null;
                    Boolean boolA095 = null;
                    while (true) {
                        C58942lE c58942lEA0h21 = abstractC30253EFc.A0h();
                        byte b21 = c58942lEA0h21.A00;
                        if (b21 == 0) {
                            abstractC30253EFc.A0p();
                            C35847H4l c35847H4l = new C35847H4l();
                            c35847H4l.threadKey = c35827H3rA0011;
                            c35847H4l.messageID = strA0l29;
                            c35847H4l.deletionTimestamp = lA0C16;
                            c35847H4l.senderID = lA0C17;
                            c35847H4l.messageTimestamp = lA0C18;
                            c35847H4l.tombstoneText = strA0l30;
                            c35847H4l.shouldHideTombstone = boolA095;
                            c35847H4l.shouldRetainThreadIfEmpty = boolA094;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C35847H4l.A00(c35847H4l);
                            return c35847H4l;
                        }
                        switch (c58942lEA0h21.A03) {
                            case 1:
                                if (b21 == 12) {
                                    c35827H3rA0011 = C35827H3r.A00(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b21);
                                    break;
                                }
                            case 2:
                                if (b21 == 11) {
                                    strA0l29 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b21);
                                    break;
                                }
                            case 3:
                                if (b21 == 10) {
                                    lA0C16 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b21);
                                    break;
                                }
                            case 4:
                                if (b21 == 10) {
                                    lA0C17 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b21);
                                    break;
                                }
                            case 5:
                                if (b21 == 10) {
                                    lA0C18 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b21);
                                    break;
                                }
                            case 6:
                                if (b21 == 11) {
                                    strA0l30 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b21);
                                    break;
                                }
                            case 7:
                                if (b21 == 2) {
                                    boolA095 = AbstractC30253EFc.A09(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b21);
                                    break;
                                }
                            case 8:
                                if (b21 == 2) {
                                    boolA094 = AbstractC30253EFc.A09(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b21);
                                    break;
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b21);
                                break;
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 68:
                if (c58942lE.A00 == A0Y.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C19 = null;
                    C35827H3r c35827H3rA0012 = null;
                    String strA0l31 = null;
                    String strA0l32 = null;
                    Boolean boolA096 = null;
                    Long lA0C20 = null;
                    while (true) {
                        C58942lE c58942lEA0h22 = abstractC30253EFc.A0h();
                        byte b22 = c58942lEA0h22.A00;
                        if (b22 == 0) {
                            abstractC30253EFc.A0p();
                            C35793H2j c35793H2j = new C35793H2j();
                            c35793H2j.threadKey = c35827H3rA0012;
                            c35793H2j.bannerTitle = strA0l31;
                            c35793H2j.bannerSubtitle = strA0l32;
                            c35793H2j.bannerEnabled = boolA096;
                            c35793H2j.programID = lA0C20;
                            c35793H2j.groupID = lA0C19;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            h0p = c35793H2j;
                            if (c35827H3rA0012 == null) {
                                throw FEj.A01(c35793H2j, "Required field 'threadKey' was not present! Struct: ");
                            }
                            return h0p;
                        }
                        switch (c58942lEA0h22.A03) {
                            case 1:
                                if (b22 == 12) {
                                    c35827H3rA0012 = C35827H3r.A00(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b22);
                                    break;
                                }
                            case 2:
                                if (b22 == 11) {
                                    strA0l31 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b22);
                                    break;
                                }
                            case 3:
                                if (b22 == 11) {
                                    strA0l32 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b22);
                                    break;
                                }
                            case 4:
                                if (b22 == 2) {
                                    boolA096 = AbstractC30253EFc.A09(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b22);
                                    break;
                                }
                            case 5:
                                if (b22 == 10) {
                                    lA0C20 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b22);
                                    break;
                                }
                            case 6:
                                if (b22 == 10) {
                                    lA0C19 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b22);
                                    break;
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b22);
                                break;
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 69:
                if (c58942lE.A00 == A1B.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0013 = null;
                    Boolean boolA097 = null;
                    while (true) {
                        C58942lE c58942lEA0h23 = abstractC30253EFc.A0h();
                        byte b23 = c58942lEA0h23.A00;
                        if (b23 == 0) {
                            abstractC30253EFc.A0p();
                            H1J h1j = new H1J();
                            h1j.threadKey = c35827H3rA0013;
                            h1j.unSubscribeStatus = boolA097;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (c35827H3rA0013 == null) {
                                throw FEj.A00(h1j);
                            }
                            if (boolA097 != null) {
                                return h1j;
                            }
                            throw FEj.A02(h1j, "Required field 'unSubscribeStatus' was not present! Struct: ");
                        }
                        short s17 = c58942lEA0h23.A03;
                        if (s17 != 1) {
                            if (s17 == 2 && b23 == 2) {
                                boolA097 = AbstractC30253EFc.A09(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b23);
                            }
                        } else if (b23 == 12) {
                            c35827H3rA0013 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b23);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 70:
                if (c58942lE.A00 == A1S.A00) {
                    abstractC30253EFc.A0o();
                    C35838H4c c35838H4cA002 = null;
                    String strA0l33 = null;
                    Long lA0C21 = null;
                    String strA0l34 = null;
                    ArrayList arrayListA1F4 = null;
                    ArrayList arrayListA1F5 = null;
                    ArrayList arrayListA1F6 = null;
                    ArrayList arrayListA1F7 = null;
                    H4C h4cA002 = null;
                    while (true) {
                        C58942lE c58942lEA0h24 = abstractC30253EFc.A0h();
                        byte b24 = c58942lEA0h24.A00;
                        if (b24 == 0) {
                            abstractC30253EFc.A0p();
                            H3B h3b = new H3B();
                            h3b.payload = strA0l33;
                            h3b.ttlMilliseconds = lA0C21;
                            h3b.type = strA0l34;
                            h3b.blacklistedEndpoints = arrayListA1F4;
                            h3b.whitelistedEndpoints = arrayListA1F5;
                            h3b.blacklistedAppIds = arrayListA1F6;
                            h3b.whitelisteAppIds = arrayListA1F7;
                            h3b.sessionFilter = h4cA002;
                            h3b.messageInfo = c35838H4cA002;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (strA0l33 == null) {
                                throw FEj.A02(h3b, "Required field 'payload' was not present! Struct: ");
                            }
                            if (strA0l34 != null) {
                                return h3b;
                            }
                            throw FEj.A02(h3b, "Required field 'type' was not present! Struct: ");
                        }
                        int i6 = 0;
                        switch (c58942lEA0h24.A03) {
                            case 1:
                                if (b24 == 11) {
                                    strA0l33 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                }
                            case 2:
                                if (b24 == 10) {
                                    lA0C21 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                }
                            case 3:
                                if (b24 == 11) {
                                    strA0l34 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                }
                            case 4:
                                if (b24 == 15) {
                                    int iA074 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F4 = ECK.A1F(iA074);
                                    if (iA074 < 0) {
                                        break;
                                    } else {
                                        while (i6 < iA074) {
                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F4);
                                            i6++;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                }
                            case 5:
                                if (b24 == 15) {
                                    int iA075 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F5 = ECK.A1F(iA075);
                                    if (iA075 < 0) {
                                        break;
                                    } else {
                                        while (i6 < iA075) {
                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F5);
                                            i6++;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                }
                            case 6:
                                if (b24 == 15) {
                                    int iA076 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F6 = ECK.A1F(iA076);
                                    if (iA076 < 0) {
                                        break;
                                    } else {
                                        while (i6 < iA076) {
                                            AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F6);
                                            i6++;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                }
                            case 7:
                                if (b24 == 15) {
                                    int iA077 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F7 = ECK.A1F(iA077);
                                    if (iA077 < 0) {
                                        break;
                                    } else {
                                        while (i6 < iA077) {
                                            AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F7);
                                            i6++;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                }
                            case 8:
                                if (b24 == 12) {
                                    h4cA002 = H4C.A00(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                }
                            case 9:
                                if (b24 == 12) {
                                    c35838H4cA002 = C35838H4c.A00(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b24);
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 71:
                if (c58942lE.A00 == A0j.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0014 = null;
                    String strA0l35 = null;
                    Boolean boolA098 = null;
                    while (true) {
                        C58942lE c58942lEA0h25 = abstractC30253EFc.A0h();
                        byte b25 = c58942lEA0h25.A00;
                        if (b25 == 0) {
                            abstractC30253EFc.A0p();
                            C35835H3z c35835H3z = new C35835H3z();
                            c35835H3z.threadKey = c35827H3rA0014;
                            c35835H3z.eventType = strA0l35;
                            c35835H3z.isEligible = boolA098;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C35835H3z.A00(c35835H3z);
                            return c35835H3z;
                        }
                        short s18 = c58942lEA0h25.A03;
                        if (s18 != 1) {
                            if (s18 != 2) {
                                if (s18 == 3 && b25 == 2) {
                                    boolA098 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b25);
                                }
                            } else if (b25 == 11) {
                                strA0l35 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b25);
                            }
                        } else if (b25 == 12) {
                            c35827H3rA0014 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b25);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 72:
                if (c58942lE.A00 == A1W.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0015 = null;
                    Boolean boolA099 = null;
                    while (true) {
                        C58942lE c58942lEA0h26 = abstractC30253EFc.A0h();
                        byte b26 = c58942lEA0h26.A00;
                        if (b26 == 0) {
                            abstractC30253EFc.A0p();
                            H1Q h1q = new H1Q();
                            h1q.threadKey = c35827H3rA0015;
                            h1q.shouldShowInviteScreen = boolA099;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (c35827H3rA0015 == null) {
                                throw FEj.A00(h1q);
                            }
                            if (boolA099 != null) {
                                return h1q;
                            }
                            throw FEj.A02(h1q, "Required field 'shouldShowInviteScreen' was not present! Struct: ");
                        }
                        short s19 = c58942lEA0h26.A03;
                        if (s19 != 1) {
                            if (s19 == 2 && b26 == 2) {
                                boolA099 = AbstractC30253EFc.A09(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b26);
                            }
                        } else if (b26 == 12) {
                            c35827H3rA0015 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b26);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 73:
                if (c58942lE.A00 == A0g.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0016 = null;
                    Boolean boolA0910 = null;
                    String strA0l36 = null;
                    String strA0l37 = null;
                    Double dValueOf2 = null;
                    Long lA0C22 = null;
                    String strA0l38 = null;
                    String strA0l39 = null;
                    String strA0l40 = null;
                    String strA0l41 = null;
                    String strA0l42 = null;
                    String strA0l43 = null;
                    String strA0l44 = null;
                    String strA0l45 = null;
                    String strA0l46 = null;
                    String strA0l47 = null;
                    while (true) {
                        C58942lE c58942lEA0h27 = abstractC30253EFc.A0h();
                        byte b27 = c58942lEA0h27.A00;
                        if (b27 == 0) {
                            abstractC30253EFc.A0p();
                            H5B h5b = new H5B();
                            h5b.threadkey = c35827H3rA0016;
                            h5b.isEligible = boolA0910;
                            h5b.conversionType = strA0l36;
                            h5b.currencyCode = strA0l37;
                            h5b.currencyAmount = dValueOf2;
                            h5b.timestamp = lA0C22;
                            h5b.classifier = strA0l38;
                            h5b.pageReply = strA0l39;
                            h5b.icebreakerKey = strA0l40;
                            h5b.icebreakerMessage = strA0l41;
                            h5b.triggerId = strA0l42;
                            h5b.upsellTitle = strA0l43;
                            h5b.upsellDescription = strA0l44;
                            h5b.upsellPrimaryButtonText = strA0l45;
                            h5b.upsellSecondaryButtonText = strA0l46;
                            h5b.upsellPrimaryButtonUri = strA0l47;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H5B.A00(h5b);
                            return h5b;
                        }
                        switch (c58942lEA0h27.A03) {
                            case 1:
                                if (b27 == 12) {
                                    c35827H3rA0016 = C35827H3r.A00(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 2:
                                if (b27 == 2) {
                                    boolA0910 = AbstractC30253EFc.A09(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 3:
                                if (b27 == 11) {
                                    strA0l36 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 4:
                                if (b27 == 11) {
                                    strA0l37 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 5:
                                if (b27 == 4) {
                                    dValueOf2 = Double.valueOf(abstractC30253EFc.A0d());
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 6:
                                if (b27 == 10) {
                                    lA0C22 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 7:
                                if (b27 == 11) {
                                    strA0l38 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 8:
                                if (b27 == 11) {
                                    strA0l39 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 9:
                                if (b27 == 11) {
                                    strA0l40 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 10:
                                if (b27 == 11) {
                                    strA0l41 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 11:
                                if (b27 == 11) {
                                    strA0l42 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 12:
                                if (b27 == 11) {
                                    strA0l43 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 13:
                                if (b27 == 11) {
                                    strA0l44 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 14:
                                if (b27 == 11) {
                                    strA0l45 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 15:
                                if (b27 == 11) {
                                    strA0l46 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            case 16:
                                if (b27 == 11) {
                                    strA0l47 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                    break;
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b27);
                                break;
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 74:
                if (c58942lE.A00 == A1t.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0017 = null;
                    String strA0l48 = null;
                    Boolean boolA0911 = null;
                    while (true) {
                        C58942lE c58942lEA0h28 = abstractC30253EFc.A0h();
                        byte b28 = c58942lEA0h28.A00;
                        if (b28 == 0) {
                            abstractC30253EFc.A0p();
                            H48 h48 = new H48();
                            h48.threadKey = c35827H3rA0017;
                            h48.messageId = strA0l48;
                            h48.isSaved = boolA0911;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H48.A00(h48);
                            return h48;
                        }
                        short s20 = c58942lEA0h28.A03;
                        if (s20 != 1) {
                            if (s20 != 2) {
                                if (s20 == 3 && b28 == 2) {
                                    boolA0911 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b28);
                                }
                            } else if (b28 == 11) {
                                strA0l48 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b28);
                            }
                        } else if (b28 == 12) {
                            c35827H3rA0017 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b28);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 75:
                if (c58942lE.A00 == A1f.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0018 = null;
                    String strA0l49 = null;
                    Long lA0C23 = null;
                    EnumC32546FOw enumC32546FOw = null;
                    while (true) {
                        C58942lE c58942lEA0h29 = abstractC30253EFc.A0h();
                        byte b29 = c58942lEA0h29.A00;
                        if (b29 == 0) {
                            abstractC30253EFc.A0p();
                            H4K h4k = new H4K();
                            h4k.threadKey = c35827H3rA0018;
                            h4k.messageId = strA0l49;
                            h4k.participantId = lA0C23;
                            h4k.answer = enumC32546FOw;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H4K.A00(h4k);
                            return h4k;
                        }
                        short s21 = c58942lEA0h29.A03;
                        if (s21 != 1) {
                            if (s21 != 2) {
                                if (s21 != 3) {
                                    if (s21 == 4 && b29 == 8) {
                                        int iA0f3 = abstractC30253EFc.A0f();
                                        enumC32546FOw = iA0f3 != 1 ? iA0f3 != 2 ? null : EnumC32546FOw.SECOND : EnumC32546FOw.FIRST;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b29);
                                    }
                                } else if (b29 == 10) {
                                    lA0C23 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b29);
                                }
                            } else if (b29 == 11) {
                                strA0l49 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b29);
                            }
                        } else if (b29 == 12) {
                            c35827H3rA0018 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b29);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 76:
                if (c58942lE.A00 == A0d.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0019 = null;
                    String strA0l50 = null;
                    H5G h5gA00 = null;
                    while (true) {
                        C58942lE c58942lEA0h30 = abstractC30253EFc.A0h();
                        byte b30 = c58942lEA0h30.A00;
                        if (b30 == 0) {
                            abstractC30253EFc.A0p();
                            C35834H3y c35834H3y = new C35834H3y();
                            c35834H3y.threadKey = c35827H3rA0019;
                            c35834H3y.messageId = strA0l50;
                            c35834H3y.transcription = h5gA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C35834H3y.A00(c35834H3y);
                            return c35834H3y;
                        }
                        short s22 = c58942lEA0h30.A03;
                        if (s22 != 1) {
                            if (s22 != 2) {
                                if (s22 == 3 && b30 == 12) {
                                    h5gA00 = H5G.A00(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b30);
                                }
                            } else if (b30 == 11) {
                                strA0l50 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b30);
                            }
                        } else if (b30 == 12) {
                            c35827H3rA0019 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b30);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 77:
                if (c58942lE.A00 == A14.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l51 = null;
                    C35827H3r c35827H3rA0020 = null;
                    String strA0l52 = null;
                    Long lA0C24 = null;
                    Boolean boolA0912 = null;
                    while (true) {
                        C58942lE c58942lEA0h31 = abstractC30253EFc.A0h();
                        byte b31 = c58942lEA0h31.A00;
                        if (b31 == 0) {
                            abstractC30253EFc.A0p();
                            H4V h4v = new H4V();
                            h4v.threadKey = c35827H3rA0020;
                            h4v.messageId = strA0l52;
                            h4v.imageId = lA0C24;
                            h4v.shouldShow = boolA0912;
                            h4v.blurredImageUri = strA0l51;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H4V.A00(h4v);
                            return h4v;
                        }
                        short s23 = c58942lEA0h31.A03;
                        if (s23 != 1) {
                            if (s23 != 2) {
                                if (s23 != 3) {
                                    if (s23 != 4) {
                                        if (s23 == 5 && b31 == 11) {
                                            strA0l51 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b31);
                                        }
                                    } else if (b31 == 2) {
                                        boolA0912 = AbstractC30253EFc.A09(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b31);
                                    }
                                } else if (b31 == 10) {
                                    lA0C24 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b31);
                                }
                            } else if (b31 == 11) {
                                strA0l52 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b31);
                            }
                        } else if (b31 == 12) {
                            c35827H3rA0020 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b31);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 78:
                if (c58942lE.A00 == A0P.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0021 = null;
                    String strA0l53 = null;
                    while (true) {
                        C58942lE c58942lEA0h32 = abstractC30253EFc.A0h();
                        byte b32 = c58942lEA0h32.A00;
                        if (b32 == 0) {
                            abstractC30253EFc.A0p();
                            H13 h13 = new H13();
                            h13.threadKey = c35827H3rA0021;
                            h13.messageID = strA0l53;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (c35827H3rA0021 == null) {
                                throw FEj.A00(h13);
                            }
                            if (strA0l53 != null) {
                                return h13;
                            }
                            throw FEj.A02(h13, "Required field 'messageID' was not present! Struct: ");
                        }
                        short s24 = c58942lEA0h32.A03;
                        if (s24 != 1) {
                            if (s24 == 2 && b32 == 11) {
                                strA0l53 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b32);
                            }
                        } else if (b32 == 12) {
                            c35827H3rA0021 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b32);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 79:
                if (c58942lE.A00 == A21.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0022 = null;
                    String strA0l54 = null;
                    C35772H1o c35772H1o = null;
                    while (true) {
                        C58942lE c58942lEA0h33 = abstractC30253EFc.A0h();
                        byte b33 = c58942lEA0h33.A00;
                        if (b33 == 0) {
                            abstractC30253EFc.A0p();
                            H4A h4a = new H4A();
                            h4a.threadKey = c35827H3rA0022;
                            h4a.messageId = strA0l54;
                            h4a.suggestionsData = c35772H1o;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H4A.A00(h4a);
                            return h4a;
                        }
                        short s25 = c58942lEA0h33.A03;
                        if (s25 != 1) {
                            if (s25 != 2) {
                                if (s25 == 3 && b33 == 12) {
                                    abstractC30253EFc.A0o();
                                    ArrayList arrayListA1F8 = null;
                                    ArrayList arrayListA1F9 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h34 = abstractC30253EFc.A0h();
                                        byte b34 = c58942lEA0h34.A00;
                                        if (b34 == 0) {
                                            abstractC30253EFc.A0p();
                                            c35772H1o = new C35772H1o();
                                            c35772H1o.suggestions = arrayListA1F8;
                                            c35772H1o.replies = arrayListA1F9;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (arrayListA1F8 == null) {
                                                throw FEj.A01(c35772H1o, "Required field 'suggestions' was not present! Struct: ");
                                            }
                                        } else {
                                            short s26 = c58942lEA0h34.A03;
                                            int i7 = 0;
                                            if (s26 != 1) {
                                                if (s26 == 2 && b34 == 15) {
                                                    int iA078 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F9 = ECK.A1F(iA078);
                                                    if (iA078 >= 0) {
                                                        while (i7 < iA078) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F9);
                                                            i7++;
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b34);
                                                }
                                            } else if (b34 == 15) {
                                                int iA079 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                arrayListA1F8 = ECK.A1F(iA079);
                                                if (iA079 >= 0) {
                                                    while (i7 < iA079) {
                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F8);
                                                        i7++;
                                                    }
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b34);
                                            }
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b33);
                                }
                            } else if (b33 == 11) {
                                strA0l54 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b33);
                            }
                        } else if (b33 == 12) {
                            c35827H3rA0022 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b33);
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 80:
                if (c58942lE.A00 == A1q.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0023 = null;
                    C35764H1g c35764H1g = null;
                    FPA fpa = null;
                    Long lA0C25 = null;
                    while (true) {
                        C58942lE c58942lEA0h35 = abstractC30253EFc.A0h();
                        byte b35 = c58942lEA0h35.A00;
                        if (b35 == 0) {
                            abstractC30253EFc.A0p();
                            H4M h4m = new H4M();
                            h4m.threadKey = c35827H3rA0023;
                            h4m.pinnedMessage = c35764H1g;
                            h4m.pinnedMessageAction = fpa;
                            h4m.actorFbid = lA0C25;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H4M.A00(h4m);
                            return h4m;
                        }
                        short s27 = c58942lEA0h35.A03;
                        if (s27 != 1) {
                            if (s27 != 2) {
                                if (s27 != 3) {
                                    if (s27 == 4 && b35 == 10) {
                                        lA0C25 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b35);
                                    }
                                } else if (b35 == 8) {
                                    int iA0f4 = abstractC30253EFc.A0f();
                                    fpa = iA0f4 != 0 ? iA0f4 != 1 ? null : FPA.UNPIN : FPA.PIN;
                                } else {
                                    TIF.A00(abstractC30253EFc, b35);
                                }
                            } else if (b35 == 12) {
                                abstractC30253EFc.A0o();
                                String strA0l55 = null;
                                Long lA0C26 = null;
                                while (true) {
                                    C58942lE c58942lEA0h36 = abstractC30253EFc.A0h();
                                    byte b36 = c58942lEA0h36.A00;
                                    if (b36 == 0) {
                                        abstractC30253EFc.A0p();
                                        c35764H1g = new C35764H1g();
                                        c35764H1g.pinnedMessageId = strA0l55;
                                        c35764H1g.timestamp = lA0C26;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        if (strA0l55 == null) {
                                            throw FEj.A02(c35764H1g, "Required field 'pinnedMessageId' was not present! Struct: ");
                                        }
                                        if (lA0C26 == null) {
                                            throw FEj.A02(c35764H1g, "Required field 'timestamp' was not present! Struct: ");
                                        }
                                    } else {
                                        short s28 = c58942lEA0h36.A03;
                                        if (s28 != 1) {
                                            if (s28 == 2 && b36 == 10) {
                                                lA0C26 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b36);
                                            }
                                        } else if (b36 == 11) {
                                            strA0l55 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b36);
                                        }
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b35);
                            }
                        } else if (b35 == 12) {
                            c35827H3rA0023 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b35);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 81:
                if (c58942lE.A00 == A0I.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C27 = null;
                    Long lA0C28 = null;
                    while (true) {
                        C58942lE c58942lEA0h37 = abstractC30253EFc.A0h();
                        byte b37 = c58942lEA0h37.A00;
                        if (b37 == 0) {
                            abstractC30253EFc.A0p();
                            C35756H0y c35756H0y = new C35756H0y();
                            c35756H0y.fbid = lA0C27;
                            c35756H0y.globalMuteUntil = lA0C28;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (lA0C27 == null) {
                                throw FEj.A02(c35756H0y, "Required field 'fbid' was not present! Struct: ");
                            }
                            if (lA0C28 != null) {
                                return c35756H0y;
                            }
                            throw FEj.A02(c35756H0y, "Required field 'globalMuteUntil' was not present! Struct: ");
                        }
                        short s29 = c58942lEA0h37.A03;
                        if (s29 != 1) {
                            if (s29 == 2 && b37 == 10) {
                                lA0C28 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b37);
                            }
                        } else if (b37 == 10) {
                            lA0C27 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b37);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 82:
                if (c58942lE.A00 == A1Z.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C29 = null;
                    while (true) {
                        C58942lE c58942lEA0h38 = abstractC30253EFc.A0h();
                        byte b38 = c58942lEA0h38.A00;
                        if (b38 == 0) {
                            abstractC30253EFc.A0p();
                            H0X h0x = new H0X();
                            h0x.adminId = lA0C29;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            h0p = h0x;
                            if (lA0C29 == null) {
                                throw FEj.A01(h0x, "Required field 'adminId' was not present! Struct: ");
                            }
                            return h0p;
                        }
                        if (c58942lEA0h38.A03 == 1 && b38 == 10) {
                            lA0C29 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b38);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 83:
                if (c58942lE.A00 == A1v.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0024 = null;
                    Long lA0C30 = null;
                    Boolean boolA0913 = null;
                    while (true) {
                        C58942lE c58942lEA0h39 = abstractC30253EFc.A0h();
                        byte b39 = c58942lEA0h39.A00;
                        if (b39 == 0) {
                            abstractC30253EFc.A0p();
                            H49 h49 = new H49();
                            h49.threadKey = c35827H3rA0024;
                            h49.actorFbId = lA0C30;
                            h49.isDisappearingMode = boolA0913;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H49.A00(h49);
                            return h49;
                        }
                        short s30 = c58942lEA0h39.A03;
                        if (s30 != 1) {
                            if (s30 != 2) {
                                if (s30 == 3 && b39 == 2) {
                                    boolA0913 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b39);
                                }
                            } else if (b39 == 10) {
                                lA0C30 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b39);
                            }
                        } else if (b39 == 12) {
                            c35827H3rA0024 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b39);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 84:
                if (c58942lE.A00 == A1K.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0025 = null;
                    String strA0l56 = null;
                    C32387FEp c32387FEp = null;
                    while (true) {
                        C58942lE c58942lEA0h40 = abstractC30253EFc.A0h();
                        byte b40 = c58942lEA0h40.A00;
                        if (b40 == 0) {
                            abstractC30253EFc.A0p();
                            H22 h22 = new H22();
                            h22.threadKey = c35827H3rA0025;
                            h22.messageId = strA0l56;
                            h22.violation = c32387FEp;
                            c35782H1y = h22;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35782H1y;
                        }
                        short s31 = c58942lEA0h40.A03;
                        if (s31 != 1) {
                            if (s31 != 2) {
                                if (s31 == 3 && b40 == 12) {
                                    c32387FEp = new C32387FEp();
                                    c32387FEp.A08(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b40);
                                }
                            } else if (b40 == 11) {
                                strA0l56 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b40);
                            }
                        } else if (b40 == 12) {
                            c35827H3rA0025 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b40);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 85:
                if (c58942lE.A00 == A0h.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l57 = null;
                    C35827H3r c35827H3rA0026 = null;
                    String strA0l58 = null;
                    String strA0l59 = null;
                    Long lA0C31 = null;
                    String strA0l60 = null;
                    while (true) {
                        C58942lE c58942lEA0h41 = abstractC30253EFc.A0h();
                        byte b41 = c58942lEA0h41.A00;
                        if (b41 == 0) {
                            abstractC30253EFc.A0p();
                            C35840H4e c35840H4e = new C35840H4e();
                            c35840H4e.threadkey = c35827H3rA0026;
                            c35840H4e.suggestionType = strA0l58;
                            c35840H4e.suggestionContent = strA0l59;
                            c35840H4e.triggeredTimestamp = lA0C31;
                            c35840H4e.triggerId = strA0l60;
                            c35840H4e.suggestionTitle = strA0l57;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C35840H4e.A00(c35840H4e);
                            return c35840H4e;
                        }
                        switch (c58942lEA0h41.A03) {
                            case 1:
                                if (b41 == 12) {
                                    c35827H3rA0026 = C35827H3r.A00(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b41);
                                    break;
                                }
                            case 2:
                                if (b41 == 11) {
                                    strA0l58 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b41);
                                    break;
                                }
                            case 3:
                                if (b41 == 11) {
                                    strA0l59 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b41);
                                    break;
                                }
                            case 4:
                                if (b41 == 10) {
                                    lA0C31 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b41);
                                    break;
                                }
                            case 5:
                                if (b41 == 11) {
                                    strA0l60 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b41);
                                    break;
                                }
                            case 6:
                                if (b41 == 11) {
                                    strA0l57 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b41);
                                    break;
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b41);
                                break;
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 86:
                if (c58942lE.A00 == A0v.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0027 = null;
                    Long lA0C32 = null;
                    while (true) {
                        C58942lE c58942lEA0h42 = abstractC30253EFc.A0h();
                        byte b42 = c58942lEA0h42.A00;
                        if (b42 == 0) {
                            abstractC30253EFc.A0p();
                            H1C h1c = new H1C();
                            h1c.threadKey = c35827H3rA0027;
                            h1c.muteUntil = lA0C32;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            h0p = h1c;
                            if (c35827H3rA0027 == null) {
                                throw FEj.A01(h1c, "Required field 'threadKey' was not present! Struct: ");
                            }
                            return h0p;
                        }
                        short s32 = c58942lEA0h42.A03;
                        if (s32 != 1) {
                            if (s32 == 2 && b42 == 10) {
                                lA0C32 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b42);
                            }
                        } else if (b42 == 12) {
                            c35827H3rA0027 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b42);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 87:
                if (c58942lE.A00 == A11.A00) {
                    return H5J.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 88:
                if (c58942lE.A00 == A1M.A00) {
                    return H5L.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 89:
                if (c58942lE.A00 == A0z.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0028 = null;
                    Boolean boolA0914 = null;
                    while (true) {
                        C58942lE c58942lEA0h43 = abstractC30253EFc.A0h();
                        byte b43 = c58942lEA0h43.A00;
                        if (b43 == 0) {
                            abstractC30253EFc.A0p();
                            H1G h1g = new H1G();
                            h1g.threadKey = c35827H3rA0028;
                            h1g.hasSeen = boolA0914;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (c35827H3rA0028 == null) {
                                throw FEj.A00(h1g);
                            }
                            if (boolA0914 != null) {
                                return h1g;
                            }
                            throw FEj.A02(h1g, "Required field 'hasSeen' was not present! Struct: ");
                        }
                        short s33 = c58942lEA0h43.A03;
                        if (s33 != 1) {
                            if (s33 == 2 && b43 == 2) {
                                boolA0914 = AbstractC30253EFc.A09(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b43);
                            }
                        } else if (b43 == 12) {
                            c35827H3rA0028 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b43);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                if (c58942lE.A00 == A1w.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0029 = null;
                    String strA0l61 = null;
                    while (true) {
                        C58942lE c58942lEA0h44 = abstractC30253EFc.A0h();
                        byte b44 = c58942lEA0h44.A00;
                        if (b44 == 0) {
                            abstractC30253EFc.A0p();
                            H1X h1x = new H1X();
                            h1x.threadKey = c35827H3rA0029;
                            h1x.emoji = strA0l61;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            h0p = h1x;
                            if (c35827H3rA0029 == null) {
                                throw FEj.A01(h1x, "Required field 'threadKey' was not present! Struct: ");
                            }
                            return h0p;
                        }
                        short s34 = c58942lEA0h44.A03;
                        if (s34 != 1) {
                            if (s34 == 2 && b44 == 11) {
                                strA0l61 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b44);
                            }
                        } else if (b44 == 12) {
                            c35827H3rA0029 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b44);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 91:
                if (c58942lE.A00 == A0K.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C33 = null;
                    EnumC32547FOx enumC32547FOx = null;
                    Long lA0C34 = null;
                    while (true) {
                        C58942lE c58942lEA0h45 = abstractC30253EFc.A0h();
                        byte b45 = c58942lEA0h45.A00;
                        if (b45 == 0) {
                            abstractC30253EFc.A0p();
                            C35780H1w c35780H1w = new C35780H1w();
                            c35780H1w.fbid = lA0C33;
                            c35780H1w.type = enumC32547FOx;
                            c35780H1w.globalMuteUntil = lA0C34;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (lA0C33 == null) {
                                throw FEj.A02(c35780H1w, "Required field 'fbid' was not present! Struct: ");
                            }
                            if (enumC32547FOx != null) {
                                return c35780H1w;
                            }
                            throw FEj.A02(c35780H1w, "Required field 'type' was not present! Struct: ");
                        }
                        short s35 = c58942lEA0h45.A03;
                        if (s35 != 1) {
                            if (s35 != 2) {
                                if (s35 == 3 && b45 == 10) {
                                    lA0C34 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b45);
                                }
                            } else if (b45 == 8) {
                                int iA0f5 = abstractC30253EFc.A0f();
                                enumC32547FOx = iA0f5 != 0 ? iA0f5 != 1 ? null : EnumC32547FOx.INCLUDE_IN_SWITCH_ACCOUNT_BADGES : EnumC32547FOx.MUTE_UNTIL;
                            } else {
                                TIF.A00(abstractC30253EFc, b45);
                            }
                        } else if (b45 == 10) {
                            lA0C33 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b45);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 92:
                if (c58942lE.A00 == A0J.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C35 = null;
                    Boolean boolA0915 = null;
                    while (true) {
                        C58942lE c58942lEA0h46 = abstractC30253EFc.A0h();
                        byte b46 = c58942lEA0h46.A00;
                        if (b46 == 0) {
                            abstractC30253EFc.A0p();
                            C35757H0z c35757H0z = new C35757H0z();
                            c35757H0z.fbid = lA0C35;
                            c35757H0z.settingEnabled = boolA0915;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (lA0C35 == null) {
                                throw FEj.A02(c35757H0z, "Required field 'fbid' was not present! Struct: ");
                            }
                            if (boolA0915 != null) {
                                return c35757H0z;
                            }
                            throw FEj.A02(c35757H0z, "Required field 'settingEnabled' was not present! Struct: ");
                        }
                        short s36 = c58942lEA0h46.A03;
                        if (s36 != 1) {
                            if (s36 == 2 && b46 == 2) {
                                boolA0915 = AbstractC30253EFc.A09(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b46);
                            }
                        } else if (b46 == 10) {
                            lA0C35 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b46);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 93:
                if (c58942lE.A00 == A0f.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l62 = null;
                    String strA0l63 = null;
                    while (true) {
                        C58942lE c58942lEA0h47 = abstractC30253EFc.A0h();
                        byte b47 = c58942lEA0h47.A00;
                        if (b47 == 0) {
                            abstractC30253EFc.A0p();
                            H19 h19 = new H19();
                            h19.audience = strA0l62;
                            h19.delivery_option = strA0l63;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (strA0l62 == null) {
                                throw FEj.A02(h19, "Required field 'audience' was not present! Struct: ");
                            }
                            if (strA0l63 != null) {
                                return h19;
                            }
                            throw FEj.A02(h19, "Required field 'delivery_option' was not present! Struct: ");
                        }
                        short s37 = c58942lEA0h47.A03;
                        if (s37 != 1) {
                            if (s37 == 2 && b47 == 11) {
                                strA0l63 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b47);
                            }
                        } else if (b47 == 11) {
                            strA0l62 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b47);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 94:
                if (c58942lE.A00 == A0L.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C36 = null;
                    Boolean boolA0916 = null;
                    while (true) {
                        C58942lE c58942lEA0h48 = abstractC30253EFc.A0h();
                        byte b48 = c58942lEA0h48.A00;
                        if (b48 == 0) {
                            abstractC30253EFc.A0p();
                            H10 h10 = new H10();
                            h10.fbid = lA0C36;
                            h10.settingEnabled = boolA0916;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (lA0C36 == null) {
                                throw FEj.A02(h10, "Required field 'fbid' was not present! Struct: ");
                            }
                            if (boolA0916 != null) {
                                return h10;
                            }
                            throw FEj.A02(h10, "Required field 'settingEnabled' was not present! Struct: ");
                        }
                        short s38 = c58942lEA0h48.A03;
                        if (s38 != 1) {
                            if (s38 == 2 && b48 == 2) {
                                boolA0916 = AbstractC30253EFc.A09(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b48);
                            }
                        } else if (b48 == 10) {
                            lA0C36 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b48);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 95:
                if (c58942lE.A00 == A0Z.A00) {
                    abstractC30253EFc.A0o();
                    EnumC32563FPn enumC32563FPn = null;
                    C32390FEs c32390FEs = null;
                    while (true) {
                        C58942lE c58942lEA0h49 = abstractC30253EFc.A0h();
                        byte b49 = c58942lEA0h49.A00;
                        if (b49 == 0) {
                            abstractC30253EFc.A0p();
                            H18 h18 = new H18();
                            h18.powerUpStyle = enumC32563FPn;
                            h18.message = c32390FEs;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (enumC32563FPn == null) {
                                throw FEj.A02(h18, "Required field 'powerUpStyle' was not present! Struct: ");
                            }
                            if (c32390FEs != null) {
                                return h18;
                            }
                            throw FEj.A02(h18, "Required field 'message' was not present! Struct: ");
                        }
                        short s39 = c58942lEA0h49.A03;
                        if (s39 != 1) {
                            if (s39 == 2 && b49 == 12) {
                                c32390FEs = new C32390FEs();
                                c32390FEs.A08(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b49);
                            }
                        } else if (b49 == 8) {
                            int iA0f6 = abstractC30253EFc.A0f();
                            enumC32563FPn = iA0f6 != 0 ? iA0f6 != 1 ? iA0f6 != 2 ? iA0f6 != 3 ? iA0f6 != 4 ? null : EnumC32563FPn.FIRE : EnumC32563FPn.CELEBRATION : EnumC32563FPn.GIFT_WRAP : EnumC32563FPn.LOVE : EnumC32563FPn.NONE;
                        } else {
                            TIF.A00(abstractC30253EFc, b49);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 96:
                if (c58942lE.A00 == A1V.A00) {
                    abstractC30253EFc.A0o();
                    Integer numA0B = null;
                    C35827H3r c35827H3rA0030 = null;
                    EnumC32561FPl enumC32561FPl = null;
                    String strA0l64 = null;
                    Integer numA0B2 = null;
                    String strA0l65 = null;
                    while (true) {
                        C58942lE c58942lEA0h50 = abstractC30253EFc.A0h();
                        byte b50 = c58942lEA0h50.A00;
                        if (b50 == 0) {
                            abstractC30253EFc.A0p();
                            C35795H2l c35795H2l = new C35795H2l();
                            c35795H2l.threadKey = c35827H3rA0030;
                            c35795H2l.roomState = enumC32561FPl;
                            c35795H2l.roomUrl = strA0l64;
                            c35795H2l.showCtaUntilTimestampSec = numA0B2;
                            c35795H2l.roomThreadUseCase = strA0l65;
                            c35795H2l.roomExpirationTimestampSec = numA0B;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            h0p = c35795H2l;
                            if (c35827H3rA0030 == null) {
                                throw FEj.A01(c35795H2l, "Required field 'threadKey' was not present! Struct: ");
                            }
                            return h0p;
                        }
                        short s40 = c58942lEA0h50.A03;
                        if (s40 != 1) {
                            if (s40 != 2) {
                                if (s40 != 3) {
                                    if (s40 != 5) {
                                        if (s40 != 6) {
                                            if (s40 == 7 && b50 == 8) {
                                                numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b50);
                                            }
                                        } else if (b50 == 11) {
                                            strA0l65 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b50);
                                        }
                                    } else if (b50 == 8) {
                                        numA0B2 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b50);
                                    }
                                } else if (b50 == 11) {
                                    strA0l64 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b50);
                                }
                            } else if (b50 == 8) {
                                int iA0f7 = abstractC30253EFc.A0f();
                                enumC32561FPl = iA0f7 != 0 ? iA0f7 != 1 ? iA0f7 != 2 ? iA0f7 != 3 ? null : EnumC32561FPl.ONGOING_AUDIO_ROOM_CALL : EnumC32561FPl.ONGOING_CALL : EnumC32561FPl.NO_ONGOING_CALL : EnumC32561FPl.NO_ROOM;
                            } else {
                                TIF.A00(abstractC30253EFc, b50);
                            }
                        } else if (b50 == 12) {
                            c35827H3rA0030 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b50);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 97:
                if (c58942lE.A00 == A0B.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C37 = null;
                    FPQ fpq = null;
                    String strA0l66 = null;
                    String strA0l67 = null;
                    Long lA0C38 = null;
                    Long lA0C39 = null;
                    Long lA0C40 = null;
                    String strA0l68 = null;
                    String strA0l69 = null;
                    String strA0l70 = null;
                    Long lA0C41 = null;
                    String strA0l71 = null;
                    String strA0l72 = null;
                    while (true) {
                        C58942lE c58942lEA0h51 = abstractC30253EFc.A0h();
                        byte b51 = c58942lEA0h51.A00;
                        if (b51 == 0) {
                            abstractC30253EFc.A0p();
                            H53 h53 = new H53();
                            h53.savedReplyId = lA0C37;
                            h53.savedRepliesAction = fpq;
                            h53.title = strA0l66;
                            h53.message = strA0l67;
                            h53.lastTimeUsed = lA0C38;
                            h53.usageCount = lA0C39;
                            h53.creationTime = lA0C40;
                            h53.fullscreenImageUrl = strA0l68;
                            h53.listPreviewImageUrl = strA0l69;
                            h53.composerPreviewImageUrl = strA0l70;
                            h53.savedRepliesTimestamp = lA0C41;
                            h53.savedRepliesFbattachmentUrl = strA0l71;
                            h53.savedRepliesFbAttachmentId = strA0l72;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H53.A00(h53);
                            return h53;
                        }
                        switch (c58942lEA0h51.A03) {
                            case 1:
                                if (b51 == 10) {
                                    lA0C37 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            case 2:
                                if (b51 == 8) {
                                    int iA0f8 = abstractC30253EFc.A0f();
                                    if (iA0f8 != 0) {
                                        if (iA0f8 != 1) {
                                            if (iA0f8 != 2) {
                                                fpq = null;
                                                break;
                                            } else {
                                                fpq = FPQ.DELETE;
                                                break;
                                            }
                                        } else {
                                            fpq = FPQ.UPDATE;
                                            break;
                                        }
                                    } else {
                                        fpq = FPQ.CREATE;
                                        break;
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            case 3:
                                if (b51 == 11) {
                                    strA0l66 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            case 4:
                                if (b51 == 11) {
                                    strA0l67 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            case 5:
                                if (b51 == 10) {
                                    lA0C38 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            case 6:
                                if (b51 == 10) {
                                    lA0C39 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            case 7:
                                if (b51 == 10) {
                                    lA0C40 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            case 8:
                                if (b51 == 11) {
                                    strA0l68 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            case 9:
                                if (b51 == 11) {
                                    strA0l69 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            case 10:
                                if (b51 == 11) {
                                    strA0l70 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            case 11:
                                if (b51 == 10) {
                                    lA0C41 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            case 12:
                                if (b51 == 11) {
                                    strA0l71 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            case 13:
                                if (b51 == 11) {
                                    strA0l72 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                    break;
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b51);
                                break;
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 98:
                if (c58942lE.A00 == A0H.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C42 = null;
                    Boolean boolA0917 = null;
                    while (true) {
                        C58942lE c58942lEA0h52 = abstractC30253EFc.A0h();
                        byte b52 = c58942lEA0h52.A00;
                        if (b52 == 0) {
                            abstractC30253EFc.A0p();
                            C35755H0x c35755H0x = new C35755H0x();
                            c35755H0x.fbid = lA0C42;
                            c35755H0x.settingDisabled = boolA0917;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (lA0C42 == null) {
                                throw FEj.A02(c35755H0x, "Required field 'fbid' was not present! Struct: ");
                            }
                            if (boolA0917 != null) {
                                return c35755H0x;
                            }
                            throw FEj.A02(c35755H0x, "Required field 'settingDisabled' was not present! Struct: ");
                        }
                        short s41 = c58942lEA0h52.A03;
                        if (s41 != 1) {
                            if (s41 == 2 && b52 == 2) {
                                boolA0917 = AbstractC30253EFc.A09(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b52);
                            }
                        } else if (b52 == 10) {
                            lA0C42 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b52);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 99:
                if (c58942lE.A00 == A1x.A00) {
                    abstractC30253EFc.A0o();
                    Boolean boolA0918 = null;
                    C35827H3r c35827H3rA0031 = null;
                    String strA0l73 = null;
                    Long lA0C43 = null;
                    String strA0l74 = null;
                    String strA0l75 = null;
                    while (true) {
                        C58942lE c58942lEA0h53 = abstractC30253EFc.A0h();
                        byte b53 = c58942lEA0h53.A00;
                        if (b53 == 0) {
                            abstractC30253EFc.A0p();
                            C35843H4h c35843H4h = new C35843H4h();
                            c35843H4h.threadKey = c35827H3rA0031;
                            c35843H4h.snippetText = strA0l73;
                            c35843H4h.timestamp = lA0C43;
                            c35843H4h.adminTextType = strA0l74;
                            c35843H4h.timestampMS = strA0l75;
                            c35843H4h.isAdminText = boolA0918;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C35843H4h.A00(c35843H4h);
                            return c35843H4h;
                        }
                        switch (c58942lEA0h53.A03) {
                            case 1:
                                if (b53 == 12) {
                                    c35827H3rA0031 = C35827H3r.A00(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b53);
                                    break;
                                }
                            case 2:
                                if (b53 == 11) {
                                    strA0l73 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b53);
                                    break;
                                }
                            case 3:
                                if (b53 == 10) {
                                    lA0C43 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b53);
                                    break;
                                }
                            case 4:
                                if (b53 == 11) {
                                    strA0l74 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b53);
                                    break;
                                }
                            case 5:
                                if (b53 == 11) {
                                    strA0l75 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b53);
                                    break;
                                }
                            case 6:
                                if (b53 == 2) {
                                    boolA0918 = AbstractC30253EFc.A09(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b53);
                                    break;
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b53);
                                break;
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 100:
                if (c58942lE.A00 == A1m.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0032 = null;
                    ArrayList arrayListA1F10 = null;
                    ArrayList arrayListA1F11 = null;
                    while (true) {
                        C58942lE c58942lEA0h54 = abstractC30253EFc.A0h();
                        byte b54 = c58942lEA0h54.A00;
                        if (b54 == 0) {
                            abstractC30253EFc.A0p();
                            H45 h45 = new H45();
                            h45.threadKey = c35827H3rA0032;
                            h45.newMagicWords = arrayListA1F10;
                            h45.removedMagicWords = arrayListA1F11;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H45.A00(h45);
                            return h45;
                        }
                        short s42 = c58942lEA0h54.A03;
                        if (s42 != 1) {
                            int i8 = 0;
                            if (s42 != 2) {
                                if (s42 == 3 && b54 == 15) {
                                    int iA0710 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F11 = ECK.A1F(iA0710);
                                    if (iA0710 < 0) {
                                        break;
                                    } else {
                                        while (i8 < iA0710) {
                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F11);
                                            i8++;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b54);
                                }
                            } else if (b54 == 15) {
                                int iA0711 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1F10 = ECK.A1F(iA0711);
                                if (iA0711 < 0) {
                                    break;
                                } else {
                                    while (i8 < iA0711) {
                                        abstractC30253EFc.A0o();
                                        String strA0l76 = null;
                                        String strA0l77 = null;
                                        String strA0l78 = null;
                                        EnumC32557FPh enumC32557FPh = null;
                                        while (true) {
                                            C58942lE c58942lEA0h55 = abstractC30253EFc.A0h();
                                            byte b55 = c58942lEA0h55.A00;
                                            if (b55 == 0) {
                                                abstractC30253EFc.A0p();
                                                H2T h2t = new H2T();
                                                h2t.magicWord = strA0l76;
                                                h2t.timestampMS = strA0l77;
                                                h2t.emoji = strA0l78;
                                                h2t.selectionType = enumC32557FPh;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                if (strA0l76 == null) {
                                                    throw FEj.A02(h2t, "Required field 'magicWord' was not present! Struct: ");
                                                }
                                                if (strA0l77 == null) {
                                                    throw FEj.A02(h2t, "Required field 'timestampMS' was not present! Struct: ");
                                                }
                                                arrayListA1F10.add(h2t);
                                                i8++;
                                            } else {
                                                short s43 = c58942lEA0h55.A03;
                                                if (s43 != 1) {
                                                    if (s43 != 2) {
                                                        if (s43 != 3) {
                                                            if (s43 == 4 && b55 == 8) {
                                                                int iA0f9 = abstractC30253EFc.A0f();
                                                                enumC32557FPh = iA0f9 != 0 ? iA0f9 != 1 ? iA0f9 != 2 ? iA0f9 != 3 ? null : EnumC32557FPh.THEMED_MAGIC_WORD : EnumC32557FPh.SUGGESTION : EnumC32557FPh.UNIVERSAL_MAGIC_WORD : EnumC32557FPh.USER_GENERATED;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b55);
                                                            }
                                                        } else if (b55 == 11) {
                                                            strA0l78 = abstractC30253EFc.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b55);
                                                        }
                                                    } else if (b55 == 11) {
                                                        strA0l77 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b55);
                                                    }
                                                } else if (b55 == 11) {
                                                    strA0l76 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b55);
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b54);
                            }
                        } else if (b54 == 12) {
                            c35827H3rA0032 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b54);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 101:
                if (c58942lE.A00 == A1X.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0033 = null;
                    String strA0l79 = null;
                    String strA0l80 = null;
                    while (true) {
                        C58942lE c58942lEA0h56 = abstractC30253EFc.A0h();
                        byte b56 = c58942lEA0h56.A00;
                        if (b56 == 0) {
                            abstractC30253EFc.A0p();
                            H42 h42 = new H42();
                            h42.threadKey = c35827H3rA0033;
                            h42.messageId = strA0l79;
                            h42.secondaryLanguageBody = strA0l80;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H42.A00(h42);
                            return h42;
                        }
                        short s44 = c58942lEA0h56.A03;
                        if (s44 != 1) {
                            if (s44 != 2) {
                                if (s44 == 3 && b56 == 11) {
                                    strA0l80 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b56);
                                }
                            } else if (b56 == 11) {
                                strA0l79 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b56);
                            }
                        } else if (b56 == 12) {
                            c35827H3rA0033 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b56);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 102:
                if (c58942lE.A00 == A1Y.A00) {
                    abstractC30253EFc.A0o();
                    Float fA0A = null;
                    C32388FEq c32388FEq = null;
                    String strA0l81 = null;
                    String strA0l82 = null;
                    String strA0l83 = null;
                    String strA0l84 = null;
                    String strA0l85 = null;
                    String strA0l86 = null;
                    String strA0l87 = null;
                    while (true) {
                        C58942lE c58942lEA0h57 = abstractC30253EFc.A0h();
                        byte b57 = c58942lEA0h57.A00;
                        if (b57 == 0) {
                            abstractC30253EFc.A0p();
                            C35853H4r c35853H4r = new C35853H4r();
                            c35853H4r.message = c32388FEq;
                            c35853H4r.f2008id = strA0l81;
                            c35853H4r.visual = strA0l82;
                            c35853H4r.clientSoundKey = strA0l83;
                            c35853H4r.description = strA0l84;
                            c35853H4r.url = strA0l85;
                            c35853H4r.trackStartTimeMs = strA0l86;
                            c35853H4r.trackStopTimeMs = strA0l87;
                            c35853H4r.volumeAdjustment = fA0A;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C35853H4r.A00(c35853H4r);
                            return c35853H4r;
                        }
                        switch (c58942lEA0h57.A03) {
                            case 1:
                                if (b57 == 12) {
                                    c32388FEq = new C32388FEq();
                                    c32388FEq.A08(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b57);
                                    break;
                                }
                            case 2:
                                if (b57 == 11) {
                                    strA0l81 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b57);
                                    break;
                                }
                            case 3:
                                if (b57 == 11) {
                                    strA0l82 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b57);
                                    break;
                                }
                            case 4:
                                if (b57 == 11) {
                                    strA0l83 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b57);
                                    break;
                                }
                            case 5:
                                if (b57 == 11) {
                                    strA0l84 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b57);
                                    break;
                                }
                            case 6:
                                if (b57 == 11) {
                                    strA0l85 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b57);
                                    break;
                                }
                            case 7:
                                if (b57 == 11) {
                                    strA0l86 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b57);
                                    break;
                                }
                            case 8:
                                if (b57 == 11) {
                                    strA0l87 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b57);
                                    break;
                                }
                            case 9:
                                if (b57 == 19) {
                                    fA0A = AbstractC30253EFc.A0A(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b57);
                                    break;
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b57);
                                break;
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 103:
                if (c58942lE.A00 == A0O.A00) {
                    abstractC30253EFc.A0o();
                    C35827H3r c35827H3rA0034 = null;
                    Integer numA0B3 = null;
                    while (true) {
                        C58942lE c58942lEA0h58 = abstractC30253EFc.A0h();
                        byte b58 = c58942lEA0h58.A00;
                        if (b58 == 0) {
                            abstractC30253EFc.A0p();
                            H12 h12 = new H12();
                            h12.threadKey = c35827H3rA0034;
                            h12.groupNotifSettings = numA0B3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (c35827H3rA0034 == null) {
                                throw FEj.A00(h12);
                            }
                            if (numA0B3 != null) {
                                return h12;
                            }
                            throw FEj.A02(h12, "Required field 'groupNotifSettings' was not present! Struct: ");
                        }
                        short s45 = c58942lEA0h58.A03;
                        if (s45 != 1) {
                            if (s45 == 2 && b58 == 8) {
                                numA0B3 = AbstractC30253EFc.A0B(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b58);
                            }
                        } else if (b58 == 12) {
                            c35827H3rA0034 = C35827H3r.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b58);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            default:
                switch (i) {
                    case 105:
                        if (c58942lE.A00 == A0U.A00) {
                            abstractC30253EFc.A0o();
                            C35827H3r c35827H3rA0035 = null;
                            H4N h4n = null;
                            while (true) {
                                C58942lE c58942lEA0h59 = abstractC30253EFc.A0h();
                                byte b59 = c58942lEA0h59.A00;
                                if (b59 == 0) {
                                    abstractC30253EFc.A0p();
                                    H15 h15 = new H15();
                                    h15.threadKey = c35827H3rA0035;
                                    h15.lastMissedCallData = h4n;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    h0p = h15;
                                    if (c35827H3rA0035 == null) {
                                        throw FEj.A01(h15, "Required field 'threadKey' was not present! Struct: ");
                                    }
                                } else {
                                    short s46 = c58942lEA0h59.A03;
                                    if (s46 != 1) {
                                        if (s46 == 2 && b59 == 12) {
                                            abstractC30253EFc.A0o();
                                            Long lA0C44 = null;
                                            Boolean boolA0919 = null;
                                            Long lA0C45 = null;
                                            HashSet hashSet = null;
                                            while (true) {
                                                C58942lE c58942lEA0h60 = abstractC30253EFc.A0h();
                                                byte b60 = c58942lEA0h60.A00;
                                                if (b60 == 0) {
                                                    abstractC30253EFc.A0p();
                                                    h4n = new H4N();
                                                    h4n.actorFbId = lA0C44;
                                                    h4n.isLastMissedCallVideo = boolA0919;
                                                    h4n.lastMissedCallTimestamp = lA0C45;
                                                    h4n.lastMissedCallParticipantIDs = hashSet;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    H4N.A00(h4n);
                                                } else {
                                                    short s47 = c58942lEA0h60.A03;
                                                    if (s47 != 1) {
                                                        if (s47 != 2) {
                                                            if (s47 != 3) {
                                                                if (s47 == 4 && b60 == 14) {
                                                                    int i9 = abstractC30253EFc.A0k().A01;
                                                                    hashSet = new HashSet(Math.max(0, i9 * 2));
                                                                    if (i9 >= 0) {
                                                                        for (int i10 = 0; i10 < i9; i10++) {
                                                                            AbstractC30253EFc.A0K(abstractC30253EFc, hashSet);
                                                                        }
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b60);
                                                                }
                                                            } else if (b60 == 10) {
                                                                lA0C45 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b60);
                                                            }
                                                        } else if (b60 == 2) {
                                                            boolA0919 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b60);
                                                        }
                                                    } else if (b60 == 10) {
                                                        lA0C44 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b60);
                                                    }
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b59);
                                        }
                                    } else if (b59 == 12) {
                                        c35827H3rA0035 = C35827H3r.A00(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b59);
                                    }
                                }
                            }
                            AbstractC30253EFc.A0F();
                            throw C0RU.createAndThrow();
                        }
                        TIF.A00(abstractC30253EFc, c58942lE.A00);
                        return null;
                    case 106:
                        if (c58942lE.A00 == A01.A00) {
                            abstractC30253EFc.A0o();
                            C35827H3r c35827H3rA0036 = null;
                            Long lA0C46 = null;
                            Long lA0C47 = null;
                            while (true) {
                                C58942lE c58942lEA0h61 = abstractC30253EFc.A0h();
                                byte b61 = c58942lEA0h61.A00;
                                if (b61 == 0) {
                                    abstractC30253EFc.A0p();
                                    C35830H3u c35830H3u = new C35830H3u();
                                    c35830H3u.threadKey = c35827H3rA0036;
                                    c35830H3u.contactId = lA0C46;
                                    c35830H3u.subscribe_actor_id = lA0C47;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C35830H3u.A00(c35830H3u);
                                    return c35830H3u;
                                }
                                short s48 = c58942lEA0h61.A03;
                                if (s48 != 1) {
                                    if (s48 != 2) {
                                        if (s48 == 3 && b61 == 10) {
                                            lA0C47 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b61);
                                        }
                                    } else if (b61 == 10) {
                                        lA0C46 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b61);
                                    }
                                } else if (b61 == 12) {
                                    c35827H3rA0036 = C35827H3r.A00(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b61);
                                }
                            }
                        }
                        TIF.A00(abstractC30253EFc, c58942lE.A00);
                        return null;
                    case 107:
                        if (c58942lE.A00 == A0A.A00) {
                            abstractC30253EFc.A0o();
                            String strA0l88 = null;
                            Long lA0C48 = null;
                            String strA0l89 = null;
                            String strA0l90 = null;
                            String strA0l91 = null;
                            Long lA0C49 = null;
                            String strA0l92 = null;
                            String strA0l93 = null;
                            String strA0l94 = null;
                            Long lA0C50 = null;
                            while (true) {
                                C58942lE c58942lEA0h62 = abstractC30253EFc.A0h();
                                byte b62 = c58942lEA0h62.A00;
                                if (b62 == 0) {
                                    abstractC30253EFc.A0p();
                                    C35856H4u c35856H4u = new C35856H4u();
                                    c35856H4u.pageId = lA0C48;
                                    c35856H4u.messageId = strA0l89;
                                    c35856H4u.title = strA0l90;
                                    c35856H4u.body = strA0l91;
                                    c35856H4u.senderId = lA0C49;
                                    c35856H4u.pageName = strA0l92;
                                    c35856H4u.senderProfPicUrl = strA0l93;
                                    c35856H4u.pageProfPicUrl = strA0l94;
                                    c35856H4u.pushTimestamp = lA0C50;
                                    c35856H4u.senderName = strA0l88;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C35856H4u.A00(c35856H4u);
                                    return c35856H4u;
                                }
                                switch (c58942lEA0h62.A03) {
                                    case 1:
                                        if (b62 == 10) {
                                            lA0C48 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b62);
                                            break;
                                        }
                                    case 2:
                                        if (b62 == 11) {
                                            strA0l89 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b62);
                                            break;
                                        }
                                    case 3:
                                        if (b62 == 11) {
                                            strA0l90 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b62);
                                            break;
                                        }
                                    case 4:
                                        if (b62 == 11) {
                                            strA0l91 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b62);
                                            break;
                                        }
                                    case 5:
                                        if (b62 == 10) {
                                            lA0C49 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b62);
                                            break;
                                        }
                                    case 6:
                                        if (b62 == 11) {
                                            strA0l92 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b62);
                                            break;
                                        }
                                    case 7:
                                        if (b62 == 11) {
                                            strA0l93 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b62);
                                            break;
                                        }
                                    case 8:
                                        if (b62 == 11) {
                                            strA0l94 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b62);
                                            break;
                                        }
                                    case 9:
                                        if (b62 == 10) {
                                            lA0C50 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b62);
                                            break;
                                        }
                                    case 10:
                                        if (b62 == 11) {
                                            strA0l88 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b62);
                                            break;
                                        }
                                    default:
                                        TIF.A00(abstractC30253EFc, b62);
                                        break;
                                }
                            }
                        }
                        TIF.A00(abstractC30253EFc, c58942lE.A00);
                        return null;
                    default:
                        switch (i) {
                            case 109:
                                if (c58942lE.A00 == A1D.A00) {
                                    abstractC30253EFc.A0o();
                                    Long lA0C51 = null;
                                    HashMap mapA1H2 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h63 = abstractC30253EFc.A0h();
                                        byte b63 = c58942lEA0h63.A00;
                                        if (b63 == 0) {
                                            abstractC30253EFc.A0p();
                                            H1K h1k = new H1K();
                                            h1k.threadKey = lA0C51;
                                            h1k.userRoleMutations = mapA1H2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (lA0C51 == null) {
                                                throw FEj.A00(h1k);
                                            }
                                            if (mapA1H2 != null) {
                                                return h1k;
                                            }
                                            throw FEj.A02(h1k, "Required field 'userRoleMutations' was not present! Struct: ");
                                        }
                                        short s49 = c58942lEA0h63.A03;
                                        if (s49 != 1) {
                                            if (s49 == 2 && b63 == 13) {
                                                int iA062 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                int i11 = 0;
                                                mapA1H2 = ECK.A1H(iA062 * 2);
                                                if (iA062 < 0) {
                                                    break;
                                                } else {
                                                    while (i11 < iA062) {
                                                        Long lA0C52 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        abstractC30253EFc.A0o();
                                                        HashSet hashSet2 = null;
                                                        HashSet hashSet3 = null;
                                                        Boolean boolA0920 = null;
                                                        while (true) {
                                                            C58942lE c58942lEA0h64 = abstractC30253EFc.A0h();
                                                            byte b64 = c58942lEA0h64.A00;
                                                            if (b64 == 0) {
                                                                break;
                                                            }
                                                            short s50 = c58942lEA0h64.A03;
                                                            int i12 = 0;
                                                            if (s50 != 1) {
                                                                if (s50 != 2) {
                                                                    if (s50 == 3 && b64 == 2) {
                                                                        boolA0920 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b64);
                                                                    }
                                                                } else if (b64 == 14) {
                                                                    int i13 = abstractC30253EFc.A0k().A01;
                                                                    hashSet3 = new HashSet(Math.max(0, i13 * 2));
                                                                    if (i13 < 0) {
                                                                        break;
                                                                    } else {
                                                                        while (i12 < i13) {
                                                                            hashSet3.add(C5SY.A00(abstractC30253EFc.A0f()));
                                                                            i12++;
                                                                        }
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b64);
                                                                }
                                                            } else if (b64 == 14) {
                                                                int i14 = abstractC30253EFc.A0k().A01;
                                                                hashSet2 = new HashSet(Math.max(0, i14 * 2));
                                                                if (i14 < 0) {
                                                                    break;
                                                                } else {
                                                                    while (i12 < i14) {
                                                                        hashSet2.add(C5SY.A00(abstractC30253EFc.A0f()));
                                                                        i12++;
                                                                    }
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b64);
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b63);
                                            }
                                        } else if (b63 == 10) {
                                            lA0C51 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b63);
                                        }
                                    }
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case 110:
                                if (c58942lE.A00 == A1p.A00) {
                                    abstractC30253EFc.A0o();
                                    C35827H3r c35827H3rA0037 = null;
                                    ArrayList arrayListA1F12 = null;
                                    ArrayList arrayListA1F13 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h65 = abstractC30253EFc.A0h();
                                        byte b65 = c58942lEA0h65.A00;
                                        if (b65 == 0) {
                                            abstractC30253EFc.A0p();
                                            H47 h47 = new H47();
                                            h47.threadKey = c35827H3rA0037;
                                            h47.newPinnedMessages = arrayListA1F12;
                                            h47.removedPinnedMessages = arrayListA1F13;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            H47.A00(h47);
                                            return h47;
                                        }
                                        short s51 = c58942lEA0h65.A03;
                                        if (s51 != 1) {
                                            int i15 = 0;
                                            if (s51 != 2) {
                                                if (s51 == 3 && b65 == 15) {
                                                    int iA0712 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F13 = ECK.A1F(iA0712);
                                                    if (iA0712 < 0) {
                                                        break;
                                                    } else {
                                                        while (i15 < iA0712) {
                                                            abstractC30253EFc.A0o();
                                                            String strA0l95 = null;
                                                            while (true) {
                                                                C58942lE c58942lEA0h66 = abstractC30253EFc.A0h();
                                                                byte b66 = c58942lEA0h66.A00;
                                                                if (b66 == 0) {
                                                                    abstractC30253EFc.A0p();
                                                                    C35732H0a c35732H0a = new C35732H0a();
                                                                    c35732H0a.messageId = strA0l95;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    if (strA0l95 == null) {
                                                                        throw FEj.A01(c35732H0a, "Required field 'messageId' was not present! Struct: ");
                                                                    }
                                                                    arrayListA1F13.add(c35732H0a);
                                                                    i15++;
                                                                } else if (c58942lEA0h66.A03 == 1 && b66 == 11) {
                                                                    strA0l95 = abstractC30253EFc.A0l();
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b66);
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b65);
                                                }
                                            } else if (b65 == 15) {
                                                int iA0713 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                arrayListA1F12 = ECK.A1F(iA0713);
                                                if (iA0713 < 0) {
                                                    break;
                                                } else {
                                                    while (i15 < iA0713) {
                                                        abstractC30253EFc.A0o();
                                                        String strA0l96 = null;
                                                        Long lA0C53 = null;
                                                        while (true) {
                                                            C58942lE c58942lEA0h67 = abstractC30253EFc.A0h();
                                                            byte b67 = c58942lEA0h67.A00;
                                                            if (b67 == 0) {
                                                                abstractC30253EFc.A0p();
                                                                C35765H1h c35765H1h = new C35765H1h();
                                                                c35765H1h.messageId = strA0l96;
                                                                c35765H1h.timestampMS = lA0C53;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                if (strA0l96 == null) {
                                                                    throw FEj.A02(c35765H1h, "Required field 'messageId' was not present! Struct: ");
                                                                }
                                                                if (lA0C53 == null) {
                                                                    throw FEj.A02(c35765H1h, "Required field 'timestampMS' was not present! Struct: ");
                                                                }
                                                                arrayListA1F12.add(c35765H1h);
                                                                i15++;
                                                            } else {
                                                                short s52 = c58942lEA0h67.A03;
                                                                if (s52 != 1) {
                                                                    if (s52 == 2 && b67 == 10) {
                                                                        lA0C53 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b67);
                                                                    }
                                                                } else if (b67 == 11) {
                                                                    strA0l96 = abstractC30253EFc.A0l();
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b67);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b65);
                                            }
                                        } else if (b65 == 12) {
                                            c35827H3rA0037 = C35827H3r.A00(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b65);
                                        }
                                    }
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case 111:
                                if (c58942lE.A00 == A0S.A00) {
                                    abstractC30253EFc.A0o();
                                    C35827H3r c35827H3rA0038 = null;
                                    Boolean boolA0921 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h68 = abstractC30253EFc.A0h();
                                        byte b68 = c58942lEA0h68.A00;
                                        if (b68 == 0) {
                                            abstractC30253EFc.A0p();
                                            H14 h14 = new H14();
                                            h14.threadKey = c35827H3rA0038;
                                            h14.isAllUnreadMessageMissedCallXma = boolA0921;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (c35827H3rA0038 == null) {
                                                throw FEj.A00(h14);
                                            }
                                            if (boolA0921 != null) {
                                                return h14;
                                            }
                                            throw FEj.A02(h14, "Required field 'isAllUnreadMessageMissedCallXma' was not present! Struct: ");
                                        }
                                        short s53 = c58942lEA0h68.A03;
                                        if (s53 != 1) {
                                            if (s53 == 2 && b68 == 2) {
                                                boolA0921 = AbstractC30253EFc.A09(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b68);
                                            }
                                        } else if (b68 == 12) {
                                            c35827H3rA0038 = C35827H3r.A00(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b68);
                                        }
                                    }
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case 112:
                                if (c58942lE.A00 == A1c.A00) {
                                    abstractC30253EFc.A0o();
                                    Long lA0C54 = null;
                                    Long lA0C55 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h69 = abstractC30253EFc.A0h();
                                        byte b69 = c58942lEA0h69.A00;
                                        if (b69 == 0) {
                                            abstractC30253EFc.A0p();
                                            H1R h1r = new H1R();
                                            h1r.openMessageThreadId = lA0C54;
                                            h1r.armadilloThreadId = lA0C55;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (lA0C54 == null) {
                                                throw FEj.A02(h1r, "Required field 'openMessageThreadId' was not present! Struct: ");
                                            }
                                            if (lA0C55 != null) {
                                                return h1r;
                                            }
                                            throw FEj.A02(h1r, "Required field 'armadilloThreadId' was not present! Struct: ");
                                        }
                                        short s54 = c58942lEA0h69.A03;
                                        if (s54 != 1) {
                                            if (s54 == 2 && b69 == 10) {
                                                lA0C55 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b69);
                                            }
                                        } else if (b69 == 10) {
                                            lA0C54 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b69);
                                        }
                                    }
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case 113:
                                if (c58942lE.A00 == A0Q.A00) {
                                    abstractC30253EFc.A0o();
                                    Long lA0C56 = null;
                                    String strA0l97 = null;
                                    String strA0l98 = null;
                                    String strA0l99 = null;
                                    Long lA0C57 = null;
                                    String strA0l100 = null;
                                    String strA0l101 = null;
                                    String strA0l102 = null;
                                    Long lA0C58 = null;
                                    Long lA0C59 = null;
                                    String strA0l103 = null;
                                    Long lA0C60 = null;
                                    String strA0l104 = null;
                                    String strA0l105 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h70 = abstractC30253EFc.A0h();
                                        byte b70 = c58942lEA0h70.A00;
                                        if (b70 == 0) {
                                            abstractC30253EFc.A0p();
                                            H56 h56 = new H56();
                                            h56.pageId = lA0C56;
                                            h56.messageId = strA0l97;
                                            h56.title = strA0l98;
                                            h56.body = strA0l99;
                                            h56.senderId = lA0C57;
                                            h56.pageName = strA0l100;
                                            h56.senderProfPicUrl = strA0l101;
                                            h56.pageProfPicUrl = strA0l102;
                                            h56.pushTimestamp = lA0C58;
                                            h56.adminId = lA0C59;
                                            h56.actionMap = strA0l103;
                                            h56.messageTimestamp = lA0C60;
                                            h56.notificationDeliveryID = strA0l104;
                                            h56.senderName = strA0l105;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            H56.A00(h56);
                                            return h56;
                                        }
                                        switch (c58942lEA0h70.A03) {
                                            case 1:
                                                if (b70 == 10) {
                                                    lA0C56 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 2:
                                                if (b70 == 11) {
                                                    strA0l97 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 3:
                                                if (b70 == 11) {
                                                    strA0l98 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 4:
                                                if (b70 == 11) {
                                                    strA0l99 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 5:
                                                if (b70 == 10) {
                                                    lA0C57 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 6:
                                                if (b70 == 11) {
                                                    strA0l100 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 7:
                                                if (b70 == 11) {
                                                    strA0l101 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 8:
                                                if (b70 == 11) {
                                                    strA0l102 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 9:
                                                if (b70 == 10) {
                                                    lA0C58 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 10:
                                                if (b70 == 10) {
                                                    lA0C59 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 11:
                                                if (b70 == 11) {
                                                    strA0l103 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 12:
                                                if (b70 == 10) {
                                                    lA0C60 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 13:
                                                if (b70 == 11) {
                                                    strA0l104 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            case 14:
                                                if (b70 == 11) {
                                                    strA0l105 = abstractC30253EFc.A0l();
                                                    break;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b70);
                                                    break;
                                                }
                                            default:
                                                TIF.A00(abstractC30253EFc, b70);
                                                break;
                                        }
                                    }
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case 114:
                                if (c58942lE.A00 == A1l.A00) {
                                    abstractC30253EFc.A0o();
                                    EnumC32554FPe enumC32554FPe = null;
                                    String strA0l106 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h71 = abstractC30253EFc.A0h();
                                        byte b71 = c58942lEA0h71.A00;
                                        if (b71 == 0) {
                                            abstractC30253EFc.A0p();
                                            H1V h1v = new H1V();
                                            h1v.virtualEventCtaState = enumC32554FPe;
                                            h1v.roomUrl = strA0l106;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            h0p = h1v;
                                            if (enumC32554FPe == null) {
                                                throw FEj.A01(h1v, "Required field 'virtualEventCtaState' was not present! Struct: ");
                                            }
                                            return h0p;
                                        }
                                        short s55 = c58942lEA0h71.A03;
                                        if (s55 != 1) {
                                            if (s55 == 2 && b71 == 11) {
                                                strA0l106 = abstractC30253EFc.A0l();
                                            } else {
                                                TIF.A00(abstractC30253EFc, b71);
                                            }
                                        } else if (b71 == 8) {
                                            int iA0f10 = abstractC30253EFc.A0f();
                                            enumC32554FPe = iA0f10 != 0 ? iA0f10 != 1 ? iA0f10 != 2 ? null : EnumC32554FPe.HIDDEN : EnumC32554FPe.ENABLED : EnumC32554FPe.DISABLED;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b71);
                                        }
                                    }
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case 115:
                                if (c58942lE.A00 == A1P.A00) {
                                    abstractC30253EFc.A0o();
                                    C35827H3r c35827H3rA0039 = null;
                                    ArrayList arrayListA1F14 = null;
                                    Boolean boolA0922 = null;
                                    Boolean boolA0923 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h72 = abstractC30253EFc.A0h();
                                        byte b72 = c58942lEA0h72.A00;
                                        if (b72 == 0) {
                                            abstractC30253EFc.A0p();
                                            H2R h2r = new H2R();
                                            h2r.threadKey = c35827H3rA0039;
                                            h2r.messageIds = arrayListA1F14;
                                            h2r.shouldRetainThreadIfEmpty = boolA0922;
                                            h2r.shouldRetractNotifications = boolA0923;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (c35827H3rA0039 == null) {
                                                throw FEj.A00(h2r);
                                            }
                                            if (arrayListA1F14 != null) {
                                                return h2r;
                                            }
                                            throw FEj.A02(h2r, "Required field 'messageIds' was not present! Struct: ");
                                        }
                                        short s56 = c58942lEA0h72.A03;
                                        if (s56 != 1) {
                                            if (s56 != 2) {
                                                if (s56 != 3) {
                                                    if (s56 == 4 && b72 == 2) {
                                                        boolA0923 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b72);
                                                    }
                                                } else if (b72 == 2) {
                                                    boolA0922 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b72);
                                                }
                                            } else if (b72 == 15) {
                                                int iA0714 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                arrayListA1F14 = ECK.A1F(iA0714);
                                                if (iA0714 < 0) {
                                                    break;
                                                } else {
                                                    for (int i16 = 0; i16 < iA0714; i16++) {
                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F14);
                                                    }
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b72);
                                            }
                                        } else if (b72 == 12) {
                                            c35827H3rA0039 = C35827H3r.A00(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b72);
                                        }
                                    }
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case 116:
                                if (c58942lE.A00 == A1E.A00) {
                                    abstractC30253EFc.A0o();
                                    C35827H3r c35827H3rA0040 = null;
                                    FP9 fp9 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h73 = abstractC30253EFc.A0h();
                                        byte b73 = c58942lEA0h73.A00;
                                        if (b73 == 0) {
                                            abstractC30253EFc.A0p();
                                            H1S h1s = new H1S();
                                            h1s.threadKey = c35827H3rA0040;
                                            h1s.pauseState = fp9;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (c35827H3rA0040 == null) {
                                                throw FEj.A00(h1s);
                                            }
                                            if (fp9 != null) {
                                                return h1s;
                                            }
                                            throw FEj.A02(h1s, "Required field 'pauseState' was not present! Struct: ");
                                        }
                                        short s57 = c58942lEA0h73.A03;
                                        if (s57 != 1) {
                                            if (s57 == 2 && b73 == 8) {
                                                int iA0f11 = abstractC30253EFc.A0f();
                                                fp9 = iA0f11 != 0 ? iA0f11 != 1 ? null : FP9.UnpausedThread : FP9.PausedThread;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b73);
                                            }
                                        } else if (b73 == 12) {
                                            c35827H3rA0040 = C35827H3r.A00(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b73);
                                        }
                                    }
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case 117:
                                if (c58942lE.A00 == A15.A00) {
                                    abstractC30253EFc.A0o();
                                    while (true) {
                                        FP8 fp8 = null;
                                        while (true) {
                                            C58942lE c58942lEA0h74 = abstractC30253EFc.A0h();
                                            byte b74 = c58942lEA0h74.A00;
                                            if (b74 == 0) {
                                                abstractC30253EFc.A0p();
                                                H0Y h0y = new H0Y();
                                                h0y.pageHMPSState = fp8;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                h0p = h0y;
                                                if (fp8 == null) {
                                                    throw FEj.A01(h0y, "Required field 'pageHMPSState' was not present! Struct: ");
                                                }
                                            } else if (c58942lEA0h74.A03 == 1 && b74 == 8) {
                                                int iA0f12 = abstractC30253EFc.A0f();
                                                if (iA0f12 == 0) {
                                                    fp8 = FP8.OFF;
                                                } else if (iA0f12 == 1) {
                                                    fp8 = FP8.ON;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b74);
                                            }
                                        }
                                        return h0p;
                                        break;
                                    }
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case 118:
                                if (c58942lE.A00 == A09.A00) {
                                    abstractC30253EFc.A0o();
                                    ArrayList arrayListA1F15 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h75 = abstractC30253EFc.A0h();
                                        byte b75 = c58942lEA0h75.A00;
                                        if (b75 == 0) {
                                            abstractC30253EFc.A0p();
                                            H0M h0m = new H0M();
                                            h0m.recipientFbIds = arrayListA1F15;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            h0p = h0m;
                                            if (arrayListA1F15 == null) {
                                                throw FEj.A01(h0m, "Required field 'recipientFbIds' was not present! Struct: ");
                                            }
                                        } else if (c58942lEA0h75.A03 == 1 && b75 == 15) {
                                            int iA0715 = AbstractC30253EFc.A07(abstractC30253EFc);
                                            arrayListA1F15 = ECK.A1F(iA0715);
                                            if (iA0715 >= 0) {
                                                for (int i17 = 0; i17 < iA0715; i17++) {
                                                    AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F15);
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b75);
                                        }
                                    }
                                    AbstractC30253EFc.A0D();
                                    throw C0RU.createAndThrow();
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case 119:
                                if (c58942lE.A00 == A0C.A00) {
                                    abstractC30253EFc.A0o();
                                    C35827H3r c35827H3rA0041 = null;
                                    String strA0l107 = null;
                                    EnumC32545FOv enumC32545FOv = null;
                                    while (true) {
                                        C58942lE c58942lEA0h76 = abstractC30253EFc.A0h();
                                        byte b76 = c58942lEA0h76.A00;
                                        if (b76 == 0) {
                                            abstractC30253EFc.A0p();
                                            C35831H3v c35831H3v = new C35831H3v();
                                            c35831H3v.threadKey = c35827H3rA0041;
                                            c35831H3v.reengagementThreadType = strA0l107;
                                            c35831H3v.updateAction = enumC32545FOv;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C35831H3v.A00(c35831H3v);
                                            return c35831H3v;
                                        }
                                        short s58 = c58942lEA0h76.A03;
                                        if (s58 != 1) {
                                            if (s58 != 2) {
                                                if (s58 == 3 && b76 == 8) {
                                                    int iA0f13 = abstractC30253EFc.A0f();
                                                    enumC32545FOv = iA0f13 != 0 ? iA0f13 != 1 ? null : EnumC32545FOv.REMOVE_FROM_LIST : EnumC32545FOv.ADD_TO_LIST;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b76);
                                                }
                                            } else if (b76 == 11) {
                                                strA0l107 = abstractC30253EFc.A0l();
                                            } else {
                                                TIF.A00(abstractC30253EFc, b76);
                                            }
                                        } else if (b76 == 12) {
                                            c35827H3rA0041 = C35827H3r.A00(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b76);
                                        }
                                    }
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                                if (c58942lE.A00 == A18.A00) {
                                    abstractC30253EFc.A0o();
                                    C35827H3r c35827H3rA0042 = null;
                                    ArrayList arrayListA1F16 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h77 = abstractC30253EFc.A0h();
                                        byte b77 = c58942lEA0h77.A00;
                                        if (b77 == 0) {
                                            abstractC30253EFc.A0p();
                                            H1H h1h = new H1H();
                                            h1h.threadKey = c35827H3rA0042;
                                            h1h.bizInboxTags = arrayListA1F16;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (c35827H3rA0042 == null) {
                                                throw FEj.A00(h1h);
                                            }
                                            if (arrayListA1F16 != null) {
                                                return h1h;
                                            }
                                            throw FEj.A02(h1h, "Required field 'bizInboxTags' was not present! Struct: ");
                                        }
                                        short s59 = c58942lEA0h77.A03;
                                        if (s59 != 1) {
                                            if (s59 == 2 && b77 == 15) {
                                                int iA0716 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                arrayListA1F16 = ECK.A1F(iA0716);
                                                if (iA0716 >= 0) {
                                                    for (int i18 = 0; i18 < iA0716; i18++) {
                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F16);
                                                    }
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b77);
                                            }
                                        } else if (b77 == 12) {
                                            c35827H3rA0042 = C35827H3r.A00(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b77);
                                        }
                                    }
                                    AbstractC30253EFc.A0D();
                                    throw C0RU.createAndThrow();
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case 121:
                                if (c58942lE.A00 == A1n.A00) {
                                    abstractC30253EFc.A0o();
                                    H5C h5cA00 = null;
                                    C35827H3r c35827H3rA0043 = null;
                                    String strA0l108 = null;
                                    FP5 fp5 = null;
                                    EnumC32558FPi enumC32558FPi = null;
                                    while (true) {
                                        C58942lE c58942lEA0h78 = abstractC30253EFc.A0h();
                                        byte b78 = c58942lEA0h78.A00;
                                        if (b78 == 0) {
                                            abstractC30253EFc.A0p();
                                            H4X h4x = new H4X();
                                            h4x.threadKey = c35827H3rA0043;
                                            h4x.messageId = strA0l108;
                                            h4x.takedownState = fp5;
                                            h4x.takedownSource = enumC32558FPi;
                                            h4x.message = h5cA00;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            H4X.A00(h4x);
                                            return h4x;
                                        }
                                        short s60 = c58942lEA0h78.A03;
                                        if (s60 != 1) {
                                            if (s60 != 2) {
                                                if (s60 != 3) {
                                                    if (s60 != 4) {
                                                        if (s60 == 5 && b78 == 12) {
                                                            h5cA00 = H5C.A00(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b78);
                                                        }
                                                    } else if (b78 == 8) {
                                                        int iA0f14 = abstractC30253EFc.A0f();
                                                        enumC32558FPi = iA0f14 != 1 ? iA0f14 != 2 ? iA0f14 != 3 ? iA0f14 != 4 ? null : EnumC32558FPi.ADMIN_DELETE : EnumC32558FPi.ADMIN_ASSIST : EnumC32558FPi.SRT : EnumC32558FPi.TEST;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b78);
                                                    }
                                                } else if (b78 == 8) {
                                                    int iA0f15 = abstractC30253EFc.A0f();
                                                    fp5 = iA0f15 != 1 ? iA0f15 != 2 ? null : FP5.RESTORED : FP5.TAKEN_DOWN;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b78);
                                                }
                                            } else if (b78 == 11) {
                                                strA0l108 = abstractC30253EFc.A0l();
                                            } else {
                                                TIF.A00(abstractC30253EFc, b78);
                                            }
                                        } else if (b78 == 12) {
                                            c35827H3rA0043 = C35827H3r.A00(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b78);
                                        }
                                    }
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            case 122:
                                if (c58942lE.A00 == A1F.A00) {
                                    abstractC30253EFc.A0o();
                                    C35827H3r c35827H3rA0044 = null;
                                    Long lA0C61 = null;
                                    FEk fEk = null;
                                    H1M h1m = null;
                                    while (true) {
                                        C58942lE c58942lEA0h79 = abstractC30253EFc.A0h();
                                        byte b79 = c58942lEA0h79.A00;
                                        if (b79 == 0) {
                                            abstractC30253EFc.A0p();
                                            H2Q h2q = new H2Q();
                                            h2q.threadKey = c35827H3rA0044;
                                            h2q.mediaId = lA0C61;
                                            h2q.eventMetadata = fEk;
                                            h2q.eventPayload = h1m;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (c35827H3rA0044 == null) {
                                                throw FEj.A00(h2q);
                                            }
                                            if (lA0C61 != null) {
                                                return h2q;
                                            }
                                            throw FEj.A02(h2q, "Required field 'mediaId' was not present! Struct: ");
                                        }
                                        short s61 = c58942lEA0h79.A03;
                                        if (s61 != 1) {
                                            if (s61 != 2) {
                                                if (s61 != 3) {
                                                    if (s61 == 4 && b79 == 12) {
                                                        abstractC30253EFc.A0o();
                                                        EnumC32549FOz enumC32549FOz = null;
                                                        H0U h0u = null;
                                                        while (true) {
                                                            C58942lE c58942lEA0h80 = abstractC30253EFc.A0h();
                                                            byte b80 = c58942lEA0h80.A00;
                                                            if (b80 == 0) {
                                                                abstractC30253EFc.A0p();
                                                                h1m = new H1M();
                                                                h1m.featureType = enumC32549FOz;
                                                                h1m.addressContent = h0u;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                if (enumC32549FOz == null) {
                                                                    throw FEj.A01(h1m, "Required field 'featureType' was not present! Struct: ");
                                                                }
                                                            } else {
                                                                short s62 = c58942lEA0h80.A03;
                                                                if (s62 != 1) {
                                                                    if (s62 == 2 && b80 == 12) {
                                                                        abstractC30253EFc.A0o();
                                                                        String strA0l109 = null;
                                                                        while (true) {
                                                                            C58942lE c58942lEA0h81 = abstractC30253EFc.A0h();
                                                                            byte b81 = c58942lEA0h81.A00;
                                                                            if (b81 == 0) {
                                                                                abstractC30253EFc.A0p();
                                                                                h0u = new H0U();
                                                                                h0u.plainAddress = strA0l109;
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                if (strA0l109 == null) {
                                                                                    throw FEj.A01(h0u, "Required field 'plainAddress' was not present! Struct: ");
                                                                                }
                                                                            } else if (c58942lEA0h81.A03 == 1 && b81 == 11) {
                                                                                strA0l109 = abstractC30253EFc.A0l();
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b81);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b80);
                                                                    }
                                                                } else if (b80 == 8) {
                                                                    int iA0f16 = abstractC30253EFc.A0f();
                                                                    enumC32549FOz = iA0f16 != 0 ? iA0f16 != 1 ? null : EnumC32549FOz.ADDRESS_COLLECTION : EnumC32549FOz.CONFIRM_PAYMENT;
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b80);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b79);
                                                    }
                                                } else if (b79 == 12) {
                                                    fEk = new FEk();
                                                    fEk.A08(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b79);
                                                }
                                            } else if (b79 == 10) {
                                                lA0C61 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b79);
                                            }
                                        } else if (b79 == 12) {
                                            c35827H3rA0044 = C35827H3r.A00(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b79);
                                        }
                                    }
                                }
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                            default:
                                TIF.A00(abstractC30253EFc, c58942lE.A00);
                                return null;
                        }
                }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:1420:0x153d, code lost:
    
        r33.A0p();
        r1 = new p000X.H5A();
        r1.f2010id = r8;
        r1.senderId = r16;
        r1.coordinate = r5;
        r1.expirationTime = r21;
        r1.canStopSendingLocation = r22;
        r1.shouldShowEta = r23;
        r1.offlineThreadingId = r24;
        r1.messageId = r25;
        r1.locationTitle = r26;
        r1.isActive = r27;
        r1.stopReason = r6;
        r1.destination = r7;
        r1.deviceId = r28;
        r1.fullAddress = r29;
        r1.senderName = r30;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        p000X.H5A.A00(r1);
        r9.add(r1);
        r10 = r10 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.H08
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A07(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc) {
        byte b;
        C35815H3f c35815H3f;
        C35754H0w c35754H0w;
        H1P h1p;
        H1Z h1z;
        H0R h0r;
        short s = c58942lE.A03;
        if (s == 124) {
            b = c58942lE.A00;
            if (b == A1u.A00) {
                abstractC30253EFc.A0o();
                C35827H3r c35827H3rA00 = null;
                Long lA0C = null;
                String strA0l = null;
                Long lA0C2 = null;
                String strA0l2 = null;
                Long lA0C3 = null;
                Long lA0C4 = null;
                String strA0l3 = null;
                String strA0l4 = null;
                Long lA0C5 = null;
                String strA0l5 = null;
                String strA0l6 = null;
                Long lA0C6 = null;
                String strA0l7 = null;
                while (true) {
                    C58942lE c58942lEA0h = abstractC30253EFc.A0h();
                    byte b2 = c58942lEA0h.A00;
                    if (b2 == 0) {
                        abstractC30253EFc.A0p();
                        C35815H3f c35815H3f2 = new C35815H3f();
                        c35815H3f2.threadKey = c35827H3rA00;
                        c35815H3f2.instructionKeyId = lA0C;
                        c35815H3f2.instructionKeyName = strA0l;
                        c35815H3f2.templateId = lA0C2;
                        c35815H3f2.templateName = strA0l2;
                        c35815H3f2.stickerId = lA0C3;
                        c35815H3f2.avatarStickerId = lA0C4;
                        c35815H3f2.imageUrl = strA0l3;
                        c35815H3f2.imageUrlMimeType = strA0l4;
                        c35815H3f2.imageUrlExpirationTimestamp = lA0C5;
                        c35815H3f2.thumbnailImageUrl = strA0l5;
                        c35815H3f2.thumbnailImageUrlMimeType = strA0l6;
                        c35815H3f2.thumbnailImageUrlExpirationTimestamp = lA0C6;
                        c35815H3f2.accessibilityLabel = strA0l7;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c35815H3f = c35815H3f2;
                        if (c35827H3rA00 == null) {
                            throw FEj.A01(c35815H3f2, "Required field 'threadKey' was not present! Struct: ");
                        }
                        return c35815H3f;
                    }
                    switch (c58942lEA0h.A03) {
                        case 1:
                            if (b2 == 12) {
                                c35827H3rA00 = C35827H3r.A00(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 2:
                            if (b2 == 10) {
                                lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 3:
                            if (b2 == 11) {
                                strA0l = abstractC30253EFc.A0l();
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 4:
                            if (b2 == 10) {
                                lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 5:
                            if (b2 == 11) {
                                strA0l2 = abstractC30253EFc.A0l();
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 6:
                            if (b2 == 10) {
                                lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 7:
                            if (b2 == 10) {
                                lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 8:
                            if (b2 == 11) {
                                strA0l3 = abstractC30253EFc.A0l();
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 9:
                            if (b2 == 11) {
                                strA0l4 = abstractC30253EFc.A0l();
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 10:
                            if (b2 == 10) {
                                lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 11:
                            if (b2 == 11) {
                                strA0l5 = abstractC30253EFc.A0l();
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 12:
                            if (b2 == 11) {
                                strA0l6 = abstractC30253EFc.A0l();
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 13:
                            if (b2 == 10) {
                                lA0C6 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        case 14:
                            if (b2 == 11) {
                                strA0l7 = abstractC30253EFc.A0l();
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                                break;
                            }
                        default:
                            TIF.A00(abstractC30253EFc, b2);
                            break;
                    }
                }
            }
            TIF.A00(abstractC30253EFc, b);
            return null;
        }
        if (s == 140) {
            b = c58942lE.A00;
            if (b == A0D.A00) {
                abstractC30253EFc.A0o();
                C35827H3r c35827H3rA002 = null;
                Long lA0C7 = null;
                Long lA0C8 = null;
                Boolean boolA09 = null;
                while (true) {
                    C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                    byte b3 = c58942lEA0h2.A00;
                    if (b3 == 0) {
                        abstractC30253EFc.A0p();
                        H4E h4e = new H4E();
                        h4e.threadKey = c35827H3rA002;
                        h4e.userId = lA0C7;
                        h4e.pageId = lA0C8;
                        h4e.isThreadCurrentlyHandledByAiAgent = boolA09;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        H4E.A00(h4e);
                        return h4e;
                    }
                    short s2 = c58942lEA0h2.A03;
                    if (s2 != 1) {
                        if (s2 != 2) {
                            if (s2 != 3) {
                                if (s2 == 4 && b3 == 2) {
                                    boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b3);
                                }
                            } else if (b3 == 10) {
                                lA0C8 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b3);
                            }
                        } else if (b3 == 10) {
                            lA0C7 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b3);
                        }
                    } else if (b3 == 12) {
                        c35827H3rA002 = C35827H3r.A00(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b3);
                    }
                }
            }
        } else if (s == 126) {
            b = c58942lE.A00;
            if (b == A0G.A00) {
                abstractC30253EFc.A0o();
                Long lA0C9 = null;
                Boolean boolA092 = null;
                while (true) {
                    C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                    byte b4 = c58942lEA0h3.A00;
                    if (b4 == 0) {
                        break;
                    }
                    short s3 = c58942lEA0h3.A03;
                    if (s3 != 1) {
                        if (s3 == 2 && b4 == 2) {
                            boolA092 = AbstractC30253EFc.A09(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b4);
                        }
                    } else if (b4 == 10) {
                        lA0C9 = AbstractC30253EFc.A0C(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b4);
                    }
                }
                abstractC30253EFc.A0p();
                C35754H0w c35754H0w2 = new C35754H0w();
                c35754H0w2.fbid = lA0C9;
                c35754H0w2.settingEnabled = boolA092;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c35754H0w = c35754H0w2;
                if (lA0C9 == null) {
                    throw FEj.A02(c35754H0w2, "Required field 'fbid' was not present! Struct: ");
                }
                if (boolA092 == null) {
                    throw FEj.A02(c35754H0w2, "Required field 'settingEnabled' was not present! Struct: ");
                }
                return c35754H0w;
            }
        } else if (s == 127) {
            b = c58942lE.A00;
            if (b == A0F.A00) {
                abstractC30253EFc.A0o();
                Long lA0C10 = null;
                Long lA0C11 = null;
                while (true) {
                    C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                    byte b5 = c58942lEA0h4.A00;
                    if (b5 == 0) {
                        break;
                    }
                    short s4 = c58942lEA0h4.A03;
                    if (s4 != 1) {
                        if (s4 == 2 && b5 == 10) {
                            lA0C11 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b5);
                        }
                    } else if (b5 == 10) {
                        lA0C10 = AbstractC30253EFc.A0C(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b5);
                    }
                }
                abstractC30253EFc.A0p();
                C35753H0v c35753H0v = new C35753H0v();
                c35753H0v.fbid = lA0C10;
                c35753H0v.settingDeliveryTime = lA0C11;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c35754H0w = c35753H0v;
                if (lA0C10 == null) {
                    throw FEj.A02(c35753H0v, "Required field 'fbid' was not present! Struct: ");
                }
                if (lA0C11 == null) {
                    throw FEj.A02(c35753H0v, "Required field 'settingDeliveryTime' was not present! Struct: ");
                }
                return c35754H0w;
            }
        } else if (s == 136) {
            b = c58942lE.A00;
            if (b == A17.A00) {
                abstractC30253EFc.A0o();
                String strA0l8 = null;
                C35827H3r c35827H3rA003 = null;
                String strA0l9 = null;
                String strA0l10 = null;
                Long lA0C12 = null;
                while (true) {
                    C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                    byte b6 = c58942lEA0h5.A00;
                    if (b6 == 0) {
                        abstractC30253EFc.A0p();
                        H4W h4w = new H4W();
                        h4w.threadKey = c35827H3rA003;
                        h4w.suggestionContent = strA0l9;
                        h4w.suggestionType = strA0l10;
                        h4w.triggeredTimestamp = lA0C12;
                        h4w.triggerId = strA0l8;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        H4W.A00(h4w);
                        return h4w;
                    }
                    short s5 = c58942lEA0h5.A03;
                    if (s5 != 1) {
                        if (s5 != 2) {
                            if (s5 != 3) {
                                if (s5 != 4) {
                                    if (s5 == 5 && b6 == 11) {
                                        strA0l8 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b6);
                                    }
                                } else if (b6 == 10) {
                                    lA0C12 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b6);
                                }
                            } else if (b6 == 11) {
                                strA0l10 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b6);
                            }
                        } else if (b6 == 11) {
                            strA0l9 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b6);
                        }
                    } else if (b6 == 12) {
                        c35827H3rA003 = C35827H3r.A00(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b6);
                    }
                }
            }
        } else if (s != 137) {
            switch (s) {
                case 1:
                    b = c58942lE.A00;
                    if (b == A03.A00) {
                        return C35849H4n.A00(abstractC30253EFc);
                    }
                    break;
                case 2:
                    b = c58942lE.A00;
                    if (b == A05.A00) {
                        return C35850H4o.A00(abstractC30253EFc);
                    }
                    break;
                case 3:
                    b = c58942lE.A00;
                    if (b == A0T.A00) {
                        return C35857H4v.A00(abstractC30253EFc);
                    }
                    break;
                case 4:
                    b = c58942lE.A00;
                    if (b == A07.A00) {
                        return C35851H4p.A00(abstractC30253EFc);
                    }
                    break;
                case 5:
                    b = c58942lE.A00;
                    if (b == A08.A00) {
                        return H5K.A00(abstractC30253EFc);
                    }
                    break;
                case 6:
                    b = c58942lE.A00;
                    if (b == A1U.A00) {
                        return H50.A00(abstractC30253EFc);
                    }
                    break;
                case 7:
                    b = c58942lE.A00;
                    if (b == A0N.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA004 = null;
                        Long lA0C13 = null;
                        String strA0l11 = null;
                        while (true) {
                            C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                            byte b7 = c58942lEA0h6.A00;
                            if (b7 == 0) {
                                abstractC30253EFc.A0p();
                                C35781H1x c35781H1x = new C35781H1x();
                                c35781H1x.threadKey = c35827H3rA004;
                                c35781H1x.timestamp = lA0C13;
                                c35781H1x.threadDescription = strA0l11;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (c35827H3rA004 == null) {
                                    throw FEj.A00(c35781H1x);
                                }
                                if (lA0C13 == null) {
                                    throw FEj.A02(c35781H1x, "Required field 'timestamp' was not present! Struct: ");
                                }
                                return c35781H1x;
                            }
                            short s6 = c58942lEA0h6.A03;
                            if (s6 != 1) {
                                if (s6 != 2) {
                                    if (s6 == 3 && b7 == 11) {
                                        strA0l11 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b7);
                                    }
                                } else if (b7 == 10) {
                                    lA0C13 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                }
                            } else if (b7 == 12) {
                                c35827H3rA004 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b7);
                            }
                        }
                    }
                    break;
                case 8:
                    b = c58942lE.A00;
                    if (b == A22.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA005 = null;
                        ArrayList arrayListA1F = null;
                        while (true) {
                            C58942lE c58942lEA0h7 = abstractC30253EFc.A0h();
                            byte b8 = c58942lEA0h7.A00;
                            if (b8 == 0) {
                                abstractC30253EFc.A0p();
                                H17 h17 = new H17();
                                h17.threadKey = c35827H3rA005;
                                h17.messageLiveLocations = arrayListA1F;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (c35827H3rA005 == null) {
                                    throw FEj.A00(h17);
                                }
                                if (arrayListA1F == null) {
                                    throw FEj.A02(h17, "Required field 'messageLiveLocations' was not present! Struct: ");
                                }
                                return h17;
                            }
                            short s7 = c58942lEA0h7.A03;
                            if (s7 != 1) {
                                if (s7 == 2 && b8 == 15) {
                                    int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    int i = 0;
                                    arrayListA1F = ECK.A1F(iA07);
                                    if (iA07 < 0) {
                                        break;
                                    } else {
                                        while (i < iA07) {
                                            abstractC30253EFc.A0o();
                                            Long lA0C14 = null;
                                            Long lA0C15 = null;
                                            C35848H4m c35848H4m = null;
                                            Long lA0C16 = null;
                                            Boolean boolA093 = null;
                                            Boolean boolA094 = null;
                                            String strA0l12 = null;
                                            String strA0l13 = null;
                                            String strA0l14 = null;
                                            Boolean boolA095 = null;
                                            FPW fpw = null;
                                            H26 h26 = null;
                                            String strA0l15 = null;
                                            String strA0l16 = null;
                                            String strA0l17 = null;
                                            while (true) {
                                                C58942lE c58942lEA0h8 = abstractC30253EFc.A0h();
                                                byte b9 = c58942lEA0h8.A00;
                                                if (b9 == 0) {
                                                    break;
                                                }
                                                switch (c58942lEA0h8.A03) {
                                                    case 1:
                                                        if (b9 == 10) {
                                                            lA0C14 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 2:
                                                        if (b9 == 10) {
                                                            lA0C15 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 3:
                                                        if (b9 == 12) {
                                                            abstractC30253EFc.A0o();
                                                            Long lA0C17 = null;
                                                            Long lA0C18 = null;
                                                            Long lA0C19 = null;
                                                            Long lA0C20 = null;
                                                            Long lA0C21 = null;
                                                            Long lA0C22 = null;
                                                            Long lA0C23 = null;
                                                            Long lA0C24 = null;
                                                            while (true) {
                                                                C58942lE c58942lEA0h9 = abstractC30253EFc.A0h();
                                                                byte b10 = c58942lEA0h9.A00;
                                                                if (b10 != 0) {
                                                                    switch (c58942lEA0h9.A03) {
                                                                        case 1:
                                                                            if (b10 == 10) {
                                                                                lA0C18 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                                break;
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b10);
                                                                                break;
                                                                            }
                                                                        case 2:
                                                                            if (b10 == 10) {
                                                                                lA0C19 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                                break;
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b10);
                                                                                break;
                                                                            }
                                                                        case 3:
                                                                            if (b10 == 10) {
                                                                                lA0C20 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                                break;
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b10);
                                                                                break;
                                                                            }
                                                                        case 4:
                                                                            if (b10 == 10) {
                                                                                lA0C21 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                                break;
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b10);
                                                                                break;
                                                                            }
                                                                        case 5:
                                                                            if (b10 == 10) {
                                                                                lA0C22 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                                break;
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b10);
                                                                                break;
                                                                            }
                                                                        case 6:
                                                                            if (b10 == 10) {
                                                                                lA0C23 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                                break;
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b10);
                                                                                break;
                                                                            }
                                                                        case 7:
                                                                            if (b10 == 10) {
                                                                                lA0C24 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                                break;
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b10);
                                                                                break;
                                                                            }
                                                                        case 8:
                                                                            if (b10 == 10) {
                                                                                lA0C17 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                                break;
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b10);
                                                                                break;
                                                                            }
                                                                        default:
                                                                            TIF.A00(abstractC30253EFc, b10);
                                                                            break;
                                                                    }
                                                                } else {
                                                                    abstractC30253EFc.A0p();
                                                                    c35848H4m = new C35848H4m();
                                                                    c35848H4m.latitude = lA0C18;
                                                                    c35848H4m.longitude = lA0C19;
                                                                    c35848H4m.timestampMilliseconds = lA0C20;
                                                                    c35848H4m.accuracyMillimeters = lA0C21;
                                                                    c35848H4m.speedMillimetersPerSecond = lA0C22;
                                                                    c35848H4m.altitudeMillimeters = lA0C23;
                                                                    c35848H4m.altitudeAccuracyMillimeters = lA0C24;
                                                                    c35848H4m.bearingDegrees = lA0C17;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    C35848H4m.A00(c35848H4m);
                                                                }
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 4:
                                                        if (b9 == 10) {
                                                            lA0C16 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 5:
                                                        if (b9 == 2) {
                                                            boolA093 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 6:
                                                        if (b9 == 2) {
                                                            boolA094 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 7:
                                                        if (b9 == 11) {
                                                            strA0l12 = abstractC30253EFc.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 8:
                                                        if (b9 == 11) {
                                                            strA0l13 = abstractC30253EFc.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 9:
                                                        if (b9 == 11) {
                                                            strA0l14 = abstractC30253EFc.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 10:
                                                        if (b9 == 2) {
                                                            boolA095 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 11:
                                                        if (b9 == 8) {
                                                            int iA0f = abstractC30253EFc.A0f();
                                                            fpw = iA0f != 1 ? iA0f != 2 ? iA0f != 3 ? null : FPW.ARRIVED : FPW.CANCELED : FPW.EXPIRED;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 12:
                                                        if (b9 == 12) {
                                                            abstractC30253EFc.A0o();
                                                            Long lA0C25 = null;
                                                            Long lA0C26 = null;
                                                            String strA0l18 = null;
                                                            while (true) {
                                                                C58942lE c58942lEA0h10 = abstractC30253EFc.A0h();
                                                                byte b11 = c58942lEA0h10.A00;
                                                                if (b11 == 0) {
                                                                    abstractC30253EFc.A0p();
                                                                    h26 = new H26();
                                                                    h26.latitude = lA0C25;
                                                                    h26.longitude = lA0C26;
                                                                    h26.label = strA0l18;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    if (lA0C25 == null) {
                                                                        throw FEj.A02(h26, "Required field 'latitude' was not present! Struct: ");
                                                                    }
                                                                    if (lA0C26 == null) {
                                                                        throw FEj.A02(h26, "Required field 'longitude' was not present! Struct: ");
                                                                    }
                                                                } else {
                                                                    short s8 = c58942lEA0h10.A03;
                                                                    if (s8 != 1) {
                                                                        if (s8 != 2) {
                                                                            if (s8 == 3 && b11 == 11) {
                                                                                strA0l18 = abstractC30253EFc.A0l();
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b11);
                                                                            }
                                                                        } else if (b11 == 10) {
                                                                            lA0C26 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                        } else {
                                                                            TIF.A00(abstractC30253EFc, b11);
                                                                        }
                                                                    } else if (b11 == 10) {
                                                                        lA0C25 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b11);
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                        break;
                                                    case 13:
                                                        if (b9 == 11) {
                                                            strA0l15 = abstractC30253EFc.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 14:
                                                        if (b9 == 11) {
                                                            strA0l16 = abstractC30253EFc.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    case 15:
                                                        if (b9 == 11) {
                                                            strA0l17 = abstractC30253EFc.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b9);
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b9);
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                }
                            } else if (b8 == 12) {
                                c35827H3rA005 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b8);
                            }
                        }
                    }
                    break;
                case 9:
                    b = c58942lE.A00;
                    if (b == A1G.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA006 = null;
                        Boolean boolA096 = null;
                        while (true) {
                            C58942lE c58942lEA0h11 = abstractC30253EFc.A0h();
                            byte b12 = c58942lEA0h11.A00;
                            if (b12 == 0) {
                                abstractC30253EFc.A0p();
                                H1N h1n = new H1N();
                                h1n.threadKey = c35827H3rA006;
                                h1n.isPinProtected = boolA096;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (c35827H3rA006 == null) {
                                    throw FEj.A00(h1n);
                                }
                                if (boolA096 == null) {
                                    throw FEj.A02(h1n, "Required field 'isPinProtected' was not present! Struct: ");
                                }
                                return h1n;
                            }
                            short s9 = c58942lEA0h11.A03;
                            if (s9 != 1) {
                                if (s9 == 2 && b12 == 2) {
                                    boolA096 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b12);
                                }
                            } else if (b12 == 12) {
                                c35827H3rA006 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b12);
                            }
                        }
                    }
                    break;
                case 10:
                    b = c58942lE.A00;
                    if (b == A0a.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C27 = null;
                        C35827H3r c35827H3rA007 = null;
                        String strA0l19 = null;
                        FP4 fp4 = null;
                        Long lA0C28 = null;
                        String strA0l20 = null;
                        Long lA0C29 = null;
                        String strA0l21 = null;
                        Long lA0C30 = null;
                        while (true) {
                            C58942lE c58942lEA0h12 = abstractC30253EFc.A0h();
                            byte b13 = c58942lEA0h12.A00;
                            if (b13 == 0) {
                                abstractC30253EFc.A0p();
                                C35852H4q c35852H4q = new C35852H4q();
                                c35852H4q.threadKey = c35827H3rA007;
                                c35852H4q.messageId = strA0l19;
                                c35852H4q.action = fp4;
                                c35852H4q.userId = lA0C28;
                                c35852H4q.reaction = strA0l20;
                                c35852H4q.senderId = lA0C29;
                                c35852H4q.offlineThreadingId = strA0l21;
                                c35852H4q.reactionTimestamp = lA0C30;
                                c35852H4q.reactionStyle = lA0C27;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C35852H4q.A00(c35852H4q);
                                return c35852H4q;
                            }
                            switch (c58942lEA0h12.A03) {
                                case 1:
                                    if (b13 == 12) {
                                        c35827H3rA007 = C35827H3r.A00(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                        break;
                                    }
                                case 2:
                                    if (b13 == 11) {
                                        strA0l19 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                        break;
                                    }
                                case 3:
                                    if (b13 == 8) {
                                        int iA0f2 = abstractC30253EFc.A0f();
                                        if (iA0f2 != 0) {
                                            if (iA0f2 != 1) {
                                                fp4 = null;
                                                break;
                                            } else {
                                                fp4 = FP4.REMOVE_REACTION;
                                                break;
                                            }
                                        } else {
                                            fp4 = FP4.ADD_REACTION;
                                            break;
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                        break;
                                    }
                                case 4:
                                    if (b13 == 10) {
                                        lA0C28 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                        break;
                                    }
                                case 5:
                                    if (b13 == 11) {
                                        strA0l20 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                        break;
                                    }
                                case 6:
                                    if (b13 == 10) {
                                        lA0C29 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                        break;
                                    }
                                case 7:
                                    if (b13 == 11) {
                                        strA0l21 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                        break;
                                    }
                                case 8:
                                    if (b13 == 10) {
                                        lA0C30 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                        break;
                                    }
                                case 9:
                                    if (b13 == 10) {
                                        lA0C27 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                        break;
                                    }
                                default:
                                    TIF.A00(abstractC30253EFc, b13);
                                    break;
                            }
                        }
                    }
                    break;
                case 11:
                    b = c58942lE.A00;
                    if (b == A1R.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA008 = null;
                        FPC fpc = null;
                        while (true) {
                            C58942lE c58942lEA0h13 = abstractC30253EFc.A0h();
                            byte b14 = c58942lEA0h13.A00;
                            if (b14 == 0) {
                                abstractC30253EFc.A0p();
                                H1P h1p2 = new H1P();
                                h1p2.threadKey = c35827H3rA008;
                                h1p2.roomDiscoverableMode = fpc;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                h1p = h1p2;
                                if (c35827H3rA008 == null) {
                                    throw FEj.A00(h1p2);
                                }
                                if (fpc == null) {
                                    throw FEj.A02(h1p2, "Required field 'roomDiscoverableMode' was not present! Struct: ");
                                }
                                return h1p;
                            }
                            short s10 = c58942lEA0h13.A03;
                            if (s10 != 1) {
                                if (s10 == 2 && b14 == 8) {
                                    int iA0f3 = abstractC30253EFc.A0f();
                                    fpc = iA0f3 != 0 ? iA0f3 != 1 ? null : FPC.DISCOVERABLE : FPC.HIDDEN;
                                } else {
                                    TIF.A00(abstractC30253EFc, b14);
                                }
                            } else if (b14 == 12) {
                                c35827H3rA008 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b14);
                            }
                        }
                    }
                    break;
                case 12:
                    b = c58942lE.A00;
                    if (b == A1d.A00) {
                        abstractC30253EFc.A0o();
                        ArrayList arrayListA1F2 = null;
                        String strA0l22 = null;
                        while (true) {
                            C58942lE c58942lEA0h14 = abstractC30253EFc.A0h();
                            byte b15 = c58942lEA0h14.A00;
                            if (b15 == 0) {
                                abstractC30253EFc.A0p();
                                H1T h1t = new H1T();
                                h1t.threadKeys = arrayListA1F2;
                                h1t.graphQLResult = strA0l22;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                h1p = h1t;
                                if (arrayListA1F2 == null) {
                                    throw FEj.A02(h1t, "Required field 'threadKeys' was not present! Struct: ");
                                }
                                if (strA0l22 == null) {
                                    throw FEj.A02(h1t, "Required field 'graphQLResult' was not present! Struct: ");
                                }
                            } else {
                                short s11 = c58942lEA0h14.A03;
                                if (s11 != 1) {
                                    if (s11 == 2 && b15 == 11) {
                                        strA0l22 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b15);
                                    }
                                } else if (b15 == 15) {
                                    int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F2 = ECK.A1F(iA072);
                                    if (iA072 >= 0) {
                                        for (int i2 = 0; i2 < iA072; i2++) {
                                            arrayListA1F2.add(C35827H3r.A00(abstractC30253EFc));
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b15);
                                }
                            }
                        }
                        AbstractC30253EFc.A0D();
                        throw C0RU.createAndThrow();
                    }
                    break;
                case 13:
                    b = c58942lE.A00;
                    if (b == A0X.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C31 = null;
                        while (true) {
                            C58942lE c58942lEA0h15 = abstractC30253EFc.A0h();
                            byte b16 = c58942lEA0h15.A00;
                            if (b16 == 0) {
                                abstractC30253EFc.A0p();
                                H0O h0o = new H0O();
                                h0o.newMessageCount = lA0C31;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35815H3f = h0o;
                                if (lA0C31 == null) {
                                    throw FEj.A01(h0o, "Required field 'newMessageCount' was not present! Struct: ");
                                }
                                return c35815H3f;
                            }
                            if (c58942lEA0h15.A03 == 1 && b16 == 10) {
                                lA0C31 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b16);
                            }
                        }
                    }
                    break;
                case 14:
                    b = c58942lE.A00;
                    if (b == A0y.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA009 = null;
                        FPE fpe = null;
                        while (true) {
                            C58942lE c58942lEA0h16 = abstractC30253EFc.A0h();
                            byte b17 = c58942lEA0h16.A00;
                            if (b17 == 0) {
                                abstractC30253EFc.A0p();
                                H1F h1f = new H1F();
                                h1f.threadKey = c35827H3rA009;
                                h1f.muteState = fpe;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (c35827H3rA009 == null) {
                                    throw FEj.A00(h1f);
                                }
                                if (fpe != null) {
                                    return h1f;
                                }
                                throw FEj.A02(h1f, "Required field 'muteState' was not present! Struct: ");
                            }
                            short s12 = c58942lEA0h16.A03;
                            if (s12 != 1) {
                                if (s12 == 2 && b17 == 8) {
                                    int iA0f4 = abstractC30253EFc.A0f();
                                    fpe = iA0f4 != 0 ? iA0f4 != 1 ? null : FPE.MUTED : FPE.NOT_MUTED;
                                } else {
                                    TIF.A00(abstractC30253EFc, b17);
                                }
                            } else if (b17 == 12) {
                                c35827H3rA009 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b17);
                            }
                        }
                    }
                    break;
                case 15:
                    b = c58942lE.A00;
                    if (b == A0x.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0010 = null;
                        FPE fpe2 = null;
                        while (true) {
                            C58942lE c58942lEA0h17 = abstractC30253EFc.A0h();
                            byte b18 = c58942lEA0h17.A00;
                            if (b18 == 0) {
                                abstractC30253EFc.A0p();
                                H1E h1e = new H1E();
                                h1e.threadKey = c35827H3rA0010;
                                h1e.muteState = fpe2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (c35827H3rA0010 == null) {
                                    throw FEj.A00(h1e);
                                }
                                if (fpe2 != null) {
                                    return h1e;
                                }
                                throw FEj.A02(h1e, "Required field 'muteState' was not present! Struct: ");
                            }
                            short s13 = c58942lEA0h17.A03;
                            if (s13 != 1) {
                                if (s13 == 2 && b18 == 8) {
                                    int iA0f5 = abstractC30253EFc.A0f();
                                    fpe2 = iA0f5 != 0 ? iA0f5 != 1 ? null : FPE.MUTED : FPE.NOT_MUTED;
                                } else {
                                    TIF.A00(abstractC30253EFc, b18);
                                }
                            } else if (b18 == 12) {
                                c35827H3rA0010 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b18);
                            }
                        }
                    }
                    break;
                case 16:
                    b = c58942lE.A00;
                    if (b == A12.A00) {
                        abstractC30253EFc.A0o();
                        String strA0l23 = null;
                        while (true) {
                            C58942lE c58942lEA0h18 = abstractC30253EFc.A0h();
                            byte b19 = c58942lEA0h18.A00;
                            if (b19 == 0) {
                                abstractC30253EFc.A0p();
                                H0R h0r2 = new H0R();
                                h0r2.serialized_directives = strA0l23;
                                h0r = h0r2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return h0r;
                            }
                            if (c58942lEA0h18.A03 == 1 && b19 == 11) {
                                strA0l23 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b19);
                            }
                        }
                    }
                    break;
                case 17:
                    b = c58942lE.A00;
                    if (b == A0r.A00) {
                        abstractC30253EFc.A0o();
                        ArrayList arrayListA1F3 = null;
                        ArrayList arrayListA1F4 = null;
                        C35827H3r c35827H3rA0011 = null;
                        while (true) {
                            C58942lE c58942lEA0h19 = abstractC30253EFc.A0h();
                            byte b20 = c58942lEA0h19.A00;
                            if (b20 == 0) {
                                abstractC30253EFc.A0p();
                                C35783H1z c35783H1z = new C35783H1z();
                                c35783H1z.participantsAdded = arrayListA1F3;
                                c35783H1z.participantsRemoved = arrayListA1F4;
                                c35783H1z.threadKey = c35827H3rA0011;
                                h0r = c35783H1z;
                                break;
                            } else {
                                short s14 = c58942lEA0h19.A03;
                                int i3 = 0;
                                if (s14 != 1) {
                                    if (s14 != 2) {
                                        if (s14 == 3 && b20 == 12) {
                                            c35827H3rA0011 = C35827H3r.A00(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b20);
                                        }
                                    } else if (b20 == 15) {
                                        int iA073 = AbstractC30253EFc.A07(abstractC30253EFc);
                                        arrayListA1F4 = ECK.A1F(iA073);
                                        if (iA073 >= 0) {
                                            while (i3 < iA073) {
                                                AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F4);
                                                i3++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b20);
                                    }
                                } else if (b20 == 15) {
                                    int iA074 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F3 = ECK.A1F(iA074);
                                    if (iA074 >= 0) {
                                        while (i3 < iA074) {
                                            arrayListA1F3.add(C35855H4t.A00(abstractC30253EFc));
                                            i3++;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b20);
                                }
                            }
                        }
                        AbstractC30253EFc.A0D();
                        throw C0RU.createAndThrow();
                    }
                    break;
                case 18:
                    b = c58942lE.A00;
                    if (b == A20.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0012 = null;
                        FPG fpg = null;
                        while (true) {
                            C58942lE c58942lEA0h20 = abstractC30253EFc.A0h();
                            byte b21 = c58942lEA0h20.A00;
                            if (b21 == 0) {
                                abstractC30253EFc.A0p();
                                H1Z h1z2 = new H1Z();
                                h1z2.threadKey = c35827H3rA0012;
                                h1z2.videoRoomMode = fpg;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                h1z = h1z2;
                                if (c35827H3rA0012 == null) {
                                    throw FEj.A00(h1z2);
                                }
                                if (fpg == null) {
                                    throw FEj.A02(h1z2, "Required field 'videoRoomMode' was not present! Struct: ");
                                }
                                return h1z;
                            }
                            short s15 = c58942lEA0h20.A03;
                            if (s15 != 1) {
                                if (s15 == 2 && b21 == 8) {
                                    int iA0f6 = abstractC30253EFc.A0f();
                                    fpg = iA0f6 != 0 ? iA0f6 != 1 ? null : FPG.VIDEO_ROOM : FPG.NON_VIDEO_ROOM;
                                } else {
                                    TIF.A00(abstractC30253EFc, b21);
                                }
                            } else if (b21 == 12) {
                                c35827H3rA0012 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b21);
                            }
                        }
                    }
                    break;
                case 19:
                    b = c58942lE.A00;
                    if (b == A1Q.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0013 = null;
                        while (true) {
                            C58942lE c58942lEA0h21 = abstractC30253EFc.A0h();
                            byte b22 = c58942lEA0h21.A00;
                            if (b22 == 0) {
                                abstractC30253EFc.A0p();
                                H0W h0w = new H0W();
                                h0w.threadKey = c35827H3rA0013;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35815H3f = h0w;
                                if (c35827H3rA0013 == null) {
                                    throw FEj.A01(h0w, "Required field 'threadKey' was not present! Struct: ");
                                }
                                return c35815H3f;
                            }
                            if (c58942lEA0h21.A03 == 1 && b22 == 12) {
                                c35827H3rA0013 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b22);
                            }
                        }
                    }
                    break;
                case 20:
                    b = c58942lE.A00;
                    if (b == A1J.A00) {
                        abstractC30253EFc.A0o();
                        Boolean boolA097 = null;
                        C35827H3r c35827H3rA0014 = null;
                        Long lA0C32 = null;
                        Long lA0C33 = null;
                        String strA0l24 = null;
                        Boolean boolA098 = null;
                        while (true) {
                            C58942lE c58942lEA0h22 = abstractC30253EFc.A0h();
                            byte b23 = c58942lEA0h22.A00;
                            if (b23 == 0) {
                                abstractC30253EFc.A0p();
                                C35794H2k c35794H2k = new C35794H2k();
                                c35794H2k.threadKey = c35827H3rA0014;
                                c35794H2k.composerBadgeCount = lA0C32;
                                c35794H2k.tabBadgeCount = lA0C33;
                                c35794H2k.type = strA0l24;
                                c35794H2k.reset_all = boolA098;
                                c35794H2k.invalidate_cache = boolA097;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35815H3f = c35794H2k;
                                if (strA0l24 == null) {
                                    throw FEj.A01(c35794H2k, "Required field 'type' was not present! Struct: ");
                                }
                                return c35815H3f;
                            }
                            switch (c58942lEA0h22.A03) {
                                case 1:
                                    if (b23 == 12) {
                                        c35827H3rA0014 = C35827H3r.A00(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b23);
                                        break;
                                    }
                                case 2:
                                    if (b23 == 10) {
                                        lA0C32 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b23);
                                        break;
                                    }
                                case 3:
                                    if (b23 == 10) {
                                        lA0C33 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b23);
                                        break;
                                    }
                                case 4:
                                    if (b23 == 11) {
                                        strA0l24 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b23);
                                        break;
                                    }
                                case 5:
                                    if (b23 == 2) {
                                        boolA098 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b23);
                                        break;
                                    }
                                case 6:
                                    if (b23 == 2) {
                                        boolA097 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b23);
                                        break;
                                    }
                                default:
                                    TIF.A00(abstractC30253EFc, b23);
                                    break;
                            }
                        }
                    }
                    break;
                case 21:
                    b = c58942lE.A00;
                    if (b == A0R.A00) {
                        abstractC30253EFc.A0o();
                        Boolean boolA099 = null;
                        while (true) {
                            C58942lE c58942lEA0h23 = abstractC30253EFc.A0h();
                            byte b24 = c58942lEA0h23.A00;
                            if (b24 == 0) {
                                abstractC30253EFc.A0p();
                                H0N h0n = new H0N();
                                h0n.adsRefresh = boolA099;
                                h0r = h0n;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return h0r;
                            }
                            if (c58942lEA0h23.A03 == 1 && b24 == 2) {
                                boolA099 = AbstractC30253EFc.A09(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b24);
                            }
                        }
                    }
                    break;
                case 22:
                    b = c58942lE.A00;
                    if (b == A1N.A00) {
                        return H59.A00(abstractC30253EFc);
                    }
                    break;
                case 23:
                    b = c58942lE.A00;
                    if (b == A0q.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C34 = null;
                        String strA0l25 = null;
                        C35855H4t c35855H4tA00 = null;
                        ArrayList arrayListA1F5 = null;
                        while (true) {
                            C58942lE c58942lEA0h24 = abstractC30253EFc.A0h();
                            byte b25 = c58942lEA0h24.A00;
                            if (b25 == 0) {
                                abstractC30253EFc.A0p();
                                H4J h4j = new H4J();
                                h4j.threadFbid = lA0C34;
                                h4j.messageId = strA0l25;
                                h4j.actor = c35855H4tA00;
                                h4j.actions = arrayListA1F5;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                H4J.A00(h4j);
                                return h4j;
                            }
                            short s16 = c58942lEA0h24.A03;
                            if (s16 != 1) {
                                if (s16 != 2) {
                                    if (s16 != 3) {
                                        if (s16 == 4 && b25 == 15) {
                                            int iA075 = AbstractC30253EFc.A07(abstractC30253EFc);
                                            arrayListA1F5 = ECK.A1F(iA075);
                                            if (iA075 < 0) {
                                                break;
                                            } else {
                                                for (int i4 = 0; i4 < iA075; i4++) {
                                                    abstractC30253EFc.A0o();
                                                    String strA0l26 = null;
                                                    Integer numA0B = null;
                                                    Long lA0C35 = null;
                                                    while (true) {
                                                        C58942lE c58942lEA0h25 = abstractC30253EFc.A0h();
                                                        byte b26 = c58942lEA0h25.A00;
                                                        if (b26 == 0) {
                                                            abstractC30253EFc.A0p();
                                                            H29 h29 = new H29();
                                                            h29.reaction = strA0l26;
                                                            h29.offset = numA0B;
                                                            h29.timestamp = lA0C35;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            if (strA0l26 == null) {
                                                                throw FEj.A01(h29, "Required field 'reaction' was not present! Struct: ");
                                                            }
                                                            arrayListA1F5.add(h29);
                                                        } else {
                                                            short s17 = c58942lEA0h25.A03;
                                                            if (s17 != 1) {
                                                                if (s17 != 2) {
                                                                    if (s17 == 3 && b26 == 10) {
                                                                        lA0C35 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b26);
                                                                    }
                                                                } else if (b26 == 8) {
                                                                    numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b26);
                                                                }
                                                            } else if (b26 == 11) {
                                                                strA0l26 = abstractC30253EFc.A0l();
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b26);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b25);
                                        }
                                    } else if (b25 == 12) {
                                        c35855H4tA00 = C35855H4t.A00(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b25);
                                    }
                                } else if (b25 == 11) {
                                    strA0l25 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b25);
                                }
                            } else if (b25 == 10) {
                                lA0C34 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b25);
                            }
                        }
                    }
                    break;
                case 24:
                    b = c58942lE.A00;
                    if (b == A10.A00) {
                        abstractC30253EFc.A0o();
                        C35854H4s c35854H4s = null;
                        H2A h2a = null;
                        C35816H3g c35816H3g = null;
                        while (true) {
                            C58942lE c58942lEA0h26 = abstractC30253EFc.A0h();
                            byte b27 = c58942lEA0h26.A00;
                            if (b27 == 0) {
                                abstractC30253EFc.A0p();
                                H21 h21 = new H21();
                                h21.messageMetadata = c35854H4s;
                                h21.bakedView = h2a;
                                h21.extensibleMetadata = c35816H3g;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35815H3f = h21;
                                if (c35854H4s == null) {
                                    throw FEj.A01(h21, "Required field 'messageMetadata' was not present! Struct: ");
                                }
                            } else {
                                short s18 = c58942lEA0h26.A03;
                                if (s18 != 1) {
                                    if (s18 != 2) {
                                        if (s18 == 3 && b27 == 12) {
                                            abstractC30253EFc.A0o();
                                            String strA0l27 = null;
                                            ArrayList arrayListA1G = null;
                                            ArrayList arrayListA1G2 = null;
                                            C35789H2f c35789H2f = null;
                                            C35759H1b c35759H1b = null;
                                            Long lA0C36 = null;
                                            ArrayList arrayListA1G3 = null;
                                            ArrayList arrayListA1G4 = null;
                                            C35826H3q c35826H3qA00 = null;
                                            C35824H3o c35824H3oA00 = null;
                                            Boolean boolA0910 = null;
                                            Boolean boolA0911 = null;
                                            Boolean boolA0912 = null;
                                            Boolean boolA0913 = null;
                                            while (true) {
                                                C58942lE c58942lEA0h27 = abstractC30253EFc.A0h();
                                                byte b28 = c58942lEA0h27.A00;
                                                if (b28 == 0) {
                                                    abstractC30253EFc.A0p();
                                                    c35816H3g = new C35816H3g();
                                                    c35816H3g.frameStyle = strA0l27;
                                                    c35816H3g.mentions = arrayListA1G;
                                                    c35816H3g.montageStoryOverlays = arrayListA1G2;
                                                    c35816H3g.montageBusinessPlatformMetadata = c35789H2f;
                                                    c35816H3g.montageAttribution = c35759H1b;
                                                    c35816H3g.textFormatPresetId = lA0C36;
                                                    c35816H3g.shareAttachmentIds = arrayListA1G3;
                                                    c35816H3g.shareAttachments = arrayListA1G4;
                                                    c35816H3g.defaultBackground = c35826H3qA00;
                                                    c35816H3g.backgroundColorInfo = c35824H3oA00;
                                                    c35816H3g.canShowStoryInThread = boolA0910;
                                                    c35816H3g.hasLongTextMetadata = boolA0911;
                                                    c35816H3g.hasMediaText = boolA0912;
                                                    c35816H3g.isProfilePictureStory = boolA0913;
                                                } else {
                                                    switch (c58942lEA0h27.A03) {
                                                        case 1:
                                                            if (b28 == 11) {
                                                                strA0l27 = abstractC30253EFc.A0l();
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                        case 2:
                                                            if (b28 == 15) {
                                                                int iA076 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1G = ECK.A1G(iA076);
                                                                if (iA076 < 0) {
                                                                    break;
                                                                } else {
                                                                    for (int i5 = 0; i5 < iA076; i5++) {
                                                                        AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1G);
                                                                    }
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                        case 3:
                                                            if (b28 == 15) {
                                                                int iA077 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1G2 = ECK.A1G(iA077);
                                                                if (iA077 < 0) {
                                                                    break;
                                                                } else {
                                                                    for (int i6 = 0; i6 < iA077; i6++) {
                                                                        C32392FEu c32392FEu = new C32392FEu();
                                                                        c32392FEu.A08(abstractC30253EFc);
                                                                        arrayListA1G2.add(c32392FEu);
                                                                    }
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                        case 4:
                                                            if (b28 == 12) {
                                                                abstractC30253EFc.A0o();
                                                                String strA0l28 = null;
                                                                Long lA0C37 = null;
                                                                String strA0l29 = null;
                                                                String strA0l30 = null;
                                                                String strA0l31 = null;
                                                                while (true) {
                                                                    C58942lE c58942lEA0h28 = abstractC30253EFc.A0h();
                                                                    byte b29 = c58942lEA0h28.A00;
                                                                    if (b29 == 0) {
                                                                        abstractC30253EFc.A0p();
                                                                        c35789H2f = new C35789H2f();
                                                                        c35789H2f.businessPageId = lA0C37;
                                                                        c35789H2f.title = strA0l29;
                                                                        c35789H2f.subtitle = strA0l30;
                                                                        c35789H2f.ctaText = strA0l31;
                                                                        c35789H2f.targetUrl = strA0l28;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        if (lA0C37 == null) {
                                                                            throw FEj.A01(c35789H2f, "Required field 'businessPageId' was not present! Struct: ");
                                                                        }
                                                                    } else {
                                                                        short s19 = c58942lEA0h28.A03;
                                                                        if (s19 != 1) {
                                                                            if (s19 != 2) {
                                                                                if (s19 != 3) {
                                                                                    if (s19 != 4) {
                                                                                        if (s19 == 5 && b29 == 11) {
                                                                                            strA0l28 = abstractC30253EFc.A0l();
                                                                                        } else {
                                                                                            TIF.A00(abstractC30253EFc, b29);
                                                                                        }
                                                                                    } else if (b29 == 11) {
                                                                                        strA0l31 = abstractC30253EFc.A0l();
                                                                                    } else {
                                                                                        TIF.A00(abstractC30253EFc, b29);
                                                                                    }
                                                                                } else if (b29 == 11) {
                                                                                    strA0l30 = abstractC30253EFc.A0l();
                                                                                } else {
                                                                                    TIF.A00(abstractC30253EFc, b29);
                                                                                }
                                                                            } else if (b29 == 11) {
                                                                                strA0l29 = abstractC30253EFc.A0l();
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b29);
                                                                            }
                                                                        } else if (b29 == 10) {
                                                                            lA0C37 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                        } else {
                                                                            TIF.A00(abstractC30253EFc, b29);
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                            break;
                                                        case 5:
                                                            if (b28 == 12) {
                                                                abstractC30253EFc.A0o();
                                                                String strA0l32 = null;
                                                                ArrayList arrayListA1F6 = null;
                                                                while (true) {
                                                                    C58942lE c58942lEA0h29 = abstractC30253EFc.A0h();
                                                                    byte b30 = c58942lEA0h29.A00;
                                                                    if (b30 == 0) {
                                                                        abstractC30253EFc.A0p();
                                                                        c35759H1b = new C35759H1b();
                                                                        c35759H1b.plainText = strA0l32;
                                                                        c35759H1b.attributionEntities = arrayListA1F6;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    } else {
                                                                        short s20 = c58942lEA0h29.A03;
                                                                        if (s20 != 1) {
                                                                            if (s20 == 2 && b30 == 15) {
                                                                                int iA078 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                                int iA09 = 0;
                                                                                arrayListA1F6 = ECK.A1F(iA078);
                                                                                if (iA078 < 0) {
                                                                                    break;
                                                                                } else {
                                                                                    while (iA09 < iA078) {
                                                                                        abstractC30253EFc.A0o();
                                                                                        Long lA0C38 = null;
                                                                                        Long lA0C39 = null;
                                                                                        String strA0l33 = null;
                                                                                        while (true) {
                                                                                            C58942lE c58942lEA0h30 = abstractC30253EFc.A0h();
                                                                                            byte b31 = c58942lEA0h30.A00;
                                                                                            if (b31 == 0) {
                                                                                                break;
                                                                                            }
                                                                                            short s21 = c58942lEA0h30.A03;
                                                                                            if (s21 != 1) {
                                                                                                if (s21 != 2) {
                                                                                                    if (s21 == 3 && b31 == 11) {
                                                                                                        strA0l33 = abstractC30253EFc.A0l();
                                                                                                    } else {
                                                                                                        TIF.A00(abstractC30253EFc, b31);
                                                                                                    }
                                                                                                } else if (b31 == 10) {
                                                                                                    lA0C39 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                                                } else {
                                                                                                    TIF.A00(abstractC30253EFc, b31);
                                                                                                }
                                                                                            } else if (b31 == 10) {
                                                                                                lA0C38 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                                            } else {
                                                                                                TIF.A00(abstractC30253EFc, b31);
                                                                                            }
                                                                                        }
                                                                                        abstractC30253EFc.A0p();
                                                                                        H28 h28 = new H28();
                                                                                        h28.offset = lA0C38;
                                                                                        h28.length = lA0C39;
                                                                                        h28.url = strA0l33;
                                                                                        iA09 = ECK.A09(h28, arrayListA1F6, iA09);
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b30);
                                                                            }
                                                                        } else if (b30 == 11) {
                                                                            strA0l32 = abstractC30253EFc.A0l();
                                                                        } else {
                                                                            TIF.A00(abstractC30253EFc, b30);
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                            break;
                                                        case 6:
                                                            if (b28 == 10) {
                                                                lA0C36 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                        case 7:
                                                            if (b28 == 15) {
                                                                int iA079 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1G3 = ECK.A1G(iA079);
                                                                if (iA079 < 0) {
                                                                    break;
                                                                } else {
                                                                    for (int i7 = 0; i7 < iA079; i7++) {
                                                                        AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1G3);
                                                                    }
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                        case 8:
                                                            if (b28 == 15) {
                                                                int iA0710 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1G4 = ECK.A1G(iA0710);
                                                                if (iA0710 < 0) {
                                                                    break;
                                                                } else {
                                                                    for (int i8 = 0; i8 < iA0710; i8++) {
                                                                        FEl fEl = new FEl();
                                                                        fEl.A08(abstractC30253EFc);
                                                                        arrayListA1G4.add(fEl);
                                                                    }
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                        case 9:
                                                            if (b28 == 12) {
                                                                c35826H3qA00 = C35826H3q.A00(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                        case 10:
                                                            if (b28 == 12) {
                                                                c35824H3oA00 = C35824H3o.A00(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                        case 11:
                                                            if (b28 == 2) {
                                                                boolA0910 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                        case 12:
                                                            if (b28 == 2) {
                                                                boolA0911 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                        case 13:
                                                            if (b28 == 2) {
                                                                boolA0912 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                        case 14:
                                                            if (b28 == 2) {
                                                                boolA0913 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b28);
                                                            }
                                                        default:
                                                            TIF.A00(abstractC30253EFc, b28);
                                                    }
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b27);
                                        }
                                    } else if (b27 == 12) {
                                        abstractC30253EFc.A0o();
                                        String strA0l34 = null;
                                        Long lA0C40 = null;
                                        H5F h5fA00 = null;
                                        while (true) {
                                            C58942lE c58942lEA0h31 = abstractC30253EFc.A0h();
                                            byte b32 = c58942lEA0h31.A00;
                                            if (b32 == 0) {
                                                abstractC30253EFc.A0p();
                                                h2a = new H2A();
                                                h2a.body = strA0l34;
                                                h2a.stickerId = lA0C40;
                                                h2a.attachment = h5fA00;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            } else {
                                                short s22 = c58942lEA0h31.A03;
                                                if (s22 != 1) {
                                                    if (s22 != 2) {
                                                        if (s22 == 3 && b32 == 12) {
                                                            h5fA00 = H5F.A00(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b32);
                                                        }
                                                    } else if (b32 == 10) {
                                                        lA0C40 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b32);
                                                    }
                                                } else if (b32 == 11) {
                                                    strA0l34 = abstractC30253EFc.A0l();
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b32);
                                                }
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b27);
                                    }
                                } else if (b27 == 12) {
                                    abstractC30253EFc.A0o();
                                    String strA0l35 = null;
                                    Long lA0C41 = null;
                                    Long lA0C42 = null;
                                    Long lA0C43 = null;
                                    Long lA0C44 = null;
                                    Long lA0C45 = null;
                                    EnumC182298hz enumC182298hz = null;
                                    ArrayList arrayListA1F7 = null;
                                    String strA0l36 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h32 = abstractC30253EFc.A0h();
                                        byte b33 = c58942lEA0h32.A00;
                                        if (b33 == 0) {
                                            abstractC30253EFc.A0p();
                                            c35854H4s = new C35854H4s();
                                            c35854H4s.threadFbid = lA0C41;
                                            c35854H4s.messageFbid = lA0C42;
                                            c35854H4s.offlineThreadingId = lA0C43;
                                            c35854H4s.actorFbid = lA0C44;
                                            c35854H4s.timestamp = lA0C45;
                                            c35854H4s.ttl = enumC182298hz;
                                            c35854H4s.tags = arrayListA1F7;
                                            c35854H4s.messageSource = strA0l36;
                                            c35854H4s.storyType = strA0l35;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C35854H4s.A00(c35854H4s);
                                        } else {
                                            switch (c58942lEA0h32.A03) {
                                                case 1:
                                                    if (b33 == 10) {
                                                        lA0C41 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b33);
                                                    }
                                                case 2:
                                                    if (b33 == 10) {
                                                        lA0C42 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b33);
                                                    }
                                                case 3:
                                                    if (b33 == 10) {
                                                        lA0C43 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b33);
                                                    }
                                                case 4:
                                                    if (b33 == 10) {
                                                        lA0C44 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b33);
                                                    }
                                                case 5:
                                                    if (b33 == 10) {
                                                        lA0C45 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b33);
                                                    }
                                                case 6:
                                                    if (b33 == 8) {
                                                        enumC182298hz = (EnumC182298hz) AbstractC93744aC.A0h(EnumC182298hz.A00, abstractC30253EFc.A0f());
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b33);
                                                    }
                                                case 7:
                                                    if (b33 == 15) {
                                                        int iA0711 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F7 = ECK.A1F(iA0711);
                                                        if (iA0711 < 0) {
                                                            break;
                                                        } else {
                                                            for (int i9 = 0; i9 < iA0711; i9++) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F7);
                                                            }
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b33);
                                                    }
                                                case 8:
                                                    if (b33 == 11) {
                                                        strA0l36 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b33);
                                                    }
                                                case 9:
                                                    if (b33 == 11) {
                                                        strA0l35 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b33);
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b33);
                                            }
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b27);
                                }
                            }
                        }
                        AbstractC30253EFc.A0D();
                        throw C0RU.createAndThrow();
                    }
                    break;
                case 25:
                    b = c58942lE.A00;
                    if (b == A0p.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C46 = null;
                        Long lA0C47 = null;
                        while (true) {
                            C58942lE c58942lEA0h33 = abstractC30253EFc.A0h();
                            byte b34 = c58942lEA0h33.A00;
                            if (b34 == 0) {
                                abstractC30253EFc.A0p();
                                H1A h1a = new H1A();
                                h1a.threadFbid = lA0C46;
                                h1a.messageFbid = lA0C47;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                h1z = h1a;
                                if (lA0C46 == null) {
                                    throw FEj.A02(h1a, "Required field 'threadFbid' was not present! Struct: ");
                                }
                                if (lA0C47 == null) {
                                    throw FEj.A02(h1a, "Required field 'messageFbid' was not present! Struct: ");
                                }
                                return h1z;
                            }
                            short s23 = c58942lEA0h33.A03;
                            if (s23 != 1) {
                                if (s23 == 2 && b34 == 10) {
                                    lA0C47 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b34);
                                }
                            } else if (b34 == 10) {
                                lA0C46 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b34);
                            }
                        }
                    }
                    break;
                case 26:
                    b = c58942lE.A00;
                    if (b == A0t.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C48 = null;
                        while (true) {
                            C58942lE c58942lEA0h34 = abstractC30253EFc.A0h();
                            byte b35 = c58942lEA0h34.A00;
                            if (b35 == 0) {
                                abstractC30253EFc.A0p();
                                H0Q h0q = new H0Q();
                                h0q.threadFbid = lA0C48;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35815H3f = h0q;
                                if (lA0C48 == null) {
                                    throw FEj.A01(h0q, "Required field 'threadFbid' was not present! Struct: ");
                                }
                                return c35815H3f;
                            }
                            if (c58942lEA0h34.A03 == 1 && b35 == 10) {
                                lA0C48 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b35);
                            }
                        }
                    }
                    break;
                case 27:
                    b = c58942lE.A00;
                    if (b == A0u.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C49 = null;
                        Boolean boolA0914 = null;
                        while (true) {
                            C58942lE c58942lEA0h35 = abstractC30253EFc.A0h();
                            byte b36 = c58942lEA0h35.A00;
                            if (b36 == 0) {
                                abstractC30253EFc.A0p();
                                H1B h1b = new H1B();
                                h1b.threadFbid = lA0C49;
                                h1b.isLazy = boolA0914;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35815H3f = h1b;
                                if (lA0C49 == null) {
                                    throw FEj.A01(h1b, "Required field 'threadFbid' was not present! Struct: ");
                                }
                                return c35815H3f;
                            }
                            short s24 = c58942lEA0h35.A03;
                            if (s24 != 1) {
                                if (s24 == 2 && b36 == 2) {
                                    boolA0914 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b36);
                                }
                            } else if (b36 == 10) {
                                lA0C49 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b36);
                            }
                        }
                    }
                    break;
                case 28:
                    b = c58942lE.A00;
                    if (b == A0s.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C50 = null;
                        Long lA0C51 = null;
                        Long lA0C52 = null;
                        Long lA0C53 = null;
                        Long lA0C54 = null;
                        while (true) {
                            C58942lE c58942lEA0h36 = abstractC30253EFc.A0h();
                            byte b37 = c58942lEA0h36.A00;
                            if (b37 == 0) {
                                abstractC30253EFc.A0p();
                                H4U h4u = new H4U();
                                h4u.actorFbid = lA0C51;
                                h4u.threadFbid = lA0C52;
                                h4u.messageFbid = lA0C53;
                                h4u.watermarkTimestamp = lA0C54;
                                h4u.actionTimestamp = lA0C50;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                H4U.A00(h4u);
                                return h4u;
                            }
                            short s25 = c58942lEA0h36.A03;
                            if (s25 != 1) {
                                if (s25 != 2) {
                                    if (s25 != 3) {
                                        if (s25 != 4) {
                                            if (s25 == 5 && b37 == 10) {
                                                lA0C50 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b37);
                                            }
                                        } else if (b37 == 10) {
                                            lA0C54 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b37);
                                        }
                                    } else if (b37 == 10) {
                                        lA0C53 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b37);
                                    }
                                } else if (b37 == 10) {
                                    lA0C52 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b37);
                                }
                            } else if (b37 == 10) {
                                lA0C51 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b37);
                            }
                        }
                    }
                    break;
                case 29:
                    b = c58942lE.A00;
                    if (b == A0o.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C55 = null;
                        Long lA0C56 = null;
                        Long lA0C57 = null;
                        Long lA0C58 = null;
                        while (true) {
                            C58942lE c58942lEA0h37 = abstractC30253EFc.A0h();
                            byte b38 = c58942lEA0h37.A00;
                            if (b38 == 0) {
                                abstractC30253EFc.A0p();
                                H2O h2o = new H2O();
                                h2o.threadFbid = lA0C55;
                                h2o.messageFbid = lA0C56;
                                h2o.watermarkTimestamp = lA0C57;
                                h2o.actionTimestamp = lA0C58;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35815H3f = h2o;
                                if (lA0C55 == null) {
                                    throw FEj.A01(h2o, "Required field 'threadFbid' was not present! Struct: ");
                                }
                                return c35815H3f;
                            }
                            short s26 = c58942lEA0h37.A03;
                            if (s26 != 1) {
                                if (s26 != 2) {
                                    if (s26 != 3) {
                                        if (s26 == 4 && b38 == 10) {
                                            lA0C58 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b38);
                                        }
                                    } else if (b38 == 10) {
                                        lA0C57 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b38);
                                    }
                                } else if (b38 == 10) {
                                    lA0C56 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b38);
                                }
                            } else if (b38 == 10) {
                                lA0C55 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b38);
                            }
                        }
                    }
                    break;
                case 30:
                    b = c58942lE.A00;
                    if (b == A1s.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0015 = null;
                        String strA0l37 = null;
                        while (true) {
                            C58942lE c58942lEA0h38 = abstractC30253EFc.A0h();
                            byte b39 = c58942lEA0h38.A00;
                            if (b39 == 0) {
                                abstractC30253EFc.A0p();
                                H1W h1w = new H1W();
                                h1w.threadKey = c35827H3rA0015;
                                h1w.privateGroupLink = strA0l37;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (c35827H3rA0015 == null) {
                                    throw FEj.A00(h1w);
                                }
                                if (strA0l37 == null) {
                                    throw FEj.A02(h1w, "Required field 'privateGroupLink' was not present! Struct: ");
                                }
                                return h1w;
                            }
                            short s27 = c58942lEA0h38.A03;
                            if (s27 != 1) {
                                if (s27 == 2 && b39 == 11) {
                                    strA0l37 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b39);
                                }
                            } else if (b39 == 12) {
                                c35827H3rA0015 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b39);
                            }
                        }
                    }
                    break;
                case 31:
                    b = c58942lE.A00;
                    if (b == A02.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C59 = null;
                        Long lA0C60 = null;
                        while (true) {
                            C58942lE c58942lEA0h39 = abstractC30253EFc.A0h();
                            byte b40 = c58942lEA0h39.A00;
                            if (b40 == 0) {
                                abstractC30253EFc.A0p();
                                C35751H0t c35751H0t = new C35751H0t();
                                c35751H0t.unseenNotifCount = lA0C59;
                                c35751H0t.unseenNotifWithDeltaCount = lA0C60;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35815H3f = c35751H0t;
                                if (lA0C59 == null) {
                                    throw FEj.A01(c35751H0t, "Required field 'unseenNotifCount' was not present! Struct: ");
                                }
                                return c35815H3f;
                            }
                            short s28 = c58942lEA0h39.A03;
                            if (s28 != 1) {
                                if (s28 == 2 && b40 == 10) {
                                    lA0C60 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b40);
                                }
                            } else if (b40 == 10) {
                                lA0C59 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b40);
                            }
                        }
                    }
                    break;
                case 32:
                    b = c58942lE.A00;
                    if (b == A06.A00) {
                        abstractC30253EFc.A0o();
                        C35779H1v c35779H1v = null;
                        C35827H3r c35827H3rA0016 = null;
                        String strA0l38 = null;
                        String strA0l39 = null;
                        String strA0l40 = null;
                        String strA0l41 = null;
                        Boolean boolA0915 = null;
                        Boolean boolA0916 = null;
                        EnumC32569FPt enumC32569FPt = null;
                        Boolean boolA0917 = null;
                        String strA0l42 = null;
                        while (true) {
                            C58942lE c58942lEA0h40 = abstractC30253EFc.A0h();
                            byte b41 = c58942lEA0h40.A00;
                            if (b41 == 0) {
                                abstractC30253EFc.A0p();
                                H3M h3m = new H3M();
                                h3m.threadKey = c35827H3rA0016;
                                h3m.ad_title = strA0l38;
                                h3m.ad_subtitle = strA0l39;
                                h3m.ad_picture_url = strA0l40;
                                h3m.ad_id = strA0l41;
                                h3m.valid = boolA0915;
                                h3m.should_show_banner_for_page = boolA0916;
                                h3m.bad_ad_warning_status = enumC32569FPt;
                                h3m.should_show_banner_for_user = boolA0917;
                                h3m.ad_thread_start_id = strA0l42;
                                h3m.additional_cta = c35779H1v;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (c35827H3rA0016 == null) {
                                    throw FEj.A00(h3m);
                                }
                                if (boolA0915 != null) {
                                    return h3m;
                                }
                                throw FEj.A02(h3m, "Required field 'valid' was not present! Struct: ");
                            }
                            switch (c58942lEA0h40.A03) {
                                case 1:
                                    if (b41 == 12) {
                                        c35827H3rA0016 = C35827H3r.A00(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b41);
                                        break;
                                    }
                                case 2:
                                    if (b41 == 11) {
                                        strA0l38 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b41);
                                        break;
                                    }
                                case 3:
                                    if (b41 == 11) {
                                        strA0l39 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b41);
                                        break;
                                    }
                                case 4:
                                    if (b41 == 11) {
                                        strA0l40 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b41);
                                        break;
                                    }
                                case 5:
                                    if (b41 == 11) {
                                        strA0l41 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b41);
                                        break;
                                    }
                                case 6:
                                    if (b41 == 2) {
                                        boolA0915 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b41);
                                        break;
                                    }
                                case 7:
                                    if (b41 == 2) {
                                        boolA0916 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b41);
                                        break;
                                    }
                                case 8:
                                    if (b41 == 8) {
                                        int iA0f7 = abstractC30253EFc.A0f();
                                        if (iA0f7 != 0) {
                                            if (iA0f7 != 1) {
                                                if (iA0f7 != 2) {
                                                    if (iA0f7 != 3) {
                                                        if (iA0f7 != 4) {
                                                            if (iA0f7 != 5) {
                                                                enumC32569FPt = null;
                                                                break;
                                                            } else {
                                                                enumC32569FPt = EnumC32569FPt.REINSTATED;
                                                                break;
                                                            }
                                                        } else {
                                                            enumC32569FPt = EnumC32569FPt.BLOCKED;
                                                            break;
                                                        }
                                                    } else {
                                                        enumC32569FPt = EnumC32569FPt.REPORTED;
                                                        break;
                                                    }
                                                } else {
                                                    enumC32569FPt = EnumC32569FPt.WARNING_DISMISSED;
                                                    break;
                                                }
                                            } else {
                                                enumC32569FPt = EnumC32569FPt.SHOULD_SHOW_WARNING;
                                                break;
                                            }
                                        } else {
                                            enumC32569FPt = EnumC32569FPt.NO_WARNING;
                                            break;
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b41);
                                        break;
                                    }
                                case 9:
                                    if (b41 == 2) {
                                        boolA0917 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b41);
                                        break;
                                    }
                                case 10:
                                    if (b41 == 11) {
                                        strA0l42 = abstractC30253EFc.A0l();
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b41);
                                        break;
                                    }
                                case 11:
                                    if (b41 != 12) {
                                        TIF.A00(abstractC30253EFc, b41);
                                        break;
                                    } else {
                                        abstractC30253EFc.A0o();
                                        FPP fpp = null;
                                        String strA0l43 = null;
                                        String strA0l44 = null;
                                        while (true) {
                                            C58942lE c58942lEA0h41 = abstractC30253EFc.A0h();
                                            byte b42 = c58942lEA0h41.A00;
                                            if (b42 == 0) {
                                                abstractC30253EFc.A0p();
                                                c35779H1v = new C35779H1v();
                                                c35779H1v.additional_cta_type = fpp;
                                                c35779H1v.phone_number = strA0l43;
                                                c35779H1v.product_info = strA0l44;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                break;
                                            } else {
                                                short s29 = c58942lEA0h41.A03;
                                                if (s29 != 1) {
                                                    if (s29 != 2) {
                                                        if (s29 == 3 && b42 == 11) {
                                                            strA0l44 = abstractC30253EFc.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b42);
                                                        }
                                                    } else if (b42 == 11) {
                                                        strA0l43 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b42);
                                                    }
                                                } else if (b42 == 8) {
                                                    int iA0f8 = abstractC30253EFc.A0f();
                                                    fpp = iA0f8 != 0 ? iA0f8 != 1 ? iA0f8 != 2 ? null : FPP.VIEW_PRODUCT : FPP.PHONE_CALL : FPP.NONE;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b42);
                                                }
                                            }
                                        }
                                    }
                                    break;
                                default:
                                    TIF.A00(abstractC30253EFc, b41);
                                    break;
                            }
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    b = c58942lE.A00;
                    if (b == A1e.A00) {
                        abstractC30253EFc.A0o();
                        ArrayList arrayListA1F8 = null;
                        C35827H3r c35827H3rA0017 = null;
                        Long lA0C61 = null;
                        Long lA0C62 = null;
                        Long lA0C63 = null;
                        Long lA0C64 = null;
                        while (true) {
                            C58942lE c58942lEA0h42 = abstractC30253EFc.A0h();
                            byte b43 = c58942lEA0h42.A00;
                            if (b43 == 0) {
                                abstractC30253EFc.A0p();
                                C35797H2n c35797H2n = new C35797H2n();
                                c35797H2n.threadKey = c35827H3rA0017;
                                c35797H2n.daysInStreak = lA0C61;
                                c35797H2n.streak_reciprocation_timestamp = lA0C62;
                                c35797H2n.streak_begin_timestamp = lA0C63;
                                c35797H2n.expiration_imminent = lA0C64;
                                c35797H2n.emoji_list = arrayListA1F8;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35815H3f = c35797H2n;
                                if (c35827H3rA0017 == null) {
                                    throw FEj.A01(c35797H2n, "Required field 'threadKey' was not present! Struct: ");
                                }
                            } else {
                                switch (c58942lEA0h42.A03) {
                                    case 1:
                                        if (b43 == 12) {
                                            c35827H3rA0017 = C35827H3r.A00(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b43);
                                        }
                                    case 2:
                                        if (b43 == 10) {
                                            lA0C61 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b43);
                                        }
                                    case 3:
                                        if (b43 == 10) {
                                            lA0C62 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b43);
                                        }
                                    case 4:
                                        if (b43 == 10) {
                                            lA0C63 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b43);
                                        }
                                    case 5:
                                        if (b43 == 10) {
                                            lA0C64 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b43);
                                        }
                                    case 6:
                                        if (b43 == 15) {
                                            int iA0712 = AbstractC30253EFc.A07(abstractC30253EFc);
                                            arrayListA1F8 = ECK.A1F(iA0712);
                                            if (iA0712 < 0) {
                                                break;
                                            } else {
                                                for (int i10 = 0; i10 < iA0712; i10++) {
                                                    abstractC30253EFc.A0o();
                                                    String strA0l45 = null;
                                                    String strA0l46 = null;
                                                    Long lA0C65 = null;
                                                    while (true) {
                                                        C58942lE c58942lEA0h43 = abstractC30253EFc.A0h();
                                                        byte b44 = c58942lEA0h43.A00;
                                                        if (b44 == 0) {
                                                            abstractC30253EFc.A0p();
                                                            H24 h24 = new H24();
                                                            h24.gamification_product_description = strA0l45;
                                                            h24.thread_emoji = strA0l46;
                                                            h24.thread_emoji_expiration_time = lA0C65;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            if (strA0l45 == null) {
                                                                throw FEj.A02(h24, "Required field 'gamification_product_description' was not present! Struct: ");
                                                            }
                                                            if (strA0l46 == null) {
                                                                throw FEj.A02(h24, "Required field 'thread_emoji' was not present! Struct: ");
                                                            }
                                                            arrayListA1F8.add(h24);
                                                        } else {
                                                            short s30 = c58942lEA0h43.A03;
                                                            if (s30 != 1) {
                                                                if (s30 != 2) {
                                                                    if (s30 == 3 && b44 == 10) {
                                                                        lA0C65 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b44);
                                                                    }
                                                                } else if (b44 == 11) {
                                                                    strA0l46 = abstractC30253EFc.A0l();
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b44);
                                                                }
                                                            } else if (b44 == 11) {
                                                                strA0l45 = abstractC30253EFc.A0l();
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b44);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b43);
                                        }
                                        break;
                                    default:
                                        TIF.A00(abstractC30253EFc, b43);
                                }
                            }
                        }
                    }
                    break;
                case 34:
                    b = c58942lE.A00;
                    if (b == A0E.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C66 = null;
                        C35827H3r c35827H3rA0018 = null;
                        Boolean boolA0918 = null;
                        EnumC32559FPj enumC32559FPj = null;
                        Long lA0C67 = null;
                        EnumC32559FPj enumC32559FPj2 = null;
                        Boolean boolA0919 = null;
                        Boolean boolA0920 = null;
                        Boolean boolA0921 = null;
                        Boolean boolA0922 = null;
                        Long lA0C68 = null;
                        while (true) {
                            C58942lE c58942lEA0h44 = abstractC30253EFc.A0h();
                            byte b45 = c58942lEA0h44.A00;
                            if (b45 == 0) {
                                abstractC30253EFc.A0p();
                                C35858H4w c35858H4w = new C35858H4w();
                                c35858H4w.threadKey = c35827H3rA0018;
                                c35858H4w.canViewerReply = boolA0918;
                                c35858H4w.reason = enumC32559FPj;
                                c35858H4w.actorFbid = lA0C67;
                                c35858H4w.legacyReason = enumC32559FPj2;
                                c35858H4w.isFBBlockedByViewer = boolA0919;
                                c35858H4w.isMsgBlockedByViewer = boolA0920;
                                c35858H4w.isBannedByPageViewer = boolA0921;
                                c35858H4w.isPseudoBlockedByViewer = boolA0922;
                                c35858H4w.isFBBlockedTimestamp = lA0C68;
                                c35858H4w.isMsgBlockedTimestamp = lA0C66;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C35858H4w.A00(c35858H4w);
                                return c35858H4w;
                            }
                            switch (c58942lEA0h44.A03) {
                                case 1:
                                    if (b45 == 12) {
                                        c35827H3rA0018 = C35827H3r.A00(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b45);
                                        break;
                                    }
                                case 2:
                                    if (b45 == 2) {
                                        boolA0918 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b45);
                                        break;
                                    }
                                case 3:
                                    if (b45 == 8) {
                                        int iA0f9 = abstractC30253EFc.A0f();
                                        if (iA0f9 != 0) {
                                            if (iA0f9 != 1) {
                                                if (iA0f9 != 2) {
                                                    if (iA0f9 != 3) {
                                                        enumC32559FPj = null;
                                                        break;
                                                    } else {
                                                        enumC32559FPj = EnumC32559FPj.MESSAGE_BLOCKEE;
                                                        break;
                                                    }
                                                } else {
                                                    enumC32559FPj = EnumC32559FPj.MESSAGE_BLOCKED;
                                                    break;
                                                }
                                            } else {
                                                enumC32559FPj = EnumC32559FPj.RECIPIENTS_NOT_LOADABLE;
                                                break;
                                            }
                                        } else {
                                            enumC32559FPj = EnumC32559FPj.BLOCKED;
                                            break;
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b45);
                                        break;
                                    }
                                case 4:
                                    if (b45 == 10) {
                                        lA0C67 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b45);
                                        break;
                                    }
                                case 5:
                                    if (b45 == 8) {
                                        int iA0f10 = abstractC30253EFc.A0f();
                                        if (iA0f10 != 0) {
                                            if (iA0f10 != 1) {
                                                if (iA0f10 != 2) {
                                                    if (iA0f10 != 3) {
                                                        enumC32559FPj2 = null;
                                                        break;
                                                    } else {
                                                        enumC32559FPj2 = EnumC32559FPj.MESSAGE_BLOCKEE;
                                                        break;
                                                    }
                                                } else {
                                                    enumC32559FPj2 = EnumC32559FPj.MESSAGE_BLOCKED;
                                                    break;
                                                }
                                            } else {
                                                enumC32559FPj2 = EnumC32559FPj.RECIPIENTS_NOT_LOADABLE;
                                                break;
                                            }
                                        } else {
                                            enumC32559FPj2 = EnumC32559FPj.BLOCKED;
                                            break;
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b45);
                                        break;
                                    }
                                case 6:
                                    if (b45 == 2) {
                                        boolA0919 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b45);
                                        break;
                                    }
                                case 7:
                                    if (b45 == 2) {
                                        boolA0920 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b45);
                                        break;
                                    }
                                case 8:
                                    if (b45 == 2) {
                                        boolA0921 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b45);
                                        break;
                                    }
                                case 9:
                                    if (b45 == 2) {
                                        boolA0922 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b45);
                                        break;
                                    }
                                case 10:
                                    if (b45 == 10) {
                                        lA0C68 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b45);
                                        break;
                                    }
                                case 11:
                                    if (b45 == 10) {
                                        lA0C66 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b45);
                                        break;
                                    }
                                default:
                                    TIF.A00(abstractC30253EFc, b45);
                                    break;
                            }
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    b = c58942lE.A00;
                    if (b == A1k.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0019 = null;
                        Long lA0C69 = null;
                        String strA0l47 = null;
                        while (true) {
                            C58942lE c58942lEA0h45 = abstractC30253EFc.A0h();
                            byte b46 = c58942lEA0h45.A00;
                            if (b46 == 0) {
                                abstractC30253EFc.A0p();
                                H43 h43 = new H43();
                                h43.threadKey = c35827H3rA0019;
                                h43.actorFbId = lA0C69;
                                h43.rsvpStatus = strA0l47;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                H43.A00(h43);
                                return h43;
                            }
                            short s31 = c58942lEA0h45.A03;
                            if (s31 != 1) {
                                if (s31 != 2) {
                                    if (s31 == 3 && b46 == 11) {
                                        strA0l47 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b46);
                                    }
                                } else if (b46 == 10) {
                                    lA0C69 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b46);
                                }
                            } else if (b46 == 12) {
                                c35827H3rA0019 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b46);
                            }
                        }
                    }
                    break;
                case 36:
                    b = c58942lE.A00;
                    if (b == A19.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0020 = null;
                        Boolean boolA0923 = null;
                        while (true) {
                            C58942lE c58942lEA0h46 = abstractC30253EFc.A0h();
                            byte b47 = c58942lEA0h46.A00;
                            if (b47 == 0) {
                                abstractC30253EFc.A0p();
                                H1I h1i = new H1I();
                                h1i.threadKey = c35827H3rA0020;
                                h1i.isFollowUp = boolA0923;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (c35827H3rA0020 == null) {
                                    throw FEj.A00(h1i);
                                }
                                if (boolA0923 == null) {
                                    throw FEj.A02(h1i, "Required field 'isFollowUp' was not present! Struct: ");
                                }
                                return h1i;
                            }
                            short s32 = c58942lEA0h46.A03;
                            if (s32 != 1) {
                                if (s32 == 2 && b47 == 2) {
                                    boolA0923 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b47);
                                }
                            } else if (b47 == 12) {
                                c35827H3rA0020 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b47);
                            }
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    b = c58942lE.A00;
                    if (b == A0n.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0021 = null;
                        String strA0l48 = null;
                        Long lA0C70 = null;
                        Long lA0C71 = null;
                        while (true) {
                            C58942lE c58942lEA0h47 = abstractC30253EFc.A0h();
                            byte b48 = c58942lEA0h47.A00;
                            if (b48 == 0) {
                                abstractC30253EFc.A0p();
                                H4I h4i = new H4I();
                                h4i.threadKey = c35827H3rA0021;
                                h4i.messageId = strA0l48;
                                h4i.actorFbId = lA0C70;
                                h4i.timestamp = lA0C71;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                H4I.A00(h4i);
                                return h4i;
                            }
                            short s33 = c58942lEA0h47.A03;
                            if (s33 != 1) {
                                if (s33 != 2) {
                                    if (s33 != 3) {
                                        if (s33 == 4 && b48 == 10) {
                                            lA0C71 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b48);
                                        }
                                    } else if (b48 == 10) {
                                        lA0C70 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b48);
                                    }
                                } else if (b48 == 11) {
                                    strA0l48 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b48);
                                }
                            } else if (b48 == 12) {
                                c35827H3rA0021 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b48);
                            }
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    b = c58942lE.A00;
                    if (b == A0l.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0022 = null;
                        String strA0l49 = null;
                        Long lA0C72 = null;
                        Long lA0C73 = null;
                        while (true) {
                            C58942lE c58942lEA0h48 = abstractC30253EFc.A0h();
                            byte b49 = c58942lEA0h48.A00;
                            if (b49 == 0) {
                                abstractC30253EFc.A0p();
                                H4G h4g = new H4G();
                                h4g.threadKey = c35827H3rA0022;
                                h4g.messageId = strA0l49;
                                h4g.timestamp = lA0C72;
                                h4g.keepExpiryTimestamp = lA0C73;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                H4G.A00(h4g);
                                return h4g;
                            }
                            short s34 = c58942lEA0h48.A03;
                            if (s34 != 1) {
                                if (s34 != 2) {
                                    if (s34 != 3) {
                                        if (s34 == 4 && b49 == 10) {
                                            lA0C73 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b49);
                                        }
                                    } else if (b49 == 10) {
                                        lA0C72 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b49);
                                    }
                                } else if (b49 == 11) {
                                    strA0l49 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b49);
                                }
                            } else if (b49 == 12) {
                                c35827H3rA0022 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b49);
                            }
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    b = c58942lE.A00;
                    if (b == A1a.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0023 = null;
                        EnumC32553FPd enumC32553FPd = null;
                        while (true) {
                            C58942lE c58942lEA0h49 = abstractC30253EFc.A0h();
                            byte b50 = c58942lEA0h49.A00;
                            if (b50 == 0) {
                                abstractC30253EFc.A0p();
                                H1D h1d = new H1D();
                                h1d.threadKey = c35827H3rA0023;
                                h1d.muteState = enumC32553FPd;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (c35827H3rA0023 == null) {
                                    throw FEj.A00(h1d);
                                }
                                if (enumC32553FPd != null) {
                                    return h1d;
                                }
                                throw FEj.A02(h1d, "Required field 'muteState' was not present! Struct: ");
                            }
                            short s35 = c58942lEA0h49.A03;
                            if (s35 != 1) {
                                if (s35 == 2 && b50 == 8) {
                                    int iA0f11 = abstractC30253EFc.A0f();
                                    enumC32553FPd = iA0f11 != 0 ? iA0f11 != 1 ? iA0f11 != 2 ? null : EnumC32553FPd.DIGEST_ON : EnumC32553FPd.DIGEST_OFF : EnumC32553FPd.DIGEST_UNSET;
                                } else {
                                    TIF.A00(abstractC30253EFc, b50);
                                }
                            } else if (b50 == 12) {
                                c35827H3rA0023 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b50);
                            }
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    b = c58942lE.A00;
                    if (b == A0m.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0024 = null;
                        String strA0l50 = null;
                        Long lA0C74 = null;
                        Long lA0C75 = null;
                        while (true) {
                            C58942lE c58942lEA0h50 = abstractC30253EFc.A0h();
                            byte b51 = c58942lEA0h50.A00;
                            if (b51 == 0) {
                                abstractC30253EFc.A0p();
                                H4H h4h = new H4H();
                                h4h.threadKey = c35827H3rA0024;
                                h4h.messageId = strA0l50;
                                h4h.actorFbId = lA0C74;
                                h4h.timestamp = lA0C75;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                H4H.A00(h4h);
                                return h4h;
                            }
                            short s36 = c58942lEA0h50.A03;
                            if (s36 != 1) {
                                if (s36 != 2) {
                                    if (s36 != 3) {
                                        if (s36 == 4 && b51 == 10) {
                                            lA0C75 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b51);
                                        }
                                    } else if (b51 == 10) {
                                        lA0C74 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b51);
                                    }
                                } else if (b51 == 11) {
                                    strA0l50 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b51);
                                }
                            } else if (b51 == 12) {
                                c35827H3rA0024 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b51);
                            }
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    b = c58942lE.A00;
                    if (b == A0w.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0025 = null;
                        Long lA0C76 = null;
                        HashMap mapA1H = null;
                        while (true) {
                            C58942lE c58942lEA0h51 = abstractC30253EFc.A0h();
                            byte b52 = c58942lEA0h51.A00;
                            if (b52 == 0) {
                                abstractC30253EFc.A0p();
                                H20 h20 = new H20();
                                h20.threadKey = c35827H3rA0025;
                                h20.muteUntil = lA0C76;
                                h20.gamesMutedUntil = mapA1H;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35815H3f = h20;
                                if (c35827H3rA0025 == null) {
                                    throw FEj.A01(h20, "Required field 'threadKey' was not present! Struct: ");
                                }
                            } else {
                                short s37 = c58942lEA0h51.A03;
                                if (s37 != 1) {
                                    if (s37 != 2) {
                                        if (s37 == 3 && b52 == 13) {
                                            int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                                            mapA1H = ECK.A1H(iA06 * 2);
                                            if (iA06 < 0) {
                                                AbstractC30253EFc.A0E();
                                                throw C0RU.createAndThrow();
                                            }
                                            for (int i11 = 0; i11 < iA06; i11++) {
                                                mapA1H.put(AbstractC30253EFc.A0C(abstractC30253EFc), AbstractC30253EFc.A0C(abstractC30253EFc));
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b52);
                                        }
                                    } else if (b52 == 10) {
                                        lA0C76 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b52);
                                    }
                                } else if (b52 == 12) {
                                    c35827H3rA0025 = C35827H3r.A00(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b52);
                                }
                            }
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    b = c58942lE.A00;
                    if (b == A1A.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0026 = null;
                        String strA0l51 = null;
                        String strA0l52 = null;
                        while (true) {
                            C58942lE c58942lEA0h52 = abstractC30253EFc.A0h();
                            byte b53 = c58942lEA0h52.A00;
                            if (b53 == 0) {
                                abstractC30253EFc.A0p();
                                H41 h41 = new H41();
                                h41.threadKey = c35827H3rA0026;
                                h41.text = strA0l51;
                                h41.iconUrl = strA0l52;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                H41.A00(h41);
                                return h41;
                            }
                            short s38 = c58942lEA0h52.A03;
                            if (s38 != 1) {
                                if (s38 != 2) {
                                    if (s38 == 3 && b53 == 11) {
                                        strA0l52 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b53);
                                    }
                                } else if (b53 == 11) {
                                    strA0l51 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b53);
                                }
                            } else if (b53 == 12) {
                                c35827H3rA0026 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b53);
                            }
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    b = c58942lE.A00;
                    if (b == A1o.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C77 = null;
                        Long lA0C78 = null;
                        Long lA0C79 = null;
                        while (true) {
                            C58942lE c58942lEA0h53 = abstractC30253EFc.A0h();
                            byte b54 = c58942lEA0h53.A00;
                            if (b54 == 0) {
                                abstractC30253EFc.A0p();
                                H46 h46 = new H46();
                                h46.actorFbid = lA0C77;
                                h46.timestamp = lA0C78;
                                h46.newUnreadChatsCount = lA0C79;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                H46.A00(h46);
                                return h46;
                            }
                            short s39 = c58942lEA0h53.A03;
                            if (s39 != 1) {
                                if (s39 != 2) {
                                    if (s39 == 3 && b54 == 10) {
                                        lA0C79 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b54);
                                    }
                                } else if (b54 == 10) {
                                    lA0C78 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b54);
                                }
                            } else if (b54 == 10) {
                                lA0C77 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b54);
                            }
                        }
                    }
                    break;
                case 44:
                    b = c58942lE.A00;
                    if (b == A1I.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C80 = null;
                        while (true) {
                            C58942lE c58942lEA0h54 = abstractC30253EFc.A0h();
                            byte b55 = c58942lEA0h54.A00;
                            if (b55 == 0) {
                                abstractC30253EFc.A0p();
                                H0V h0v = new H0V();
                                h0v.unseenNotifCount = lA0C80;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35815H3f = h0v;
                                if (lA0C80 == null) {
                                    throw FEj.A01(h0v, "Required field 'unseenNotifCount' was not present! Struct: ");
                                }
                                return c35815H3f;
                            }
                            if (c58942lEA0h54.A03 == 1 && b55 == 10) {
                                lA0C80 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b55);
                            }
                        }
                    }
                    break;
                case 45:
                    b = c58942lE.A00;
                    if (b == A1g.A00) {
                        abstractC30253EFc.A0o();
                        Long lA0C81 = null;
                        String strA0l53 = null;
                        Long lA0C82 = null;
                        EnumC182298hz enumC182298hz2 = null;
                        while (true) {
                            C58942lE c58942lEA0h55 = abstractC30253EFc.A0h();
                            byte b56 = c58942lEA0h55.A00;
                            if (b56 == 0) {
                                abstractC30253EFc.A0p();
                                H4L h4l = new H4L();
                                h4l.actorFbId = lA0C81;
                                h4l.emoji = strA0l53;
                                h4l.timestamp = lA0C82;
                                h4l.ttl = enumC182298hz2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                H4L.A00(h4l);
                                return h4l;
                            }
                            short s40 = c58942lEA0h55.A03;
                            if (s40 != 1) {
                                if (s40 != 2) {
                                    if (s40 != 3) {
                                        if (s40 == 4 && b56 == 8) {
                                            enumC182298hz2 = (EnumC182298hz) AbstractC93744aC.A0h(EnumC182298hz.A00, abstractC30253EFc.A0f());
                                        } else {
                                            TIF.A00(abstractC30253EFc, b56);
                                        }
                                    } else if (b56 == 10) {
                                        lA0C82 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b56);
                                    }
                                } else if (b56 == 11) {
                                    strA0l53 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b56);
                                }
                            } else if (b56 == 10) {
                                lA0C81 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b56);
                            }
                        }
                    }
                    break;
                case 46:
                    b = c58942lE.A00;
                    if (b == A1h.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0027 = null;
                        H5C h5cA00 = null;
                        while (true) {
                            C58942lE c58942lEA0h56 = abstractC30253EFc.A0h();
                            byte b57 = c58942lEA0h56.A00;
                            if (b57 == 0) {
                                abstractC30253EFc.A0p();
                                H1U h1u = new H1U();
                                h1u.threadKey = c35827H3rA0027;
                                h1u.message = h5cA00;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35815H3f = h1u;
                                if (c35827H3rA0027 == null) {
                                    throw FEj.A01(h1u, "Required field 'threadKey' was not present! Struct: ");
                                }
                                return c35815H3f;
                            }
                            short s41 = c58942lEA0h56.A03;
                            if (s41 != 1) {
                                if (s41 == 2 && b57 == 12) {
                                    h5cA00 = H5C.A00(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b57);
                                }
                            } else if (b57 == 12) {
                                c35827H3rA0027 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b57);
                            }
                        }
                    }
                    break;
                case 47:
                    b = c58942lE.A00;
                    if (b == A1j.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0028 = null;
                        Long lA0C83 = null;
                        String strA0l54 = null;
                        while (true) {
                            C58942lE c58942lEA0h57 = abstractC30253EFc.A0h();
                            byte b58 = c58942lEA0h57.A00;
                            if (b58 == 0) {
                                abstractC30253EFc.A0p();
                                H44 h44 = new H44();
                                h44.threadKey = c35827H3rA0028;
                                h44.actorFbid = lA0C83;
                                h44.groupsSyncStatus = strA0l54;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                H44.A00(h44);
                                return h44;
                            }
                            short s42 = c58942lEA0h57.A03;
                            if (s42 != 1) {
                                if (s42 != 2) {
                                    if (s42 == 3 && b58 == 11) {
                                        strA0l54 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b58);
                                    }
                                } else if (b58 == 10) {
                                    lA0C83 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b58);
                                }
                            } else if (b58 == 12) {
                                c35827H3rA0028 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b58);
                            }
                        }
                    }
                    break;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    b = c58942lE.A00;
                    if (b == A1i.A00) {
                        abstractC30253EFc.A0o();
                        ArrayList arrayListA1F9 = null;
                        C35827H3r c35827H3rA0029 = null;
                        Long lA0C84 = null;
                        FPU fpu = null;
                        String strA0l55 = null;
                        Long lA0C85 = null;
                        while (true) {
                            C58942lE c58942lEA0h58 = abstractC30253EFc.A0h();
                            byte b59 = c58942lEA0h58.A00;
                            if (b59 == 0) {
                                abstractC30253EFc.A0p();
                                C35842H4g c35842H4g = new C35842H4g();
                                c35842H4g.threadKey = c35827H3rA0029;
                                c35842H4g.actorFbid = lA0C84;
                                c35842H4g.syncAction = fpu;
                                c35842H4g.sourceSurface = strA0l55;
                                c35842H4g.syncedFbGroupId = lA0C85;
                                c35842H4g.emojiCodePoints = arrayListA1F9;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C35842H4g.A00(c35842H4g);
                                return c35842H4g;
                            }
                            switch (c58942lEA0h58.A03) {
                                case 1:
                                    if (b59 == 12) {
                                        c35827H3rA0029 = C35827H3r.A00(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b59);
                                    }
                                case 2:
                                    if (b59 == 10) {
                                        lA0C84 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b59);
                                    }
                                case 3:
                                    if (b59 == 8) {
                                        int iA0f12 = abstractC30253EFc.A0f();
                                        fpu = iA0f12 != 0 ? iA0f12 != 1 ? iA0f12 != 2 ? null : FPU.UPDATE_EMOJI : FPU.OPT_OUT : FPU.OPT_IN;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b59);
                                    }
                                case 4:
                                    if (b59 == 11) {
                                        strA0l55 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b59);
                                    }
                                case 5:
                                    if (b59 == 10) {
                                        lA0C85 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b59);
                                    }
                                case 6:
                                    if (b59 == 15) {
                                        int iA0713 = AbstractC30253EFc.A07(abstractC30253EFc);
                                        arrayListA1F9 = ECK.A1F(iA0713);
                                        if (iA0713 < 0) {
                                            break;
                                        } else {
                                            for (int i12 = 0; i12 < iA0713; i12++) {
                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F9);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b59);
                                    }
                                default:
                                    TIF.A00(abstractC30253EFc, b59);
                            }
                        }
                        AbstractC30253EFc.A0D();
                        throw C0RU.createAndThrow();
                    }
                    break;
                case 49:
                    b = c58942lE.A00;
                    if (b == A0M.A00) {
                        abstractC30253EFc.A0o();
                        C35827H3r c35827H3rA0030 = null;
                        FPE fpe3 = null;
                        while (true) {
                            C58942lE c58942lEA0h59 = abstractC30253EFc.A0h();
                            byte b60 = c58942lEA0h59.A00;
                            if (b60 == 0) {
                                abstractC30253EFc.A0p();
                                H11 h11 = new H11();
                                h11.threadKey = c35827H3rA0030;
                                h11.muteState = fpe3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (c35827H3rA0030 == null) {
                                    throw FEj.A00(h11);
                                }
                                if (fpe3 != null) {
                                    return h11;
                                }
                                throw FEj.A02(h11, "Required field 'muteState' was not present! Struct: ");
                            }
                            short s43 = c58942lEA0h59.A03;
                            if (s43 != 1) {
                                if (s43 == 2 && b60 == 8) {
                                    int iA0f13 = abstractC30253EFc.A0f();
                                    fpe3 = iA0f13 != 0 ? iA0f13 != 1 ? null : FPE.MUTED : FPE.NOT_MUTED;
                                } else {
                                    TIF.A00(abstractC30253EFc, b60);
                                }
                            } else if (b60 == 12) {
                                c35827H3rA0030 = C35827H3r.A00(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b60);
                            }
                        }
                    }
                    break;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    b = c58942lE.A00;
                    if (b == A1H.A00) {
                        abstractC30253EFc.A0o();
                        while (true) {
                            byte b61 = abstractC30253EFc.A0h().A00;
                            if (b61 == 0) {
                                abstractC30253EFc.A0p();
                                return new H0A();
                            }
                            TIF.A00(abstractC30253EFc, b61);
                        }
                    }
                    break;
                case 51:
                    b = c58942lE.A00;
                    if (b == A13.A00) {
                        abstractC30253EFc.A0o();
                        ArrayList arrayListA1F10 = null;
                        while (true) {
                            C58942lE c58942lEA0h60 = abstractC30253EFc.A0h();
                            byte b62 = c58942lEA0h60.A00;
                            if (b62 == 0) {
                                abstractC30253EFc.A0p();
                                H0S h0s = new H0S();
                                h0s.directives = arrayListA1F10;
                                h0r = h0s;
                                break;
                            } else if (c58942lEA0h60.A03 == 1 && b62 == 15) {
                                int iA0714 = AbstractC30253EFc.A07(abstractC30253EFc);
                                int iA092 = 0;
                                arrayListA1F10 = ECK.A1F(iA0714);
                                if (iA0714 >= 0) {
                                    while (iA092 < iA0714) {
                                        abstractC30253EFc.A0o();
                                        EnumC32567FPr enumC32567FPr = null;
                                        SLm sLm = null;
                                        while (true) {
                                            C58942lE c58942lEA0h61 = abstractC30253EFc.A0h();
                                            byte b63 = c58942lEA0h61.A00;
                                            if (b63 == 0) {
                                                break;
                                            }
                                            short s44 = c58942lEA0h61.A03;
                                            if (s44 != 1) {
                                                if (s44 == 2 && b63 == 12) {
                                                    sLm = new SLm();
                                                    sLm.A08(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b63);
                                                }
                                            } else if (b63 == 8) {
                                                int iA0f14 = abstractC30253EFc.A0f();
                                                enumC32567FPr = iA0f14 != 0 ? iA0f14 != 1 ? iA0f14 != 2 ? iA0f14 != 3 ? iA0f14 != 4 ? iA0f14 != 5 ? null : EnumC32567FPr.MUTATE_FLOW_STATE : EnumC32567FPr.INVOKE_NATIVE_AGENT : EnumC32567FPr.ADD_RANGES : EnumC32567FPr.CLEAR_ACTIONS : EnumC32567FPr.ADD_ACTIONS : EnumC32567FPr.UNKNOWN_DIRECTIVE_TYPE;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b63);
                                            }
                                        }
                                        abstractC30253EFc.A0p();
                                        C35749H0r c35749H0r = new C35749H0r();
                                        c35749H0r.type = enumC32567FPr;
                                        c35749H0r.data = sLm;
                                        iA092 = ECK.A09(c35749H0r, arrayListA1F10, iA092);
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b62);
                            }
                        }
                        AbstractC30253EFc.A0D();
                        throw C0RU.createAndThrow();
                    }
                    break;
                default:
                    return A01(c58942lE, abstractC30253EFc, s);
            }
        } else {
            b = c58942lE.A00;
            if (b == A0V.A00) {
                abstractC30253EFc.A0o();
                C35827H3r c35827H3rA0031 = null;
                FP3 fp3 = null;
                while (true) {
                    C58942lE c58942lEA0h62 = abstractC30253EFc.A0h();
                    byte b64 = c58942lEA0h62.A00;
                    if (b64 == 0) {
                        break;
                    }
                    short s45 = c58942lEA0h62.A03;
                    if (s45 != 1) {
                        if (s45 == 2 && b64 == 8) {
                            int iA0f15 = abstractC30253EFc.A0f();
                            fp3 = iA0f15 != 0 ? iA0f15 != 1 ? null : FP3.PHONE_NUMBER_SHARED_IN_THREAD : FP3.EMAIL_SHARED_IN_THREAD;
                        } else {
                            TIF.A00(abstractC30253EFc, b64);
                        }
                    } else if (b64 == 12) {
                        c35827H3rA0031 = C35827H3r.A00(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b64);
                    }
                }
                abstractC30253EFc.A0p();
                H16 h16 = new H16();
                h16.threadKey = c35827H3rA0031;
                h16.leadIntentType = fp3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c35754H0w = h16;
                if (c35827H3rA0031 == null) {
                    throw FEj.A00(h16);
                }
                if (fp3 == null) {
                    throw FEj.A02(h16, "Required field 'leadIntentType' was not present! Struct: ");
                }
                return c35754H0w;
            }
        }
        TIF.A00(abstractC30253EFc, b);
        return null;
    }

    @Override // p000X.H08
    public void A09(AbstractC30253EFc abstractC30253EFc, short s) {
        if (s == 124) {
            ((C35815H3f) this.value_).DM3(abstractC30253EFc);
            return;
        }
        if (s == 140) {
            ((H4E) this.value_).DM3(abstractC30253EFc);
            return;
        }
        if (s == 126) {
            ((C35754H0w) this.value_).DM3(abstractC30253EFc);
            return;
        }
        if (s == 127) {
            ((C35753H0v) this.value_).DM3(abstractC30253EFc);
            return;
        }
        if (s == 136) {
            ((H4W) this.value_).DM3(abstractC30253EFc);
            return;
        }
        if (s == 137) {
            ((H16) this.value_).DM3(abstractC30253EFc);
            return;
        }
        switch (s) {
            case 1:
                ((C35849H4n) this.value_).DM3(abstractC30253EFc);
                return;
            case 2:
                ((C35850H4o) this.value_).DM3(abstractC30253EFc);
                return;
            case 3:
                ((C35857H4v) this.value_).DM3(abstractC30253EFc);
                return;
            case 4:
                ((C35851H4p) this.value_).DM3(abstractC30253EFc);
                return;
            case 5:
                ((H5K) this.value_).DM3(abstractC30253EFc);
                return;
            case 6:
                ((H50) this.value_).DM3(abstractC30253EFc);
                return;
            case 7:
                ((C35781H1x) this.value_).DM3(abstractC30253EFc);
                return;
            case 8:
                ((H17) this.value_).DM3(abstractC30253EFc);
                return;
            case 9:
                ((H1N) this.value_).DM3(abstractC30253EFc);
                return;
            case 10:
                ((C35852H4q) this.value_).DM3(abstractC30253EFc);
                return;
            case 11:
                ((H1P) this.value_).DM3(abstractC30253EFc);
                return;
            case 12:
                ((H1T) this.value_).DM3(abstractC30253EFc);
                return;
            case 13:
                ((H0O) this.value_).DM3(abstractC30253EFc);
                return;
            case 14:
                ((H1F) this.value_).DM3(abstractC30253EFc);
                return;
            case 15:
                ((H1E) this.value_).DM3(abstractC30253EFc);
                return;
            case 16:
                ((H0R) this.value_).DM3(abstractC30253EFc);
                return;
            case 17:
                ((C35783H1z) this.value_).DM3(abstractC30253EFc);
                return;
            case 18:
                ((H1Z) this.value_).DM3(abstractC30253EFc);
                return;
            case 19:
                ((H0W) this.value_).DM3(abstractC30253EFc);
                return;
            case 20:
                ((C35794H2k) this.value_).DM3(abstractC30253EFc);
                return;
            case 21:
                ((H0N) this.value_).DM3(abstractC30253EFc);
                return;
            case 22:
                ((H59) this.value_).DM3(abstractC30253EFc);
                return;
            case 23:
                ((H4J) this.value_).DM3(abstractC30253EFc);
                return;
            case 24:
                ((H21) this.value_).DM3(abstractC30253EFc);
                return;
            case 25:
                ((H1A) this.value_).DM3(abstractC30253EFc);
                return;
            case 26:
                ((H0Q) this.value_).DM3(abstractC30253EFc);
                return;
            case 27:
                ((H1B) this.value_).DM3(abstractC30253EFc);
                return;
            case 28:
                ((H4U) this.value_).DM3(abstractC30253EFc);
                return;
            case 29:
                ((H2O) this.value_).DM3(abstractC30253EFc);
                return;
            case 30:
                ((H1W) this.value_).DM3(abstractC30253EFc);
                return;
            case 31:
                ((C35751H0t) this.value_).DM3(abstractC30253EFc);
                return;
            case 32:
                ((H3M) this.value_).DM3(abstractC30253EFc);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((C35797H2n) this.value_).DM3(abstractC30253EFc);
                return;
            case 34:
                ((C35858H4w) this.value_).DM3(abstractC30253EFc);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((H43) this.value_).DM3(abstractC30253EFc);
                return;
            case 36:
                ((H1I) this.value_).DM3(abstractC30253EFc);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ((H4I) this.value_).DM3(abstractC30253EFc);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((H4G) this.value_).DM3(abstractC30253EFc);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((H1D) this.value_).DM3(abstractC30253EFc);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((H4H) this.value_).DM3(abstractC30253EFc);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ((H20) this.value_).DM3(abstractC30253EFc);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((H41) this.value_).DM3(abstractC30253EFc);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((H46) this.value_).DM3(abstractC30253EFc);
                return;
            case 44:
                ((H0V) this.value_).DM3(abstractC30253EFc);
                return;
            case 45:
                ((H4L) this.value_).DM3(abstractC30253EFc);
                return;
            case 46:
                ((H1U) this.value_).DM3(abstractC30253EFc);
                return;
            case 47:
                ((H44) this.value_).DM3(abstractC30253EFc);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((C35842H4g) this.value_).DM3(abstractC30253EFc);
                return;
            case 49:
                ((H11) this.value_).DM3(abstractC30253EFc);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                ((H0A) this.value_).DM3(abstractC30253EFc);
                return;
            case 51:
                ((H0S) this.value_).DM3(abstractC30253EFc);
                return;
            case 52:
                ((H1L) this.value_).DM3(abstractC30253EFc);
                return;
            case 53:
                ((C35752H0u) this.value_).DM3(abstractC30253EFc);
                return;
            case 54:
                ((H0P) this.value_).DM3(abstractC30253EFc);
                return;
            case 55:
                ((H4F) this.value_).DM3(abstractC30253EFc);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                ((H1Y) this.value_).DM3(abstractC30253EFc);
                return;
            case 57:
                ((H5M) this.value_).DM3(abstractC30253EFc);
                return;
            case 58:
                ((H23) this.value_).DM3(abstractC30253EFc);
                return;
            case 59:
                ((C35841H4f) this.value_).DM3(abstractC30253EFc);
                return;
            case 60:
                ((H40) this.value_).DM3(abstractC30253EFc);
                return;
            case 61:
                ((H1O) this.value_).DM3(abstractC30253EFc);
                return;
            case 62:
                ((C35833H3x) this.value_).DM3(abstractC30253EFc);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                ((C35782H1y) this.value_).DM3(abstractC30253EFc);
                return;
            case 64:
                ((C35796H2m) this.value_).DM3(abstractC30253EFc);
                return;
            case 65:
                ((H4T) this.value_).DM3(abstractC30253EFc);
                return;
            case 66:
                ((C35832H3w) this.value_).DM3(abstractC30253EFc);
                return;
            case 67:
                ((C35847H4l) this.value_).DM3(abstractC30253EFc);
                return;
            case 68:
                ((C35793H2j) this.value_).DM3(abstractC30253EFc);
                return;
            case 69:
                ((H1J) this.value_).DM3(abstractC30253EFc);
                return;
            case 70:
                ((H3B) this.value_).DM3(abstractC30253EFc);
                return;
            case 71:
                ((C35835H3z) this.value_).DM3(abstractC30253EFc);
                return;
            case 72:
                ((H1Q) this.value_).DM3(abstractC30253EFc);
                return;
            case 73:
                ((H5B) this.value_).DM3(abstractC30253EFc);
                return;
            case 74:
                ((H48) this.value_).DM3(abstractC30253EFc);
                return;
            case 75:
                ((H4K) this.value_).DM3(abstractC30253EFc);
                return;
            case 76:
                ((C35834H3y) this.value_).DM3(abstractC30253EFc);
                return;
            case 77:
                ((H4V) this.value_).DM3(abstractC30253EFc);
                return;
            case 78:
                ((H13) this.value_).DM3(abstractC30253EFc);
                return;
            case 79:
                ((H4A) this.value_).DM3(abstractC30253EFc);
                return;
            case 80:
                ((H4M) this.value_).DM3(abstractC30253EFc);
                return;
            case 81:
                ((C35756H0y) this.value_).DM3(abstractC30253EFc);
                return;
            case 82:
                ((H0X) this.value_).DM3(abstractC30253EFc);
                return;
            case 83:
                ((H49) this.value_).DM3(abstractC30253EFc);
                return;
            case 84:
                ((H22) this.value_).DM3(abstractC30253EFc);
                return;
            case 85:
                ((C35840H4e) this.value_).DM3(abstractC30253EFc);
                return;
            case 86:
                ((H1C) this.value_).DM3(abstractC30253EFc);
                return;
            case 87:
                ((H5J) this.value_).DM3(abstractC30253EFc);
                return;
            case 88:
                ((H5L) this.value_).DM3(abstractC30253EFc);
                return;
            case 89:
                ((H1G) this.value_).DM3(abstractC30253EFc);
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                ((H1X) this.value_).DM3(abstractC30253EFc);
                return;
            case 91:
                ((C35780H1w) this.value_).DM3(abstractC30253EFc);
                return;
            case 92:
                ((C35757H0z) this.value_).DM3(abstractC30253EFc);
                return;
            case 93:
                ((H19) this.value_).DM3(abstractC30253EFc);
                return;
            case 94:
                ((H10) this.value_).DM3(abstractC30253EFc);
                return;
            case 95:
                ((H18) this.value_).DM3(abstractC30253EFc);
                return;
            case 96:
                ((C35795H2l) this.value_).DM3(abstractC30253EFc);
                return;
            case 97:
                ((H53) this.value_).DM3(abstractC30253EFc);
                return;
            case 98:
                ((C35755H0x) this.value_).DM3(abstractC30253EFc);
                return;
            case 99:
                ((C35843H4h) this.value_).DM3(abstractC30253EFc);
                return;
            case 100:
                ((H45) this.value_).DM3(abstractC30253EFc);
                return;
            case 101:
                ((H42) this.value_).DM3(abstractC30253EFc);
                return;
            case 102:
                ((C35853H4r) this.value_).DM3(abstractC30253EFc);
                return;
            case 103:
                ((H12) this.value_).DM3(abstractC30253EFc);
                return;
            default:
                switch (s) {
                    case 105:
                        ((H15) this.value_).DM3(abstractC30253EFc);
                        return;
                    case 106:
                        ((C35830H3u) this.value_).DM3(abstractC30253EFc);
                        return;
                    case 107:
                        ((C35856H4u) this.value_).DM3(abstractC30253EFc);
                        return;
                    default:
                        switch (s) {
                            case 109:
                                ((H1K) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 110:
                                ((H47) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 111:
                                ((H14) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 112:
                                ((H1R) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 113:
                                ((H56) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 114:
                                ((H1V) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 115:
                                ((H2R) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 116:
                                ((H1S) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 117:
                                ((H0Y) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 118:
                                ((H0M) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 119:
                                ((C35831H3v) this.value_).DM3(abstractC30253EFc);
                                return;
                            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                                ((H1H) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 121:
                                ((H4X) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 122:
                                ((H2Q) this.value_).DM3(abstractC30253EFc);
                                return;
                            default:
                                throw C18O.A0V("Cannot write union with unknown field ", s);
                        }
                }
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof C32393FEv) {
            return A0A((H08) obj);
        }
        return false;
    }

    @Override // p000X.H08
    public C58942lE getFieldDesc(int i) {
        if (i == 124) {
            return A1u;
        }
        if (i == 140) {
            return A0D;
        }
        if (i == 126) {
            return A0G;
        }
        if (i == 127) {
            return A0F;
        }
        if (i == 136) {
            return A17;
        }
        if (i == 137) {
            return A0V;
        }
        switch (i) {
            case 1:
                return A03;
            case 2:
                return A05;
            case 3:
                return A0T;
            case 4:
                return A07;
            case 5:
                return A08;
            case 6:
                return A1U;
            case 7:
                return A0N;
            case 8:
                return A22;
            case 9:
                return A1G;
            case 10:
                return A0a;
            case 11:
                return A1R;
            case 12:
                return A1d;
            case 13:
                return A0X;
            case 14:
                return A0y;
            case 15:
                return A0x;
            case 16:
                return A12;
            case 17:
                return A0r;
            case 18:
                return A20;
            case 19:
                return A1Q;
            case 20:
                return A1J;
            case 21:
                return A0R;
            case 22:
                return A1N;
            case 23:
                return A0q;
            case 24:
                return A10;
            case 25:
                return A0p;
            case 26:
                return A0t;
            case 27:
                return A0u;
            case 28:
                return A0s;
            case 29:
                return A0o;
            case 30:
                return A1s;
            case 31:
                return A02;
            case 32:
                return A06;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return A1e;
            case 34:
                return A0E;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return A1k;
            case 36:
                return A19;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return A0n;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return A0l;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return A1a;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return A0m;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A0w;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A1A;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return A1o;
            case 44:
                return A1I;
            case 45:
                return A1g;
            case 46:
                return A1h;
            case 47:
                return A1j;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return A1i;
            case 49:
                return A0M;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return A1H;
            case 51:
                return A13;
            case 52:
                return A1C;
            case 53:
                return A04;
            case 54:
                return A0i;
            case 55:
                return A0b;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return A1z;
            case 57:
                return A1y;
            case 58:
                return A1r;
            case 59:
                return A1T;
            case 60:
                return A16;
            case 61:
                return A1L;
            case 62:
                return A0c;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return A0e;
            case 64:
                return A1b;
            case 65:
                return A0k;
            case 66:
                return A0W;
            case 67:
                return A1O;
            case 68:
                return A0Y;
            case 69:
                return A1B;
            case 70:
                return A1S;
            case 71:
                return A0j;
            case 72:
                return A1W;
            case 73:
                return A0g;
            case 74:
                return A1t;
            case 75:
                return A1f;
            case 76:
                return A0d;
            case 77:
                return A14;
            case 78:
                return A0P;
            case 79:
                return A21;
            case 80:
                return A1q;
            case 81:
                return A0I;
            case 82:
                return A1Z;
            case 83:
                return A1v;
            case 84:
                return A1K;
            case 85:
                return A0h;
            case 86:
                return A0v;
            case 87:
                return A11;
            case 88:
                return A1M;
            case 89:
                return A0z;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return A1w;
            case 91:
                return A0K;
            case 92:
                return A0J;
            case 93:
                return A0f;
            case 94:
                return A0L;
            case 95:
                return A0Z;
            case 96:
                return A1V;
            case 97:
                return A0B;
            case 98:
                return A0H;
            case 99:
                return A1x;
            case 100:
                return A1m;
            case 101:
                return A1X;
            case 102:
                return A1Y;
            case 103:
                return A0O;
            default:
                switch (i) {
                    case 105:
                        return A0U;
                    case 106:
                        return A01;
                    case 107:
                        return A0A;
                    default:
                        switch (i) {
                            case 109:
                                return A1D;
                            case 110:
                                return A1p;
                            case 111:
                                return A0S;
                            case 112:
                                return A1c;
                            case 113:
                                return A0Q;
                            case 114:
                                return A1l;
                            case 115:
                                return A1P;
                            case 116:
                                return A1E;
                            case 117:
                                return A15;
                            case 118:
                                return A09;
                            case 119:
                                return A0C;
                            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                                return A18;
                            case 121:
                                return A1n;
                            case 122:
                                return A1F;
                            default:
                                throw AbstractC10760Rg.A03("Unknown field id ", i);
                        }
                }
        }
    }

    public int hashCode() {
        return H08.A03(this);
    }
}
