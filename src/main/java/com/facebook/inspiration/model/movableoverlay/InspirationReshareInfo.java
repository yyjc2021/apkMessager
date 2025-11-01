package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.events.story.ipc.EventsInspirationConfiguration;
import com.facebook.groups.share.api.config.GroupInspirationConfiguration;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import p000X.PhX;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationReshareInfo implements Parcelable {
    public static volatile PhX A0H;
    public static volatile InspirationReshareBackgroundCreationInfo A0I;
    public static volatile InspirationOverlayPosition A0J;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(69);
    public EventsInspirationConfiguration A00;
    public GroupInspirationConfiguration A01;
    public PhX A02;
    public InspirationAnswerReshareInfo A03;
    public InspirationChannelMessageReshareInfo A04;
    public InspirationChannelReshareInfo A05;
    public InspirationCommunityReshareInfo A06;
    public InspirationFundraiserReshareInfo A07;
    public InspirationGroupEntityReshareInfo A08;
    public InspirationPostAndStoryReshareInfo A09;
    public InspirationReshareBackgroundCreationInfo A0A;
    public InspirationStaticStickerReshareInfo A0B;
    public InspirationOverlayPosition A0C;
    public Set A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x002f A[Catch: Exception -> 0x0178, TryCatch #0 {Exception -> 0x0178, blocks: (B:3:0x0018, B:5:0x0022, B:6:0x002c, B:7:0x002f, B:11:0x003c, B:13:0x0044, B:44:0x00f9, B:14:0x0053, B:16:0x005b, B:17:0x0064, B:19:0x006c, B:20:0x0071, B:22:0x0079, B:23:0x0082, B:25:0x008a, B:26:0x0093, B:28:0x009b, B:29:0x00a4, B:31:0x00ac, B:32:0x00b6, B:34:0x00bc, B:35:0x00c8, B:37:0x00d0, B:38:0x00d6, B:40:0x00de, B:41:0x00e4, B:43:0x00ec, B:45:0x0101, B:47:0x0109, B:48:0x0113, B:50:0x011b, B:51:0x0125, B:53:0x012d, B:54:0x0137, B:56:0x013f, B:57:0x0149, B:59:0x0151, B:8:0x0032), top: B:65:0x0018 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            InspirationReshareBackgroundCreationInfo inspirationReshareBackgroundCreationInfo = null;
            boolean zA1S = false;
            EventsInspirationConfiguration eventsInspirationConfiguration = null;
            GroupInspirationConfiguration groupInspirationConfiguration = null;
            InspirationAnswerReshareInfo inspirationAnswerReshareInfo = null;
            InspirationChannelMessageReshareInfo inspirationChannelMessageReshareInfo = null;
            InspirationChannelReshareInfo inspirationChannelReshareInfo = null;
            InspirationCommunityReshareInfo inspirationCommunityReshareInfo = null;
            InspirationFundraiserReshareInfo inspirationFundraiserReshareInfo = null;
            InspirationGroupEntityReshareInfo inspirationGroupEntityReshareInfo = null;
            InspirationPostAndStoryReshareInfo inspirationPostAndStoryReshareInfo = null;
            InspirationStaticStickerReshareInfo inspirationStaticStickerReshareInfo = null;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            PhX phX = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2030994180:
                                if (strA0q.equals("sticker_type")) {
                                    phX = (PhX) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhX.class);
                                    str = "stickerType";
                                    C2N6.A07(phX, "stickerType");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -1919123488:
                                if (!strA0q.equals("inspiration_fundraiser_reshare_info")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    inspirationFundraiserReshareInfo = (InspirationFundraiserReshareInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationFundraiserReshareInfo.class);
                                    break;
                                }
                            case -1829911888:
                                if (strA0q.equals("is_eligible_for_news_feed_destination")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1747435363:
                                if (strA0q.equals("inspiration_post_and_story_reshare_info")) {
                                    inspirationPostAndStoryReshareInfo = (InspirationPostAndStoryReshareInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationPostAndStoryReshareInfo.class);
                                    break;
                                }
                                break;
                            case -1353321204:
                                if (strA0q.equals("inspiration_community_reshare_info")) {
                                    inspirationCommunityReshareInfo = (InspirationCommunityReshareInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationCommunityReshareInfo.class);
                                    break;
                                }
                                break;
                            case -1258197829:
                                if (strA0q.equals("events_inspiration_configuration")) {
                                    eventsInspirationConfiguration = (EventsInspirationConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, EventsInspirationConfiguration.class);
                                    break;
                                }
                                break;
                            case -759797846:
                                if (strA0q.equals("inspiration_channel_message_reshare_info")) {
                                    inspirationChannelMessageReshareInfo = (InspirationChannelMessageReshareInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationChannelMessageReshareInfo.class);
                                    break;
                                }
                                break;
                            case -561815496:
                                if (AbstractC44813L6s.A1R(strA0q)) {
                                    inspirationOverlayPositionA0M = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                                    str = "overlayPosition";
                                    C2N6.A07(inspirationOverlayPositionA0M, "overlayPosition");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -189472011:
                                if (strA0q.equals("disable_rotation")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -15296327:
                                if (strA0q.equals("is_eligible_for_messenger_destination")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 180527293:
                                if (strA0q.equals("background_creation_info")) {
                                    inspirationReshareBackgroundCreationInfo = (InspirationReshareBackgroundCreationInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationReshareBackgroundCreationInfo.class);
                                    str = "backgroundCreationInfo";
                                    C2N6.A07(inspirationReshareBackgroundCreationInfo, "backgroundCreationInfo");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 245209992:
                                if (strA0q.equals("inspiration_group_entity_reshare_info")) {
                                    inspirationGroupEntityReshareInfo = (InspirationGroupEntityReshareInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationGroupEntityReshareInfo.class);
                                    break;
                                }
                                break;
                            case 927395489:
                                if (strA0q.equals("group_inspiration_configuration")) {
                                    groupInspirationConfiguration = (GroupInspirationConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, GroupInspirationConfiguration.class);
                                    break;
                                }
                                break;
                            case 1278581133:
                                if (strA0q.equals("inspiration_answer_reshare_info")) {
                                    inspirationAnswerReshareInfo = (InspirationAnswerReshareInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationAnswerReshareInfo.class);
                                    break;
                                }
                                break;
                            case 1375992690:
                                if (strA0q.equals("inspiration_channel_reshare_info")) {
                                    inspirationChannelReshareInfo = (InspirationChannelReshareInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationChannelReshareInfo.class);
                                    break;
                                }
                                break;
                            case 1554536607:
                                if (strA0q.equals("inspiration_static_sticker_reshare_info")) {
                                    inspirationStaticStickerReshareInfo = (InspirationStaticStickerReshareInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationStaticStickerReshareInfo.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationReshareInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationOverlayPosition inspirationOverlayPosition = inspirationOverlayPositionA0M;
            HashSet hashSet = hashSetA0x;
            InspirationFundraiserReshareInfo inspirationFundraiserReshareInfo2 = inspirationFundraiserReshareInfo;
            return new InspirationReshareInfo(eventsInspirationConfiguration, groupInspirationConfiguration, phX, inspirationAnswerReshareInfo, inspirationChannelMessageReshareInfo, inspirationChannelReshareInfo, inspirationCommunityReshareInfo, inspirationFundraiserReshareInfo2, inspirationGroupEntityReshareInfo, inspirationPostAndStoryReshareInfo, inspirationReshareBackgroundCreationInfo, inspirationStaticStickerReshareInfo, inspirationOverlayPosition, hashSet, zA1S, zA1S2, zA1S3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationReshareInfo inspirationReshareInfo = (InspirationReshareInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A01(), "background_creation_info");
            boolean z = inspirationReshareInfo.A0E;
            c4mk.A16("disable_rotation");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A00, "events_inspiration_configuration");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A01, "group_inspiration_configuration");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A03, "inspiration_answer_reshare_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A04, "inspiration_channel_message_reshare_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A05, "inspiration_channel_reshare_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A06, "inspiration_community_reshare_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A07, "inspiration_fundraiser_reshare_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A08, "inspiration_group_entity_reshare_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A09, "inspiration_post_and_story_reshare_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A0B, "inspiration_static_sticker_reshare_info");
            boolean z2 = inspirationReshareInfo.A0F;
            c4mk.A16("is_eligible_for_messenger_destination");
            c4mk.A1D(z2);
            boolean z3 = inspirationReshareInfo.A0G;
            c4mk.A16("is_eligible_for_news_feed_destination");
            c4mk.A1D(z3);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A02(), "overlay_position");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareInfo.A00(), "sticker_type");
            c4mk.A0j();
        }
    }

    public InspirationReshareInfo(EventsInspirationConfiguration eventsInspirationConfiguration, GroupInspirationConfiguration groupInspirationConfiguration, PhX phX, InspirationAnswerReshareInfo inspirationAnswerReshareInfo, InspirationChannelMessageReshareInfo inspirationChannelMessageReshareInfo, InspirationChannelReshareInfo inspirationChannelReshareInfo, InspirationCommunityReshareInfo inspirationCommunityReshareInfo, InspirationFundraiserReshareInfo inspirationFundraiserReshareInfo, InspirationGroupEntityReshareInfo inspirationGroupEntityReshareInfo, InspirationPostAndStoryReshareInfo inspirationPostAndStoryReshareInfo, InspirationReshareBackgroundCreationInfo inspirationReshareBackgroundCreationInfo, InspirationStaticStickerReshareInfo inspirationStaticStickerReshareInfo, InspirationOverlayPosition inspirationOverlayPosition, Set set, boolean z, boolean z2, boolean z3) {
        this.A0A = inspirationReshareBackgroundCreationInfo;
        this.A0E = z;
        this.A00 = eventsInspirationConfiguration;
        this.A01 = groupInspirationConfiguration;
        this.A03 = inspirationAnswerReshareInfo;
        this.A04 = inspirationChannelMessageReshareInfo;
        this.A05 = inspirationChannelReshareInfo;
        this.A06 = inspirationCommunityReshareInfo;
        this.A07 = inspirationFundraiserReshareInfo;
        this.A08 = inspirationGroupEntityReshareInfo;
        this.A09 = inspirationPostAndStoryReshareInfo;
        this.A0B = inspirationStaticStickerReshareInfo;
        this.A0F = z2;
        this.A0G = z3;
        this.A0C = inspirationOverlayPosition;
        this.A02 = phX;
        this.A0D = Collections.unmodifiableSet(set);
        switch (A00().ordinal()) {
            case 5:
                if (this.A03 == null) {
                    throw AnonymousClass001.A0P("InspirationAnswerReshareInfo needed for Answer sticker type.");
                }
                break;
            case 15:
                if (this.A05 == null) {
                    throw AnonymousClass001.A0P("InspirationChannelReshareInfo needed for Channel sticker type.");
                }
                break;
            case 16:
                if (this.A04 == null) {
                    throw AnonymousClass001.A0P("InspirationChannelMessageReshareInfo needed for Channel Message sticker type.");
                }
                break;
            case 19:
                if (this.A06 == null) {
                    throw AnonymousClass001.A0P("InspirationCommunityReshareInfo needed for Community sticker type.");
                }
                break;
            case 26:
                if (this.A00 == null) {
                    throw AnonymousClass001.A0P("InspirationPostAndStoryReshareInfo needed for Event sticker type.");
                }
                break;
            case 32:
                if (this.A07 == null) {
                    throw AnonymousClass001.A0P("InspirationFundraiserReshareInfo needed for Fundraiser sticker type.");
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                if (this.A08 == null) {
                    throw AnonymousClass001.A0P("InspirationGroupEntityReshareInfo needed for Group sticker type.");
                }
                break;
            case 54:
            case 55:
                if (this.A09 == null) {
                    throw AnonymousClass001.A0P("InspirationPostAndStoryReshareInfo needed for Reshare sticker type.");
                }
                break;
            case 57:
                if (this.A01 == null) {
                    throw AnonymousClass001.A0P("GroupInspirationConfiguration needed for Share Group sticker type.");
                }
                break;
            case 59:
                if (this.A0B == null) {
                    throw AnonymousClass001.A0P("InspirationStaticStickerReshareInfo needed for Static sticker type.");
                }
                break;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PhX A00() {
        if (this.A0D.contains("stickerType")) {
            return this.A02;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = PhX.A0u;
                }
            }
        }
        return A0H;
    }

    public InspirationReshareBackgroundCreationInfo A01() {
        if (this.A0D.contains("backgroundCreationInfo")) {
            return this.A0A;
        }
        if (A0I == null) {
            synchronized (this) {
                if (A0I == null) {
                    A0I = new InspirationReshareBackgroundCreationInfo(null, null, null, AnonymousClass001.A0x(), -1.0f, -1);
                }
            }
        }
        return A0I;
    }

    public InspirationOverlayPosition A02() {
        if (AbstractC44813L6s.A1S(this.A0D)) {
            return this.A0C;
        }
        if (A0J == null) {
            synchronized (this) {
                if (A0J == null) {
                    A0J = AbstractC44814L6t.A0L();
                }
            }
        }
        return A0J;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationReshareInfo) {
                InspirationReshareInfo inspirationReshareInfo = (InspirationReshareInfo) obj;
                if (!C24750yX.areEqual(A01(), inspirationReshareInfo.A01()) || this.A0E != inspirationReshareInfo.A0E || !C24750yX.areEqual(this.A00, inspirationReshareInfo.A00) || !C24750yX.areEqual(this.A01, inspirationReshareInfo.A01) || !C24750yX.areEqual(this.A03, inspirationReshareInfo.A03) || !C24750yX.areEqual(this.A04, inspirationReshareInfo.A04) || !C24750yX.areEqual(this.A05, inspirationReshareInfo.A05) || !C24750yX.areEqual(this.A06, inspirationReshareInfo.A06) || !C24750yX.areEqual(this.A07, inspirationReshareInfo.A07) || !C24750yX.areEqual(this.A08, inspirationReshareInfo.A08) || !C24750yX.areEqual(this.A09, inspirationReshareInfo.A09) || !C24750yX.areEqual(this.A0B, inspirationReshareInfo.A0B) || this.A0F != inspirationReshareInfo.A0F || this.A0G != inspirationReshareInfo.A0G || !C24750yX.areEqual(A02(), inspirationReshareInfo.A02()) || A00() != inspirationReshareInfo.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(A02(), C2N6.A02(C2N6.A02(C2N6.A04(this.A0B, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A02(C2N6.A03(A01()), this.A0E))))))))))), this.A0F), this.A0G));
        return (iA04 * 31) + AbstractC165647oU.A08(A00());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A0A, i);
        parcel.writeInt(this.A0E ? 1 : 0);
        EventsInspirationConfiguration eventsInspirationConfiguration = this.A00;
        if (eventsInspirationConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            eventsInspirationConfiguration.writeToParcel(parcel, i);
        }
        GroupInspirationConfiguration groupInspirationConfiguration = this.A01;
        if (groupInspirationConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            groupInspirationConfiguration.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A03, i);
        C18P.A0w(parcel, this.A04, i);
        C18P.A0w(parcel, this.A05, i);
        C18P.A0w(parcel, this.A06, i);
        C18P.A0w(parcel, this.A07, i);
        C18P.A0w(parcel, this.A08, i);
        C18P.A0w(parcel, this.A09, i);
        C18P.A0w(parcel, this.A0B, i);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        AbstractC44815L6u.A0y(parcel, this.A0C, i);
        C18P.A0x(parcel, this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0D);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
