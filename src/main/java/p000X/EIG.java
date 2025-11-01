package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.montage.forked.viewer.model.StoryCardTextModel;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageAddYoursSticker;
import com.facebook.messaging.montage.model.cards.MontageBloksSticker;
import com.facebook.messaging.montage.model.cards.MontageChannelSticker;
import com.facebook.messaging.montage.model.cards.MontageCommunitySticker;
import com.facebook.messaging.montage.model.cards.MontageEventsSticker;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPoll;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageLinkSticker;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.cards.MontageReactionSticker;
import com.facebook.messaging.montage.model.cards.MontageReshareContentSticker;
import com.facebook.messaging.montage.model.cards.MontageResharedFbShortsSticker;
import com.facebook.messaging.montage.model.cards.MontageSliderSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerAnimationAsset;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.cards.MontageTagSticker;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.engine.api.VideoDataSource;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers$NonSerializableMemoizingSupplier;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class EIG implements InterfaceC36408HRi {
    public static final AbstractC40221pF A08 = new C30326EIi();
    public FbUserSession A00;
    public MontageCard A01;
    public GD2 A02;
    public ImmutableList A04;
    public final C0M4 A05 = C271918d.A00(69455);
    public final Supplier A07 = new Suppliers$NonSerializableMemoizingSupplier(new C30279EGh(this, 1));
    public final Supplier A06 = new Suppliers$NonSerializableMemoizingSupplier(new C30279EGh(this, 2));
    public StoryCardTextModel A03 = null;

    public EIG(FbUserSession fbUserSession, MontageCard montageCard) {
        this.A01 = montageCard;
        this.A00 = fbUserSession;
    }

    @NeverInline
    public static void A00(C64Z c64z, MontageStickerOverlayBounds montageStickerOverlayBounds) {
        c64z.A06("x", montageStickerOverlayBounds.A00);
        c64z.A06("y", montageStickerOverlayBounds.A01);
        c64z.A06(Property.ICON_TEXT_FIT_WIDTH, montageStickerOverlayBounds.A04);
        c64z.A06(Property.ICON_TEXT_FIT_HEIGHT, montageStickerOverlayBounds.A02);
        c64z.A06("rotation", montageStickerOverlayBounds.A03);
    }

    public static boolean A01(EIG eig) {
        return A02(eig) || (eig.A01.A02().isEmpty() ^ true);
    }

    @NeverInline
    public static boolean A02(EIG eig) {
        MontageCard montageCard = eig.A01;
        ImmutableList immutableListA01 = montageCard.A0B;
        if (immutableListA01 == null) {
            immutableListA01 = montageCard.A01();
        }
        return !immutableListA01.isEmpty();
    }

    public int A03() {
        if (A02(this)) {
            String strA07 = A07();
            MontageCard montageCard = this.A01;
            ImmutableList immutableListA01 = montageCard.A0B;
            ImmutableList immutableListA012 = immutableListA01;
            if (immutableListA01 == null) {
                immutableListA01 = montageCard.A01();
            }
            Attachment attachmentA0j = ECF.A0j(immutableListA01, 0);
            if (strA07 != null) {
                return attachmentA0j.A08.A05;
            }
            if (attachmentA0j.A07 != null) {
                if (immutableListA012 == null) {
                    immutableListA012 = montageCard.A01();
                }
                return ECF.A0j(immutableListA012, 0).A07.A00;
            }
        }
        return 0;
    }

    public int A04() {
        if (A02(this)) {
            String strA07 = A07();
            MontageCard montageCard = this.A01;
            ImmutableList immutableListA01 = montageCard.A0B;
            ImmutableList immutableListA012 = immutableListA01;
            if (immutableListA01 == null) {
                immutableListA01 = montageCard.A01();
            }
            Attachment attachmentA0j = ECF.A0j(immutableListA01, 0);
            if (strA07 != null) {
                return attachmentA0j.A08.A08;
            }
            if (attachmentA0j.A07 != null) {
                if (immutableListA012 == null) {
                    immutableListA012 = montageCard.A01();
                }
                return ECF.A0j(immutableListA012, 0).A07.A01;
            }
        }
        return 0;
    }

    public String A05() {
        String str;
        boolean zA02 = A02(this);
        MontageCard montageCard = this.A01;
        if (!zA02) {
            return (!(montageCard.A02().isEmpty() ^ true) || (str = AbstractC93734aB.A0r(montageCard.A02(), 0).A10) == null) ? "" : str;
        }
        ImmutableList immutableListA01 = montageCard.A0B;
        if (immutableListA01 == null) {
            immutableListA01 = montageCard.A01();
        }
        return ECF.A0j(immutableListA01, 0).A0H;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x002a, code lost:
    
        if (r0 != null) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A06() {
        C2CD c2cdA00;
        Uri uri;
        Uri uri2;
        if (A02(this)) {
            MontageCard montageCard = this.A01;
            int iOrdinal = montageCard.A07.ordinal();
            if (iOrdinal == 0 || iOrdinal == 3) {
                ImmutableList immutableListA01 = ((C64M) this.A05.get()).A01(this.A00, montageCard);
                if (!immutableListA01.isEmpty()) {
                    ImageAttachmentData imageAttachmentData = (ImageAttachmentData) immutableListA01.get(0);
                    C24750yX.A0G(imageAttachmentData, 0);
                    ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A06;
                    if (imageAttachmentUris == null || ((uri2 = imageAttachmentUris.A04) == null && (uri2 = imageAttachmentUris.A01) == null)) {
                        c2cdA00 = EJP.A00(imageAttachmentData);
                        if (c2cdA00 == null) {
                            return null;
                        }
                    } else {
                        c2cdA00 = C2F8.A01(uri2).A04();
                    }
                    uri = c2cdA00.A05;
                    return uri.toString();
                }
            } else if (iOrdinal == 2) {
                VideoAttachmentData videoAttachmentDataA00 = ((C64M) this.A05.get()).A00(this.A00, montageCard);
                if (videoAttachmentDataA00 != null) {
                    uri = videoAttachmentDataA00.A0F;
                }
            }
        }
        return null;
    }

    public String A07() {
        VideoAttachmentData videoAttachmentDataA00;
        VideoDataSource videoDataSourceA00;
        Uri uri;
        if (!A01(this)) {
            return null;
        }
        MontageCard montageCard = this.A01;
        if (!montageCard.A07.equals(EnumC54922cc.A06) || (videoAttachmentDataA00 = ((C64M) this.A05.get()).A00(this.A00, montageCard)) == null || (videoDataSourceA00 = videoAttachmentDataA00.A00()) == null || (uri = videoDataSourceA00.A07) == null) {
            return null;
        }
        return uri.toString();
    }

    @Override // p000X.InterfaceC36408HRi
    public String AaJ() {
        MontageUser montageUser = this.A01.A08;
        if (montageUser == null) {
            return null;
        }
        return montageUser.A01.f3830id;
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x0357, code lost:
    
        if (r7 != null) goto L212;
     */
    /* JADX WARN: Removed duplicated region for block: B:267:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0020 A[SYNTHETIC] */
    @Override // p000X.InterfaceC36408HRi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList Aoa() {
        C64Z c64zA00;
        Tree treeA01;
        String str;
        Tree result;
        MontageStickerOverlayBounds montageStickerOverlayBoundsA00;
        Tree result2;
        String strA00;
        String str2;
        String str3;
        String str4;
        MontageCard montageCard = this.A01;
        if (montageCard.A03() == null || montageCard.A03().isEmpty()) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = montageCard.A03().iterator();
        while (it.hasNext()) {
            MontageFeedbackOverlay montageFeedbackOverlay = (MontageFeedbackOverlay) it.next();
            MontageFeedbackPoll montageFeedbackPoll = montageFeedbackOverlay.A05;
            if (montageFeedbackPoll != null) {
                c64zA00 = EJK.A00("StoryOverlayPollSticker");
                c64zA00.A0A("is_reshared_overlay", montageFeedbackPoll.A09);
                C64Z c64zA0R = ECF.A0R(C58482jf.A00(), "StoryCardPoll", -167706386);
                ECF.A1O(c64zA0R, montageFeedbackPoll.A04);
                c64zA0R.A0A("can_viewer_vote", montageFeedbackPoll.A08);
                c64zA0R.A07(AbstractC76793hO.A00(694), montageFeedbackPoll.A00);
                ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(A08, montageFeedbackPoll.A03);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                Iterator<E> it2 = immutableListSortedCopyOf.iterator();
                while (it2.hasNext()) {
                    MontageFeedbackPollOption montageFeedbackPollOption = (MontageFeedbackPollOption) it2.next();
                    C64Z c64zA0R2 = ECF.A0R(C58482jf.A00(), "StoryCardPollOption", 333599975);
                    c64zA0R2.A07("reshare_vote_count", montageFeedbackPollOption.A01);
                    c64zA0R2.setString("text", montageFeedbackPollOption.A04);
                    c64zA0R2.A07("vote_count", montageFeedbackPollOption.A02);
                    builderA0x.add((Object) c64zA0R2.getResult(C58462jc.class, 333599975));
                }
                c64zA0R.setTreeList("poll_options", (Iterable) builderA0x.build());
                c64zA00.setTree("poll", c64zA0R.getResult(C58462jc.class, -167706386));
                GraphQLStringDefUtil graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
                String str5 = montageFeedbackPoll.A06;
                Preconditions.checkNotNull(str5);
                c64zA00.A09(graphQLStringDefUtilA00.AVe("GraphQLStoryOverlayPollStyle", str5), "style");
                MontageStickerOverlayBounds montageStickerOverlayBounds = montageFeedbackPoll.A02;
                if (montageStickerOverlayBounds != null) {
                    C64Z c64zA002 = C58462jc.A00();
                    A00(c64zA002, montageStickerOverlayBounds);
                    treeA01 = c64zA002.A01();
                    str = "voting_control_bounds";
                    c64zA00.setTree(str, treeA01);
                }
                result = c64zA00.getResult(EJK.class, 431007235);
                if (result == null) {
                    builder.add((Object) result);
                }
            } else {
                MontageReactionSticker montageReactionSticker = montageFeedbackOverlay.A09;
                if (montageReactionSticker != null) {
                    c64zA00 = EJK.A00("StoryOverlayReactionSticker");
                    TreeBuilderJNI treeBuilderJNIA0T = ECF.A0T(C58482jf.A00(), C64Z.class, "StoryCardReactionSticker", 2074280461);
                    treeBuilderJNIA0T.setString("id", montageReactionSticker.A03);
                    TreeBuilderJNI treeBuilderJNIA0T2 = ECF.A0T(C58482jf.A00(), C64Z.class, "InspirationsStickerImageAsset", 150936519);
                    treeBuilderJNIA0T2.setString("id", montageReactionSticker.A05);
                    treeBuilderJNIA0T2.setString("image_asset_url", montageReactionSticker.A04);
                    ImmutableList immutableList = montageReactionSticker.A01;
                    ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                    Iterator<E> it3 = immutableList.iterator();
                    while (it3.hasNext()) {
                        MontageStickerAnimationAsset montageStickerAnimationAsset = (MontageStickerAnimationAsset) it3.next();
                        C64Z c64zA0R3 = ECF.A0R(C58482jf.A00(), "InspirationsStickerAnimationAssetWithType", -1101511134);
                        c64zA0R3.A09(GraphQLStringDefUtil.A00().AVe("GraphQLInspirationsAnimationAssetType", montageStickerAnimationAsset.A03), "type");
                        TreeBuilderJNI treeBuilderJNIA0T3 = ECF.A0T(C58482jf.A00(), C64Z.class, "InspirationsStickerAnimationAsset", 1919293208);
                        treeBuilderJNIA0T3.setString("id", montageStickerAnimationAsset.A01);
                        treeBuilderJNIA0T3.setString("keyframe_uri", montageStickerAnimationAsset.A02);
                        C64Z c64zA003 = C58462jc.A00();
                        A00(c64zA003, montageStickerAnimationAsset.A00);
                        treeBuilderJNIA0T3.setTree("initial_state_bounds", (Tree) c64zA003.A01());
                        c64zA0R3.setTree("asset", treeBuilderJNIA0T3.getResult(C58462jc.class, 1919293208));
                        builderA0x2.add((Object) c64zA0R3.getResult(C58462jc.class, -1101511134));
                    }
                    treeBuilderJNIA0T2.setTreeList("sticker_animation_assets", (Iterable) builderA0x2.build());
                    treeBuilderJNIA0T.setTree("sticker_asset", treeBuilderJNIA0T2.getResult(C58462jc.class, 150936519));
                    c64zA00.setTree(AbstractC93724aA.A00(1529), treeBuilderJNIA0T.getResult(C58462jc.class, 2074280461));
                    montageStickerOverlayBoundsA00 = montageReactionSticker.A00;
                } else {
                    MontageSliderSticker montageSliderSticker = montageFeedbackOverlay.A0C;
                    if (montageSliderSticker != null) {
                        result = montageSliderSticker.A00;
                    } else {
                        MontageEventsSticker montageEventsSticker = montageFeedbackOverlay.A04;
                        if (montageEventsSticker != null) {
                            c64zA00 = EJK.A00("StoryOverlayEventInfoBar");
                            String str6 = montageEventsSticker.A05;
                            if (str6 != null) {
                                c64zA00.A09(GraphQLStringDefUtil.A00().AVe("GraphQLStoryOverlayEventInfoBarStyle", str6), "event_info_bar_style");
                            }
                            String str7 = montageEventsSticker.A0A;
                            if (str7 != null) {
                                c64zA00.A09(GraphQLStringDefUtil.A00().AVe("GraphQLStoryOverlayEventStickerVersion", str7), "sticker_version");
                            }
                            String str8 = montageEventsSticker.A09;
                            if (str8 != null) {
                                c64zA00.setString("gradient_color", str8);
                            }
                            MontageStickerOverlayBounds montageStickerOverlayBounds2 = montageEventsSticker.A00;
                            if (montageStickerOverlayBounds2 != null) {
                                C64Z c64zA004 = C58462jc.A00();
                                A00(c64zA004, montageStickerOverlayBounds2);
                                c64zA00.setTree("sticker_bounds", (Tree) c64zA004.A01());
                            }
                            C64Z c64zA0R4 = ECF.A0R(C58482jf.A00(), AbstractC56223RyW.A00(1), -1189293645);
                            ECF.A1O(c64zA0R4, montageEventsSticker.A04);
                            c64zA0R4.setString("name", montageEventsSticker.A06);
                            c64zA0R4.setString("day_time_sentence", montageEventsSticker.A03);
                            c64zA0R4.A0A("can_viewer_change_guest_status", montageEventsSticker.A0E);
                            c64zA0R4.A0A("can_viewer_change_child_watch_status", montageEventsSticker.A0D);
                            TreeBuilderJNI treeBuilderJNIA0T4 = ECF.A0T(C58482jf.A00(), C64Z.class, "FreeformPlace", 1745482795);
                            treeBuilderJNIA0T4.setString(AbstractC50862Ofx.A00(29), montageEventsSticker.A07);
                            treeBuilderJNIA0T4.setString("name", montageEventsSticker.A08);
                            c64zA0R4.setTree("event_place", treeBuilderJNIA0T4.getResult(C58462jc.class, 1745482795));
                            String str9 = montageEventsSticker.A02;
                            if (str9 != null) {
                                TreeBuilderJNI treeBuilderJNIA0T5 = ECF.A0T(C58482jf.A00(), C64Z.class, AbstractC56223RyW.A00(64), -516302431);
                                TreeBuilderJNI treeBuilderJNIA0T6 = ECF.A0T(C58482jf.A00(), C64Z.class, "Photo", 1306371006);
                                TreeBuilderJNI treeBuilderJNIA0T7 = ECF.A0T(C58482jf.A00(), C64Z.class, "Image", -1389918428);
                                treeBuilderJNIA0T7.setString(TraceFieldType.Uri, str9);
                                treeBuilderJNIA0T6.setTree("image", treeBuilderJNIA0T7.getResult(C58462jc.class, -1389918428));
                                treeBuilderJNIA0T5.setTree("photo", treeBuilderJNIA0T6.getResult(C58462jc.class, 1306371006));
                                c64zA0R4.setTree(AbstractC93724aA.A00(76), treeBuilderJNIA0T5.getResult(C58462jc.class, -516302431));
                            }
                            String str10 = montageEventsSticker.A01;
                            if (str10 != null) {
                                c64zA0R4.A00((EnumC32470FLm) EnumHelper.A00(str10, EnumC32470FLm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), "connection_style");
                            }
                            String str11 = montageEventsSticker.A0C;
                            if (str11 != null) {
                                c64zA0R4.A00((EnumC32472FLo) EnumHelper.A00(str11, EnumC32472FLo.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), "viewer_watch_status");
                            }
                            String str12 = montageEventsSticker.A0B;
                            if (str12 != null) {
                                c64zA0R4.A00((PgM) EnumHelper.A00(str12, PgM.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), "viewer_guest_status");
                            }
                            treeA01 = c64zA0R4.getResult(C58462jc.class, -1189293645);
                            str = "event";
                        } else {
                            MontageReshareContentSticker montageReshareContentSticker = montageFeedbackOverlay.A0A;
                            if (montageReshareContentSticker != null) {
                                if (montageReshareContentSticker.A01() == FKS.A02) {
                                    c64zA00 = EJK.A00("StoryOverlayResharedPost");
                                    c64zA00.setString("action_title", montageReshareContentSticker.A06);
                                    TreeBuilderJNI treeBuilderJNIA0T8 = ECF.A0T(C58482jf.A00(), C64Z.class, "Story", 1051092418);
                                    ECF.A1O(treeBuilderJNIA0T8, montageReshareContentSticker.A04);
                                    treeBuilderJNIA0T8.setString("url", montageReshareContentSticker.A05);
                                    result2 = treeBuilderJNIA0T8.getResult(C30751EbO.class, 1051092418);
                                    strA00 = AbstractC93724aA.A00(967);
                                } else {
                                    c64zA00 = EJK.A00("StoryOverlayResharedContent");
                                    c64zA00.setString("content_action_title", montageReshareContentSticker.A06);
                                    c64zA00.setString("deeplink_url", montageReshareContentSticker.A05);
                                    c64zA00.setString("messenger_content_id", montageReshareContentSticker.A04);
                                    TreeBuilderJNI treeBuilderJNIA0T9 = ECF.A0T(C58482jf.A00(), C64Z.class, "Story", 2137293684);
                                    SXW sxwA00 = montageReshareContentSticker.A00();
                                    if (sxwA00 != null && (str2 = montageReshareContentSticker.A03) != null && (str3 = montageReshareContentSticker.A01) != null && (str4 = montageReshareContentSticker.A02) != null) {
                                        ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
                                        TreeBuilderJNI treeBuilderJNIA0T10 = ECF.A0T(C58482jf.A00(), C64Z.class, str2, 1667983796);
                                        ECF.A1O(treeBuilderJNIA0T10, str3);
                                        treeBuilderJNIA0T10.setString("name", str4);
                                        builderA0x3.add((Object) treeBuilderJNIA0T10.getResult(C30752EbP.class, 1667983796));
                                        C7BM c7bm = (C7BM) C58482jf.A00().newTreeBuilder(AbstractC56223RyW.A00(90), C64Z.class, 555507326);
                                        c7bm.A00(sxwA00, "story_card_type");
                                        treeBuilderJNIA0T9.setTree("story_card_info", c7bm.getResult(C30753EbQ.class, 555507326));
                                        treeBuilderJNIA0T9.setTreeList("actors", (Iterable) builderA0x3.build());
                                    }
                                    result2 = treeBuilderJNIA0T9.getResult(C31671EqY.class, 2137293684);
                                    strA00 = "story";
                                }
                                c64zA00.setTree(strA00, result2);
                                montageStickerOverlayBoundsA00 = montageReshareContentSticker.A00;
                            } else {
                                MontageLinkSticker montageLinkSticker = montageFeedbackOverlay.A07;
                                if (montageLinkSticker != null) {
                                    c64zA00 = EJK.A00("StoryOverlayLinkSticker");
                                    TreeBuilderJNI treeBuilderJNIA0T11 = ECF.A0T(C58482jf.A00(), C64Z.class, "LinkPreviewRoot", 2032681868);
                                    TreeBuilderJNI treeBuilderJNIA0T12 = ECF.A0T(C58482jf.A00(), C64Z.class, "StoryAttachment", 367766694);
                                    treeBuilderJNIA0T12.setString("url", montageLinkSticker.A04);
                                    TreeBuilderJNI treeBuilderJNIA0T13 = ECF.A0T(C58482jf.A00(), C64Z.class, "ArticleContextActionLink", -1894191208);
                                    treeBuilderJNIA0T13.setString("integrity_context_title", montageLinkSticker.A02);
                                    treeBuilderJNIA0T13.setString("integrity_context_identifier", montageLinkSticker.A01);
                                    treeBuilderJNIA0T12.setTreeList("action_links", (Iterable) ImmutableList.m411of((Object) treeBuilderJNIA0T13.getResult(C30749EbM.class, -1894191208)));
                                    treeBuilderJNIA0T11.setTree("story_attachment", treeBuilderJNIA0T12.getResult(C31631Epu.class, 367766694));
                                    c64zA00.setTree("link_preview", treeBuilderJNIA0T11.getResult(C30750EbN.class, 2032681868));
                                    c64zA00.A09(GraphQLStringDefUtil.A00().AVe("GraphQLStoryOverlayLinkStickerStyle", montageLinkSticker.A03), "link_sticker_style");
                                    montageStickerOverlayBoundsA00 = montageLinkSticker.A00();
                                } else {
                                    MontageTagSticker montageTagSticker = montageFeedbackOverlay.A0D;
                                    if (montageTagSticker != null) {
                                        GraphQLStringDefUtil graphQLStringDefUtilA002 = GraphQLStringDefUtil.A00();
                                        String str13 = montageTagSticker.A03;
                                        String strAVe = graphQLStringDefUtilA002.AVe("GraphQLStoryOverlayTagType", str13);
                                        if (strAVe.equals("PAGE") || strAVe.equals("LOCATION") || strAVe.equals("PEOPLE")) {
                                            c64zA00 = EJK.A00("StoryOverlayTagSticker");
                                            String str14 = montageTagSticker.A02;
                                            c64zA00.setString("tag_id", str14);
                                            c64zA00.A09(GraphQLStringDefUtil.A00().AVe("GraphQLStoryOverlayTagType", str13), "type");
                                            MontageStickerOverlayBounds montageStickerOverlayBoundsA002 = montageTagSticker.A00();
                                            if (montageStickerOverlayBoundsA002 != null) {
                                                C64Z c64zA005 = C58462jc.A00();
                                                A00(c64zA005, montageStickerOverlayBoundsA002);
                                                c64zA00.setTree("bounds", (Tree) c64zA005.A01());
                                            }
                                            TreeBuilderJNI treeBuilderJNIA0T14 = ECF.A0T(C58482jf.A00(), C64Z.class, "User", 1332447303);
                                            ECF.A1O(treeBuilderJNIA0T14, str14);
                                            treeA01 = ECH.A0C(treeBuilderJNIA0T14, "name", montageTagSticker.A01, 1332447303);
                                            str = "profile";
                                        }
                                    } else {
                                        MontageBloksSticker montageBloksSticker = montageFeedbackOverlay.A01;
                                        if (montageBloksSticker != null) {
                                            c64zA00 = EJK.A00("StoryOverlayBloksSticker");
                                            GraphQLStringDefUtil graphQLStringDefUtilA003 = GraphQLStringDefUtil.A00();
                                            String str15 = montageBloksSticker.A01;
                                            if (str15 == null) {
                                                str15 = "";
                                            }
                                            c64zA00.A09(graphQLStringDefUtilA003.AVe("GraphQLStoryOverlayBloksStickerStyle", str15), "bloks_sticker_style");
                                            c64zA00.setString("bloks_payload", montageBloksSticker.A00);
                                            montageStickerOverlayBoundsA00 = montageBloksSticker.A00();
                                        } else {
                                            MontageChannelSticker montageChannelSticker = montageFeedbackOverlay.A02;
                                            if (montageChannelSticker != null) {
                                                c64zA00 = EJK.A00("StoryOverlayChannelSticker");
                                                c64zA00.setString("thread_id", montageChannelSticker.A03);
                                                c64zA00.setString("thread_name", montageChannelSticker.A04);
                                                c64zA00.setString("thread_description", montageChannelSticker.A02);
                                                c64zA00.setString("thread_picture_url", montageChannelSticker.A05);
                                                Integer num = montageChannelSticker.A01;
                                                if (num != null) {
                                                    c64zA00.A07("thread_member_count", num.intValue());
                                                }
                                                montageStickerOverlayBoundsA00 = montageChannelSticker.A00();
                                            } else {
                                                MontageCommunitySticker montageCommunitySticker = montageFeedbackOverlay.A03;
                                                if (montageCommunitySticker != null) {
                                                    c64zA00 = EJK.A00("XFBStoryOverlayCommunitySticker");
                                                    c64zA00.setTree("community", ECH.A0C(ECF.A0T(C58482jf.A00(), C64Z.class, "MessengerCommunity", -1944712356), "share_link", montageCommunitySticker.A01, -1944712356));
                                                    montageStickerOverlayBoundsA00 = montageCommunitySticker.A00();
                                                } else {
                                                    MontageResharedFbShortsSticker montageResharedFbShortsSticker = montageFeedbackOverlay.A0B;
                                                    if (montageResharedFbShortsSticker != null) {
                                                        c64zA00 = EJK.A00("StoryOverlayResharedFbShortsSticker");
                                                        c64zA00.setString("url", montageResharedFbShortsSticker.A00);
                                                        montageStickerOverlayBoundsA00 = montageResharedFbShortsSticker.A00();
                                                    } else {
                                                        MontageAddYoursSticker montageAddYoursSticker = montageFeedbackOverlay.A00;
                                                        if (montageAddYoursSticker != null) {
                                                            result = montageAddYoursSticker.A00;
                                                            Preconditions.checkNotNull(result);
                                                        } else {
                                                            MontageMusicSticker montageMusicSticker = montageFeedbackOverlay.A08;
                                                            if (montageMusicSticker != null) {
                                                                c64zA00 = EJK.A00("StoryOverlayMusicSticker");
                                                                montageStickerOverlayBoundsA00 = montageMusicSticker.A03;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                C64Z c64zA006 = C58462jc.A00();
                                c64zA006.A06("x", montageStickerOverlayBoundsA00.A00);
                                c64zA006.A06("y", montageStickerOverlayBoundsA00.A01);
                                c64zA006.A06(Property.ICON_TEXT_FIT_WIDTH, montageStickerOverlayBoundsA00.A04);
                                c64zA006.A06(Property.ICON_TEXT_FIT_HEIGHT, montageStickerOverlayBoundsA00.A02);
                                c64zA006.A06("rotation", montageStickerOverlayBoundsA00.A03);
                                treeA01 = c64zA006.A01();
                                str = "bounds";
                            }
                        }
                        c64zA00.setTree(str, treeA01);
                        result = c64zA00.getResult(EJK.class, 431007235);
                    }
                    if (result == null) {
                    }
                }
            }
        }
        ImmutableList immutableListBuild = builder.build();
        this.A04 = immutableListBuild;
        return immutableListBuild;
    }

    @Override // p000X.InterfaceC36408HRi
    public GD2 AwC() {
        ImmutableList immutableList;
        HT4 ht4A0G;
        String strA0o;
        HT4 ht4A0J;
        String strA0k;
        HT4 ht4A0J2;
        String strA0k2;
        HT4 ht4A0Q;
        String strA0n;
        String strA0k3;
        GD2 gd2 = this.A02;
        if (gd2 != null) {
            return gd2;
        }
        MontageMetadata montageMetadata = this.A01.A0A;
        String str = null;
        if (montageMetadata == null || (immutableList = montageMetadata.A0A) == null || immutableList.isEmpty() || (strA0o = (ht4A0G = AbstractC165607oQ.A0G(immutableList, 0)).A0o()) == null || (ht4A0J = C18N.A0J(ht4A0G, C58462jc.class, -896505829, 620886187)) == null || (strA0k = ht4A0J.A0k()) == null || (ht4A0J2 = C18N.A0J(ht4A0G, C58462jc.class, 281035123, 35134020)) == null || (strA0k2 = ht4A0J2.A0k()) == null) {
            return null;
        }
        int iA04 = 0;
        int iA05 = 0;
        String strA0t = null;
        String strA0t2 = null;
        String strA0t3 = null;
        String str2 = null;
        HT4 ht4A0J3 = C18N.A0J(ht4A0G, C58462jc.class, -1724546052, -1247889134);
        if (ht4A0J3 != null && (strA0k3 = ht4A0J3.A0k()) != null) {
            str2 = strA0k3;
        }
        HT4 ht4A0J4 = C18N.A0J(ht4A0G, C58462jc.class, 103772132, 1758109738);
        if (ht4A0J4 != null && (ht4A0Q = ECF.A0Q(ht4A0J4, C58462jc.class, 1974585833)) != null && (strA0n = ht4A0Q.A0n()) != null) {
            str = strA0n;
            iA04 = AbstractC165607oQ.A04(ht4A0Q);
            iA05 = AbstractC165607oQ.A05(ht4A0Q);
        }
        ImmutableList immutableListA0c = ht4A0G.A0c(1843998832, C58462jc.class, 1153377331);
        if (C0DB.A00(immutableListA0c)) {
            HT4 ht4A0G2 = AbstractC165607oQ.A0G(immutableListA0c, 0);
            strA0t3 = ht4A0G2.A0t(1108410966);
            strA0t2 = ht4A0G2.A0t(1806572395);
            strA0t = ht4A0G2.A0t(-122581701);
        }
        GD2 gd22 = new GD2(str, strA0t, strA0t2, strA0t3, str2, strA0k, strA0k2, strA0o, iA04, iA05);
        this.A02 = gd22;
        return gd22;
    }

    @Override // p000X.InterfaceC36408HRi
    public EIM AyG() {
        return (EIM) this.A07.get();
    }

    @Override // p000X.InterfaceC36408HRi
    public StoryCardTextModel BIc() {
        C30662EZx c30662EZx;
        TreeBuilderJNI treeBuilderJNI;
        Tree result;
        if (this.A03 == null) {
            MontageCard montageCard = this.A01;
            MontageMetadata montageMetadata = montageCard.A0A;
            if (montageMetadata != null) {
                C30662EZx c30662EZx2 = montageMetadata.A01;
                Object obj = HTY.A01;
                if (c30662EZx2 == null) {
                    c30662EZx = null;
                } else {
                    if (c30662EZx2.isValidGraphServicesJNIModel()) {
                        result = c30662EZx2.reinterpret(C30662EZx.class, 1530798005);
                    } else {
                        if ((c30662EZx2 instanceof Tree) && c30662EZx2.isValidGraphServicesJNIModel() && (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("TextFormatMetadata", C64Z.class, 1530798005, c30662EZx2)) != null) {
                            result = treeBuilderJNI.getResult(C30662EZx.class, 1530798005);
                        }
                        c30662EZx = null;
                    }
                    c30662EZx = (C30662EZx) result;
                }
            } else {
                c30662EZx = null;
            }
            if (EIF.A01(montageCard.A0J) && A02(this)) {
                return null;
            }
            String str = montageCard.A0M;
            if (!TextUtils.isEmpty(str)) {
                C2N6.A07(str, "text");
                this.A03 = new StoryCardTextModel(c30662EZx, str, AnonymousClass001.A1T(c30662EZx));
            }
        }
        return this.A03;
    }
}
