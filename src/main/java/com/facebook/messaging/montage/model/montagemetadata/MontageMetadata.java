package com.facebook.messaging.montage.model.montagemetadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.montage.forked.viewer.model.InlineActivityInfo;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C30661EZw;
import p000X.C30662EZx;
import p000X.C30663EZy;
import p000X.C31442Emh;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C61592qo;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.G6A;
import p000X.NQ3;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes2.dex */
public final class MontageMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(53);
    public final C30661EZw A00;
    public final C30662EZx A01;
    public final InlineActivityInfo A02;
    public final StoryBackgroundInfo A03;
    public final MontageActorInfo A04;
    public final MontageStoryLocationData A05;
    public final C31442Emh A06;
    public final ImmutableList A07;
    public final ImmutableList A08;
    public final ImmutableList A09;
    public final ImmutableList A0A;
    public final Boolean A0B;
    public final Float A0C;
    public final Float A0D;
    public final Long A0E;
    public final Long A0F;
    public final Long A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;

    /* loaded from: classes7.dex */
    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:133:0x0018 A[Catch: Exception -> 0x0287, TryCatch #0 {Exception -> 0x0287, blocks: (B:129:0x0005, B:131:0x000d, B:132:0x0015, B:133:0x0018, B:137:0x0025, B:139:0x002d, B:140:0x0036, B:142:0x003e, B:143:0x0045, B:145:0x004d, B:146:0x0056, B:148:0x005e, B:149:0x0065, B:151:0x006d, B:152:0x0078, B:154:0x0080, B:155:0x0087, B:157:0x008f, B:158:0x0096, B:160:0x009e, B:161:0x00a6, B:163:0x00ae, B:164:0x00b6, B:166:0x00be, B:167:0x00ca, B:169:0x00d2, B:170:0x00da, B:172:0x00e2, B:173:0x00ea, B:175:0x00f2, B:176:0x00fe, B:178:0x0106, B:179:0x0112, B:181:0x011a, B:182:0x0122, B:184:0x012a, B:186:0x0136, B:187:0x013d, B:188:0x013e, B:190:0x0146, B:191:0x014e, B:193:0x0156, B:194:0x015e, B:196:0x0166, B:197:0x0172, B:199:0x017a, B:200:0x0182, B:202:0x018a, B:203:0x0192, B:205:0x019a, B:206:0x01a2, B:208:0x01aa, B:209:0x01b6, B:211:0x01be, B:212:0x01c6, B:214:0x01ce, B:215:0x01da, B:217:0x01e2, B:218:0x01ee, B:220:0x01f6, B:221:0x0202, B:223:0x020a, B:224:0x0212, B:226:0x021a, B:227:0x0226, B:229:0x022e, B:230:0x0236, B:232:0x023e, B:233:0x0246, B:235:0x024e, B:236:0x0256, B:238:0x025e, B:239:0x0266, B:241:0x026e, B:134:0x001b), top: B:247:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            G6A g6a = new G6A();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2077023236:
                                if (!strA1q.equals("montage_x_ray_smart_feature")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, MontageXRaySmartFeature.class);
                                    g6a.A07 = immutableListA01;
                                    C2N6.A07(immutableListA01, C18M.A00(492));
                                    break;
                                }
                            case -1988814966:
                                if (strA1q.equals("montage_original_data_id")) {
                                    g6a.A0L = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1956965529:
                                if (strA1q.equals("can_show_story_in_thread")) {
                                    g6a.A0R = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1294833533:
                                if (strA1q.equals("can_report")) {
                                    g6a.A0Q = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1082904102:
                                if (strA1q.equals("should_show_in_tray")) {
                                    g6a.A0X = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1071752347:
                                if (strA1q.equals("text_format_metadata")) {
                                    g6a.A01 = (C30662EZx) AbstractC39481nm.A03(abstractC78133k5, c4mv, C30662EZx.class);
                                    break;
                                }
                                break;
                            case -1032493414:
                                if (strA1q.equals("montage_message_type")) {
                                    g6a.A0K = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -960432552:
                                if (strA1q.equals("montage_objectionable_content_info")) {
                                    g6a.A06 = (C31442Emh) AbstractC39481nm.A03(abstractC78133k5, c4mv, C31442Emh.class);
                                    break;
                                }
                                break;
                            case -775506228:
                                if (strA1q.equals("activity_description")) {
                                    g6a.A00 = (C30661EZw) AbstractC39481nm.A03(abstractC78133k5, c4mv, C30661EZw.class);
                                    break;
                                }
                                break;
                            case -709951264:
                                if (strA1q.equals("montage_actor_info")) {
                                    g6a.A04 = (MontageActorInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, MontageActorInfo.class);
                                    break;
                                }
                                break;
                            case -492033556:
                                if (strA1q.equals("encoded_id")) {
                                    g6a.A0H = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -476980957:
                                if (strA1q.equals("metadata_from_omnistore")) {
                                    g6a.A0B = (Boolean) AbstractC39481nm.A03(abstractC78133k5, c4mv, Boolean.class);
                                    break;
                                }
                                break;
                            case -376233884:
                                if (strA1q.equals("is_unread")) {
                                    g6a.A0W = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -126620376:
                                if (strA1q.equals("can_mute")) {
                                    g6a.A0O = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 185017562:
                                if (strA1q.equals("legacy_thread_key_id")) {
                                    g6a.A0E = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 206656509:
                                if (strA1q.equals("bucket_score")) {
                                    g6a.A0C = (Float) AbstractC39481nm.A03(abstractC78133k5, c4mv, Float.class);
                                    break;
                                }
                                break;
                            case 298123659:
                                if (strA1q.equals("is_delivery_logging_enabled")) {
                                    g6a.A0U = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 373873083:
                                if (strA1q.equals("can_reply")) {
                                    g6a.A0P = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 417210788:
                                if (strA1q.equals("reshare_intents")) {
                                    ImmutableList immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                                    g6a.A08 = immutableListA012;
                                    if (immutableListA012 == null) {
                                        C2N6.A07(immutableListA012, "reshareIntents");
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                break;
                            case 472834883:
                                if (strA1q.equals("has_long_text_metadata")) {
                                    g6a.A0S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 478518140:
                                if (strA1q.equals("story_viewer_background_info")) {
                                    g6a.A03 = (StoryBackgroundInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, StoryBackgroundInfo.class);
                                    break;
                                }
                                break;
                            case 492543234:
                                if (strA1q.equals("montage_story_location_data")) {
                                    g6a.A05 = (MontageStoryLocationData) AbstractC39481nm.A03(abstractC78133k5, c4mv, MontageStoryLocationData.class);
                                    break;
                                }
                                break;
                            case 680364845:
                                if (strA1q.equals("feed_encoded_id")) {
                                    g6a.A0I = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 881838197:
                                if (strA1q.equals("story_play_duration")) {
                                    g6a.A0F = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1090794272:
                                if (strA1q.equals("integrity_score")) {
                                    g6a.A0D = (Float) AbstractC39481nm.A03(abstractC78133k5, c4mv, Float.class);
                                    break;
                                }
                                break;
                            case 1259002733:
                                if (strA1q.equals("has_media_text")) {
                                    g6a.A0T = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1261153850:
                                if (strA1q.equals("original_post_permalink")) {
                                    g6a.A0N = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1278858501:
                                if (strA1q.equals("text_format_preset_id")) {
                                    g6a.A0G = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1419219041:
                                if (strA1q.equals("media_caption_text")) {
                                    g6a.A0J = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1469264056:
                                if (strA1q.equals("inline_activity_info")) {
                                    g6a.A02 = (InlineActivityInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InlineActivityInfo.class);
                                    break;
                                }
                                break;
                            case 1592568317:
                                if (strA1q.equals("montage_story_url")) {
                                    g6a.A0M = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1696201478:
                                if (strA1q.equals("share_story_attachments")) {
                                    g6a.A0A = AbstractC39481nm.A01(abstractC78133k5, c4mv, C30663EZy.class);
                                    break;
                                }
                                break;
                            case 2001471417:
                                if (strA1q.equals("is_my_montage")) {
                                    g6a.A0V = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2022463996:
                                if (strA1q.equals("share_attachment_ids")) {
                                    g6a.A09 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Long.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageMetadata.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MontageMetadata(g6a);
        }
    }

    /* loaded from: classes7.dex */
    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageMetadata montageMetadata = (MontageMetadata) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageMetadata.A00, "activity_description");
            AbstractC39481nm.A0B(c4mk, montageMetadata.A0C, "bucket_score");
            boolean z = montageMetadata.A0O;
            c4mk.A16("can_mute");
            c4mk.A1D(z);
            boolean z2 = montageMetadata.A0P;
            c4mk.A16("can_reply");
            c4mk.A1D(z2);
            boolean z3 = montageMetadata.A0Q;
            c4mk.A16("can_report");
            c4mk.A1D(z3);
            boolean z4 = montageMetadata.A0R;
            c4mk.A16("can_show_story_in_thread");
            c4mk.A1D(z4);
            AbstractC39481nm.A0E(c4mk, "encoded_id", montageMetadata.A0H);
            AbstractC39481nm.A0E(c4mk, "feed_encoded_id", montageMetadata.A0I);
            boolean z5 = montageMetadata.A0S;
            c4mk.A16("has_long_text_metadata");
            c4mk.A1D(z5);
            boolean z6 = montageMetadata.A0T;
            c4mk.A16("has_media_text");
            c4mk.A1D(z6);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageMetadata.A02, "inline_activity_info");
            AbstractC39481nm.A0B(c4mk, montageMetadata.A0D, "integrity_score");
            boolean z7 = montageMetadata.A0U;
            c4mk.A16("is_delivery_logging_enabled");
            c4mk.A1D(z7);
            boolean z8 = montageMetadata.A0V;
            c4mk.A16("is_my_montage");
            c4mk.A1D(z8);
            boolean z9 = montageMetadata.A0W;
            c4mk.A16("is_unread");
            c4mk.A1D(z9);
            AbstractC39481nm.A0D(c4mk, montageMetadata.A0E, "legacy_thread_key_id");
            AbstractC39481nm.A0E(c4mk, "media_caption_text", montageMetadata.A0J);
            AbstractC39481nm.A09(c4mk, montageMetadata.A0B, "metadata_from_omnistore");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageMetadata.A04, "montage_actor_info");
            AbstractC39481nm.A0E(c4mk, "montage_message_type", montageMetadata.A0K);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageMetadata.A06, "montage_objectionable_content_info");
            AbstractC39481nm.A0E(c4mk, "montage_original_data_id", montageMetadata.A0L);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageMetadata.A05, "montage_story_location_data");
            AbstractC39481nm.A0E(c4mk, "montage_story_url", montageMetadata.A0M);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "montage_x_ray_smart_feature", montageMetadata.A07);
            AbstractC39481nm.A0E(c4mk, "original_post_permalink", montageMetadata.A0N);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "reshare_intents", montageMetadata.A08);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "share_attachment_ids", montageMetadata.A09);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "share_story_attachments", montageMetadata.A0A);
            boolean z10 = montageMetadata.A0X;
            c4mk.A16("should_show_in_tray");
            c4mk.A1D(z10);
            AbstractC39481nm.A0D(c4mk, montageMetadata.A0F, "story_play_duration");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageMetadata.A03, "story_viewer_background_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageMetadata.A01, "text_format_metadata");
            AbstractC39481nm.A0D(c4mk, montageMetadata.A0G, "text_format_preset_id");
            c4mk.A0j();
        }
    }

    public MontageMetadata(C30661EZw c30661EZw, C30662EZx c30662EZx, InlineActivityInfo inlineActivityInfo, StoryBackgroundInfo storyBackgroundInfo, MontageActorInfo montageActorInfo, MontageStoryLocationData montageStoryLocationData, C31442Emh c31442Emh, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, Boolean bool, Float f, Float f2, Long l, Long l2, Long l3, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.A00 = c30661EZw;
        this.A0C = f;
        this.A0O = z;
        this.A0P = z2;
        this.A0Q = z3;
        this.A0R = z4;
        this.A0H = str;
        this.A0I = str2;
        this.A0S = z5;
        this.A0T = z6;
        this.A02 = inlineActivityInfo;
        this.A0D = f2;
        this.A0U = z7;
        this.A0V = z8;
        this.A0W = z9;
        this.A0E = l;
        this.A0J = str3;
        this.A0B = bool;
        this.A04 = montageActorInfo;
        this.A0K = str4;
        this.A06 = c31442Emh;
        this.A0L = str5;
        this.A05 = montageStoryLocationData;
        this.A0M = str6;
        if (immutableList != null) {
            this.A07 = immutableList;
            this.A0N = str7;
            if (immutableList2 != null) {
                this.A08 = immutableList2;
                this.A09 = immutableList3;
                this.A0A = immutableList4;
                this.A0X = z10;
                this.A0F = l2;
                this.A03 = storyBackgroundInfo;
                this.A01 = c30662EZx;
                this.A0G = l3;
                return;
            }
            C2N6.A07(immutableList2, "reshareIntents");
        } else {
            C2N6.A07(immutableList, "montageXRaySmartFeature");
        }
        throw C0RU.createAndThrow();
    }

    public MontageMetadata(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = (C30661EZw) NQ3.A01(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0C = null;
        } else {
            this.A0C = Float.valueOf(parcel.readFloat());
        }
        this.A0O = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A0P = C18P.A1T(parcel);
        this.A0Q = C18P.A1T(parcel);
        this.A0R = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A0H = null;
        } else {
            this.A0H = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0I = null;
        } else {
            this.A0I = parcel.readString();
        }
        this.A0S = C18P.A1T(parcel);
        this.A0T = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A02 = null;
        } else {
            this.A02 = (InlineActivityInfo) InlineActivityInfo.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0D = null;
        } else {
            this.A0D = Float.valueOf(parcel.readFloat());
        }
        this.A0U = C18P.A1T(parcel);
        this.A0V = C18P.A1T(parcel);
        this.A0W = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A0E = null;
        } else {
            this.A0E = C18O.A0a(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0J = null;
        } else {
            this.A0J = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0B = null;
        } else {
            this.A0B = Boolean.valueOf(C18P.A1T(parcel));
        }
        if (parcel.readInt() == 0) {
            this.A04 = null;
        } else {
            this.A04 = (MontageActorInfo) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0K = null;
        } else {
            this.A0K = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A06 = null;
        } else {
            this.A06 = (C31442Emh) NQ3.A01(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0L = null;
        } else {
            this.A0L = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A05 = null;
        } else {
            this.A05 = (MontageStoryLocationData) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0M = null;
        } else {
            this.A0M = parcel.readString();
        }
        int i = parcel.readInt();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        int iA01 = 0;
        while (iA01 < i) {
            iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
        }
        this.A07 = ImmutableList.copyOf((Collection) arrayListA0u);
        if (parcel.readInt() == 0) {
            this.A0N = null;
        } else {
            this.A0N = parcel.readString();
        }
        int i2 = parcel.readInt();
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(i2);
        int iA02 = 0;
        while (iA02 < i2) {
            iA02 = C18O.A02(parcel, arrayListA0u2, iA02);
        }
        this.A08 = ImmutableList.copyOf((Collection) arrayListA0u2);
        if (parcel.readInt() == 0) {
            this.A09 = null;
        } else {
            int i3 = parcel.readInt();
            ArrayList arrayListA0u3 = AnonymousClass001.A0u(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayListA0u3.add(C18O.A0a(parcel));
            }
            this.A09 = ImmutableList.copyOf((Collection) arrayListA0u3);
        }
        if (parcel.readInt() == 0) {
            this.A0A = null;
        } else {
            this.A0A = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
        }
        this.A0X = parcel.readInt() == 1;
        if (parcel.readInt() == 0) {
            this.A0F = null;
        } else {
            this.A0F = C18O.A0a(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = (StoryBackgroundInfo) StoryBackgroundInfo.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = (C30662EZx) NQ3.A01(parcel);
        }
        this.A0G = parcel.readInt() != 0 ? C18O.A0a(parcel) : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageMetadata) {
                MontageMetadata montageMetadata = (MontageMetadata) obj;
                if (!C24750yX.areEqual(this.A00, montageMetadata.A00) || !C24750yX.areEqual(this.A0C, montageMetadata.A0C) || this.A0O != montageMetadata.A0O || this.A0P != montageMetadata.A0P || this.A0Q != montageMetadata.A0Q || this.A0R != montageMetadata.A0R || !C24750yX.areEqual(this.A0H, montageMetadata.A0H) || !C24750yX.areEqual(this.A0I, montageMetadata.A0I) || this.A0S != montageMetadata.A0S || this.A0T != montageMetadata.A0T || !C24750yX.areEqual(this.A02, montageMetadata.A02) || !C24750yX.areEqual(this.A0D, montageMetadata.A0D) || this.A0U != montageMetadata.A0U || this.A0V != montageMetadata.A0V || this.A0W != montageMetadata.A0W || !C24750yX.areEqual(this.A0E, montageMetadata.A0E) || !C24750yX.areEqual(this.A0J, montageMetadata.A0J) || !C24750yX.areEqual(this.A0B, montageMetadata.A0B) || !C24750yX.areEqual(this.A04, montageMetadata.A04) || !C24750yX.areEqual(this.A0K, montageMetadata.A0K) || !C24750yX.areEqual(this.A06, montageMetadata.A06) || !C24750yX.areEqual(this.A0L, montageMetadata.A0L) || !C24750yX.areEqual(this.A05, montageMetadata.A05) || !C24750yX.areEqual(this.A0M, montageMetadata.A0M) || !C24750yX.areEqual(this.A07, montageMetadata.A07) || !C24750yX.areEqual(this.A0N, montageMetadata.A0N) || !C24750yX.areEqual(this.A08, montageMetadata.A08) || !C24750yX.areEqual(this.A09, montageMetadata.A09) || !C24750yX.areEqual(this.A0A, montageMetadata.A0A) || this.A0X != montageMetadata.A0X || !C24750yX.areEqual(this.A0F, montageMetadata.A0F) || !C24750yX.areEqual(this.A03, montageMetadata.A03) || !C24750yX.areEqual(this.A01, montageMetadata.A01) || !C24750yX.areEqual(this.A0G, montageMetadata.A0G)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0G, C2N6.A04(this.A01, C2N6.A04(this.A03, C2N6.A04(this.A0F, C2N6.A02(C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A0N, C2N6.A04(this.A07, C2N6.A04(this.A0M, C2N6.A04(this.A05, C2N6.A04(this.A0L, C2N6.A04(this.A06, C2N6.A04(this.A0K, C2N6.A04(this.A04, C2N6.A04(this.A0B, C2N6.A04(this.A0J, C2N6.A04(this.A0E, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0D, C2N6.A04(this.A02, C2N6.A02(C2N6.A02(C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0C, C2N6.A03(this.A00)), this.A0O), this.A0P), this.A0Q), this.A0R))), this.A0S), this.A0T))), this.A0U), this.A0V), this.A0W))))))))))))))), this.A0X)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C30661EZw c30661EZw = this.A00;
        if (c30661EZw == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, c30661EZw);
        }
        Float f = this.A0C;
        if (f == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f.floatValue());
        }
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        C18P.A10(parcel, this.A0H);
        C18P.A10(parcel, this.A0I);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeInt(this.A0T ? 1 : 0);
        InlineActivityInfo inlineActivityInfo = this.A02;
        if (inlineActivityInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inlineActivityInfo.writeToParcel(parcel, i);
        }
        Float f2 = this.A0D;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f2.floatValue());
        }
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        C18P.A0z(parcel, this.A0E);
        C18P.A10(parcel, this.A0J);
        Boolean bool = this.A0B;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        C18P.A0w(parcel, this.A04, i);
        C18P.A10(parcel, this.A0K);
        C31442Emh c31442Emh = this.A06;
        if (c31442Emh == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, c31442Emh);
        }
        C18P.A10(parcel, this.A0L);
        C18P.A0w(parcel, this.A05, i);
        C18P.A10(parcel, this.A0M);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A07);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((MontageXRaySmartFeature) c4ggA0a.next(), i);
        }
        C18P.A10(parcel, this.A0N);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A08);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        ImmutableList immutableList = this.A09;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a3 = C18P.A0a(parcel, immutableList);
            while (c4ggA0a3.hasNext()) {
                parcel.writeLong(AnonymousClass001.A07(c4ggA0a3.next()));
            }
        }
        ImmutableList immutableList2 = this.A0A;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A0A(parcel, immutableList2);
        }
        parcel.writeInt(this.A0X ? 1 : 0);
        C18P.A0z(parcel, this.A0F);
        StoryBackgroundInfo storyBackgroundInfo = this.A03;
        if (storyBackgroundInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            storyBackgroundInfo.writeToParcel(parcel, i);
        }
        C30662EZx c30662EZx = this.A01;
        if (c30662EZx == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, c30662EZx);
        }
        Long l = this.A0G;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }

    public MontageMetadata(G6A g6a) {
        this.A00 = g6a.A00;
        this.A0C = g6a.A0C;
        this.A0O = g6a.A0O;
        this.A0P = g6a.A0P;
        this.A0Q = g6a.A0Q;
        this.A0R = g6a.A0R;
        this.A0H = g6a.A0H;
        this.A0I = g6a.A0I;
        this.A0S = g6a.A0S;
        this.A0T = g6a.A0T;
        this.A02 = g6a.A02;
        this.A0D = g6a.A0D;
        this.A0U = g6a.A0U;
        this.A0V = g6a.A0V;
        this.A0W = g6a.A0W;
        this.A0E = g6a.A0E;
        this.A0J = g6a.A0J;
        this.A0B = g6a.A0B;
        this.A04 = g6a.A04;
        this.A0K = g6a.A0K;
        this.A06 = g6a.A06;
        this.A0L = g6a.A0L;
        this.A05 = g6a.A05;
        this.A0M = g6a.A0M;
        ImmutableList immutableList = g6a.A07;
        String str = "montageXRaySmartFeature";
        if (immutableList != null) {
            this.A07 = immutableList;
            this.A0N = g6a.A0N;
            immutableList = g6a.A08;
            str = "reshareIntents";
            if (immutableList != null) {
                this.A08 = immutableList;
                this.A09 = g6a.A09;
                this.A0A = g6a.A0A;
                this.A0X = g6a.A0X;
                this.A0F = g6a.A0F;
                this.A03 = g6a.A03;
                this.A01 = g6a.A01;
                this.A0G = g6a.A0G;
                return;
            }
        }
        C2N6.A07(immutableList, str);
        throw C0RU.createAndThrow();
    }
}
