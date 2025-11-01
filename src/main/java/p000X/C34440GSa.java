package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.magicwords.model.MagicWordRange;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.AudioData;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.attachment.EphemeralMediaType;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messagemetadata.MessageMetadataAtTextRange;
import com.facebook.messaging.model.messagemetadata.common.MessageMetadata;
import com.facebook.messaging.model.messages.ConfirmFriendRequestInfoProperties;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.GroupPaymentInfoProperties;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.model.messages.GrowthGenericAdminMessageProperties;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.LeadFormsOptOutAdminMessageProperties;
import com.facebook.messaging.model.messages.LinkCTAAdminTextProperties;
import com.facebook.messaging.model.messages.MentorshipProgramLeavePromptProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.MessagingOffersReminderAdminTextProperties;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.facebook.messaging.model.messages.MessengerFAQResponseResolutionSignalCollectionXMATProperties;
import com.facebook.messaging.model.messages.MessengerNewPagesMarkAsPaidProperties;
import com.facebook.messaging.model.messages.MessengerPageThreadActionSystemAddDetailsProperty;
import com.facebook.messaging.model.messages.MessengerPagesMarkPaidProperties;
import com.facebook.messaging.model.messages.P2BPrivacyDisclosureAdminTextProperties;
import com.facebook.messaging.model.messages.P2BSellerReviewPostSubmissionAdminTextProperties;
import com.facebook.messaging.model.messages.P2pPaymentRequestReminderProperties;
import com.facebook.messaging.model.messages.ParentApprovedUserAddedAdminTextProperties;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.PaymentsSupportCaseProperties;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.messages.ReactionMetaData;
import com.facebook.messaging.model.messages.ServiceBookingLegalDisclaimerXMATProperties;
import com.facebook.messaging.model.messages.UGCAIProfileXMATProperties;
import com.facebook.messaging.model.payment.PaymentTransactionData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.messaging.montage.model.montageattribution.Entity;
import com.facebook.messaging.montage.model.montageattribution.EntityAtRange;
import com.facebook.messaging.montage.model.montageattribution.EntityWithImage;
import com.facebook.messaging.montage.model.montageattribution.Image;
import com.facebook.messaging.montage.model.montageattribution.ImageAtRange;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageLocation;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageMetadata;
import com.facebook.messaging.powerups.model.MessagePowerup;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.GSa */
/* loaded from: classes7.dex */
public final class C34440GSa {
    public InterfaceC76673fl A00;
    public final EL7 A07 = (EL7) C272118f.A01(98467);
    public final C70453Lb A02 = (C70453Lb) AbstractC272018e.A09(null, 98511);
    public final C34167GAi A03 = (C34167GAi) AbstractC272018e.A09(null, 100764);
    public final GQ9 A08 = (GQ9) AbstractC272018e.A09(null, 100765);
    public final C0M4 A05 = C271818c.A00(98421);
    public final C0M4 A04 = AbstractC93744aC.A0G();
    public final C868742j A09 = (C868742j) C272118f.A01(32914);
    public final GDs A01 = (GDs) AbstractC272018e.A09(null, 100692);
    public final C0M4 A06 = ECF.A0W(null, 147970);

    public C34440GSa(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Attachment A00(C58462jc c58462jc, String str, boolean z) {
        String str2;
        boolean zEquals;
        boolean z2;
        HT4 ht4A0O;
        EnumC55022cq enumC55022cq;
        Uri uriA04;
        String strA0t;
        Uri uriA042;
        String typeName = c58462jc.getTypeName();
        String str3 = typeName;
        if (typeName == null) {
            str3 = "";
        }
        switch (str3.hashCode()) {
            case -1149440977:
                str2 = "MessageAudio";
                zEquals = str3.equals(str2);
                z2 = true;
                if (!zEquals) {
                    z2 = false;
                    break;
                }
                break;
            case -1142294092:
                str2 = "MessageImage";
                zEquals = str3.equals(str2);
                z2 = true;
                if (!zEquals) {
                }
                break;
            case -1130404652:
                str2 = "MessageVideo";
                zEquals = str3.equals(str2);
                z2 = true;
                if (!zEquals) {
                }
                break;
            case -702610223:
                str2 = "MessageAnimatedImage";
                zEquals = str3.equals(str2);
                z2 = true;
                if (!zEquals) {
                }
                break;
            case 794342915:
                str2 = "MessageFile";
                zEquals = str3.equals(str2);
                z2 = true;
                if (!zEquals) {
                }
                break;
            case 1469082126:
                str2 = "MessageSelfieSticker";
                zEquals = str3.equals(str2);
                z2 = true;
                if (!zEquals) {
                }
                break;
        }
        if (z2) {
            String strA0t2 = c58462jc.A0t(-673417101);
            if (strA0t2 != null) {
                C54982cl c54982cl = new C54982cl(strA0t2, str);
                c54982cl.A0G = strA0t2;
                c54982cl.A0K = c58462jc.A0t(-1391167122);
                c54982cl.A0H = c58462jc.A0t(-734768633);
                c54982cl.A00 = c58462jc.getIntValue(-734611587);
                if (typeName == null) {
                    typeName = "";
                }
                switch (typeName.hashCode()) {
                    case -1149440977:
                        if (typeName.equals("MessageAudio")) {
                            if (AbstractC29281Ij.A0A(c54982cl.A0K)) {
                                c54982cl.A0K = AbstractC93724aA.A00(MapboxConstants.ANIMATION_DURATION);
                            }
                            boolean booleanValue = c58462jc.getBooleanValue(1965562132);
                            String strA0t3 = c58462jc.A0t(548631196);
                            ImmutableList.m410of();
                            Object objA0A = HT4.A0A(c58462jc, 930261868);
                            if (objA0A == null) {
                                objA0A = c58462jc.getDoubleList(930261868);
                                HT4.A0C(c58462jc, objA0A, 930261868);
                            }
                            ImmutableList immutableList = (ImmutableList) objA0A;
                            if (immutableList == null) {
                                C2N6.A07(immutableList, "amplitudes");
                                throw C0RU.createAndThrow();
                            }
                            WaveformData waveformData = new WaveformData(immutableList, c58462jc.getIntValue(-705329107));
                            int intValue = c58462jc.getIntValue(115581542);
                            String strA0t4 = c58462jc.A0t(752641086);
                            if (strA0t4 != null) {
                                try {
                                    uriA042 = C0C4.A04(strA0t4);
                                } catch (SecurityException | UnsupportedOperationException unused) {
                                    uriA042 = null;
                                }
                            } else {
                                uriA042 = null;
                            }
                            c54982cl.A05 = new AudioData(uriA042, waveformData, null, strA0t3, null, null, null, null, null, 0, intValue, booleanValue);
                            break;
                        }
                        break;
                    case -1142294092:
                        if (typeName.equals("MessageImage")) {
                            A04(c58462jc, c54982cl, C0RG.A01);
                            if (AbstractC29281Ij.A0A(c54982cl.A0K)) {
                                c54982cl.A0K = "image/jpeg";
                                break;
                            }
                        }
                        break;
                    case -1130404652:
                        if (typeName.equals("MessageVideo")) {
                            HT4 ht4A0J = C18N.A0J(c58462jc, C30761EbY.class, 20623059, 570407200);
                            String strA0t5 = c58462jc.A0t(1448728463);
                            TreeJNI treeJNIA0L = c58462jc.A0L(1839623931, C58462jc.class, -1510350880);
                            int intValue2 = c58462jc.getIntValue(115581542);
                            if (ht4A0J == null || strA0t5 == null || treeJNIA0L == null || intValue2 <= 0) {
                                C0NH c0nhA0I = C18N.A0I(this.A02.A00);
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Got an incomplete video attachment model. streamingImageThumbnail=");
                                sbA0k.append(c58462jc.A0L(20623059, C30761EbY.class, 570407200));
                                sbA0k.append(", attachmentVideoUrl=");
                                sbA0k.append(c58462jc.A0t(1448728463));
                                sbA0k.append(", originalDimensions=");
                                sbA0k.append(c58462jc.A0L(1839623931, C58462jc.class, -1510350880));
                                sbA0k.append(", playableDurationInMs=");
                                c0nhA0I.DBI("graphql_video_incomplete_model", AbstractC93734aB.A1A(sbA0k, c58462jc.getIntValue(115581542)));
                                break;
                            } else {
                                Enum enumA0h = c58462jc.A0h(EnumC32495FMn.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1617835906);
                                if (enumA0h == EnumC32495FMn.FILE_ATTACHMENT) {
                                    enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                                    int iA02 = (int) ECF.A02(treeJNIA0L);
                                    int iA03 = (int) ECF.A03(treeJNIA0L);
                                    int intValue3 = c58462jc.getIntValue(-40300674);
                                    int intValue4 = c58462jc.getIntValue(801632180);
                                    int i = intValue2 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                    Uri uriA043 = null;
                                    try {
                                        uriA043 = C0C4.A04(strA0t5);
                                    } catch (SecurityException | UnsupportedOperationException unused2) {
                                    }
                                    Preconditions.checkNotNull(uriA043);
                                    try {
                                        uriA04 = C0C4.A04(ht4A0J.A0n());
                                    } catch (SecurityException | UnsupportedOperationException unused3) {
                                        uriA04 = null;
                                    }
                                    VideoData videoData = new VideoData(uriA043, uriA04, enumC55022cq, null, iA02, iA03, intValue3, i, intValue4);
                                    videoData.A0E = null;
                                    c54982cl.A08 = videoData;
                                    strA0t = c58462jc.A0t(1128191036);
                                    if (strA0t != null) {
                                        AbstractC93764aE.A0i();
                                        if (!z || C18N.A1X(C1CO.A08(), 2342154604063755705L)) {
                                            Map mapA0w = c54982cl.A0N;
                                            if (mapA0w == null) {
                                                mapA0w = AnonymousClass001.A0w();
                                            }
                                            mapA0w.put("dash_manifest", strA0t);
                                            c54982cl.A0N = mapA0w;
                                            break;
                                        }
                                    }
                                } else {
                                    if (enumA0h == EnumC32495FMn.RECORDED_VIDEO) {
                                        enumC55022cq = EnumC55022cq.QUICKCAM;
                                    } else if (enumA0h == EnumC32495FMn.RECORDED_STICKER) {
                                        enumC55022cq = EnumC55022cq.VIDEO_STICKER;
                                    } else if (enumA0h == EnumC32495FMn.VIDEO_MAIL) {
                                        enumC55022cq = EnumC55022cq.VIDEO_MAIL;
                                    } else {
                                        if (enumA0h == null) {
                                            this.A02.A02(AbstractC10760Rg.A0Z("Graphql type of video attachment is null: ", c58462jc.A0t(-673417101)));
                                        } else {
                                            C18N.A0I(this.A02.A00).DBI("graphql_video_type_null", AbstractC93744aC.A0u("Graphql type of video attachment is null: ", enumA0h));
                                        }
                                        enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                                    }
                                    int iA022 = (int) ECF.A02(treeJNIA0L);
                                    int iA032 = (int) ECF.A03(treeJNIA0L);
                                    int intValue32 = c58462jc.getIntValue(-40300674);
                                    int intValue42 = c58462jc.getIntValue(801632180);
                                    int i2 = intValue2 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                    Uri uriA0432 = null;
                                    uriA0432 = C0C4.A04(strA0t5);
                                    Preconditions.checkNotNull(uriA0432);
                                    uriA04 = C0C4.A04(ht4A0J.A0n());
                                    VideoData videoData2 = new VideoData(uriA0432, uriA04, enumC55022cq, null, iA022, iA032, intValue32, i2, intValue42);
                                    videoData2.A0E = null;
                                    c54982cl.A08 = videoData2;
                                    strA0t = c58462jc.A0t(1128191036);
                                    if (strA0t != null) {
                                    }
                                }
                            }
                        }
                        break;
                    case -702610223:
                        if (typeName.equals("MessageAnimatedImage")) {
                            A04(c58462jc, c54982cl, C0RG.A00);
                            break;
                        }
                        break;
                    case 1469082126:
                        if (typeName.equals("MessageSelfieSticker") && (ht4A0O = AbstractC22353AkE.A0O(c58462jc, C30943EeW.class, -69278255, 1469082126, 2138869145)) != null && ht4A0O.A0L(710778823, C30941EeU.class, 983237745) != null && ht4A0O.A0L(-2035629549, C30942EeV.class, 2030203722) != null) {
                            C58462jc c58462jc2 = (C58462jc) AbstractC165607oQ.A0H(C18N.A0J(ht4A0O, C30941EeU.class, 710778823, 983237745), C58462jc.class, 1125481609, -104171155);
                            C58462jc c58462jc3 = (C58462jc) AbstractC165607oQ.A0H(C18N.A0J(ht4A0O, C30942EeV.class, -2035629549, 2030203722), C58462jc.class, 1125481609, -104171155);
                            ImageUrl imageUrlA03 = A03(c58462jc2);
                            G0S g0s = new G0S();
                            String strA0t6 = c58462jc.A0t(-1391167122);
                            if (strA0t6 != null) {
                                g0s.A00 = C8VT.A00(strA0t6);
                            }
                            if (imageUrlA03 != null) {
                                g0s.A01.put(C2d6.A02, imageUrlA03);
                            }
                            ImageUrl imageUrlA032 = A03(c58462jc3);
                            G0S g0s2 = new G0S();
                            if (imageUrlA032 != null) {
                                g0s2.A01.put(C2d6.A02, imageUrlA032);
                            }
                            c54982cl.A07 = new ImageData(new AttachmentImageMap(g0s2), new AttachmentImageMap(g0s), C2d9.NONQUICKCAM, null, null, AbstractC165607oQ.A05(c58462jc2), AbstractC165607oQ.A04(c58462jc2), false);
                            c54982cl.A04 = EnumC55002cn.SELFIE_STICKER;
                            break;
                        }
                        break;
                }
                return new Attachment(c54982cl);
            }
        } else {
            C18N.A0I(this.A02.A00).DBI("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql attachment of type ", typeName));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Attachment A01(C30928EeH c30928EeH, String str, boolean z) {
        long jA07;
        ImageData imageData;
        VideoData videoData;
        VideoData videoData2;
        VideoData videoData3;
        String strA0Z = null;
        if (c30928EeH != null) {
            String strA0v = c30928EeH.A0v(GraphQLStringDefUtil.A00(), "GraphQLEphemeralMediaState", -736980780);
            String strA0v2 = c30928EeH.A0v(GraphQLStringDefUtil.A00(), "GraphQLEphemeralMediaType", 1915924119);
            if (strA0v != null && !"UNSET_OR_UNRECOGNIZED_ENUM_VALUE".equals(strA0v) && strA0v2 != null && !"UNSET_OR_UNRECOGNIZED_ENUM_VALUE".equals(strA0v2) && (!z || "PERMANENT".equals(strA0v))) {
                HT4 ht4A0J = C18N.A0J(c30928EeH, C30927EeG.class, -1463566656, 1191974591);
                if (ht4A0J != null) {
                    HT4 ht4A0K = AbstractC165647oU.A0K(ht4A0J, C30937EeQ.class, -756457519, 1034804758);
                    String strA0m = ht4A0K.A0m();
                    jA07 = ECF.A07(ht4A0K, 814279199);
                    if (ht4A0K.A0W(C30936EeP.class, -217026424, 1213635973, -1927099484) != null && "PHOTO".equals(strA0v2)) {
                        HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0K, C30936EeP.class, -217026424, 1213635973, -1927099484);
                        if (ht4A0O.A0L(-978828488, C30933EeM.class, -315668797) == null) {
                            imageData = null;
                        } else {
                            TreeJNI treeJNIA0L = ht4A0O.A0L(1839623931, C30935EeO.class, -891842162);
                            FhO.A00(treeJNIA0L);
                            int iA02 = (int) ECF.A02(treeJNIA0L);
                            TreeJNI treeJNIA0L2 = ht4A0O.A0L(1839623931, C30935EeO.class, -891842162);
                            FhO.A00(treeJNIA0L2);
                            imageData = new ImageData(A02((C58462jc) AbstractC165607oQ.A0H(C18N.A0J(ht4A0O, C30933EeM.class, -978828488, -315668797), C58462jc.class, 1125481609, -104171155), null, null, ht4A0O.A0L(-1115792672, C30934EeN.class, 299801451) != null ? (C58462jc) AbstractC165607oQ.A0H(C18N.A0J(ht4A0O, C30934EeN.class, -1115792672, 299801451), C58462jc.class, 1125481609, -104171155) : null, null), null, C2d9.NONQUICKCAM, null, null, iA02, (int) ECF.A03(treeJNIA0L2), false);
                        }
                        videoData3 = null;
                    } else if (ht4A0K.A0W(C30940EeT.class, -1999473752, 1225525413, 1564282700) == null || !"VIDEO".equals(strA0v2)) {
                        imageData = null;
                        strA0Z = strA0m;
                    } else {
                        HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0K, C30940EeT.class, -1999473752, 1225525413, 1564282700);
                        String strA0t = ht4A0O2.A0t(752641086);
                        Uri uriA04 = null;
                        if (strA0t == null) {
                            videoData2 = null;
                        } else {
                            Uri uriA042 = null;
                            try {
                                uriA042 = C0C4.A04(strA0t);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            Preconditions.checkNotNull(uriA042);
                            TreeJNI treeJNIA0L3 = ht4A0O2.A0L(1839623931, C30938EeR.class, 1819667089);
                            FhO.A00(treeJNIA0L3);
                            int iA022 = (int) ECF.A02(treeJNIA0L3);
                            TreeJNI treeJNIA0L4 = ht4A0O2.A0L(1839623931, C30938EeR.class, 1819667089);
                            FhO.A00(treeJNIA0L4);
                            int iA03 = (int) ECF.A03(treeJNIA0L4);
                            int iA07 = (int) AbstractC93734aB.A07(ECF.A07(ht4A0O2, 115581542));
                            int intValue = ht4A0O2.getIntValue(115581542);
                            int intValue2 = ht4A0O2.getIntValue(-40300674);
                            HT4 ht4A0J2 = C18N.A0J(ht4A0O2, C30939EeS.class, 1330532588, 493623273);
                            if (ht4A0J2 != null && AbstractC165647oU.A0K(ht4A0J2, C58462jc.class, 1125481609, -104171155).A0n() != null) {
                                try {
                                    uriA04 = C0C4.A04(AbstractC165647oU.A0K(ht4A0J2, C58462jc.class, 1125481609, -104171155).A0n());
                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                    uriA04 = null;
                                }
                            }
                            EnumC55022cq enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                            String strA0t2 = ht4A0O2.A0t(-1755162173);
                            VideoData videoData4 = new VideoData(uriA042, uriA04, enumC55022cq, null, iA022, iA03, intValue2, iA07, 0);
                            videoData4.A02 = intValue;
                            videoData4.A0G = strA0t2;
                            videoData4.A0E = null;
                            videoData2 = videoData4;
                        }
                        imageData = null;
                        videoData3 = videoData2;
                    }
                    strA0Z = strA0m;
                    videoData = videoData3;
                    if (strA0Z == null) {
                        strA0Z = AbstractC10760Rg.A0Z("Fake", str);
                    }
                    C54982cl c54982cl = new C54982cl(strA0Z, str);
                    c54982cl.A0G = strA0Z;
                    EphemeralMediaState ephemeralMediaStateA00 = EphemeralMediaState.A00(strA0v);
                    EphemeralMediaType ephemeralMediaType = EphemeralMediaType.PHOTO;
                    if (!"PHOTO".equalsIgnoreCase(strA0v2)) {
                        ephemeralMediaType = EphemeralMediaType.VIDEO;
                        if (!"VIDEO".equalsIgnoreCase(strA0v2)) {
                            ephemeralMediaType = EphemeralMediaType.UNKNOWN;
                        }
                    }
                    c54982cl.A06 = new EphemeralMediaData(ephemeralMediaStateA00, ephemeralMediaType, jA07);
                    c54982cl.A0K = !"VIDEO".equals(strA0v2) ? "video/mp4" : "image/jpeg";
                    if (imageData == null) {
                        c54982cl.A07 = imageData;
                    } else if (videoData != 0) {
                        c54982cl.A08 = videoData;
                    }
                    return new Attachment(c54982cl);
                }
                jA07 = -1;
                imageData = null;
                videoData = imageData;
                if (strA0Z == null) {
                }
                C54982cl c54982cl2 = new C54982cl(strA0Z, str);
                c54982cl2.A0G = strA0Z;
                EphemeralMediaState ephemeralMediaStateA002 = EphemeralMediaState.A00(strA0v);
                EphemeralMediaType ephemeralMediaType2 = EphemeralMediaType.PHOTO;
                if (!"PHOTO".equalsIgnoreCase(strA0v2)) {
                }
                c54982cl2.A06 = new EphemeralMediaData(ephemeralMediaStateA002, ephemeralMediaType2, jA07);
                c54982cl2.A0K = !"VIDEO".equals(strA0v2) ? "video/mp4" : "image/jpeg";
                if (imageData == null) {
                }
                return new Attachment(c54982cl2);
            }
        }
        return null;
    }

    public static AttachmentImageMap A02(C58462jc c58462jc, C58462jc c58462jc2, C58462jc c58462jc3, C58462jc c58462jc4, C58462jc c58462jc5) {
        if (c58462jc == null && c58462jc2 == null && c58462jc3 == null && c58462jc4 == null && c58462jc5 == null) {
            return null;
        }
        G0S g0s = new G0S();
        if (c58462jc != null) {
            g0s.A01.put(C2d6.A02, A03(c58462jc));
        }
        if (c58462jc2 != null) {
            g0s.A01.put(C2d6.A05, A03(c58462jc2));
        }
        if (c58462jc3 != null) {
            g0s.A01.put(C2d6.A04, A03(c58462jc3));
        }
        if (c58462jc4 != null) {
            g0s.A01.put(C2d6.A03, A03(c58462jc4));
        }
        if (c58462jc5 != null) {
            g0s.A01.put(C2d6.A01, A03(c58462jc5));
        }
        return new AttachmentImageMap(g0s);
    }

    public static ImageUrl A03(C58462jc c58462jc) {
        if (c58462jc == null) {
            return null;
        }
        return new ImageUrl(AbstractC165607oQ.A04(c58462jc), c58462jc.A0n(), AbstractC165607oQ.A05(c58462jc));
    }

    public static void A04(C58462jc c58462jc, C54982cl c54982cl, Integer num) {
        C2d9 c2d9;
        int iA02;
        int iA03;
        String strA0t;
        boolean booleanValue;
        C58462jc c58462jcA0K;
        C58462jc c58462jcA0K2;
        C58462jc c58462jcA0K3;
        C58462jc c58462jcA0K4;
        C58462jc c58462jcA0K5;
        String strA0t2;
        C58462jc c58462jcA0K6;
        C58462jc c58462jcA0K7;
        C58462jc c58462jcA0K8;
        C58462jc c58462jcA0K9;
        if (num != C0RG.A00) {
            if (num != C0RG.A01) {
                throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Unsupported image attachment type: ", num.intValue() != 0 ? "REGULAR_IMAGE" : "ANIMATED_IMAGE"));
            }
            c2d9 = c58462jc.A0h(FMJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1442758754) == FMJ.MESSENGER_CAM ? C2d9.QUICKCAM : C2d9.NONQUICKCAM;
            TreeJNI treeJNIA0L = c58462jc.A0L(1839623931, C58462jc.class, -1510350880);
            FhO.A00(treeJNIA0L);
            iA02 = (int) ECF.A02(treeJNIA0L);
            iA03 = (int) ECF.A03(treeJNIA0L);
            strA0t = c58462jc.A0t(-1716951072);
            booleanValue = c58462jc.getBooleanValue(-818035591);
            c58462jcA0K = C18N.A0K(c58462jc, -978828488, -104171155);
            c58462jcA0K2 = C18N.A0K(c58462jc, -1887065940, -104171155);
            c58462jcA0K3 = C18N.A0K(c58462jc, 1914919010, -104171155);
            c58462jcA0K4 = C18N.A0K(c58462jc, -1115792672, -104171155);
            c58462jcA0K5 = C18N.A0K(c58462jc, -2000788369, -104171155);
            strA0t2 = c58462jc.A0t(-1940956845);
            c58462jcA0K6 = null;
            c58462jcA0K7 = null;
            c58462jcA0K8 = null;
            c58462jcA0K9 = null;
            if (c58462jcA0K5 == null) {
            }
            c54982cl.A07 = new ImageData(A02(c58462jcA0K, c58462jcA0K2, c58462jcA0K3, c58462jcA0K4, c58462jcA0K5), A02(c58462jcA0K7, c58462jcA0K9, c58462jcA0K8, c58462jcA0K6, c58462jcA0K9), c2d9, strA0t, strA0t2, iA02, iA03, booleanValue);
            c54982cl.A0C = c58462jc.A0t(-499826330);
        }
        c2d9 = C2d9.NONQUICKCAM;
        TreeJNI treeJNIA0L2 = c58462jc.A0L(707581563, C30760EbX.class, 1611789583);
        FhO.A00(treeJNIA0L2);
        iA02 = (int) ECF.A02(treeJNIA0L2);
        FhO.A00(treeJNIA0L2);
        iA03 = (int) ECF.A03(treeJNIA0L2);
        booleanValue = c58462jc.getBooleanValue(557321209);
        c58462jcA0K = C18N.A0K(c58462jc, -42339645, -104171155);
        c58462jcA0K2 = C18N.A0K(c58462jc, 430547319, -104171155);
        c58462jcA0K3 = C18N.A0K(c58462jc, 746486007, -104171155);
        c58462jcA0K4 = C18N.A0K(c58462jc, 1201820587, -104171155);
        c58462jcA0K7 = C18N.A0K(c58462jc, -1828105316, -104171155);
        c58462jcA0K9 = C18N.A0K(c58462jc, -1998311408, -104171155);
        c58462jcA0K8 = C18N.A0K(c58462jc, -1533690498, -104171155);
        c58462jcA0K6 = C18N.A0K(c58462jc, -1227038140, -104171155);
        strA0t = null;
        strA0t2 = null;
        c58462jcA0K5 = c58462jcA0K2;
        c54982cl.A07 = new ImageData(A02(c58462jcA0K, c58462jcA0K2, c58462jcA0K3, c58462jcA0K4, c58462jcA0K5), A02(c58462jcA0K7, c58462jcA0K9, c58462jcA0K8, c58462jcA0K6, c58462jcA0K9), c2d9, strA0t, strA0t2, iA02, iA03, booleanValue);
        c54982cl.A0C = c58462jc.A0t(-499826330);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1083:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:1103:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:1110:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:1117:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:1124:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:1165:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:1170:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:1179:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:1238:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:1337:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:1381:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:1488:0x0d02  */
    /* JADX WARN: Removed duplicated region for block: B:1636:0x1042  */
    /* JADX WARN: Removed duplicated region for block: B:1731:0x12d5  */
    /* JADX WARN: Removed duplicated region for block: B:1754:0x1351  */
    /* JADX WARN: Removed duplicated region for block: B:1874:0x16c8  */
    /* JADX WARN: Removed duplicated region for block: B:1883:0x16e1  */
    /* JADX WARN: Removed duplicated region for block: B:1936:0x1860  */
    /* JADX WARN: Removed duplicated region for block: B:1995:0x08b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Message A05(FbUserSession fbUserSession, C58462jc c58462jc, ThreadKey threadKey, User user) throws NumberFormatException {
        boolean z;
        String strA10;
        ImmutableMap immutableMapA0R;
        C58462jc c58462jcA0K;
        TreeBuilderJNI treeBuilderJNI;
        C58462jc c58462jcA0K2;
        long j;
        boolean z2;
        String strA0t;
        C56592g5 c56592g5;
        String strA0C;
        MontageMetadata montageMetadata;
        MontageAttributionData montageAttributionData;
        FLN fln;
        MessageMetadata messageMetadataA00;
        String strA0v;
        EnumC113145Sj enumC113145Sj;
        EnumC182988jL enumC182988jLValueOf;
        C58462jc c58462jcA0K3;
        String strA0z;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        String strA0m;
        EnumC182988jL enumC182988jLValueOf2;
        long j2;
        ImmutableList immutableListA1K;
        HT4 ht4;
        C118265hN c118265hNBG0;
        C58462jc c58462jcA0K4;
        String strA0t2;
        HT4 ht4A0Q;
        MontageFeedbackOverlay montageFeedbackOverlayA07;
        Integer num;
        Integer num2;
        Integer num3;
        C58462jc c58462jcA0K5;
        ImmutableList immutableListBuild;
        ProfileRange profileRange;
        String strA0m2;
        Integer num4;
        ImmutableList immutableListBuild2;
        PinnedMessageLocation pinnedMessageLocation;
        PinnedMessageMetadata pinnedMessageMetadata;
        String strA0t3;
        GenericAdminMessageInfo.AdProperties adProperties;
        String strA02;
        String strA0t4;
        String strA0t5;
        String strA0t6;
        String strA0t7;
        String strA0t8;
        String strA0t9;
        GenericAdminMessageExtensibleData messagingOffersReminderAdminTextProperties;
        String strA0t10;
        String strA0t11;
        String strA0t12;
        Integer num5;
        boolean booleanValue;
        boolean booleanValue2;
        int intValue;
        int intValue2;
        boolean booleanValue3;
        boolean booleanValue4;
        boolean z3;
        FMR fmr;
        EnumC56797SWf enumC56797SWf;
        EnumC32482FMa enumC32482FMa;
        ImmutableList immutableListBuild3;
        String strA0m3;
        String strA0n;
        String strA0t13;
        String strA0t14;
        String strA0t15;
        String strA0m4;
        String strA0l;
        String strA0t16;
        ImmutableList immutableListBuild4;
        C8ZK c8zk;
        String strA0v2;
        HT4 ht4A0Q2;
        boolean zEquals;
        LeadFormsOptOutAdminMessageProperties leadFormsOptOutAdminMessageProperties;
        FT2 ft2;
        ImmutableList immutableListA0a;
        String strA0m5;
        String strA0t17;
        C200559f1 c200559f1;
        ImmutableList immutableListA0a2;
        if (c58462jc.getTypeName() == null) {
            throw new InvalidParameterException("Invalid input model");
        }
        C5QF c5qf = new C5QF();
        HashMap mapA0w = AnonymousClass001.A0w();
        EL7 el7 = this.A07;
        C58462jc c58462jcA0K6 = C18N.A0K(c58462jc, 994922861, 422852160);
        Preconditions.checkNotNull(c58462jcA0K6);
        ParticipantInfo participantInfoA07 = el7.A07(c58462jcA0K6);
        c5qf.A0L = participantInfoA07;
        String typeName = c58462jc.getTypeName();
        String str = participantInfoA07.A0G.f3830id;
        if (!c58462jc.getBooleanValue(2133719108)) {
            z = c58462jc.getBooleanValue(-2058254867);
        }
        C2A9 c2a9A06 = A06(user, typeName, str, c58462jc.A0v(GraphQLStringDefUtil.A00(), "GraphQLPageAdminReplyType", -549161105), c58462jc.A0v(GraphQLStringDefUtil.A00(), "GraphQLPeerToPeerPaymentMessageType", -1496212802), z);
        if (c2a9A06 == C2A9.A0J || c2a9A06 == C2A9.A0K || c2a9A06 == C2A9.A0L) {
            C5QF.A00(c5qf, ECG.A0y(c58462jc));
            String strA0t18 = c58462jc.A0t(701710878);
            if (strA0t18 != null && (strA10 = ECG.A10(c58462jc, "GraphQLPeerToPeerPaymentMessageType", -1496212802)) != "REQUEST_CANCELED_BY_REQUESTER" && strA10 != "REQUEST_DECLINED_BY_REQUESTEE" && strA10 != "REQUEST_EXPIRED") {
                c5qf.A0P = new PaymentTransactionData(strA0t18, null, 0, 0L, 0L);
            }
        } else if (c2a9A06 == C2A9.A04) {
            C5QF.A00(c5qf, ECG.A0y(c58462jc));
            Integer num6 = C0RG.A0j;
            Integer num7 = C0RG.A0C;
            C58462jc c58462jcA0K7 = C18N.A0K(c58462jc, 210078489, 1444896165);
            String strA0v3 = c58462jc.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(57), 1616102560);
            if (c58462jcA0K7 != null) {
                strA0t3 = c58462jcA0K7.A0t(-168833683);
                booleanValue2 = c58462jcA0K7.getBooleanValue(1690778863);
                GDs gDs = this.A01;
                ImmutableList immutableListA0Z = c58462jcA0K7.A0Z(-1476702881);
                if (C0DB.A01(immutableListA0Z)) {
                    strA02 = null;
                } else {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    int size = immutableListA0Z.size();
                    for (int i = 0; i < size; i++) {
                        String strA0w = C18N.A0w(immutableListA0Z, i);
                        if (!AbstractC29281Ij.A09(strA0w)) {
                            builder.add((Object) Integer.valueOf((int) Long.parseLong(strA0w, 16)));
                        }
                    }
                    strA02 = gDs.A02(builder.build());
                }
                strA0t5 = c58462jcA0K7.A0t(-396485035);
                strA0t6 = c58462jcA0K7.A0t(70690926);
                strA0t7 = c58462jcA0K7.A0t(-815576439);
                intValue2 = c58462jcA0K7.getIntValue(1970689686);
                strA0t8 = c58462jcA0K7.A0t(96891546);
                strA0t9 = c58462jcA0K7.A0t(-1798229345);
                booleanValue = c58462jcA0K7.getBooleanValue(687013335);
                String strA0t19 = c58462jcA0K7.A0t(-1078729347);
                String strA0t20 = c58462jcA0K7.A0t(1929805195);
                String strA0t21 = c58462jcA0K7.A0t(1058756799);
                String strA0t22 = c58462jcA0K7.A0t(-1381017590);
                String strA0t23 = c58462jcA0K7.A0t(-2005255391);
                String strA0t24 = c58462jcA0K7.A0t(92655287);
                ImmutableList immutableListA0d = c58462jcA0K7.A0d(GraphQLStringDefUtil.A00(), "GraphQLMessengerAdPropertyType", 1790309071);
                if (strA0t19 == null) {
                    if (immutableListA0d == null) {
                        adProperties = null;
                        strA0t4 = c58462jcA0K7.A0t(1001169767);
                        intValue = c58462jcA0K7.getIntValue(109264530);
                        booleanValue4 = c58462jcA0K7.getBooleanValue(-1112027799);
                        booleanValue3 = c58462jcA0K7.getBooleanValue(-305485383);
                        strA0t10 = c58462jcA0K7.A0t(-422827621);
                        fmr = (FMR) c58462jcA0K7.A0h(FMR.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 23538991);
                        if (fmr != null) {
                            int iOrdinal = fmr.ordinal();
                            if (iOrdinal == 10) {
                                num6 = C0RG.A00;
                            } else if (iOrdinal == 9) {
                                num6 = C0RG.A01;
                            }
                        }
                        strA0t11 = c58462jcA0K7.A0t(-815905284);
                        enumC56797SWf = (EnumC56797SWf) c58462jcA0K7.A0h(EnumC56797SWf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1267570539);
                        if (enumC56797SWf == null) {
                            num5 = num7;
                            enumC32482FMa = (EnumC32482FMa) c58462jcA0K7.A0h(EnumC32482FMa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 151216153);
                            if (enumC32482FMa != null) {
                                int iOrdinal2 = enumC32482FMa.ordinal();
                                if (iOrdinal2 == 1) {
                                    num7 = C0RG.A00;
                                } else if (iOrdinal2 == 2) {
                                    num7 = C0RG.A01;
                                }
                            }
                            strA0t12 = c58462jcA0K7.A0t(-195606392);
                            if ("GROUP_POLL".equals(strA0v3)) {
                                if ("INSTANT_GAME_UPDATE".equals(strA0v3)) {
                                    String strA0v4 = c58462jcA0K7.A0v(GraphQLStringDefUtil.A00(), "GraphQLInstantGameUpdateXMATUpdateType", -573430544);
                                    String str2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                                    int i2 = 1;
                                    if (strA0v4 != null) {
                                        switch (strA0v4.hashCode()) {
                                            case -1923829787:
                                                zEquals = strA0v4.equals("GAME_SCORE");
                                                break;
                                            case -1816809191:
                                                zEquals = strA0v4.equals("CUSTOM_MESSAGE");
                                                break;
                                            case 433141802:
                                                zEquals = strA0v4.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                                                break;
                                        }
                                        if (zEquals) {
                                            str2 = strA0v4;
                                        }
                                    }
                                    int intValue3 = c58462jcA0K7.getIntValue(109264530);
                                    String strA0t25 = c58462jcA0K7.A0t(2044234261);
                                    String strA0t26 = c58462jcA0K7.A0t(1092705523);
                                    HT4 ht4A0J3 = C18N.A0J(c58462jcA0K7, C58462jc.class, 1370255153, 144799431);
                                    if (ht4A0J3 == null || !"CUSTOM_MESSAGE".equals(str2)) {
                                        strA0n = null;
                                        strA0t13 = null;
                                        strA0t14 = null;
                                        strA0t15 = null;
                                    } else {
                                        HT4 ht4A0J4 = C18N.A0J(ht4A0J3, C58462jc.class, 106642994, 736281841);
                                        strA0n = (ht4A0J4 == null || (ht4A0Q2 = ECF.A0Q(ht4A0J4, C58462jc.class, -1293551478)) == null) ? null : ht4A0Q2.A0n();
                                        strA0t13 = ht4A0J3.A0t(476855145);
                                        strA0t14 = ht4A0J3.A0t(1082060480);
                                        strA0t15 = ht4A0J3.A0t(-1321546630);
                                    }
                                    HT4 ht4A0J5 = C18N.A0J(c58462jcA0K7, C58462jc.class, 3165170, 930333025);
                                    if (ht4A0J5 != null) {
                                        strA0m4 = ht4A0J5.A0m();
                                        strA0l = ht4A0J5.A0l();
                                        HT4 ht4A0J6 = C18N.A0J(ht4A0J5, C58462jc.class, -1058180099, 2127821283);
                                        strA0t16 = ht4A0J6 != null ? ht4A0J6.A0t(-737588058) : null;
                                    } else {
                                        strA0m4 = null;
                                        strA0l = null;
                                        strA0t16 = null;
                                    }
                                    HT4 ht4A0J7 = C18N.A0J(c58462jcA0K7, C58462jc.class, -1706072195, -350162570);
                                    if (ht4A0J7 != null) {
                                        ImmutableList.Builder builder2 = ImmutableList.builder();
                                        C4GG it = ht4A0J7.A0c(-149633586, C58462jc.class, -1278953373).iterator();
                                        while (it.hasNext()) {
                                            HT4 ht4A0V = AbstractC93734aB.A0V(it);
                                            if (ht4A0V != null) {
                                                String strA0t27 = ht4A0V.A0t(109264530);
                                                if (Platform.stringIsNullOrEmpty(strA0t27)) {
                                                    strA0t27 = String.valueOf(ht4A0V.getIntValue(2129292482));
                                                }
                                                HT4 ht42 = (HT4) ht4A0V.A0V(C58462jc.class, -11120415);
                                                if (ht42 != null) {
                                                    String strA0m6 = ht42.A0m();
                                                    String strA0t28 = ht42.A0t(1565793390);
                                                    int i3 = i2 + 1;
                                                    String strValueOf = String.valueOf(i2);
                                                    if (!Platform.stringIsNullOrEmpty(strA0m6) && !Platform.stringIsNullOrEmpty(strA0t27)) {
                                                        C40212J5a c40212J5a = new C40212J5a();
                                                        c40212J5a.A01 = strA0m6;
                                                        c40212J5a.A02 = strA0t28;
                                                        c40212J5a.A04 = strA0t27;
                                                        c40212J5a.A03 = strValueOf;
                                                        c40212J5a.A00 = null;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        builder2.add((Object) c40212J5a);
                                                    }
                                                    i2 = i3;
                                                }
                                            }
                                        }
                                        immutableListBuild4 = builder2.build();
                                    } else {
                                        immutableListBuild4 = null;
                                    }
                                    String strA0t29 = c58462jcA0K7.A0t(485713002);
                                    ImmutableList immutableListA01 = strA0t29 != null ? InstantGameInfoProperties.A01(strA0t29) : null;
                                    HT4 ht4A0J8 = C18N.A0J(c58462jcA0K7, C58462jc.class, -1299111678, -1258860198);
                                    if (ht4A0J8 == null || (strA0v2 = ht4A0J8.A0v(GraphQLStringDefUtil.A00(), "GraphQLInstantGameScoreMomentType", -192739815)) == null) {
                                        c8zk = C8ZK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                        messagingOffersReminderAdminTextProperties = InstantGameInfoProperties.A00(c8zk, immutableListBuild4, immutableListA01, strA0m4, str2, strA0l, strA0t16, String.valueOf(intValue3), strA0t25, strA0t26, strA0n, strA0t13, strA0t14, strA0t15);
                                    } else {
                                        switch (strA0v2.hashCode()) {
                                            case -2105852079:
                                                if (strA0v2.equals("NEW_GAME")) {
                                                    c8zk = C8ZK.NEW_GAME;
                                                    break;
                                                }
                                                break;
                                            case -1203733170:
                                                if (strA0v2.equals("LEADERBOARD_MOVEUP")) {
                                                    c8zk = C8ZK.LEADERBOARD_MOVEUP;
                                                    break;
                                                }
                                                break;
                                            case -805833104:
                                                if (strA0v2.equals("LEADERBOARD_1ST")) {
                                                    c8zk = C8ZK.LEADERBOARD_1ST;
                                                    break;
                                                }
                                                break;
                                            case -575420433:
                                                if (strA0v2.equals("REGULAR_SCORE")) {
                                                    c8zk = C8ZK.REGULAR_SCORE;
                                                    break;
                                                }
                                                break;
                                            case -568485757:
                                                if (strA0v2.equals("PERSONAL_BEST")) {
                                                    c8zk = C8ZK.PERSONAL_BEST;
                                                    break;
                                                }
                                                break;
                                        }
                                        messagingOffersReminderAdminTextProperties = InstantGameInfoProperties.A00(c8zk, immutableListBuild4, immutableListA01, strA0m4, str2, strA0l, strA0t16, String.valueOf(intValue3), strA0t25, strA0t26, strA0n, strA0t13, strA0t14, strA0t15);
                                    }
                                } else if ("GROUP_PAYMENT_REQUEST".equals(strA0v3)) {
                                    messagingOffersReminderAdminTextProperties = null;
                                    String strA0l2 = null;
                                    C45918LmQ c45918LmQ = (C45918LmQ) c58462jcA0K7.A0L(-723594346, C45918LmQ.class, -928754971);
                                    if (c45918LmQ != null) {
                                        String strA0m7 = c45918LmQ.A0m();
                                        String strA0t30 = c58462jcA0K7.A0t(951530617);
                                        C45909LmF c45909LmFAYn = c45918LmQ.AYn();
                                        MJ7 mj7BAP = c45918LmQ.BAP();
                                        String strA0t31 = c45918LmQ.A0t(1708924178);
                                        C58462jc c58462jcA0K8 = C18N.A0K(c45918LmQ, 693933948, 684260477);
                                        ImmutableList immutableListA0c = c45918LmQ.A0c(-19805526, C38102I7r.class, -563803127);
                                        C45908LmE c45908LmEBAQ = c45918LmQ.BAQ();
                                        if (c45908LmEBAQ == null) {
                                            strA0m3 = null;
                                        } else {
                                            strA0m3 = c45908LmEBAQ.A0m();
                                            strA0l2 = c45908LmEBAQ.A0l();
                                        }
                                        messagingOffersReminderAdminTextProperties = GroupPaymentInfoProperties.A02(mj7BAP, c58462jcA0K8, c45909LmFAYn, immutableListA0c, strA0m7, strA0t30, strA0t31, strA0m3, strA0l2, null, c58462jcA0K7.getBooleanValue(-42667926));
                                    }
                                } else if ("P2P_PAYMENT_REQUEST_REMINDER".equals(strA0v3)) {
                                    String strA0t32 = c58462jcA0K7.A0t(1302848135);
                                    Preconditions.checkNotNull(strA0t32);
                                    messagingOffersReminderAdminTextProperties = P2pPaymentRequestReminderProperties.A00(strA0t32);
                                } else if ("MESSENGER_CALL_LOG".equals(strA0v3)) {
                                    String strA0t33 = c58462jcA0K7.A0t(96891546);
                                    Preconditions.checkNotNull(strA0t33);
                                    String strA0t34 = c58462jcA0K7.A0t(-1040590257);
                                    String strA0t35 = c58462jcA0K7.A0t(-1040977540);
                                    String strA0t36 = c58462jcA0K7.A0t(194625486);
                                    String strA0t37 = c58462jcA0K7.A0t(-758906838);
                                    boolean booleanValue5 = c58462jcA0K7.getBooleanValue(112202875);
                                    long jA07 = ECF.A07(c58462jcA0K7, -1793339819);
                                    ImmutableList immutableListA1K2 = c58462jcA0K7.A1K(1712106301, 663384614);
                                    if (immutableListA1K2 == null) {
                                        immutableListBuild3 = null;
                                    } else {
                                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                        C4GG it2 = immutableListA1K2.iterator();
                                        while (it2.hasNext()) {
                                            String strA12 = ECI.A12(it2);
                                            if (strA12 != null) {
                                                builderA0x.add((Object) strA12);
                                            }
                                        }
                                        immutableListBuild3 = builderA0x.build();
                                    }
                                    messagingOffersReminderAdminTextProperties = MessengerCallLogProperties.A00(null, immutableListBuild3, null, strA0t33, strA0t34, strA0t35, strA0t36, strA0t37, jA07, booleanValue5);
                                } else if ("PAGES_MARK_AS_PAID".equals(strA0v3)) {
                                    String strA0t38 = c58462jcA0K7.A0t(-1817359265);
                                    MessengerPagesMarkPaidProperties messengerPagesMarkPaidProperties = new MessengerPagesMarkPaidProperties();
                                    messengerPagesMarkPaidProperties.A00 = strA0t38;
                                    messagingOffersReminderAdminTextProperties = messengerPagesMarkPaidProperties;
                                } else {
                                    if ("MESSENGER_GROWTH_GENERIC_ADMIN_TEXT".equals(strA0v3)) {
                                        String strA0t39 = c58462jcA0K7.A0t(-2035070813);
                                        String strA0q = c58462jcA0K7.A0q();
                                        String strA0j = c58462jcA0K7.A0j();
                                        String strA0t40 = c58462jcA0K7.A0t(-737588058);
                                        String strA0t41 = c58462jcA0K7.A0t(-877823864);
                                        ImmutableList immutableListA0Z2 = c58462jcA0K7.A0Z(1439664008);
                                        String strA0t42 = c58462jcA0K7.A0t(476855145);
                                        String strA0t43 = c58462jcA0K7.A0t(1082060477);
                                        boolean booleanValue6 = c58462jcA0K7.getBooleanValue(588882023);
                                        ImmutableList immutableListA0Z3 = c58462jcA0K7.A0Z(-1996386093);
                                        GrowthGenericAdminMessageProperties growthGenericAdminMessagePropertiesA08 = GenericAdminMessageExtensibleData.A08(strA0t39, strA0q, strA0j, strA0t40, strA0t41);
                                        growthGenericAdminMessagePropertiesA08.A01 = immutableListA0Z2;
                                        growthGenericAdminMessagePropertiesA08.A03 = strA0t42;
                                        growthGenericAdminMessagePropertiesA08.A04 = strA0t43;
                                        growthGenericAdminMessagePropertiesA08.A09 = booleanValue6;
                                        growthGenericAdminMessagePropertiesA08.A00 = immutableListA0Z3;
                                        leadFormsOptOutAdminMessageProperties = growthGenericAdminMessagePropertiesA08;
                                    } else if ("LINK_CTA".equals(strA0v3) || "JOINABLE_GROUP_LINK_MODE_CHANGE".equals(strA0v3)) {
                                        String strA0t44 = c58462jcA0K7.A0t(-1114218166);
                                        if (strA0t44 == null) {
                                            strA0t44 = "";
                                        }
                                        String strA0t45 = c58462jcA0K7.A0t(-815905284);
                                        String strA0t46 = c58462jcA0K7.A0t(1082060480);
                                        String strA0t47 = c58462jcA0K7.A0t(937843612);
                                        String strA0t48 = c58462jcA0K7.A0t(2094270561);
                                        LinkCTAAdminTextProperties linkCTAAdminTextProperties = new LinkCTAAdminTextProperties();
                                        linkCTAAdminTextProperties.A04 = strA0t44;
                                        linkCTAAdminTextProperties.A01 = strA0t45;
                                        linkCTAAdminTextProperties.A02 = strA0t46;
                                        linkCTAAdminTextProperties.A00 = strA0t47;
                                        linkCTAAdminTextProperties.A03 = strA0t48;
                                        messagingOffersReminderAdminTextProperties = linkCTAAdminTextProperties;
                                    } else if ("CONFIRM_FRIEND_REQUEST".equals(strA0v3)) {
                                        String strA0t49 = c58462jcA0K7.A0t(349012232);
                                        String strA0t50 = c58462jcA0K7.A0t(-882046554);
                                        String strA0v5 = c58462jcA0K7.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerGrowthNewFriendBumpSubtype", -1126159319);
                                        String strA0t51 = c58462jcA0K7.A0t(-1375382812);
                                        String strA0t52 = c58462jcA0K7.A0t(-287463173);
                                        String strA0t53 = c58462jcA0K7.A0t(1564905478);
                                        String strA0t54 = c58462jcA0K7.A0t(1749167955);
                                        String strA0t55 = c58462jcA0K7.A0t(774019000);
                                        String strA0t56 = c58462jcA0K7.A0t(-1775687270);
                                        String strA0t57 = c58462jcA0K7.A0t(1422321046);
                                        ConfirmFriendRequestInfoProperties confirmFriendRequestInfoProperties = new ConfirmFriendRequestInfoProperties();
                                        confirmFriendRequestInfoProperties.A00 = strA0t49;
                                        confirmFriendRequestInfoProperties.A01 = strA0t50;
                                        confirmFriendRequestInfoProperties.A02 = strA0v5;
                                        confirmFriendRequestInfoProperties.A09 = strA0t54;
                                        confirmFriendRequestInfoProperties.A06 = strA0t51;
                                        confirmFriendRequestInfoProperties.A07 = strA0t52;
                                        confirmFriendRequestInfoProperties.A08 = strA0t53;
                                        confirmFriendRequestInfoProperties.A05 = strA0t55;
                                        confirmFriendRequestInfoProperties.A04 = strA0t56;
                                        confirmFriendRequestInfoProperties.A03 = strA0t57;
                                        leadFormsOptOutAdminMessageProperties = confirmFriendRequestInfoProperties;
                                    } else if ("NEO_APPROVED_CONNECTION_ADDED".equals(strA0v3)) {
                                        boolean booleanValue7 = c58462jcA0K7.getBooleanValue(401886448);
                                        ParentApprovedUserAddedAdminTextProperties parentApprovedUserAddedAdminTextProperties = new ParentApprovedUserAddedAdminTextProperties();
                                        parentApprovedUserAddedAdminTextProperties.A00 = booleanValue7;
                                        messagingOffersReminderAdminTextProperties = parentApprovedUserAddedAdminTextProperties;
                                    } else if ("PAGES_MARK_AS_PAID_NEW".equals(strA0v3)) {
                                        String strA0t58 = c58462jcA0K7.A0t(-815905284);
                                        Preconditions.checkNotNull(strA0t58);
                                        String strA0t59 = c58462jcA0K7.A0t(-1817359265);
                                        String strA0t60 = c58462jcA0K7.A0t(-2100541260);
                                        MessengerNewPagesMarkAsPaidProperties messengerNewPagesMarkAsPaidProperties = new MessengerNewPagesMarkAsPaidProperties();
                                        messengerNewPagesMarkAsPaidProperties.A01 = strA0t59;
                                        messengerNewPagesMarkAsPaidProperties.A02 = strA0t60;
                                        messengerNewPagesMarkAsPaidProperties.A00 = strA0t58;
                                        messagingOffersReminderAdminTextProperties = messengerNewPagesMarkAsPaidProperties;
                                    } else if ("MENTORSHIP_PROGRAM_LEAVE_PROMPT".equals(strA0v3)) {
                                        String strValueOf2 = String.valueOf(c58462jcA0K7.getIntValue(836187320));
                                        int intValue4 = c58462jcA0K7.getIntValue(1631352649);
                                        MentorshipProgramLeavePromptProperties mentorshipProgramLeavePromptProperties = new MentorshipProgramLeavePromptProperties();
                                        mentorshipProgramLeavePromptProperties.A01 = strValueOf2;
                                        mentorshipProgramLeavePromptProperties.A00 = intValue4;
                                        messagingOffersReminderAdminTextProperties = mentorshipProgramLeavePromptProperties;
                                    } else if ("PAGE_THREAD_ACTION_SYSTEM_ADD_DETAILS".equals(strA0v3)) {
                                        String strA0t61 = c58462jcA0K7.A0t(1590588743);
                                        String strA0t62 = c58462jcA0K7.A0t(797184616);
                                        MessengerPageThreadActionSystemAddDetailsProperty messengerPageThreadActionSystemAddDetailsProperty = new MessengerPageThreadActionSystemAddDetailsProperty();
                                        messengerPageThreadActionSystemAddDetailsProperty.A01 = strA0t61;
                                        messengerPageThreadActionSystemAddDetailsProperty.A00 = strA0t62;
                                        messagingOffersReminderAdminTextProperties = messengerPageThreadActionSystemAddDetailsProperty;
                                    } else if ("PAYMENTS_CARE_B2C_MESSENGER_ESCALATION_XMAT".equals(strA0v3)) {
                                        messagingOffersReminderAdminTextProperties = new PaymentsSupportCaseProperties(AbstractC22355AkG.A0n(c58462jcA0K7, -109284052), c58462jcA0K7.A0t(1234304940), c58462jcA0K7.A0t(1936112086), c58462jcA0K7.A0k(), c58462jcA0K7.A0t(-1624294830));
                                    } else if ("MESSENGER_P2B_PRIVACY_DISCLOSURE".equals(strA0v3)) {
                                        String strA0t63 = c58462jcA0K7.A0t(-815905284);
                                        P2BPrivacyDisclosureAdminTextProperties p2BPrivacyDisclosureAdminTextProperties = new P2BPrivacyDisclosureAdminTextProperties();
                                        p2BPrivacyDisclosureAdminTextProperties.A00 = strA0t63;
                                        leadFormsOptOutAdminMessageProperties = p2BPrivacyDisclosureAdminTextProperties;
                                    } else if ("MESSENGER_FAQ_RESPONSE_RESOLUTION_SIGNAL_COLLECTION_XMAT".equals(strA0v3)) {
                                        String strA0t64 = c58462jcA0K7.A0t(-815905284);
                                        MessengerFAQResponseResolutionSignalCollectionXMATProperties messengerFAQResponseResolutionSignalCollectionXMATProperties = new MessengerFAQResponseResolutionSignalCollectionXMATProperties();
                                        messengerFAQResponseResolutionSignalCollectionXMATProperties.A00 = strA0t64;
                                        leadFormsOptOutAdminMessageProperties = messengerFAQResponseResolutionSignalCollectionXMATProperties;
                                    } else if ("SERVICE_BOOKING_LEGAL_DISCLAIMER_ADMIN_TEXT".equals(strA0v3)) {
                                        String strA0t65 = c58462jcA0K7.A0t(-815905284);
                                        ServiceBookingLegalDisclaimerXMATProperties serviceBookingLegalDisclaimerXMATProperties = new ServiceBookingLegalDisclaimerXMATProperties();
                                        serviceBookingLegalDisclaimerXMATProperties.A00 = strA0t65;
                                        leadFormsOptOutAdminMessageProperties = serviceBookingLegalDisclaimerXMATProperties;
                                    } else if ("GENAI_UGC_AI_PROFILE".equals(strA0v3)) {
                                        String strA0t66 = c58462jcA0K7.A0t(-815905284);
                                        String strA0t67 = c58462jcA0K7.A0t(-815576439);
                                        UGCAIProfileXMATProperties uGCAIProfileXMATProperties = new UGCAIProfileXMATProperties();
                                        uGCAIProfileXMATProperties.A00 = strA0t66;
                                        uGCAIProfileXMATProperties.A01 = strA0t67;
                                        leadFormsOptOutAdminMessageProperties = uGCAIProfileXMATProperties;
                                    } else if ("BMC_SELLER_REVIEW_POST_SUBMISSION_TEXT".equals(strA0v3)) {
                                        messagingOffersReminderAdminTextProperties = new P2BSellerReviewPostSubmissionAdminTextProperties(c58462jcA0K7.A0t(1234304940), c58462jcA0K7.A0t(-815905284));
                                    } else if ("MESSAGING_OFFERS_REMINDER".equals(strA0v3)) {
                                        messagingOffersReminderAdminTextProperties = new MessagingOffersReminderAdminTextProperties(c58462jcA0K7.A0t(-768546338), c58462jcA0K7.A0t(-815905284));
                                    } else if ("MESSENGER_LEAD_FORM_RECEIVED".equals(strA0v3)) {
                                        String strA0t68 = c58462jcA0K7.A0t(-815905284);
                                        LeadFormsOptOutAdminMessageProperties leadFormsOptOutAdminMessageProperties2 = new LeadFormsOptOutAdminMessageProperties();
                                        leadFormsOptOutAdminMessageProperties2.A00 = strA0t68;
                                        leadFormsOptOutAdminMessageProperties = leadFormsOptOutAdminMessageProperties2;
                                    } else {
                                        messagingOffersReminderAdminTextProperties = null;
                                    }
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    messagingOffersReminderAdminTextProperties = leadFormsOptOutAdminMessageProperties;
                                }
                                if (messagingOffersReminderAdminTextProperties != null) {
                                }
                            } else {
                                messagingOffersReminderAdminTextProperties = null;
                                HT4 ht4A0J9 = C18N.A0J(c58462jcA0K7, C58462jc.class, -1165870106, -1645158625);
                                if (ht4A0J9 != null) {
                                    String strA0m8 = ht4A0J9.A0m();
                                    String strA0k = ht4A0J9.A0k();
                                    int intValue5 = c58462jcA0K7.getIntValue(1757499589);
                                    boolean zA1W = C18O.A1W(ht4A0J9.A0h(FMM.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -158027138), FMM.CLOSED);
                                    boolean booleanValue8 = ht4A0J9.getBooleanValue(-768777496);
                                    boolean z4 = ht4A0J9.A0h(FMN.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -143609926) == FMN.MOST_LIKELY_TO;
                                    HT4 ht4A0J10 = C18N.A0J(ht4A0J9, C58462jc.class, -1249474914, -1535312116);
                                    ImmutableList.Builder builder3 = ImmutableList.builder();
                                    if (ht4A0J10 != null && (immutableListA0a = ht4A0J10.A0a(-339526507, C58462jc.class)) != null) {
                                        C4GG it3 = immutableListA0a.iterator();
                                        while (it3.hasNext()) {
                                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it3);
                                            HT4 ht4A0J11 = C18N.A0J(ht4A0V2, C58462jc.class, 1854819208, -2007986361);
                                            if (ht4A0J11 != null) {
                                                String strA0k2 = ht4A0J11.A0k();
                                                if (!Platform.stringIsNullOrEmpty(strA0k2)) {
                                                    HT4 ht4A0J12 = C18N.A0J(ht4A0V2, C58462jc.class, 280750150, -744528771);
                                                    int iA01 = ht4A0J12 != null ? AbstractC22354AkF.A01(ht4A0J12) : 0;
                                                    HT4 ht4A0J13 = C18N.A0J(ht4A0V2, C58462jc.class, 987100247, 2007302907);
                                                    if (ht4A0J13 == null) {
                                                        strA0m5 = null;
                                                        strA0t17 = null;
                                                    } else {
                                                        strA0m5 = ht4A0J13.A0m();
                                                        strA0t17 = ht4A0J13.A0t(1565793390);
                                                    }
                                                    String strA0m9 = ht4A0V2.A0m();
                                                    ImmutableList.Builder builder4 = ImmutableList.builder();
                                                    if (ht4A0J12 != null && (immutableListA0a2 = ht4A0J12.A0a(-689344659, C58462jc.class)) != null) {
                                                        C4GG it4 = immutableListA0a2.iterator();
                                                        while (it4.hasNext()) {
                                                            String strA122 = ECI.A12(it4);
                                                            if (strA122 != null) {
                                                                builder4.add((Object) strA122);
                                                            }
                                                        }
                                                    }
                                                    ImmutableList immutableListBuild5 = builder4.build();
                                                    if (immutableListBuild5 == null) {
                                                        c200559f1 = null;
                                                    } else {
                                                        c200559f1 = new C200559f1();
                                                        c200559f1.A04 = strA0m9;
                                                        c200559f1.A05 = strA0k2;
                                                        c200559f1.A03 = strA0t17;
                                                        c200559f1.A02 = strA0m5;
                                                        c200559f1.A00 = iA01;
                                                        c200559f1.A01 = immutableListBuild5;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    }
                                                    builder3.add((Object) c200559f1);
                                                }
                                            }
                                        }
                                    }
                                    ImmutableList immutableListBuild6 = builder3.build();
                                    if (Platform.stringIsNullOrEmpty(strA0m8)) {
                                        messagingOffersReminderAdminTextProperties = null;
                                        if (messagingOffersReminderAdminTextProperties != null && "GROUP_POLL".equals(messagingOffersReminderAdminTextProperties.A09())) {
                                            ft2 = (FT2) C1C7.A03(this.A00, fbUserSession, 100828);
                                            String str3 = ((GroupPollingInfoProperties) messagingOffersReminderAdminTextProperties).A02;
                                            synchronized (ft2) {
                                                ft2.A00.remove(str3);
                                            }
                                        }
                                    } else {
                                        GroupPollingInfoProperties groupPollingInfoProperties = new GroupPollingInfoProperties();
                                        groupPollingInfoProperties.A02 = strA0m8;
                                        groupPollingInfoProperties.A03 = strA0k;
                                        groupPollingInfoProperties.A00 = intValue5;
                                        groupPollingInfoProperties.A06 = booleanValue8;
                                        groupPollingInfoProperties.A05 = z4;
                                        groupPollingInfoProperties.A04 = zA1W;
                                        groupPollingInfoProperties.A01 = immutableListBuild6;
                                        leadFormsOptOutAdminMessageProperties = groupPollingInfoProperties;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        messagingOffersReminderAdminTextProperties = leadFormsOptOutAdminMessageProperties;
                                        if (messagingOffersReminderAdminTextProperties != null) {
                                            ft2 = (FT2) C1C7.A03(this.A00, fbUserSession, 100828);
                                            String str32 = ((GroupPollingInfoProperties) messagingOffersReminderAdminTextProperties).A02;
                                            synchronized (ft2) {
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            int iOrdinal3 = enumC56797SWf.ordinal();
                            if (iOrdinal3 == 1) {
                                num5 = C0RG.A00;
                            } else if (iOrdinal3 == 2) {
                                num5 = C0RG.A01;
                            }
                            enumC32482FMa = (EnumC32482FMa) c58462jcA0K7.A0h(EnumC32482FMa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 151216153);
                            if (enumC32482FMa != null) {
                            }
                            strA0t12 = c58462jcA0K7.A0t(-195606392);
                            if ("GROUP_POLL".equals(strA0v3)) {
                            }
                        }
                    }
                } else if (immutableListA0d == null) {
                    z3 = false;
                    adProperties = new GenericAdminMessageInfo.AdProperties(strA0t19, strA0t20, strA0t21, strA0t22, strA0t23, strA0t24, z3);
                    strA0t4 = c58462jcA0K7.A0t(1001169767);
                    intValue = c58462jcA0K7.getIntValue(109264530);
                    booleanValue4 = c58462jcA0K7.getBooleanValue(-1112027799);
                    booleanValue3 = c58462jcA0K7.getBooleanValue(-305485383);
                    strA0t10 = c58462jcA0K7.A0t(-422827621);
                    fmr = (FMR) c58462jcA0K7.A0h(FMR.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 23538991);
                    if (fmr != null) {
                    }
                    strA0t11 = c58462jcA0K7.A0t(-815905284);
                    enumC56797SWf = (EnumC56797SWf) c58462jcA0K7.A0h(EnumC56797SWf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1267570539);
                    if (enumC56797SWf == null) {
                    }
                }
                z3 = true;
                if (!immutableListA0d.contains("OFFSITE_AD")) {
                }
                adProperties = new GenericAdminMessageInfo.AdProperties(strA0t19, strA0t20, strA0t21, strA0t22, strA0t23, strA0t24, z3);
                strA0t4 = c58462jcA0K7.A0t(1001169767);
                intValue = c58462jcA0K7.getIntValue(109264530);
                booleanValue4 = c58462jcA0K7.getBooleanValue(-1112027799);
                booleanValue3 = c58462jcA0K7.getBooleanValue(-305485383);
                strA0t10 = c58462jcA0K7.A0t(-422827621);
                fmr = (FMR) c58462jcA0K7.A0h(FMR.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 23538991);
                if (fmr != null) {
                }
                strA0t11 = c58462jcA0K7.A0t(-815905284);
                enumC56797SWf = (EnumC56797SWf) c58462jcA0K7.A0h(EnumC56797SWf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1267570539);
                if (enumC56797SWf == null) {
                }
            } else {
                strA0t3 = null;
                adProperties = null;
                strA02 = null;
                strA0t4 = null;
                strA0t5 = null;
                strA0t6 = null;
                strA0t7 = null;
                strA0t8 = null;
                strA0t9 = null;
                messagingOffersReminderAdminTextProperties = null;
                strA0t10 = null;
                strA0t11 = null;
                strA0t12 = null;
                num5 = num7;
                booleanValue = false;
                booleanValue2 = true;
                intValue = 0;
                intValue2 = 0;
                booleanValue3 = false;
                booleanValue4 = false;
            }
            ImmutableBiMap immutableBiMap = GenericAdminMessageInfo.A0P;
            c5qf.A0D = AbstractC33152Fkp.A00(messagingOffersReminderAdminTextProperties, adProperties, null, num5, num7, num6, strA0v3, strA0t11, strA0t12, strA0t4, strA02, strA0t6, strA0t8, strA0t9, strA0t7, strA0t5, strA0t10, intValue, intValue2, AbstractC29281Ij.A09(strA0t3) ? 0 : (int) Long.parseLong(strA0t3, 16), booleanValue4, false, booleanValue, booleanValue3, booleanValue2);
        } else {
            C58462jc c58462jcA0K9 = C18N.A0K(c58462jc, 954925063, 449152247);
            if (c58462jcA0K9 != null) {
                String strA0k3 = c58462jcA0K9.A0k();
                if (strA0k3 != null) {
                    C5QF.A00(c5qf, strA0k3);
                }
                ImmutableList immutableListA1K3 = c58462jcA0K9.A1K(-938283306, 406449758);
                if (immutableListA1K3 == null) {
                    immutableListBuild = null;
                } else {
                    ImmutableList.Builder builder5 = ImmutableList.builder();
                    C4GG it5 = immutableListA1K3.iterator();
                    while (it5.hasNext()) {
                        HT4 ht4A0V3 = AbstractC93734aB.A0V(it5);
                        HT4 ht4A0J14 = C18N.A0J(ht4A0V3, C58462jc.class, -1298275357, -886490656);
                        Enum enumA0h = ht4A0V3.A0h(FLt.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -519911286);
                        if (ht4A0J14 != null) {
                            HT4 ht4A0J15 = C18N.A0J(ht4A0J14, C58462jc.class, -1184643414, -723306228);
                            if (ht4A0J15 == null || (strA0m2 = ht4A0J15.A0t(1930607596)) == null) {
                                strA0m2 = ht4A0J14.A0m();
                                if (strA0m2 != null) {
                                    num4 = C0RG.A01;
                                }
                            } else {
                                num4 = C0RG.A0C;
                            }
                            profileRange = new ProfileRange(num4, strA0m2, ECG.A02(ht4A0V3), ECG.A01(ht4A0V3));
                            builder5.add((Object) profileRange);
                        } else if (enumA0h != null) {
                            String string = enumA0h.toString();
                            Integer num8 = C0RG.A0Y;
                            if (string.equals(AbstractC133786Qd.A01(num8))) {
                                profileRange = new ProfileRange(num8, ConstantsKt.CAMERA_ID_FRONT, ECG.A02(ht4A0V3), ECG.A01(ht4A0V3));
                                builder5.add((Object) profileRange);
                            }
                        }
                    }
                    immutableListBuild = builder5.build();
                }
                c5qf.A16 = immutableListBuild;
                ImmutableList immutableListA0c2 = c58462jcA0K9.A0c(-1510456032, C58462jc.class, -847147739);
                if (immutableListA0c2 == null) {
                    immutableListBuild2 = ImmutableList.m410of();
                } else {
                    ImmutableList.Builder builder6 = ImmutableList.builder();
                    C4GG c4ggA0e = C18N.A0e(immutableListA0c2);
                    while (c4ggA0e.hasNext()) {
                        HT4 ht4A0V4 = AbstractC93734aB.A0V(c4ggA0e);
                        if (ht4A0V4.A0g(FMP.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) == FMP.MAGIC_WORD) {
                            builder6.add((Object) new MagicWordRange(null, ECG.A01(ht4A0V4), ECG.A02(ht4A0V4), false));
                        }
                    }
                    immutableListBuild2 = builder6.build();
                }
                C24750yX.A0C(immutableListBuild2);
                c5qf.A13 = immutableListBuild2;
                HT4 ht4A0J16 = C18N.A0J(c58462jc, C58462jc.class, -1246014170, 1037301083);
                if (ht4A0J16 == null) {
                    pinnedMessageMetadata = null;
                } else {
                    long doubleValue = (long) ht4A0J16.getDoubleValue(-1079771530);
                    FMG fmg = (FMG) ht4A0J16.A0h(FMG.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1614254140);
                    if (fmg == null) {
                        pinnedMessageLocation = PinnedMessageLocation.A05;
                        pinnedMessageMetadata = new PinnedMessageMetadata(pinnedMessageLocation, doubleValue);
                    } else {
                        int iOrdinal4 = fmg.ordinal();
                        if (iOrdinal4 == 1) {
                            pinnedMessageLocation = PinnedMessageLocation.A03;
                        } else if (iOrdinal4 == 2) {
                            pinnedMessageLocation = PinnedMessageLocation.A04;
                        }
                        pinnedMessageMetadata = new PinnedMessageMetadata(pinnedMessageLocation, doubleValue);
                    }
                }
                c5qf.A0Z = pinnedMessageMetadata;
                if ((c2a9A06 == C2A9.A0N && AbstractC29281Ij.A0A(strA0k3)) || c58462jc.A0h(FMS.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -332180825) == FMS.BUMP) {
                    ECH.A1O(c5qf, ECG.A0y(c58462jc));
                }
            } else {
                String strA0y = ECG.A0y(c58462jc);
                if (strA0y == null) {
                    this.A02.A02(AbstractC10760Rg.A0Z("Trying to convert a message without a snippet, of type ", c58462jc.getTypeName()));
                }
                C5QF.A00(c5qf, strA0y);
            }
        }
        ContentAppAttribution contentAppAttribution = null;
        if ("VoiceCallMessage".equals(c58462jc.getTypeName())) {
            long j3 = threadKey.A02;
            c5qf.A02(A5J.A01(null, null, null, AbstractC22355AkG.A0n(c58462jc, -2058254867), false, C18N.A0l(c58462jc.getIntValue(-1942436650)), Long.valueOf(c58462jc.getTimeValue(796559392)), ECG.A0y(c58462jc), (c58462jcA0K6 == null || (c58462jcA0K5 = C18N.A0K(c58462jcA0K6, 266399994, -1892209117)) == null) ? null : c58462jcA0K5.A0m(), j3 > 0 ? String.valueOf(j3) : null, c58462jc.A0t(548631196)));
            c2a9A06 = C2A9.A07;
        } else if ("VideoCallMessage".equals(c58462jc.getTypeName())) {
            long j4 = threadKey.A02;
            String strValueOf3 = j4 > 0 ? String.valueOf(j4) : null;
            String strA0m10 = (c58462jcA0K6 == null || (c58462jcA0K2 = C18N.A0K(c58462jcA0K6, 266399994, -1892209117)) == null) ? null : c58462jcA0K2.A0m();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            HT4 ht4A0J17 = C18N.A0J(c58462jc, C58462jc.class, -1969789738, 223042119);
            if (ht4A0J17 != null && AbstractC22354AkF.A01(ht4A0J17) > 0) {
                C4GG c4ggA0e2 = C18N.A0e(ht4A0J17.A0b(-1627445965, C58462jc.class));
                while (c4ggA0e2.hasNext()) {
                    arrayListA0t.add(AbstractC93734aB.A0V(c4ggA0e2).A0T(C58462jc.class, -402102372));
                }
            }
            c5qf.A02(A5J.A01(A5J.A02(AbstractC12100Xa.A0j(arrayListA0t)), null, null, AbstractC22355AkG.A0n(c58462jc, 2133719108), AnonymousClass001.A0K(), C18N.A0l(c58462jc.getIntValue(-2045429971)), Long.valueOf(c58462jc.getTimeValue(693566071)), ECG.A0y(c58462jc), strA0m10, strValueOf3, c58462jc.A0t(548631196)));
            c2a9A06 = C2A9.A07;
        } else if (c2a9A06 == C2A9.A04) {
            HT4 ht4A0J18 = C18N.A0J(c58462jc, C58462jc.class, 210078489, 1444896165);
            if (!"SHARED_ITEM_XMA".equals(c58462jc.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(57), 1616102560)) || ht4A0J18 == null || ht4A0J18.A0L(-2041474690, I8U.class, -1682063580) == null) {
                GenericAdminMessageInfo genericAdminMessageInfo = AbstractC93734aB.A0g(c5qf).A0D;
                if (genericAdminMessageInfo != null && "MESSENGER_CALL_LOG".equals(genericAdminMessageInfo.A09)) {
                    String strA0y2 = ECG.A0y(c58462jc);
                    long j5 = Long.parseLong(c58462jc.A0t(-679371726));
                    GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                    if (genericAdminMessageExtensibleData == null) {
                        genericAdminMessageExtensibleData = null;
                    }
                    Preconditions.checkNotNull(genericAdminMessageExtensibleData);
                    MessengerCallLogProperties messengerCallLogProperties = (MessengerCallLogProperties) genericAdminMessageExtensibleData;
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    HT4 ht4A0J19 = C18N.A0J(c58462jc, C58462jc.class, 210078489, 1444896165);
                    if (ht4A0J19 != null && (c58462jcA0K = C18N.A0K(ht4A0J19, -1969789738, 312913507)) != null && AbstractC22354AkF.A01(c58462jcA0K) > 0) {
                        C4GG it6 = c58462jcA0K.A1K(96356950, 1656002315).iterator();
                        while (it6.hasNext()) {
                            arrayListA0t2.add(AbstractC93734aB.A0V(it6).A0T(C58462jc.class, -402102372));
                        }
                    }
                    String str4 = messengerCallLogProperties.A07;
                    if (AbstractC29281Ij.A0B(str4, "one_on_one_call_ended") || AbstractC29281Ij.A0B(str4, "missed_call")) {
                        if (ht4A0J19 != null) {
                            this.A06.get();
                            ImmutableMap.Builder builderA15 = ECF.A15();
                            if (C24750yX.areEqual(ht4A0J19.A0t(96891546), "one_on_one_call_ended")) {
                                C4GG c4ggA0l = ECI.A0l(ht4A0J19, C58462jc.class, 1459506111, -160995159);
                                while (c4ggA0l.hasNext()) {
                                    HT4 ht4A0V5 = AbstractC93734aB.A0V(c4ggA0l);
                                    HT4 ht43 = (HT4) ht4A0V5.A0V(C58462jc.class, -513356611);
                                    String strA0m11 = ht43 != null ? ht43.A0m() : null;
                                    HT4 ht4A0J20 = C18N.A0J(ht4A0V5, C58462jc.class, 96801, 881850291);
                                    String strA0m12 = ht4A0J20 != null ? ht4A0J20.A0m() : null;
                                    if (strA0m11 != null && strA0m12 != null) {
                                        builderA15.put(strA0m11, strA0m12);
                                    }
                                }
                            }
                            immutableMapA0R = AbstractC93744aC.A0R(builderA15);
                        } else {
                            immutableMapA0R = null;
                        }
                        c5qf.A02(A5J.A00(fbUserSession, messengerCallLogProperties, immutableMapA0R, strA0y2, arrayListA0t2, j5));
                        C5QF.A00(c5qf, null);
                        c2a9A06 = C2A9.A07;
                    } else {
                        c5qf.A02(AbstractC202899js.A00(messengerCallLogProperties, strA0y2, arrayListA0t2, j5));
                        C5QF.A00(c5qf, null);
                        c2a9A06 = C2A9.A0B;
                    }
                }
            } else {
                TreeJNI treeJNIA0L = ht4A0J18.A0L(-2041474690, I8U.class, -1682063580);
                if (treeJNIA0L != null && (treeJNIA0L instanceof Tree) && treeJNIA0L.isValidGraphServicesJNIModel() && (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(AbstractC56223RyW.A00(83), C64Z.class, -1682063580, treeJNIA0L)) != null) {
                    C64Z c64zA00 = C6GM.A00();
                    C64Z c64zA002 = C118265hN.A00();
                    C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder(AbstractC93724aA.A00(917), C64Z.class, -1874146071);
                    c64z.setString("layout_type", "ADMIN");
                    c64zA002.setTree("xma_layout_info", c64z.getResult(C58462jc.class, -1874146071));
                    c64zA002.A05(ImmutableList.m411of((Object) C6GL.A0g), "style_list");
                    TreeBuilderJNI treeBuilderJNIA0T = ECF.A0T(C58482jf.A00(), C64Z.class, "MessengerNativeTemplatesAttachmentStyleInfo", 347867967);
                    treeBuilderJNIA0T.setTree(AbstractC56223RyW.A00(180), treeBuilderJNI.getResult(I8U.class, -1682063580));
                    c64zA002.setTreeList("style_infos", (Iterable) ImmutableList.m411of((Object) treeBuilderJNIA0T.getResult(C58462jc.class, 347867967)));
                    c64zA00.setTree("story_attachment", (Tree) c64zA002.A03());
                    C6GM c6gmA04 = c64zA00.A04();
                    if (c6gmA04 != null) {
                        c5qf.A02(c6gmA04);
                        c2a9A06 = C2A9.A0N;
                    }
                }
            }
        }
        if (c2a9A06 == C2A9.A0V) {
            c2a9A06 = c58462jc.getBooleanValue(824288720) ? C2A9.A0N : C2A9.A04;
        }
        c5qf.A05(c2a9A06);
        c5qf.A0V = threadKey;
        String strA0z2 = ECG.A0z(c58462jc);
        c5qf.A0D(strA0z2);
        c5qf.A05 = Long.parseLong(c58462jc.A0t(-679371726));
        c5qf.A1q = c58462jc.A0t(2078038526);
        HT4 ht4A0J21 = C18N.A0J(c58462jc, C58462jc.class, -1948670698, -1376946334);
        c5qf.A1v = ht4A0J21 == null ? null : ht4A0J21.A0t(1004379987);
        c5qf.A1V = C18N.A0l(c58462jc.getIntValue(115180));
        c5qf.A0J(AbstractC33398Foy.A00(c58462jc.A0Z(-1650402044)));
        c5qf.A2G = c58462jc.getBooleanValue(1898781796);
        try {
            j = Long.parseLong(c58462jc.A0t(-153828060));
        } catch (NumberFormatException e) {
            AbstractC19000nL.A04("GQLMessagesConverter", "Failed to parse unsent timestamp", e);
            j = 0;
        }
        c5qf.A06 = j;
        c5qf.A21 = c58462jc.A0t(-1747647040);
        String strA0v6 = c58462jc.A0v(GraphQLStringDefUtil.A00(), "GraphQLMNCommerceMessageType", -364417194);
        if (strA0v6 == null || strA0v6.equals("UNSET_OR_UNRECOGNIZED_ENUM_VALUE")) {
            strA0v6 = null;
        }
        c5qf.A1Z = strA0v6;
        String strA0v7 = c58462jc.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerAdsPartialAutomatedComposerType", 1398857486);
        if (strA0v7 != null) {
            mapA0w.put("composer_input_type", strA0v7);
        }
        HT4 ht4A0J22 = C18N.A0J(c58462jc, C58462jc.class, 80770055, -1463217894);
        if (ht4A0J22 != null) {
            String strA0z3 = ECG.A0z(ht4A0J22);
            if (!Platform.stringIsNullOrEmpty(strA0z3)) {
                c5qf.A1k = strA0z3;
            }
            String strA0y3 = ECG.A0y(ht4A0J22);
            if (!Platform.stringIsNullOrEmpty(strA0y3)) {
                mapA0w.put("montage_reply_snippet", strA0y3);
            }
            String strA0v8 = ht4A0J22.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerMontageReplyAction", -26989269);
            if (strA0v8 != null && strA0v8.equals("MESSAGE_REACTION")) {
                c5qf.A1M = C0RG.A00;
            }
            String strA0v9 = ht4A0J22.A0v(GraphQLStringDefUtil.A00(), "GraphQLUnifiedStoryMediaType", -1370860758);
            if (strA0v9 != null) {
                if (strA0v9.equals("PHOTO")) {
                    num3 = C0RG.A00;
                } else if (strA0v9.equals("VIDEO")) {
                    num3 = C0RG.A01;
                }
                c5qf.A1N = num3;
            }
            String strA102 = ECG.A10(ht4A0J22, "GraphQLUnifiedStoryMediaType", -1997813697);
            if (strA102 != null) {
                if (strA102.equals("PHOTO")) {
                    num2 = C0RG.A00;
                } else if (strA102.equals("VIDEO")) {
                    num2 = C0RG.A01;
                }
                c5qf.A1O = num2;
            }
            c5qf.A1l = ht4A0J22.A0t(1494322069);
            Pi1 pi1 = (Pi1) ht4A0J22.A0h(Pi1.A01, 1494523972);
            if (pi1 != null) {
                int iOrdinal5 = pi1.ordinal();
                if (iOrdinal5 == 41) {
                    num = C0RG.A00;
                } else if (iOrdinal5 == 16) {
                    num = C0RG.A01;
                } else if (iOrdinal5 == 11) {
                    num = C0RG.A0C;
                } else if (iOrdinal5 == 18) {
                    num = C0RG.A0N;
                } else if (iOrdinal5 == 5) {
                    num = C0RG.A0Y;
                }
                c5qf.A1P = num;
            }
            HT4 ht4A0J23 = C18N.A0J(ht4A0J22, C58462jc.class, -318184504, 533789581);
            if (ht4A0J23 != null) {
                HT4 ht4A0J24 = C18N.A0J(ht4A0J23, C58462jc.class, 1330532588, -172186789);
                if (ht4A0J24 != null) {
                    String strA0n2 = ht4A0J24.A0n();
                    if (!AbstractC29281Ij.A0A(strA0n2)) {
                        mapA0w.put("montage_reply_preview_thumbnail_uri", strA0n2);
                    }
                }
                String strA0t69 = ht4A0J23.A0t(1717754021);
                if (!AbstractC29281Ij.A0A(strA0t69)) {
                    mapA0w.put(AbstractC93724aA.A00(183), strA0t69);
                }
                String strA0t70 = ht4A0J23.A0t(196104825);
                if (!AbstractC29281Ij.A0A(strA0t70)) {
                    mapA0w.put("montage_reply_preview_expiration_time", strA0t70);
                }
            }
        }
        HT4 ht4A0J25 = C18N.A0J(c58462jc, C58462jc.class, -546817756, -826209542);
        if (ht4A0J25 != null) {
            String strA0t71 = ht4A0J25.A0t(2106557280);
            String strA0v10 = ht4A0J25.A0v(GraphQLStringDefUtil.A00(), "GraphQLMontageStatusReplyAction", -26989269);
            if (strA0v10 == null) {
                strA0v10 = null;
            }
            String strA0y4 = ECG.A0y(ht4A0J25);
            C2L6 c2l6A0v = AbstractC93734aB.A0v();
            if (!Platform.stringIsNullOrEmpty(strA0t71)) {
                c2l6A0v.A0r(AbstractC93724aA.A00(1397), strA0t71);
            }
            if (!Platform.stringIsNullOrEmpty(strA0v10)) {
                c2l6A0v.A0r("reply_action", strA0v10);
            }
            if (!Platform.stringIsNullOrEmpty(strA0y4)) {
                c2l6A0v.A0r("snippet", strA0y4);
            }
            String string2 = c2l6A0v.toString();
            if (!Platform.stringIsNullOrEmpty(string2)) {
                mapA0w.put("montage_status_reply", string2);
            }
        }
        HT4 ht4A0J26 = C18N.A0J(c58462jc, C58462jc.class, 1020568411, -764123952);
        if (ht4A0J26 != null) {
            C2L6 c2l6A0v2 = AbstractC93734aB.A0v();
            String strA0y5 = ECG.A0y(ht4A0J26);
            if (!TextUtils.isEmpty(strA0y5)) {
                c2l6A0v2.A0r("status_context", strA0y5);
            }
            HT4 ht4A0J27 = C18N.A0J(ht4A0J26, C58462jc.class, -1678405053, -1459026482);
            if (ht4A0J27 != null) {
                String strA0t72 = ht4A0J27.A0t(96632902);
                String strA0j2 = ht4A0J27.A0j();
                if (!TextUtils.isEmpty(strA0t72)) {
                    c2l6A0v2.A0r("emoji", strA0t72);
                }
                if (!TextUtils.isEmpty(strA0j2)) {
                    c2l6A0v2.A0r("description", strA0j2);
                }
            }
            String string3 = c2l6A0v2.toString();
            if (!TextUtils.isEmpty(string3)) {
                mapA0w.put(AbstractC165597oP.A00(202), string3);
            }
        }
        String strA0t73 = c58462jc.A0t(-50770792);
        if (!Platform.stringIsNullOrEmpty(strA0t73)) {
            c5qf.A1J = ECG.A0n(strA0t73);
        }
        Enum enumA0h2 = c58462jc.A0h(FMQ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 140165555);
        if (enumA0h2 != null) {
            z2 = enumA0h2 == FMQ.TAKEN_DOWN;
        }
        c5qf.A1F = Boolean.valueOf(z2);
        HT4 ht4A0J28 = C18N.A0J(c58462jc, C58462jc.class, 737239151, -465276260);
        if (ht4A0J28 != null) {
            String strA0t74 = ht4A0J28.A0t(-1592003466);
            String strA0t75 = ht4A0J28.A0t(918889937);
            if (!Platform.stringIsNullOrEmpty(strA0t74) && !Platform.stringIsNullOrEmpty(strA0t75)) {
                c5qf.A1y = strA0t75;
                ECH.A1O(c5qf, strA0t74);
            }
        }
        ImmutableList immutableListA0c3 = c58462jc.A0c(2050018379, C30361EJt.class, 975392481);
        if (C0DB.A00(immutableListA0c3)) {
            C24750yX.A0G(immutableListA0c3, 1);
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            C4GG c4ggA0e3 = C18N.A0e(immutableListA0c3);
            while (c4ggA0e3.hasNext()) {
                C30361EJt c30361EJt = (C30361EJt) c4ggA0e3.next();
                if (C18N.A0K(c30361EJt, 3446719, 1261774150) != null) {
                    montageFeedbackOverlayA07 = AbstractC30356EJo.A07(c30361EJt);
                } else if (C18N.A0K(c30361EJt, 61559079, 252701261) != null) {
                    montageFeedbackOverlayA07 = AbstractC30356EJo.A03(c30361EJt);
                } else if (C18N.A0K(c30361EJt, -57918371, 864418276) != null) {
                    montageFeedbackOverlayA07 = AbstractC30356EJo.A02(c30361EJt);
                } else if (c30361EJt.A0L(-779283193, C58462jc.class, -2086494645) != null) {
                    montageFeedbackOverlayA07 = AbstractC30356EJo.A04(c30361EJt);
                } else if (c30361EJt.AZk() != null) {
                    montageFeedbackOverlayA07 = AbstractC30356EJo.A01(c30361EJt);
                } else if (c30361EJt.BFz() != null) {
                    montageFeedbackOverlayA07 = AbstractC30356EJo.A06(c30361EJt);
                } else if (c30361EJt.A0t(-55181656) != null) {
                    montageFeedbackOverlayA07 = AbstractC30356EJo.A00(c30361EJt);
                }
                builderA0x2.add((Object) montageFeedbackOverlayA07);
            }
            c5qf.A15 = C1C4.A01(builderA0x2);
        }
        HT4 ht4A0J29 = C18N.A0J(c58462jc, C58462jc.class, 863085199, -1627004290);
        if (ht4A0J29 == null) {
            montageMetadata = null;
        } else {
            boolean z5 = false;
            StoryBackgroundInfo storyBackgroundInfo = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            ImmutableList immutableListM411of = C0DB.A00(ht4A0J29.A0c(1696201478, C58462jc.class, -1295599871)) ? ImmutableList.m411of((Object) (-2L)) : null;
            Long l = ht4A0J29.A0L(-1071752347, C58462jc.class, 1512434855) != null ? -2L : null;
            C58462jc c58462jcA0K10 = C18N.A0K(ht4A0J29, 1811196859, 1942440430);
            if (c58462jcA0K10 != null || ht4A0J29.A0L(1624934774, C58462jc.class, 1844761535) != null) {
                HT4 ht4A0J30 = C18N.A0J(ht4A0J29, C58462jc.class, 1624934774, 1844761535);
                if (c58462jcA0K10 != null) {
                    ImmutableList immutableListA1K4 = c58462jcA0K10.A1K(1289360394, 159469224);
                    if (!immutableListA1K4.isEmpty()) {
                        String strA0t76 = AbstractC165607oQ.A0G(immutableListA1K4, 0).A0t(102907897);
                        String strA0C2 = null;
                        if (strA0t76 != null) {
                            Matcher matcher = AbstractC33536FrF.A00.matcher(strA0t76);
                            if (matcher.matches()) {
                                strA0C2 = ECL.A0C(matcher);
                            }
                        }
                        String strA0t77 = AbstractC165607oQ.A0G(immutableListA1K4, 0).A0t(-1713266609);
                        String strA0C3 = null;
                        if (strA0t77 != null) {
                            Matcher matcher2 = AbstractC33536FrF.A00.matcher(strA0t77);
                            if (matcher2.matches()) {
                                strA0C3 = ECL.A0C(matcher2);
                            }
                        }
                        if (strA0C2 == null || strA0C3 == null) {
                            storyBackgroundInfo = null;
                            if (ht4A0J30 != null && (strA0t = ht4A0J30.A0t(94842723)) != null && !strA0t.isEmpty()) {
                                ImmutableList.Builder builder7 = ImmutableList.builder();
                                HT4 ht4A0J31 = C18N.A0J(ht4A0J30, C58462jc.class, 89650992, -1197825694);
                                if (ht4A0J31 != null) {
                                    ImmutableList immutableListA0c4 = ht4A0J31.A0c(109780401, C58462jc.class, -557083888);
                                    if (immutableListA0c4.isEmpty() || immutableListA0c4.get(0) == 0) {
                                        c56592g5 = new C56592g5();
                                        c56592g5.A00(ImmutableList.m411of((Object) strA0t));
                                    } else {
                                        C4GG it7 = immutableListA0c4.iterator();
                                        while (it7.hasNext()) {
                                            String strA0t78 = AbstractC93734aB.A0V(it7).A0t(94842723);
                                            if (strA0t78 != null && !strA0t78.isEmpty()) {
                                                builder7.add((Object) strA0t78);
                                            }
                                        }
                                        c56592g5 = new C56592g5();
                                        c56592g5.A00(builder7.build());
                                        String strA0v11 = ht4A0J31.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(59), -962590849);
                                        if (strA0v11 != null) {
                                            c56592g5.A01(strA0v11);
                                        }
                                    }
                                }
                            }
                        } else {
                            ImmutableList immutableListM412of = ImmutableList.m412of((Object) strA0C2, (Object) strA0C3);
                            c56592g5 = new C56592g5();
                            c56592g5.A00(immutableListM412of);
                            c56592g5.A01("TOP_BOTTOM");
                            String strA0t79 = AbstractC165607oQ.A0G(immutableListA1K4, 0).A0t(2076612460);
                            if (strA0t79 != null) {
                                Matcher matcher3 = AbstractC33536FrF.A00.matcher(strA0t79);
                                if (matcher3.matches() && (strA0C = ECL.A0C(matcher3)) != null) {
                                    c56592g5.A02 = strA0C;
                                }
                            }
                        }
                        storyBackgroundInfo = new StoryBackgroundInfo(c56592g5);
                    }
                }
            }
            TreeJNI treeJNIA0L2 = ht4A0J29.A0L(-775506228, C58462jc.class, 531306300);
            if (treeJNIA0L2 != null && treeJNIA0L2.getTypeName() != null) {
                z5 = true;
            }
            montageMetadata = new MontageMetadata(null, null, null, storyBackgroundInfo, null, null, null, immutableListM410of, immutableListM410of2, immutableListM411of, null, null, null, null, null, null, l, null, null, null, null, null, null, null, false, false, false, ht4A0J29.getBooleanValue(-1956965529), z5, ht4A0J29.getBooleanValue(1259002733), false, false, false, false);
        }
        c5qf.A0X = montageMetadata;
        C58462jc c58462jcA0K11 = C18N.A0K(c58462jc, 2053601623, -1783129112);
        if (c58462jcA0K11 != null) {
            ImmutableList immutableListA1K5 = c58462jcA0K11.A1K(-938283306, 1441392202);
            ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
            if (immutableListA1K5 != null) {
                C4GG it8 = immutableListA1K5.iterator();
                while (it8.hasNext()) {
                    HT4 ht4A0V6 = AbstractC93734aB.A0V(it8);
                    HT4 ht4A0J32 = C18N.A0J(ht4A0V6, C58462jc.class, -1298275357, -2130455686);
                    if (ht4A0J32 != null) {
                        builderA0x3.add((Object) new EntityAtRange(new Entity(ht4A0J32.getTypeName(), ht4A0J32.A0o()), ECG.A01(ht4A0V6), ECG.A02(ht4A0V6)));
                    }
                }
            }
            ImmutableList immutableListBuild7 = builderA0x3.build();
            ImmutableList immutableListA0c5 = c58462jcA0K11.A0c(703796794, C58462jc.class, -1136976872);
            ImmutableList.Builder builderA0x4 = AbstractC93734aB.A0x();
            if (immutableListA0c5 != null) {
                C4GG it9 = immutableListA0c5.iterator();
                while (it9.hasNext()) {
                    HT4 ht4A0V7 = AbstractC93734aB.A0V(it9);
                    HT4 ht4A0J33 = C18N.A0J(ht4A0V7, C58462jc.class, -1473853826, -308550393);
                    if (ht4A0J33 != null && (ht4A0Q = ECF.A0Q(ht4A0J33, C58462jc.class, 267362797)) != null) {
                        builderA0x4.add((Object) new ImageAtRange(new EntityWithImage(new Image(ht4A0Q.A0l())), ECG.A01(ht4A0V7), ECG.A02(ht4A0V7)));
                    }
                }
            }
            montageAttributionData = new MontageAttributionData(builderA0x4.build(), immutableListBuild7, c58462jcA0K11.A0k());
        } else {
            montageAttributionData = null;
        }
        c5qf.A0W = montageAttributionData;
        String strA0t80 = c58462jc.A0t(-593547502);
        if (!Platform.stringIsNullOrEmpty(strA0t80)) {
            c5qf.A0L(AbstractC126755xw.A02(C18N.A0I(this.A04), (C47P) this.A05.get(), strA0t80));
        }
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        C4GG it10 = c58462jc.A1K(-1452145759, 422852160).iterator();
        while (it10.hasNext()) {
            arrayListA0t3.add(el7.A07(ECF.A0S(it10)));
        }
        C4GG it11 = c58462jc.A1K(-1702750527, 422852160).iterator();
        while (it11.hasNext()) {
            arrayListA0t3.add(el7.A07(ECF.A0S(it11)));
        }
        c5qf.A0E(arrayListA0t3);
        HT4 ht4A0J34 = C18N.A0J(c58462jc, C58462jc.class, -1890252483, -1332113544);
        if (ht4A0J34 != null) {
            c5qf.A1w = ht4A0J34.A0m();
            c5qf.A1x = ht4A0J34.A0s();
        }
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        C4GG it12 = c58462jc.A1K(781899278, 1415820522).iterator();
        while (it12.hasNext()) {
            C58462jc c58462jcA0S = ECF.A0S(it12);
            if (c58462jcA0S.getTypeName() == null) {
                this.A02.A02(AbstractC10760Rg.A0Z("Graphql type of attachment model is null: ", c58462jcA0S.A0t(-673417101)));
            } else {
                Attachment attachmentA00 = A00(c58462jcA0S, strA0z2, threadKey == null ? false : threadKey.A1Q());
                if (attachmentA00 != null) {
                    arrayListA0t4.add(attachmentA00);
                }
                if (contentAppAttribution == null) {
                    C58462jc c58462jcA0K12 = C18N.A0K(c58462jcA0S, -966139295, 131417058);
                    if (c58462jcA0K12 == null && c58462jcA0S.A0L(1787871172, C58462jc.class, -1473848428) == null) {
                        contentAppAttribution = null;
                    } else {
                        ImmutableMap.Builder builderA152 = ECF.A15();
                        C4GG it13 = c58462jcA0S.A0c(1106994983, C58462jc.class, -1505571226).iterator();
                        while (it13.hasNext()) {
                            HT4 ht4A0V8 = AbstractC93734aB.A0V(it13);
                            String strA0t81 = ht4A0V8.A0t(-147132913);
                            if (strA0t81 != null && (strA0t2 = ht4A0V8.A0t(70245004)) != null) {
                                builderA152.put(strA0t81, strA0t2);
                            }
                        }
                        GBV gbv = new GBV();
                        if (c58462jcA0K12 != null) {
                            GQ9.A01(c58462jcA0K12, gbv);
                        } else {
                            C58462jc c58462jcA0K13 = C18N.A0K(c58462jcA0S, 1787871172, -1473848428);
                            if (c58462jcA0K13 != null) {
                                gbv = GQ9.A00(c58462jcA0K13);
                            }
                        }
                        gbv.A0A = c58462jcA0S.A0t(-990102801);
                        gbv.A08 = c58462jcA0S.A0t(-673417101);
                        gbv.A03 = ImmutableMap.copyOf((Map) builderA152.build());
                        contentAppAttribution = new ContentAppAttribution(gbv);
                    }
                }
            }
        }
        Attachment attachmentA01 = A01((C30928EeH) c58462jc.A0W(C30928EeH.class, 2136439221, -1974040164, -391087362), strA0z2, false);
        if (attachmentA01 != null) {
            arrayListA0t4.add(attachmentA01);
            c5qf.A2D = true;
        }
        c5qf.A0F(arrayListA0t4);
        if (contentAppAttribution == null) {
            C6GM c6gmA1B = c58462jc.A1B();
            contentAppAttribution = (c6gmA1B == null || (c118265hNBG0 = c6gmA1B.BG0()) == null || (c58462jcA0K4 = C18N.A0K(c118265hNBG0, 1787871172, -1473848428)) == null) ? null : new ContentAppAttribution(GQ9.A00(c58462jcA0K4));
        }
        c5qf.A0A = contentAppAttribution;
        C34167GAi c34167GAi = this.A03;
        c34167GAi.A01(fbUserSession, c58462jc.A1B(), c5qf);
        C4G6 hashMultimap = new HashMultimap();
        C4GG it14 = c58462jc.A1K(-977450702, 682911170).iterator();
        while (it14.hasNext()) {
            HT4 ht4A0V9 = AbstractC93734aB.A0V(it14);
            String strA0t82 = ht4A0V9.A0t(-867509719);
            if (strA0t82 == null || (ht4 = (HT4) ht4A0V9.A0V(C58462jc.class, 1248472184)) == null) {
                C18960nH.A0F("GQLMessagesConverter", "reaction.getReaction() or reaction.getUser() returns null value.");
            } else {
                EnumC32476FLu enumC32476FLu = (EnumC32476FLu) ht4A0V9.A0h(EnumC32476FLu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 482760731);
                Integer num9 = (enumC32476FLu == null || enumC32476FLu.ordinal() != 1) ? C0RG.A00 : C0RG.A01;
                Long lA0l = C18N.A0l(ht4A0V9.getIntValue(-1154670976));
                if (lA0l == null) {
                    C2N6.A07(lA0l, "reactionTimestamp");
                    throw C0RU.createAndThrow();
                }
                hashMultimap.Cjv(strA0t82, new ReactionMetaData(C18N.A0a(ht4.A0m()), num9, lA0l, strA0t82));
            }
        }
        c5qf.A0C(hashMultimap);
        boolean zA1Q = threadKey == null ? false : threadKey.A1Q();
        if (zA1Q) {
            HT4 ht4A0J35 = C18N.A0J(c58462jc, C58462jc.class, 928067594, 711801154);
            HashMultimap hashMultimap2 = new HashMultimap();
            if (ht4A0J35 != null) {
                C4GG it15 = ht4A0J35.A0c(104993457, C58462jc.class, -1811173727).iterator();
                while (it15.hasNext()) {
                    HT4 ht4A0V10 = AbstractC93734aB.A0V(it15);
                    HT4 ht4A0J36 = C18N.A0J(ht4A0V10, C58462jc.class, 266399994, 1591826953);
                    C58462jc c58462jcA0K14 = C18N.A0K(ht4A0V10, -1687821630, 1516167946);
                    if (ht4A0J36 != null && c58462jcA0K14 != null && (immutableListA1K = c58462jcA0K14.A1K(104993457, 836739263)) != null && immutableListA1K.size() > 0) {
                        UserKey userKeyA0a = C18N.A0a(ht4A0J36.A0m());
                        C4GG it16 = immutableListA1K.iterator();
                        while (it16.hasNext()) {
                            HT4 ht4A0V11 = AbstractC93734aB.A0V(it16);
                            hashMultimap2.Cjv(userKeyA0a, new MontageMessageReaction(ht4A0V11.A0t(-867509719), ECG.A02(ht4A0V11), 1000 * ht4A0V11.getTimeValue(55126294)));
                        }
                    }
                }
            }
            c5qf.A0B(hashMultimap2);
        }
        HT4 ht4A0J37 = C18N.A0J(c58462jc, C58462jc.class, -1263048375, 1280918104);
        if (ht4A0J37 != null) {
            FMS fms = (FMS) c58462jc.A0h(FMS.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -332180825);
            MessageRepliedTo messageRepliedTo = null;
            messageRepliedTo = null;
            messageRepliedTo = null;
            messageRepliedTo = null;
            messageRepliedTo = null;
            messageRepliedTo = null;
            String strA0v12 = ht4A0J37.A0v(GraphQLStringDefUtil.A00(), "GraphQLRepliedToMessageStatus", -892481550);
            if (strA0v12 != null) {
                String str5 = "DELETED";
                switch (strA0v12.hashCode()) {
                    case -2026521607:
                        if (!strA0v12.equals("DELETED")) {
                            str5 = "VALID";
                            break;
                        }
                        break;
                    case -1113872161:
                        if (strA0v12.equals("TEMPORARILY_UNAVAILABLE")) {
                            str5 = "NONE";
                            break;
                        }
                        break;
                }
                if ("DELETED".equals(str5)) {
                    try {
                        enumC182988jLValueOf = EnumC182988jL.valueOf(fms.name());
                    } catch (IllegalArgumentException | NullPointerException e2) {
                        AbstractC19000nL.A04("GQLMessagesConverter", "Failed to parse reply type, defaulting to REGULAR", e2);
                        enumC182988jLValueOf = EnumC182988jL.A03;
                    }
                    C8WK c8wk = new C8WK();
                    c8wk.A0C = "DELETED";
                    c8wk.A05 = enumC182988jLValueOf;
                    messageRepliedTo = new MessageRepliedTo(c8wk);
                } else if (!"NONE".equals(str5) && (c58462jcA0K3 = C18N.A0K(ht4A0J37, 954925063, 1240855105)) != null && (strA0z = ECG.A0z(c58462jcA0K3)) != null && (ht4A0J = C18N.A0J(c58462jcA0K3, C58462jc.class, 994922861, 1045407324)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 266399994, 872178956)) != null && (strA0m = ht4A0J2.A0m()) != null) {
                    EnumC113175So enumC113175So = EnumC113175So.A03;
                    try {
                        enumC182988jLValueOf2 = EnumC182988jL.valueOf(fms.name());
                    } catch (IllegalArgumentException | NullPointerException e3) {
                        AbstractC19000nL.A04("GQLMessagesConverter", "Failed to parse reply type, defaulting to REGULAR", e3);
                        enumC182988jLValueOf2 = EnumC182988jL.A03;
                    }
                    HT4 ht4A0J38 = C18N.A0J(c58462jcA0K3, C58462jc.class, 954925063, -777511834);
                    String strA0k4 = ht4A0J38 != null ? ht4A0J38.A0k() : null;
                    C2A9 c2a9A062 = A06(user, c58462jcA0K3.getTypeName(), strA0m, null, null, false);
                    ImmutableList.Builder builder8 = ImmutableList.builder();
                    C4GG it17 = c58462jcA0K3.A1K(781899278, 1415820522).iterator();
                    while (it17.hasNext()) {
                        C58462jc c58462jcA0S2 = ECF.A0S(it17);
                        if (c58462jcA0S2.getTypeName() == null) {
                            this.A02.A02(AbstractC10760Rg.A0Z("Graphql type of attachment model is null: ", c58462jcA0S2.A0t(-673417101)));
                        } else {
                            Attachment attachmentA002 = A00(c58462jcA0S2, strA0z, zA1Q);
                            if (attachmentA002 != null) {
                                builder8.add((Object) attachmentA002);
                            }
                        }
                    }
                    Attachment attachmentA012 = A01((C30928EeH) c58462jcA0K3.A0W(C30928EeH.class, 2136439221, -1974040164, -391087362), strA0z, true);
                    if (attachmentA012 != null) {
                        builder8.add((Object) attachmentA012);
                    }
                    ImmutableList immutableListBuild8 = builder8.build();
                    C5QF c5qf2 = new C5QF();
                    c34167GAi.A01(fbUserSession, c58462jcA0K3.A1B(), c5qf2);
                    Message messageA0g = AbstractC93734aB.A0g(c5qf2);
                    InterfaceC22304AjR interfaceC22304AjR = messageA0g.A09;
                    ImmutableList immutableList = messageA0g.A19;
                    HT4 ht4A0J39 = C18N.A0J(c58462jcA0K3, C58462jc.class, -1890252483, -1112416581);
                    String strA0m13 = ht4A0J39 != null ? ht4A0J39.A0m() : null;
                    try {
                        j2 = Long.parseLong(c58462jcA0K3.A0t(-153828060));
                    } catch (NumberFormatException e4) {
                        AbstractC19000nL.A04("GQLMessagesConverter", "Failed to parse unsent timestamp", e4);
                        j2 = 0;
                    }
                    messageRepliedTo = new MessageRepliedTo(interfaceC22304AjR, c2a9A062, null, enumC182988jLValueOf2, enumC113175So, immutableListBuild8, immutableList, strA0z, null, strA0m, str5, strA0m13, strA0k4, j2, false);
                }
                c5qf.A0G = messageRepliedTo;
            }
        }
        HT4 ht4A0J40 = C18N.A0J(c58462jc, C58462jc.class, -2046240435, -675693916);
        if (ht4A0J40 != null && (strA0v = ht4A0J40.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessagePowerUp", 109780401)) != null && !"UNSET_OR_UNRECOGNIZED_ENUM_VALUE".equals(strA0v)) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            switch (strA0v.hashCode()) {
                case -908108295:
                    if (strA0v.equals("GIFT_WRAP")) {
                        enumC113145Sj = EnumC113145Sj.A0D;
                        break;
                    } else {
                        enumC113145Sj = EnumC113145Sj.A0I;
                        break;
                    }
                case 2158134:
                    if (strA0v.equals("FIRE")) {
                        enumC113145Sj = EnumC113145Sj.A0C;
                        break;
                    }
                    break;
                case 2342770:
                    if (strA0v.equals("LOVE")) {
                        enumC113145Sj = EnumC113145Sj.A0F;
                        break;
                    }
                    break;
                case 111951562:
                    if (strA0v.equals("CELEBRATION")) {
                        enumC113145Sj = EnumC113145Sj.A0B;
                        break;
                    }
                    break;
            }
            c5qf.A08(new MessagePowerup(enumC113145Sj, AbstractC93764aE.A0e("type", hashSetA0x, hashSetA0x)));
        }
        ImmutableList immutableListA1K6 = c58462jc.A1K(-1154419120, 750507586);
        if (!immutableListA1K6.isEmpty() && C18N.A1X(C1CO.A08(), 36316216230423237L)) {
            C47P c47p = (C47P) this.A05.get();
            C0NH c0nhA0I = C18N.A0I(this.A04);
            ArrayList arrayListA0t5 = AnonymousClass001.A0t();
            C4GG it18 = immutableListA1K6.iterator();
            while (it18.hasNext()) {
                HT4 ht4A0V12 = AbstractC93734aB.A0V(it18);
                FM0 fm0 = (FM0) ht4A0V12.A0g(FM0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (fm0 != null) {
                    int iOrdinal6 = fm0.ordinal();
                    if (iOrdinal6 == 2) {
                        fln = FLN.A03;
                    } else if (iOrdinal6 == 1) {
                        fln = FLN.A02;
                    } else if (iOrdinal6 == 3) {
                        fln = FLN.A04;
                    }
                    int iA012 = ECG.A01(ht4A0V12);
                    int iA02 = ECG.A02(ht4A0V12);
                    String strA0t83 = ht4A0V12.A0t(3076010);
                    C18O.A1K(c47p, 0, c0nhA0I);
                    if (strA0t83 != null && strA0t83.length() != 0) {
                        try {
                            AbstractC38141kx abstractC38141kxA0F = c47p.A0F(strA0t83);
                            if (abstractC38141kxA0F != null && (messageMetadataA00 = SqA.A00(c0nhA0I, abstractC38141kxA0F)) != null) {
                                MessageMetadataAtTextRange messageMetadataAtTextRange = new MessageMetadataAtTextRange();
                                messageMetadataAtTextRange.A02 = fln;
                                messageMetadataAtTextRange.A01 = iA02;
                                messageMetadataAtTextRange.A00 = iA012;
                                messageMetadataAtTextRange.A03 = messageMetadataA00;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t5.add(messageMetadataAtTextRange);
                            }
                        } catch (IOException e5) {
                            c0nhA0I.softReport("MessageMetadataAtTextRange", "Error while parsing MessageMetadata", e5);
                        }
                    }
                }
            }
            c5qf.A0G(arrayListA0t5);
        }
        c5qf.A1X = c58462jc.A0t(-2005255391);
        String strA0t84 = c58462jc.A0t(-440291733);
        if (!Platform.stringIsNullOrEmpty(strA0t84)) {
            if (strA0t84 == null) {
                strA0t84 = "";
            }
            mapA0w.put("neo_video_prompt_id", strA0t84);
        }
        c5qf.A0K(mapA0w);
        return AbstractC93734aB.A0g(c5qf);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2A9 A06(User user, String str, String str2, String str3, String str4, boolean z) {
        String str5;
        String str6;
        String str7 = str;
        if (str == null) {
            str7 = "";
        }
        switch (str7.hashCode()) {
            case -1974040164:
                if (str7.equals("UserMessage")) {
                    return C2A9.A0N;
                }
                C18N.A0I(this.A02.A00).DBI("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql message of type ", str));
                return C2A9.A0V;
            case -1316869907:
                if (str7.equals("ParticipantLeftMessage")) {
                    return C2A9.A0P;
                }
                C18N.A0I(this.A02.A00).DBI("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql message of type ", str));
                return C2A9.A0V;
            case -1179543865:
                if (str7.equals("ParticipantsAddedMessage")) {
                    return C2A9.A03;
                }
                C18N.A0I(this.A02.A00).DBI("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql message of type ", str));
                return C2A9.A0V;
            case -804641682:
                if (str7.equals("VideoCallMessage")) {
                    return Boolean.TRUE.equals(Boolean.valueOf(z)) ? C2A9.A0W : C2A9.A0E;
                }
                C18N.A0I(this.A02.A00).DBI("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql message of type ", str));
                return C2A9.A0V;
            case -379017200:
                str5 = "P2PPaymentRequestMessage";
                break;
            case -234751198:
                if (str7.equals("GenericAdminTextMessage")) {
                    return C2A9.A04;
                }
                C18N.A0I(this.A02.A00).DBI("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql message of type ", str));
                return C2A9.A0V;
            case 436005231:
                str5 = "P2PPaymentMessage";
                break;
            case 713887575:
                if (str7.equals("VoiceCallMessage")) {
                    return !Boolean.TRUE.equals(Boolean.valueOf(z)) ? C2A9.A0D : Objects.equal(user.A0n.f3830id, str2) ? C2A9.A0I : C2A9.A0C;
                }
                C18N.A0I(this.A02.A00).DBI("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql message of type ", str));
                return C2A9.A0V;
            case 1121897074:
                if (str7.equals("ThreadNameMessage")) {
                    return C2A9.A0R;
                }
                C18N.A0I(this.A02.A00).DBI("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql message of type ", str));
                return C2A9.A0V;
            case 1375543670:
                if (str7.equals("ThreadImageMessage")) {
                    return C2A9.A0Q;
                }
                C18N.A0I(this.A02.A00).DBI("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql message of type ", str));
                return C2A9.A0V;
            case 1790983402:
                if (str7.equals("PageAdminReply")) {
                    if ("COMMERCE_LINK".equals(str3)) {
                        return C2A9.A08;
                    }
                    if ("COMMERCE_UNLINK".equals(str3)) {
                        return C2A9.A09;
                    }
                    if ("ACTIVITY_REPLY".equals(str3)) {
                        return C2A9.A02;
                    }
                }
                C18N.A0I(this.A02.A00).DBI("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql message of type ", str));
                return C2A9.A0V;
            default:
                C18N.A0I(this.A02.A00).DBI("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql message of type ", str));
                return C2A9.A0V;
        }
        if (str7.equals(str5)) {
            if (str4 != null) {
                switch (str4.hashCode()) {
                    case -1895080824:
                        str6 = "CANCELED_SYSTEM_FAIL";
                        if (str4.equals(str6)) {
                            return C2A9.A0K;
                        }
                    case -1503538943:
                        str6 = "CANCELED_CHARGEBACK";
                        if (str4.equals(str6)) {
                        }
                        break;
                    case -847133420:
                        str6 = "CANCELED_DECLINED";
                        if (str4.equals(str6)) {
                        }
                        break;
                    case -109967581:
                        str6 = "CANCELED_SAME_CARD";
                        if (str4.equals(str6)) {
                        }
                        break;
                    case 30582111:
                        str6 = "CANCELED_EXPIRED";
                        if (str4.equals(str6)) {
                        }
                        break;
                    case 510876659:
                        str6 = "CANCELED_SENDER_RISK";
                        if (str4.equals(str6)) {
                        }
                        break;
                    case 1076625851:
                        str6 = "CANCELED_RECIPIENT_RISK";
                        if (str4.equals(str6)) {
                        }
                        break;
                    case 1443934092:
                        if (str4.equals("SENT_IN_GROUP")) {
                            return C2A9.A0L;
                        }
                    default:
                        return C2A9.A0J;
                }
            }
            return C2A9.A0J;
        }
        C18N.A0I(this.A02.A00).DBI("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql message of type ", str));
        return C2A9.A0V;
    }

    public MessagesCollection A07(FbUserSession fbUserSession, ThreadKey threadKey, User user, ImmutableList immutableList, boolean z, boolean z2) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            builderA0x.add((Object) A05(fbUserSession, ECF.A0S(it), threadKey, user));
        }
        ImmutableList immutableListReverse = builderA0x.build().reverse();
        C5T1 c5t1 = new C5T1();
        c5t1.A00 = threadKey;
        c5t1.A01(immutableListReverse);
        c5t1.A03 = z;
        c5t1.A04 = z2;
        c5t1.A02 = true;
        return c5t1.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002e A[PHI: r8
      0x002e: PHI (r8v2 boolean) = (r8v0 boolean), (r8v3 boolean) binds: [B:19:0x0016, B:17:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MessagesCollection A08(C58462jc c58462jc, ThreadKey threadKey, User user) {
        boolean z;
        boolean z2;
        TreeJNI treeJNIA0S = c58462jc.A0S(C58462jc.class, 550555800);
        if (treeJNIA0S != null) {
            z = true;
            if (treeJNIA0S.getBooleanValue(1547858418)) {
                z = false;
                z2 = treeJNIA0S == null ? true : !AbstractC22353AkE.A1Y(treeJNIA0S);
            }
        }
        return A07(ECI.A0F(this.A00), threadKey, user, c58462jc.A0a(-1030923629, C58462jc.class), z, z2);
    }
}
