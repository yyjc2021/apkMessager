package com.facebook.messaging.model.messages;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.magicwords.model.MagicWordRange;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messagemetadata.MessageMetadataAtTextRange;
import com.facebook.messaging.model.mms.MmsData;
import com.facebook.messaging.model.payment.PaymentRequestData;
import com.facebook.messaging.model.payment.PaymentTransactionData;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.montage.model.montagereactions.MontageReactions;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageMetadata;
import com.facebook.messaging.powerups.model.MessagePowerup;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.workchat.threadview.message.subthreadmetadata.WorkChatSubthreadMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.SubsequentSendMetadata;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.businessfeedback.BusinessFeedbackMetadata;
import com.facebook.xapp.messaging.threadview.model.groupedmessages.GroupedMessageForwardMetadata;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.facebook.xapp.messaging.threadview.model.imagine.ImagineMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.facebook.xapp.messaging.threadview.model.mustache.MustacheActionMetadata;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.facebook.xapp.messaging.threadview.model.xma.logging.XmaContentLoggingMetadata;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2A9;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C5QF;
import p000X.C5QH;
import p000X.C5QL;
import p000X.C5Yc;
import p000X.EnumC113175So;
import p000X.EnumC113185Sp;
import p000X.EnumC113895Vy;
import p000X.EnumC114265Ym;
import p000X.InterfaceC114275Yq;
import p000X.InterfaceC22304AjR;
import p000X.NQ3;

/* loaded from: classes4.dex */
public final class Message implements Parcelable {
    public static volatile MessageReactions A2K;
    public static volatile EnumC113185Sp A2L;
    public static volatile C5QH A2M;
    public static volatile EnumC114265Ym A2N;
    public static volatile C2A9 A2O;
    public static volatile Publicity A2P;
    public static volatile MmsData A2Q;
    public static volatile SendError A2R;
    public static volatile MontageReactions A2S;
    public static volatile MessagePowerup A2T;
    public static volatile EnumC113175So A2U;
    public static volatile SecretString A2V;
    public static volatile SecretString A2W;
    public static volatile SecretString A2X;
    public static volatile SecretString A2Y;
    public static final Parcelable.Creator CREATOR = new C186178pZ(26);
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final CommerceData A07;
    public final InterfaceC114275Yq A08;
    public final InterfaceC22304AjR A09;
    public final ContentAppAttribution A0A;
    public final AdminMessageCta A0B;
    public final C5Yc A0C;

    @Deprecated
    public final GenericAdminMessageInfo A0D;
    public final MessageReactions A0E;
    public final EnumC113185Sp A0F;
    public final MessageRepliedTo A0G;
    public final C5QH A0H;
    public final EnumC114265Ym A0I;
    public final C2A9 A0J;
    public final ParticipantInfo A0K;
    public final ParticipantInfo A0L;
    public final Publicity A0M;
    public final MmsData A0N;
    public final PaymentRequestData A0O;
    public final PaymentTransactionData A0P;
    public final PendingSendQueueKey A0Q;
    public final SendError A0R;
    public final SentShareAttachment A0S;
    public final ThreadKey A0T;
    public final ThreadKey A0U;
    public final ThreadKey A0V;
    public final MontageAttributionData A0W;
    public final MontageMetadata A0X;
    public final MontageReactions A0Y;
    public final PinnedMessageMetadata A0Z;
    public final MessagePowerup A0a;
    public final EnumC113175So A0b;
    public final SecretString A0c;
    public final SecretString A0d;
    public final SecretString A0e;
    public final SecretString A0f;
    public final ComposerAppAttribution A0g;
    public final WorkChatSubthreadMetadata A0h;
    public final Capabilities A0i;
    public final GenAIPromptContextMetadata A0j;
    public final SubsequentSendMetadata A0k;
    public final MessageReactionsCount A0l;
    public final AiForwardedMetadata A0m;
    public final AIGeneratedMetadata A0n;
    public final BotResponseMetadata A0o;
    public final BusinessFeedbackMetadata A0p;
    public final GroupedMessageForwardMetadata A0q;
    public final HighlightsTabMetadata A0r;
    public final ImagineMetadata A0s;
    public final InlineEntityMetadata A0t;
    public final MustacheActionMetadata A0u;
    public final NoteMetadata A0v;
    public final StickerPackMetadata A0w;
    public final WearablesAttributionMessageMetadata A0x;
    public final XmaContentLoggingMetadata A0y;
    public final ImmutableList A0z;
    public final ImmutableList A10;
    public final ImmutableList A11;
    public final ImmutableList A12;
    public final ImmutableList A13;
    public final ImmutableList A14;
    public final ImmutableList A15;
    public final ImmutableList A16;
    public final ImmutableList A17;
    public final ImmutableList A18;
    public final ImmutableList A19;
    public final ImmutableMap A1A;
    public final ImmutableMap A1B;
    public final ImmutableMap A1C;
    public final ImmutableMap A1D;
    public final Boolean A1E;
    public final Boolean A1F;
    public final Boolean A1G;
    public final Boolean A1H;
    public final Integer A1I;
    public final Integer A1J;
    public final Integer A1K;
    public final Integer A1L;
    public final Integer A1M;
    public final Integer A1N;
    public final Integer A1O;
    public final Integer A1P;
    public final Integer A1Q;
    public final Integer A1R;
    public final Long A1S;
    public final Long A1T;
    public final Long A1U;
    public final Long A1V;
    public final Long A1W;
    public final String A1X;
    public final String A1Y;
    public final String A1Z;
    public final String A1a;
    public final String A1b;
    public final String A1c;
    public final String A1d;
    public final String A1e;
    public final String A1f;
    public final String A1g;
    public final String A1h;
    public final String A1i;
    public final String A1j;
    public final String A1k;
    public final String A1l;
    public final String A1m;
    public final String A1n;
    public final String A1o;
    public final String A1p;
    public final String A1q;
    public final String A1r;
    public final String A1s;
    public final String A1t;
    public final String A1u;
    public final String A1v;
    public final String A1w;
    public final String A1x;
    public final String A1y;
    public final String A1z;
    public final String A20;
    public final String A21;
    public final String A22;
    public final Set A23;
    public final boolean A24;
    public final boolean A25;
    public final boolean A26;
    public final boolean A27;
    public final boolean A28;
    public final boolean A29;
    public final boolean A2A;
    public final boolean A2B;
    public final boolean A2C;
    public final boolean A2D;
    public final boolean A2E;
    public final boolean A2F;
    public final boolean A2G;
    public final boolean A2H;
    public final boolean A2I;
    public final boolean A2J;

    public Message(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A0n = null;
        } else {
            this.A0n = (AIGeneratedMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1X = null;
        } else {
            this.A1X = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0B = null;
        } else {
            this.A0B = (AdminMessageCta) parcel.readParcelable(classLoaderA0Q);
        }
        int i = parcel.readInt();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        int iA02 = 0;
        int iA01 = 0;
        while (iA01 < i) {
            iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
        }
        this.A0z = ImmutableList.copyOf((Collection) arrayListA0u);
        this.A00 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A0m = null;
        } else {
            this.A0m = (AiForwardedMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0C = null;
        } else {
            this.A0C = C5Yc.values()[parcel.readInt()];
        }
        int i2 = parcel.readInt();
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(i2);
        int iA012 = 0;
        while (iA012 < i2) {
            iA012 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u2, iA012);
        }
        this.A10 = ImmutableList.copyOf((Collection) arrayListA0u2);
        if (parcel.readInt() == 0) {
            this.A1Y = null;
        } else {
            this.A1Y = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A11 = null;
        } else {
            int i3 = parcel.readInt();
            ArrayList arrayListA0u3 = AnonymousClass001.A0u(i3);
            int iA022 = 0;
            while (iA022 < i3) {
                iA022 = C18O.A02(parcel, arrayListA0u3, iA022);
            }
            this.A11 = ImmutableList.copyOf((Collection) arrayListA0u3);
        }
        if (parcel.readInt() == 0) {
            this.A0o = null;
        } else {
            this.A0o = (BotResponseMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        int i4 = parcel.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            mapA0w.put(parcel.readString(), ThreadKey.CREATOR.createFromParcel(parcel));
        }
        this.A1A = ImmutableMap.copyOf((Map) mapA0w);
        if (parcel.readInt() == 0) {
            this.A0p = null;
        } else {
            this.A0p = (BusinessFeedbackMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0H = null;
        } else {
            this.A0H = C5QH.values()[parcel.readInt()];
        }
        HashMap mapA0w2 = AnonymousClass001.A0w();
        int i6 = parcel.readInt();
        for (int i7 = 0; i7 < i6; i7++) {
            mapA0w2.put(parcel.readString(), parcel.readString());
        }
        this.A1B = ImmutableMap.copyOf((Map) mapA0w2);
        if (parcel.readInt() == 0) {
            this.A07 = null;
        } else {
            this.A07 = (CommerceData) CommerceData.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1Z = null;
        } else {
            this.A1Z = parcel.readString();
        }
        this.A02 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A0g = null;
        } else {
            this.A0g = (ComposerAppAttribution) ComposerAppAttribution.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0A = null;
        } else {
            this.A0A = (ContentAppAttribution) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1a = null;
        } else {
            this.A1a = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1b = null;
        } else {
            this.A1b = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0T = null;
        } else {
            this.A0T = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1S = null;
        } else {
            this.A1S = C18O.A0a(parcel);
        }
        this.A1I = AbstractC93744aC.A0W(parcel);
        if (parcel.readInt() == 0) {
            this.A12 = null;
        } else {
            int i8 = parcel.readInt();
            ArrayList arrayListA0u4 = AnonymousClass001.A0u(i8);
            int iA023 = 0;
            while (iA023 < i8) {
                iA023 = C18O.A02(parcel, arrayListA0u4, iA023);
            }
            this.A12 = ImmutableList.copyOf((Collection) arrayListA0u4);
        }
        if (parcel.readInt() == 0) {
            this.A1T = null;
        } else {
            this.A1T = C18O.A0a(parcel);
        }
        HashMap mapA0w3 = AnonymousClass001.A0w();
        int i9 = parcel.readInt();
        for (int i10 = 0; i10 < i9; i10++) {
            mapA0w3.put(parcel.readString(), parcel.readString());
        }
        this.A1C = ImmutableMap.copyOf((Map) mapA0w3);
        if (parcel.readInt() == 0) {
            this.A1c = null;
        } else {
            this.A1c = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1J = null;
        } else {
            this.A1J = AbstractC93744aC.A0W(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1d = null;
        } else {
            this.A1d = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1e = null;
        } else {
            this.A1e = parcel.readString();
        }
        this.A24 = AnonymousClass001.A1P(parcel.readInt(), 1);
        if (parcel.readInt() == 0) {
            this.A0j = null;
        } else {
            this.A0j = (GenAIPromptContextMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0D = null;
        } else {
            this.A0D = (GenericAdminMessageInfo) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0K = null;
        } else {
            this.A0K = (ParticipantInfo) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0q = null;
        } else {
            this.A0q = (GroupedMessageForwardMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        this.A25 = C18P.A1T(parcel);
        this.A26 = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A0r = null;
        } else {
            this.A0r = (HighlightsTabMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1f = null;
        } else {
            this.A1f = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0s = null;
        } else {
            this.A0s = (ImagineMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0t = null;
        } else {
            this.A0t = (InlineEntityMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0c = null;
        } else {
            this.A0c = (SecretString) parcel.readParcelable(classLoaderA0Q);
        }
        this.A27 = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A1E = null;
        } else {
            this.A1E = Boolean.valueOf(C18P.A1T(parcel));
        }
        this.A28 = C18P.A1T(parcel);
        this.A29 = C18P.A1T(parcel);
        this.A2A = C18P.A1T(parcel);
        this.A2B = C18P.A1T(parcel);
        this.A2C = C18P.A1T(parcel);
        this.A2D = C18P.A1T(parcel);
        this.A2E = C18P.A1T(parcel);
        this.A2F = C18P.A1T(parcel);
        this.A2G = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A1F = null;
        } else {
            this.A1F = Boolean.valueOf(C18P.A1T(parcel));
        }
        this.A2H = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A1g = null;
        } else {
            this.A1g = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1U = null;
        } else {
            this.A1U = C18O.A0a(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A13 = null;
        } else {
            int i11 = parcel.readInt();
            ArrayList arrayListA0u5 = AnonymousClass001.A0u(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                arrayListA0u5.add(MagicWordRange.CREATOR.createFromParcel(parcel));
            }
            this.A13 = ImmutableList.copyOf((Collection) arrayListA0u5);
        }
        if (parcel.readInt() == 0) {
            this.A1K = null;
        } else {
            this.A1K = AbstractC93744aC.A0W(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1L = null;
        } else {
            this.A1L = AbstractC93744aC.A0W(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0b = null;
        } else {
            this.A0b = EnumC113175So.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A1V = null;
        } else {
            this.A1V = C18O.A0a(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1h = null;
        } else {
            this.A1h = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0l = null;
        } else {
            this.A0l = (MessageReactionsCount) MessageReactionsCount.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0F = null;
        } else {
            this.A0F = EnumC113185Sp.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A0G = null;
        } else {
            this.A0G = (MessageRepliedTo) MessageRepliedTo.CREATOR.createFromParcel(parcel);
        }
        int i13 = parcel.readInt();
        ArrayList arrayListA0u6 = AnonymousClass001.A0u(i13);
        for (int i14 = 0; i14 < i13; i14++) {
            arrayListA0u6.add(MessageMetadataAtTextRange.CREATOR.createFromParcel(parcel));
        }
        this.A14 = ImmutableList.copyOf((Collection) arrayListA0u6);
        if (parcel.readInt() == 0) {
            this.A0N = null;
        } else {
            this.A0N = (MmsData) MmsData.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0W = null;
        } else {
            this.A0W = (MontageAttributionData) MontageAttributionData.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1i = null;
        } else {
            this.A1i = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1j = null;
        } else {
            this.A1j = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A15 = null;
        } else {
            int i15 = parcel.readInt();
            ArrayList arrayListA0u7 = AnonymousClass001.A0u(i15);
            for (int i16 = 0; i16 < i15; i16++) {
                arrayListA0u7.add(MontageFeedbackOverlay.CREATOR.createFromParcel(parcel));
            }
            this.A15 = ImmutableList.copyOf((Collection) arrayListA0u7);
        }
        if (parcel.readInt() == 0) {
            this.A0X = null;
        } else {
            this.A0X = (MontageMetadata) MontageMetadata.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0Y = null;
        } else {
            this.A0Y = (MontageReactions) MontageReactions.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1M = null;
        } else {
            this.A1M = C0RG.A00(1)[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A1k = null;
        } else {
            this.A1k = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1N = null;
        } else {
            this.A1N = C0RG.A00(2)[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A1O = null;
        } else {
            this.A1O = C0RG.A00(2)[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A1l = null;
        } else {
            this.A1l = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1P = null;
        } else {
            this.A1P = C0RG.A00(5)[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A1m = null;
        } else {
            this.A1m = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1n = null;
        } else {
            this.A1n = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0J = null;
        } else {
            this.A0J = C2A9.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A1o = null;
        } else {
            this.A1o = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0u = null;
        } else {
            this.A0u = (MustacheActionMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0v = null;
        } else {
            this.A0v = (NoteMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1p = null;
        } else {
            this.A1p = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1q = null;
        } else {
            this.A1q = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1r = null;
        } else {
            this.A1r = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0O = null;
        } else {
            this.A0O = (PaymentRequestData) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0P = null;
        } else {
            this.A0P = (PaymentTransactionData) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0Z = null;
        } else {
            this.A0Z = (PinnedMessageMetadata) PinnedMessageMetadata.CREATOR.createFromParcel(parcel);
        }
        HashMap mapA0w4 = AnonymousClass001.A0w();
        int i17 = parcel.readInt();
        for (int i18 = 0; i18 < i17; i18++) {
            mapA0w4.put(EnumC113895Vy.values()[parcel.readInt()], parcel.readParcelable(classLoaderA0Q));
        }
        this.A1D = ImmutableMap.copyOf((Map) mapA0w4);
        if (parcel.readInt() == 0) {
            this.A1s = null;
        } else {
            this.A1s = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0a = null;
        } else {
            this.A0a = (MessagePowerup) MessagePowerup.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A16 = null;
        } else {
            int i19 = parcel.readInt();
            ArrayList arrayListA0u8 = AnonymousClass001.A0u(i19);
            int iA013 = 0;
            while (iA013 < i19) {
                iA013 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u8, iA013);
            }
            this.A16 = ImmutableList.copyOf((Collection) arrayListA0u8);
        }
        if (parcel.readInt() == 0) {
            this.A17 = null;
        } else {
            int i20 = parcel.readInt();
            ArrayList arrayListA0u9 = AnonymousClass001.A0u(i20);
            int iA014 = 0;
            while (iA014 < i20) {
                iA014 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u9, iA014);
            }
            this.A17 = ImmutableList.copyOf((Collection) arrayListA0u9);
        }
        if (parcel.readInt() == 0) {
            this.A0M = null;
        } else {
            this.A0M = (Publicity) Publicity.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0E = null;
        } else {
            this.A0E = (MessageReactions) parcel.readParcelable(classLoaderA0Q);
        }
        this.A03 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A1t = null;
        } else {
            this.A1t = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1u = null;
        } else {
            this.A1u = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1Q = null;
        } else {
            this.A1Q = AbstractC93744aC.A0W(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0I = null;
        } else {
            this.A0I = EnumC114265Ym.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A0R = null;
        } else {
            this.A0R = (SendError) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0Q = null;
        } else {
            this.A0Q = (PendingSendQueueKey) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0L = null;
        } else {
            this.A0L = (ParticipantInfo) parcel.readParcelable(classLoaderA0Q);
        }
        int i21 = parcel.readInt();
        ArrayList arrayListA0u10 = AnonymousClass001.A0u(i21);
        for (int i22 = 0; i22 < i21; i22++) {
            arrayListA0u10.add(MediaResource.CREATOR.createFromParcel(parcel));
        }
        this.A18 = ImmutableList.copyOf((Collection) arrayListA0u10);
        if (parcel.readInt() == 0) {
            this.A0S = null;
        } else {
            this.A0S = (SentShareAttachment) SentShareAttachment.CREATOR.createFromParcel(parcel);
        }
        this.A04 = parcel.readLong();
        int i23 = parcel.readInt();
        ArrayList arrayListA0u11 = AnonymousClass001.A0u(i23);
        for (int i24 = 0; i24 < i23; i24++) {
            arrayListA0u11.add(Share.CREATOR.createFromParcel(parcel));
        }
        this.A19 = ImmutableList.copyOf((Collection) arrayListA0u11);
        this.A2I = C18P.A1T(parcel);
        this.A1G = Boolean.valueOf(C18P.A1T(parcel));
        this.A1H = Boolean.valueOf(C18P.A1T(parcel));
        this.A2J = parcel.readInt() == 1;
        if (parcel.readInt() == 0) {
            this.A0d = null;
        } else {
            this.A0d = (SecretString) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1v = null;
        } else {
            this.A1v = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1w = null;
        } else {
            this.A1w = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1x = null;
        } else {
            this.A1x = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0w = null;
        } else {
            this.A0w = (StickerPackMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1y = null;
        } else {
            this.A1y = parcel.readString();
        }
        this.A01 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A0k = null;
        } else {
            this.A0k = (SubsequentSendMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0U = null;
        } else {
            this.A0U = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1z = null;
        } else {
            this.A1z = parcel.readString();
        }
        this.A1R = AbstractC93744aC.A0W(parcel);
        if (parcel.readInt() == 0) {
            this.A0e = null;
        } else {
            this.A0e = (SecretString) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0i = null;
        } else {
            this.A0i = (Capabilities) Capabilities.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0V = null;
        } else {
            this.A0V = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1W = null;
        } else {
            this.A1W = C18O.A0a(parcel);
        }
        this.A05 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A20 = null;
        } else {
            this.A20 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0f = null;
        } else {
            this.A0f = (SecretString) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A21 = null;
        } else {
            this.A21 = parcel.readString();
        }
        this.A06 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A22 = null;
        } else {
            this.A22 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0x = null;
        } else {
            this.A0x = (WearablesAttributionMessageMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0h = null;
        } else {
            this.A0h = (WorkChatSubthreadMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A09 = null;
        } else {
            this.A09 = (InterfaceC22304AjR) NQ3.A01(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0y = null;
        } else {
            this.A0y = (XmaContentLoggingMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        this.A08 = parcel.readInt() != 0 ? (InterfaceC114275Yq) NQ3.A01(parcel) : null;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i25 = parcel.readInt();
        while (iA02 < i25) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A23 = Collections.unmodifiableSet(hashSetA0x);
    }

    public MessageReactions A00() {
        if (this.A23.contains("reactions")) {
            return this.A0E;
        }
        if (A2K == null) {
            synchronized (this) {
                if (A2K == null) {
                    A2K = new MessageReactions(new HashMultimap());
                }
            }
        }
        return A2K;
    }

    public EnumC113185Sp A01() {
        if (this.A23.contains("messageRenderingType")) {
            return this.A0F;
        }
        if (A2L == null) {
            synchronized (this) {
                if (A2L == null) {
                    A2L = EnumC113185Sp.DEFAULT;
                }
            }
        }
        return A2L;
    }

    public C5QH A02() {
        if (this.A23.contains("channelSource")) {
            return this.A0H;
        }
        if (A2M == null) {
            synchronized (this) {
                if (A2M == null) {
                    A2M = C5QH.API;
                }
            }
        }
        return A2M;
    }

    public EnumC114265Ym A03() {
        if (this.A23.contains("sendChannel")) {
            return this.A0I;
        }
        if (A2N == null) {
            synchronized (this) {
                if (A2N == null) {
                    A2N = EnumC114265Ym.UNKNOWN;
                }
            }
        }
        return A2N;
    }

    public C2A9 A04() {
        if (this.A23.contains("msgType")) {
            return this.A0J;
        }
        if (A2O == null) {
            synchronized (this) {
                if (A2O == null) {
                    A2O = C2A9.A0N;
                }
            }
        }
        return A2O;
    }

    public ParticipantInfo A05() {
        return this.A0L;
    }

    public Publicity A06() {
        if (this.A23.contains("publicity")) {
            return this.A0M;
        }
        if (A2P == null) {
            synchronized (this) {
                if (A2P == null) {
                    A2P = Publicity.A03;
                }
            }
        }
        return A2P;
    }

    public MmsData A07() {
        if (this.A23.contains("mmsData")) {
            return this.A0N;
        }
        if (A2Q == null) {
            synchronized (this) {
                if (A2Q == null) {
                    A2Q = MmsData.A04;
                }
            }
        }
        return A2Q;
    }

    public SendError A08() {
        if (this.A23.contains("sendError")) {
            return this.A0R;
        }
        if (A2R == null) {
            synchronized (this) {
                if (A2R == null) {
                    A2R = SendError.A08;
                }
            }
        }
        return A2R;
    }

    public ThreadKey A09() {
        return this.A0V;
    }

    public MontageReactions A0A() {
        if (this.A23.contains("montageReactions")) {
            return this.A0Y;
        }
        if (A2S == null) {
            synchronized (this) {
                if (A2S == null) {
                    A2S = new MontageReactions(new HashMultimap());
                }
            }
        }
        return A2S;
    }

    public MessagePowerup A0B() {
        if (this.A23.contains("powerup")) {
            return this.A0a;
        }
        if (A2T == null) {
            synchronized (this) {
                if (A2T == null) {
                    A2T = new MessagePowerup(null, AnonymousClass001.A0x());
                }
            }
        }
        return A2T;
    }

    public EnumC113175So A0C() {
        if (this.A23.contains("messageHiddenState")) {
            return this.A0b;
        }
        if (A2U == null) {
            synchronized (this) {
                if (A2U == null) {
                    A2U = EnumC113175So.A03;
                }
            }
        }
        return A2U;
    }

    public SecretString A0D() {
        if (this.A23.contains("iout")) {
            return this.A0c;
        }
        if (A2V == null) {
            synchronized (this) {
                if (A2V == null) {
                    A2V = new SecretString((String) null);
                }
            }
        }
        return A2V;
    }

    public SecretString A0E() {
        if (this.A23.contains("snippet")) {
            return this.A0d;
        }
        if (A2W == null) {
            synchronized (this) {
                if (A2W == null) {
                    A2W = new SecretString((String) null);
                }
            }
        }
        return A2W;
    }

    public SecretString A0F() {
        if (this.A23.contains("text")) {
            return this.A0e;
        }
        if (A2X == null) {
            synchronized (this) {
                if (A2X == null) {
                    A2X = new SecretString((String) null);
                }
            }
        }
        return A2X;
    }

    public SecretString A0G() {
        if (this.A23.contains("translationText")) {
            return this.A0f;
        }
        if (A2Y == null) {
            synchronized (this) {
                if (A2Y == null) {
                    A2Y = new SecretString((String) null);
                }
            }
        }
        return A2Y;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Message) {
                Message message = (Message) obj;
                if (!C24750yX.areEqual(this.A0n, message.A0n) || !C24750yX.areEqual(this.A1X, message.A1X) || !C24750yX.areEqual(this.A0B, message.A0B) || !C24750yX.areEqual(this.A0z, message.A0z) || this.A00 != message.A00 || !C24750yX.areEqual(this.A0m, message.A0m) || this.A0C != message.A0C || !C24750yX.areEqual(this.A10, message.A10) || !C24750yX.areEqual(this.A1Y, message.A1Y) || !C24750yX.areEqual(this.A11, message.A11) || !C24750yX.areEqual(this.A0o, message.A0o) || !C24750yX.areEqual(this.A1A, message.A1A) || !C24750yX.areEqual(this.A0p, message.A0p) || A02() != message.A02() || !C24750yX.areEqual(this.A1B, message.A1B) || !C24750yX.areEqual(this.A07, message.A07) || !C24750yX.areEqual(this.A1Z, message.A1Z) || this.A02 != message.A02 || !C24750yX.areEqual(this.A0g, message.A0g) || !C24750yX.areEqual(this.A0A, message.A0A) || !C24750yX.areEqual(this.A1a, message.A1a) || !C24750yX.areEqual(this.A1b, message.A1b) || !C24750yX.areEqual(this.A0T, message.A0T) || !C24750yX.areEqual(this.A1S, message.A1S) || !C24750yX.areEqual(this.A1I, message.A1I) || !C24750yX.areEqual(this.A12, message.A12) || !C24750yX.areEqual(this.A1T, message.A1T) || !C24750yX.areEqual(this.A1C, message.A1C) || !C24750yX.areEqual(this.A1c, message.A1c) || !C24750yX.areEqual(this.A1J, message.A1J) || !C24750yX.areEqual(this.A1d, message.A1d) || !C24750yX.areEqual(this.A1e, message.A1e) || this.A24 != message.A24 || !C24750yX.areEqual(this.A0j, message.A0j) || !C24750yX.areEqual(this.A0D, message.A0D) || !C24750yX.areEqual(this.A0K, message.A0K) || !C24750yX.areEqual(this.A0q, message.A0q) || this.A25 != message.A25 || this.A26 != message.A26 || !C24750yX.areEqual(this.A0r, message.A0r) || !C24750yX.areEqual(this.A1f, message.A1f) || !C24750yX.areEqual(this.A0s, message.A0s) || !C24750yX.areEqual(this.A0t, message.A0t) || !C24750yX.areEqual(A0D(), message.A0D()) || this.A27 != message.A27 || !C24750yX.areEqual(this.A1E, message.A1E) || this.A28 != message.A28 || this.A29 != message.A29 || this.A2A != message.A2A || this.A2B != message.A2B || this.A2C != message.A2C || this.A2D != message.A2D || this.A2E != message.A2E || this.A2F != message.A2F || this.A2G != message.A2G || !C24750yX.areEqual(this.A1F, message.A1F) || this.A2H != message.A2H || !C24750yX.areEqual(this.A1g, message.A1g) || !C24750yX.areEqual(this.A1U, message.A1U) || !C24750yX.areEqual(this.A13, message.A13) || !C24750yX.areEqual(this.A1K, message.A1K) || !C24750yX.areEqual(this.A1L, message.A1L) || A0C() != message.A0C() || !C24750yX.areEqual(this.A1V, message.A1V) || !C24750yX.areEqual(this.A1h, message.A1h) || !C24750yX.areEqual(this.A0l, message.A0l) || A01() != message.A01() || !C24750yX.areEqual(this.A0G, message.A0G) || !C24750yX.areEqual(this.A14, message.A14) || !C24750yX.areEqual(A07(), message.A07()) || !C24750yX.areEqual(this.A0W, message.A0W) || !C24750yX.areEqual(this.A1i, message.A1i) || !C24750yX.areEqual(this.A1j, message.A1j) || !C24750yX.areEqual(this.A15, message.A15) || !C24750yX.areEqual(this.A0X, message.A0X) || !C24750yX.areEqual(A0A(), message.A0A()) || this.A1M != message.A1M || !C24750yX.areEqual(this.A1k, message.A1k) || this.A1N != message.A1N || this.A1O != message.A1O || !C24750yX.areEqual(this.A1l, message.A1l) || this.A1P != message.A1P || !C24750yX.areEqual(this.A1m, message.A1m) || !C24750yX.areEqual(this.A1n, message.A1n) || A04() != message.A04() || !C24750yX.areEqual(this.A1o, message.A1o) || !C24750yX.areEqual(this.A0u, message.A0u) || !C24750yX.areEqual(this.A0v, message.A0v) || !C24750yX.areEqual(this.A1p, message.A1p) || !C24750yX.areEqual(this.A1q, message.A1q) || !C24750yX.areEqual(this.A1r, message.A1r) || !C24750yX.areEqual(this.A0O, message.A0O) || !C24750yX.areEqual(this.A0P, message.A0P) || !C24750yX.areEqual(this.A0Z, message.A0Z) || !C24750yX.areEqual(this.A1D, message.A1D) || !C24750yX.areEqual(this.A1s, message.A1s) || !C24750yX.areEqual(A0B(), message.A0B()) || !C24750yX.areEqual(this.A16, message.A16) || !C24750yX.areEqual(this.A17, message.A17) || !C24750yX.areEqual(A06(), message.A06()) || !C24750yX.areEqual(A00(), message.A00()) || this.A03 != message.A03 || !C24750yX.areEqual(this.A1t, message.A1t) || !C24750yX.areEqual(this.A1u, message.A1u) || !C24750yX.areEqual(this.A1Q, message.A1Q) || A03() != message.A03() || !C24750yX.areEqual(A08(), message.A08()) || !C24750yX.areEqual(this.A0Q, message.A0Q) || !C24750yX.areEqual(this.A0L, message.A0L) || !C24750yX.areEqual(this.A18, message.A18) || !C24750yX.areEqual(this.A0S, message.A0S) || this.A04 != message.A04 || !C24750yX.areEqual(this.A19, message.A19) || this.A2I != message.A2I || !C24750yX.areEqual(this.A1G, message.A1G) || !C24750yX.areEqual(this.A1H, message.A1H) || this.A2J != message.A2J || !C24750yX.areEqual(A0E(), message.A0E()) || !C24750yX.areEqual(this.A1v, message.A1v) || !C24750yX.areEqual(this.A1w, message.A1w) || !C24750yX.areEqual(this.A1x, message.A1x) || !C24750yX.areEqual(this.A0w, message.A0w) || !C24750yX.areEqual(this.A1y, message.A1y) || this.A01 != message.A01 || !C24750yX.areEqual(this.A0k, message.A0k) || !C24750yX.areEqual(this.A0U, message.A0U) || !C24750yX.areEqual(this.A1z, message.A1z) || !C24750yX.areEqual(this.A1R, message.A1R) || !C24750yX.areEqual(A0F(), message.A0F()) || !C24750yX.areEqual(this.A0i, message.A0i) || !C24750yX.areEqual(this.A0V, message.A0V) || !C24750yX.areEqual(this.A1W, message.A1W) || this.A05 != message.A05 || !C24750yX.areEqual(this.A20, message.A20) || !C24750yX.areEqual(A0G(), message.A0G()) || !C24750yX.areEqual(this.A21, message.A21) || this.A06 != message.A06 || !C24750yX.areEqual(this.A22, message.A22) || !C24750yX.areEqual(this.A0x, message.A0x) || !C24750yX.areEqual(this.A0h, message.A0h) || !C24750yX.areEqual(this.A09, message.A09) || !C24750yX.areEqual(this.A0y, message.A0y) || !C24750yX.areEqual(this.A08, message.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0m, (C2N6.A04(this.A0z, C2N6.A04(this.A0B, C2N6.A04(this.A1X, C2N6.A04(this.A0n, 1)))) * 31) + this.A00);
        C5Yc c5Yc = this.A0C;
        int iA042 = C2N6.A04(this.A0p, C2N6.A04(this.A1A, C2N6.A04(this.A0o, C2N6.A04(this.A11, C2N6.A04(this.A1Y, C2N6.A04(this.A10, (iA04 * 31) + (c5Yc == null ? -1 : c5Yc.ordinal())))))));
        C5QH c5qhA02 = A02();
        int iA043 = C2N6.A04(this.A1L, C2N6.A04(this.A1K, C2N6.A04(this.A13, C2N6.A04(this.A1U, C2N6.A04(this.A1g, C2N6.A02(C2N6.A04(this.A1F, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A1E, C2N6.A02(C2N6.A04(A0D(), C2N6.A04(this.A0t, C2N6.A04(this.A0s, C2N6.A04(this.A1f, C2N6.A04(this.A0r, C2N6.A02(C2N6.A02(C2N6.A04(this.A0q, C2N6.A04(this.A0K, C2N6.A04(this.A0D, C2N6.A04(this.A0j, C2N6.A02(C2N6.A04(this.A1e, C2N6.A04(this.A1d, C2N6.A04(this.A1J, C2N6.A04(this.A1c, C2N6.A04(this.A1C, C2N6.A04(this.A1T, C2N6.A04(this.A12, C2N6.A04(this.A1I, C2N6.A04(this.A1S, C2N6.A04(this.A0T, C2N6.A04(this.A1b, C2N6.A04(this.A1a, C2N6.A04(this.A0A, C2N6.A04(this.A0g, C2N6.A01(C2N6.A04(this.A1Z, C2N6.A04(this.A07, C2N6.A04(this.A1B, (iA042 * 31) + (c5qhA02 == null ? -1 : c5qhA02.ordinal())))), this.A02))))))))))))))), this.A24))))), this.A25), this.A26)))))), this.A27)), this.A28), this.A29), this.A2A), this.A2B), this.A2C), this.A2D), this.A2E), this.A2F), this.A2G)), this.A2H))))));
        EnumC113175So enumC113175SoA0C = A0C();
        int iA044 = C2N6.A04(this.A0l, C2N6.A04(this.A1h, C2N6.A04(this.A1V, (iA043 * 31) + (enumC113175SoA0C == null ? -1 : enumC113175SoA0C.ordinal()))));
        EnumC113185Sp enumC113185SpA01 = A01();
        int iA045 = C2N6.A04(A0A(), C2N6.A04(this.A0X, C2N6.A04(this.A15, C2N6.A04(this.A1j, C2N6.A04(this.A1i, C2N6.A04(this.A0W, C2N6.A04(A07(), C2N6.A04(this.A14, C2N6.A04(this.A0G, (iA044 * 31) + (enumC113185SpA01 == null ? -1 : enumC113185SpA01.ordinal()))))))))));
        Integer num = this.A1M;
        int iA046 = C2N6.A04(this.A1k, (iA045 * 31) + (num == null ? -1 : num.intValue()));
        Integer num2 = this.A1N;
        int iIntValue = (iA046 * 31) + (num2 == null ? -1 : num2.intValue());
        Integer num3 = this.A1O;
        int iA047 = C2N6.A04(this.A1l, (iIntValue * 31) + (num3 == null ? -1 : num3.intValue()));
        Integer num4 = this.A1P;
        int iA048 = C2N6.A04(this.A1n, C2N6.A04(this.A1m, (iA047 * 31) + (num4 == null ? -1 : num4.intValue())));
        C2A9 c2a9A04 = A04();
        int iA049 = C2N6.A04(this.A1Q, C2N6.A04(this.A1u, C2N6.A04(this.A1t, C2N6.A01(C2N6.A04(A00(), C2N6.A04(A06(), C2N6.A04(this.A17, C2N6.A04(this.A16, C2N6.A04(A0B(), C2N6.A04(this.A1s, C2N6.A04(this.A1D, C2N6.A04(this.A0Z, C2N6.A04(this.A0P, C2N6.A04(this.A0O, C2N6.A04(this.A1r, C2N6.A04(this.A1q, C2N6.A04(this.A1p, C2N6.A04(this.A0v, C2N6.A04(this.A0u, C2N6.A04(this.A1o, (iA048 * 31) + (c2a9A04 == null ? -1 : c2a9A04.ordinal()))))))))))))))))), this.A03))));
        EnumC114265Ym enumC114265YmA03 = A03();
        return C2N6.A04(this.A08, C2N6.A04(this.A0y, C2N6.A04(this.A09, C2N6.A04(this.A0h, C2N6.A04(this.A0x, C2N6.A04(this.A22, C2N6.A01(C2N6.A04(this.A21, C2N6.A04(A0G(), C2N6.A04(this.A20, C2N6.A01(C2N6.A04(this.A1W, C2N6.A04(this.A0V, C2N6.A04(this.A0i, C2N6.A04(A0F(), C2N6.A04(this.A1R, C2N6.A04(this.A1z, C2N6.A04(this.A0U, C2N6.A04(this.A0k, (C2N6.A04(this.A1y, C2N6.A04(this.A0w, C2N6.A04(this.A1x, C2N6.A04(this.A1w, C2N6.A04(this.A1v, C2N6.A04(A0E(), C2N6.A02(C2N6.A04(this.A1H, C2N6.A04(this.A1G, C2N6.A02(C2N6.A04(this.A19, C2N6.A01(C2N6.A04(this.A0S, C2N6.A04(this.A18, C2N6.A04(this.A0L, C2N6.A04(this.A0Q, C2N6.A04(A08(), (iA049 * 31) + (enumC114265YmA03 != null ? enumC114265YmA03.ordinal() : -1)))))), this.A04)), this.A2I))), this.A2J))))))) * 31) + this.A01)))))))), this.A05)))), this.A06)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A0n, i);
        C18P.A10(parcel, this.A1X);
        C18P.A0w(parcel, this.A0B, i);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0z);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ParticipantInfo) c4ggA0a.next(), i);
        }
        parcel.writeInt(this.A00);
        C18P.A0w(parcel, this.A0m, i);
        C18P.A0x(parcel, this.A0C);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A10);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((Attachment) c4ggA0a2.next(), i);
        }
        C18P.A10(parcel, this.A1Y);
        ImmutableList immutableList = this.A11;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a3 = C18P.A0a(parcel, immutableList);
            while (c4ggA0a3.hasNext()) {
                C18O.A0z(parcel, c4ggA0a3);
            }
        }
        C18P.A0w(parcel, this.A0o, i);
        ImmutableMap immutableMap = this.A1A;
        parcel.writeInt(immutableMap.size());
        C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
        while (c4ggA0S.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
            parcel.writeString(AnonymousClass001.A0j(entryA13));
            ((ThreadKey) entryA13.getValue()).writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0p, i);
        C18P.A0x(parcel, this.A0H);
        ImmutableMap immutableMap2 = this.A1B;
        parcel.writeInt(immutableMap2.size());
        C4GG c4ggA0S2 = AbstractC93744aC.A0S(immutableMap2);
        while (c4ggA0S2.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(c4ggA0S2);
            parcel.writeString(AnonymousClass001.A0j(entryA132));
            parcel.writeString(AnonymousClass001.A0i(entryA132));
        }
        CommerceData commerceData = this.A07;
        if (commerceData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            commerceData.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1Z);
        parcel.writeLong(this.A02);
        ComposerAppAttribution composerAppAttribution = this.A0g;
        if (composerAppAttribution == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerAppAttribution.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0A, i);
        C18P.A10(parcel, this.A1a);
        C18P.A10(parcel, this.A1b);
        ThreadKey threadKey = this.A0T;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
        C18P.A0z(parcel, this.A1S);
        parcel.writeInt(this.A1I.intValue());
        ImmutableList immutableList2 = this.A12;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a4 = C18P.A0a(parcel, immutableList2);
            while (c4ggA0a4.hasNext()) {
                C18O.A0z(parcel, c4ggA0a4);
            }
        }
        C18P.A0z(parcel, this.A1T);
        ImmutableMap immutableMap3 = this.A1C;
        parcel.writeInt(immutableMap3.size());
        C4GG c4ggA0S3 = AbstractC93744aC.A0S(immutableMap3);
        while (c4ggA0S3.hasNext()) {
            Map.Entry entryA133 = AnonymousClass001.A13(c4ggA0S3);
            parcel.writeString(AnonymousClass001.A0j(entryA133));
            parcel.writeString(AnonymousClass001.A0i(entryA133));
        }
        C18P.A10(parcel, this.A1c);
        C18P.A0y(parcel, this.A1J);
        C18P.A10(parcel, this.A1d);
        C18P.A10(parcel, this.A1e);
        parcel.writeInt(this.A24 ? 1 : 0);
        C18P.A0w(parcel, this.A0j, i);
        C18P.A0w(parcel, this.A0D, i);
        C18P.A0w(parcel, this.A0K, i);
        C18P.A0w(parcel, this.A0q, i);
        parcel.writeInt(this.A25 ? 1 : 0);
        parcel.writeInt(this.A26 ? 1 : 0);
        C18P.A0w(parcel, this.A0r, i);
        C18P.A10(parcel, this.A1f);
        C18P.A0w(parcel, this.A0s, i);
        C18P.A0w(parcel, this.A0t, i);
        C18P.A0w(parcel, this.A0c, i);
        parcel.writeInt(this.A27 ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A1E);
        parcel.writeInt(this.A28 ? 1 : 0);
        parcel.writeInt(this.A29 ? 1 : 0);
        parcel.writeInt(this.A2A ? 1 : 0);
        parcel.writeInt(this.A2B ? 1 : 0);
        parcel.writeInt(this.A2C ? 1 : 0);
        parcel.writeInt(this.A2D ? 1 : 0);
        parcel.writeInt(this.A2E ? 1 : 0);
        parcel.writeInt(this.A2F ? 1 : 0);
        parcel.writeInt(this.A2G ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A1F);
        parcel.writeInt(this.A2H ? 1 : 0);
        C18P.A10(parcel, this.A1g);
        C18P.A0z(parcel, this.A1U);
        ImmutableList immutableList3 = this.A13;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a5 = C18P.A0a(parcel, immutableList3);
            while (c4ggA0a5.hasNext()) {
                ((MagicWordRange) c4ggA0a5.next()).writeToParcel(parcel, i);
            }
        }
        C18P.A0y(parcel, this.A1K);
        C18P.A0y(parcel, this.A1L);
        C18P.A0x(parcel, this.A0b);
        C18P.A0z(parcel, this.A1V);
        C18P.A10(parcel, this.A1h);
        MessageReactionsCount messageReactionsCount = this.A0l;
        if (messageReactionsCount == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            messageReactionsCount.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A0F);
        MessageRepliedTo messageRepliedTo = this.A0G;
        if (messageRepliedTo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            messageRepliedTo.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a6 = C18P.A0a(parcel, this.A14);
        while (c4ggA0a6.hasNext()) {
            ((MessageMetadataAtTextRange) c4ggA0a6.next()).writeToParcel(parcel, i);
        }
        MmsData mmsData = this.A0N;
        if (mmsData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mmsData.writeToParcel(parcel, i);
        }
        MontageAttributionData montageAttributionData = this.A0W;
        if (montageAttributionData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageAttributionData.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1i);
        C18P.A10(parcel, this.A1j);
        ImmutableList immutableList4 = this.A15;
        if (immutableList4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a7 = C18P.A0a(parcel, immutableList4);
            while (c4ggA0a7.hasNext()) {
                ((MontageFeedbackOverlay) c4ggA0a7.next()).writeToParcel(parcel, i);
            }
        }
        MontageMetadata montageMetadata = this.A0X;
        if (montageMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageMetadata.writeToParcel(parcel, i);
        }
        MontageReactions montageReactions = this.A0Y;
        if (montageReactions == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageReactions.writeToParcel(parcel, i);
        }
        C18P.A0y(parcel, this.A1M);
        C18P.A10(parcel, this.A1k);
        C18P.A0y(parcel, this.A1N);
        C18P.A0y(parcel, this.A1O);
        C18P.A10(parcel, this.A1l);
        C18P.A0y(parcel, this.A1P);
        C18P.A10(parcel, this.A1m);
        C18P.A10(parcel, this.A1n);
        C18P.A0x(parcel, this.A0J);
        C18P.A10(parcel, this.A1o);
        C18P.A0w(parcel, this.A0u, i);
        C18P.A0w(parcel, this.A0v, i);
        C18P.A10(parcel, this.A1p);
        C18P.A10(parcel, this.A1q);
        C18P.A10(parcel, this.A1r);
        C18P.A0w(parcel, this.A0O, i);
        C18P.A0w(parcel, this.A0P, i);
        PinnedMessageMetadata pinnedMessageMetadata = this.A0Z;
        if (pinnedMessageMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            pinnedMessageMetadata.writeToParcel(parcel, i);
        }
        ImmutableMap immutableMap4 = this.A1D;
        parcel.writeInt(immutableMap4.size());
        C4GG c4ggA0S4 = AbstractC93744aC.A0S(immutableMap4);
        while (c4ggA0S4.hasNext()) {
            Map.Entry entryA134 = AnonymousClass001.A13(c4ggA0S4);
            AbstractC93734aB.A1J(parcel, (EnumC113895Vy) entryA134.getKey());
            parcel.writeParcelable((Parcelable) entryA134.getValue(), i);
        }
        C18P.A10(parcel, this.A1s);
        MessagePowerup messagePowerup = this.A0a;
        if (messagePowerup == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            messagePowerup.writeToParcel(parcel, i);
        }
        ImmutableList immutableList5 = this.A16;
        if (immutableList5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a8 = C18P.A0a(parcel, immutableList5);
            while (c4ggA0a8.hasNext()) {
                parcel.writeParcelable((ProfileRange) c4ggA0a8.next(), i);
            }
        }
        ImmutableList immutableList6 = this.A17;
        if (immutableList6 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a9 = C18P.A0a(parcel, immutableList6);
            while (c4ggA0a9.hasNext()) {
                parcel.writeParcelable((ProfileRange) c4ggA0a9.next(), i);
            }
        }
        Publicity publicity = this.A0M;
        if (publicity == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            publicity.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0E, i);
        parcel.writeLong(this.A03);
        C18P.A10(parcel, this.A1t);
        C18P.A10(parcel, this.A1u);
        C18P.A0y(parcel, this.A1Q);
        C18P.A0x(parcel, this.A0I);
        C18P.A0w(parcel, this.A0R, i);
        C18P.A0w(parcel, this.A0Q, i);
        C18P.A0w(parcel, this.A0L, i);
        C4GG c4ggA0a10 = C18P.A0a(parcel, this.A18);
        while (c4ggA0a10.hasNext()) {
            AbstractC93734aB.A0q(c4ggA0a10).writeToParcel(parcel, i);
        }
        SentShareAttachment sentShareAttachment = this.A0S;
        if (sentShareAttachment == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sentShareAttachment.writeToParcel(parcel, i);
        }
        parcel.writeLong(this.A04);
        C4GG c4ggA0a11 = C18P.A0a(parcel, this.A19);
        while (c4ggA0a11.hasNext()) {
            ((Share) c4ggA0a11.next()).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A2I ? 1 : 0);
        parcel.writeInt(this.A1G.booleanValue() ? 1 : 0);
        parcel.writeInt(this.A1H.booleanValue() ? 1 : 0);
        parcel.writeInt(this.A2J ? 1 : 0);
        C18P.A0w(parcel, this.A0d, i);
        C18P.A10(parcel, this.A1v);
        C18P.A10(parcel, this.A1w);
        C18P.A10(parcel, this.A1x);
        C18P.A0w(parcel, this.A0w, i);
        C18P.A10(parcel, this.A1y);
        parcel.writeInt(this.A01);
        C18P.A0w(parcel, this.A0k, i);
        ThreadKey threadKey2 = this.A0U;
        if (threadKey2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey2.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1z);
        parcel.writeInt(this.A1R.intValue());
        C18P.A0w(parcel, this.A0e, i);
        Capabilities capabilities = this.A0i;
        if (capabilities == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            capabilities.writeToParcel(parcel, i);
        }
        ThreadKey threadKey3 = this.A0V;
        if (threadKey3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey3.writeToParcel(parcel, i);
        }
        C18P.A0z(parcel, this.A1W);
        parcel.writeLong(this.A05);
        C18P.A10(parcel, this.A20);
        C18P.A0w(parcel, this.A0f, i);
        C18P.A10(parcel, this.A21);
        parcel.writeLong(this.A06);
        C18P.A10(parcel, this.A22);
        C18P.A0w(parcel, this.A0x, i);
        C18P.A0w(parcel, this.A0h, i);
        InterfaceC22304AjR interfaceC22304AjR = this.A09;
        if (interfaceC22304AjR == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, interfaceC22304AjR);
        }
        C18P.A0w(parcel, this.A0y, i);
        InterfaceC114275Yq interfaceC114275Yq = this.A08;
        if (interfaceC114275Yq == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, interfaceC114275Yq);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A23);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02bd A[PHI: r0 r1
      0x02bd: PHI (r0v4 java.lang.String) = 
      (r0v3 java.lang.String)
      (r0v9 java.lang.String)
      (r0v13 java.lang.String)
      (r0v16 java.lang.String)
      (r0v26 java.lang.String)
      (r0v29 java.lang.String)
      (r0v70 java.lang.String)
      (r0v96 java.lang.String)
      (r0v111 java.lang.String)
      (r0v114 java.lang.String)
      (r0v116 java.lang.String)
      (r0v117 java.lang.String)
      (r0v129 java.lang.String)
     binds: [B:105:0x0014, B:107:0x0029, B:109:0x003e, B:111:0x004f, B:113:0x007c, B:115:0x008d, B:117:0x0136, B:119:0x01a3, B:121:0x01e4, B:123:0x01f5, B:125:0x0202, B:127:0x020b, B:129:0x0240] A[DONT_GENERATE, DONT_INLINE]
      0x02bd: PHI (r1v1 com.google.common.collect.ImmutableList) = 
      (r1v17 com.google.common.collect.ImmutableList)
      (r1v18 com.google.common.collect.ImmutableList)
      (r1v19 com.google.common.collect.ImmutableList)
      (r1v20 com.google.common.collect.ImmutableList)
      (r1v21 com.google.common.collect.ImmutableList)
      (r1v22 com.google.common.collect.ImmutableList)
      (r1v23 com.google.common.collect.ImmutableList)
      (r1v24 com.google.common.collect.ImmutableList)
      (r1v25 com.google.common.collect.ImmutableList)
      (r1v26 com.google.common.collect.ImmutableList)
      (r1v27 com.google.common.collect.ImmutableList)
      (r1v28 com.google.common.collect.ImmutableList)
      (r1v29 com.google.common.collect.ImmutableList)
     binds: [B:105:0x0014, B:107:0x0029, B:109:0x003e, B:111:0x004f, B:113:0x007c, B:115:0x008d, B:117:0x0136, B:119:0x01a3, B:121:0x01e4, B:123:0x01f5, B:125:0x0202, B:127:0x020b, B:129:0x0240] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Message(C5QF c5qf) {
        this.A0n = c5qf.A0n;
        this.A1X = c5qf.A1X;
        this.A0B = c5qf.A0B;
        ImmutableList immutableList = c5qf.A0z;
        String str = "affectedUsers";
        ImmutableList immutableList2 = immutableList;
        if (immutableList != null) {
            this.A0z = immutableList;
            this.A00 = c5qf.A00;
            this.A0m = c5qf.A0m;
            this.A0C = c5qf.A0C;
            ImmutableList immutableList3 = c5qf.A10;
            str = "attachments";
            immutableList2 = immutableList3;
            if (immutableList3 != null) {
                this.A10 = immutableList3;
                this.A1Y = c5qf.A1Y;
                this.A11 = c5qf.A11;
                this.A0o = c5qf.A0o;
                ImmutableMap immutableMap = c5qf.A1A;
                str = "broadcastRecipients";
                immutableList2 = immutableMap;
                if (immutableMap != 0) {
                    this.A1A = immutableMap;
                    this.A0p = c5qf.A0p;
                    this.A0H = c5qf.A0H;
                    ImmutableMap immutableMap2 = c5qf.A1B;
                    str = "clientTags";
                    immutableList2 = immutableMap2;
                    if (immutableMap2 != 0) {
                        this.A1B = immutableMap2;
                        this.A07 = c5qf.A07;
                        this.A1Z = c5qf.A1Z;
                        this.A02 = c5qf.A02;
                        this.A0g = c5qf.A0g;
                        this.A0A = c5qf.A0A;
                        this.A1a = c5qf.A1a;
                        this.A1b = c5qf.A1b;
                        this.A0T = c5qf.A0T;
                        this.A1S = c5qf.A1S;
                        Integer num = c5qf.A1I;
                        str = "editCount";
                        immutableList2 = num;
                        if (num != 0) {
                            this.A1I = num;
                            this.A12 = c5qf.A12;
                            this.A1T = c5qf.A1T;
                            ImmutableMap immutableMap3 = c5qf.A1C;
                            str = "extensibleMessageData";
                            immutableList2 = immutableMap3;
                            if (immutableMap3 != 0) {
                                this.A1C = immutableMap3;
                                this.A1c = c5qf.A1c;
                                this.A1J = c5qf.A1J;
                                this.A1d = c5qf.A1d;
                                this.A1e = c5qf.A1e;
                                this.A24 = c5qf.A24;
                                this.A0j = c5qf.A0j;
                                this.A0D = c5qf.A0D;
                                this.A0K = c5qf.A0K;
                                this.A0q = c5qf.A0q;
                                this.A25 = c5qf.A25;
                                this.A26 = c5qf.A26;
                                this.A0r = c5qf.A0r;
                                this.A1f = c5qf.A1f;
                                this.A0s = c5qf.A0s;
                                this.A0t = c5qf.A0t;
                                this.A0c = c5qf.A0c;
                                this.A27 = c5qf.A27;
                                this.A1E = c5qf.A1E;
                                this.A28 = c5qf.A28;
                                this.A29 = c5qf.A29;
                                this.A2A = c5qf.A2A;
                                this.A2B = c5qf.A2B;
                                this.A2C = c5qf.A2C;
                                this.A2D = c5qf.A2D;
                                this.A2E = c5qf.A2E;
                                this.A2F = c5qf.A2F;
                                this.A2G = c5qf.A2G;
                                this.A1F = c5qf.A1F;
                                this.A2H = c5qf.A2H;
                                this.A1g = c5qf.A1g;
                                this.A1U = c5qf.A1U;
                                this.A13 = c5qf.A13;
                                this.A1K = c5qf.A1K;
                                this.A1L = c5qf.A1L;
                                this.A0b = c5qf.A0b;
                                this.A1V = c5qf.A1V;
                                this.A1h = c5qf.A1h;
                                this.A0l = c5qf.A0l;
                                this.A0F = c5qf.A0F;
                                this.A0G = c5qf.A0G;
                                ImmutableList immutableList4 = c5qf.A14;
                                str = "metadataAtTextRanges";
                                immutableList2 = immutableList4;
                                if (immutableList4 != null) {
                                    this.A14 = immutableList4;
                                    this.A0N = c5qf.A0N;
                                    this.A0W = c5qf.A0W;
                                    this.A1i = c5qf.A1i;
                                    this.A1j = c5qf.A1j;
                                    this.A15 = c5qf.A15;
                                    this.A0X = c5qf.A0X;
                                    this.A0Y = c5qf.A0Y;
                                    this.A1M = c5qf.A1M;
                                    this.A1k = c5qf.A1k;
                                    this.A1N = c5qf.A1N;
                                    this.A1O = c5qf.A1O;
                                    this.A1l = c5qf.A1l;
                                    this.A1P = c5qf.A1P;
                                    this.A1m = c5qf.A1m;
                                    this.A1n = c5qf.A1n;
                                    this.A0J = c5qf.A0J;
                                    this.A1o = c5qf.A1o;
                                    this.A0u = c5qf.A0u;
                                    this.A0v = c5qf.A0v;
                                    this.A1p = c5qf.A1p;
                                    this.A1q = c5qf.A1q;
                                    this.A1r = c5qf.A1r;
                                    this.A0O = c5qf.A0O;
                                    this.A0P = c5qf.A0P;
                                    this.A0Z = c5qf.A0Z;
                                    ImmutableMap immutableMap4 = c5qf.A1D;
                                    str = "platformMetadata";
                                    immutableList2 = immutableMap4;
                                    if (immutableMap4 != 0) {
                                        this.A1D = immutableMap4;
                                        this.A1s = c5qf.A1s;
                                        this.A0a = c5qf.A0a;
                                        this.A16 = c5qf.A16;
                                        this.A17 = c5qf.A17;
                                        this.A0M = c5qf.A0M;
                                        this.A0E = c5qf.A0E;
                                        this.A03 = c5qf.A03;
                                        this.A1t = c5qf.A1t;
                                        this.A1u = c5qf.A1u;
                                        this.A1Q = c5qf.A1Q;
                                        this.A0I = c5qf.A0I;
                                        this.A0R = c5qf.A0R;
                                        this.A0Q = c5qf.A0Q;
                                        this.A0L = c5qf.A0L;
                                        ImmutableList immutableList5 = c5qf.A18;
                                        str = "sentMediaAttachments";
                                        immutableList2 = immutableList5;
                                        if (immutableList5 != null) {
                                            this.A18 = immutableList5;
                                            this.A0S = c5qf.A0S;
                                            this.A04 = c5qf.A04;
                                            ImmutableList immutableList6 = c5qf.A19;
                                            str = "shares";
                                            immutableList2 = immutableList6;
                                            if (immutableList6 != null) {
                                                this.A19 = immutableList6;
                                                this.A2I = c5qf.A2I;
                                                Boolean bool = c5qf.A1G;
                                                str = "shouldHideMessageForViewer";
                                                immutableList2 = bool;
                                                if (bool != 0) {
                                                    this.A1G = bool;
                                                    Boolean bool2 = c5qf.A1H;
                                                    str = "shouldHideReplyMessageForViewer";
                                                    immutableList2 = bool2;
                                                    if (bool2 != 0) {
                                                        this.A1H = bool2;
                                                        this.A2J = c5qf.A2J;
                                                        this.A0d = c5qf.A0d;
                                                        this.A1v = c5qf.A1v;
                                                        this.A1w = c5qf.A1w;
                                                        this.A1x = c5qf.A1x;
                                                        this.A0w = c5qf.A0w;
                                                        this.A1y = c5qf.A1y;
                                                        this.A01 = c5qf.A01;
                                                        this.A0k = c5qf.A0k;
                                                        this.A0U = c5qf.A0U;
                                                        this.A1z = c5qf.A1z;
                                                        Integer num2 = c5qf.A1R;
                                                        str = "takenDownState";
                                                        immutableList2 = num2;
                                                        if (num2 != 0) {
                                                            this.A1R = num2;
                                                            this.A0e = c5qf.A0e;
                                                            this.A0i = c5qf.A0i;
                                                            this.A0V = c5qf.A0V;
                                                            this.A1W = c5qf.A1W;
                                                            this.A05 = c5qf.A05;
                                                            this.A20 = c5qf.A20;
                                                            this.A0f = c5qf.A0f;
                                                            this.A21 = c5qf.A21;
                                                            this.A06 = c5qf.A06;
                                                            this.A22 = c5qf.A22;
                                                            this.A0x = c5qf.A0x;
                                                            this.A0h = c5qf.A0h;
                                                            this.A09 = c5qf.A09;
                                                            this.A0y = c5qf.A0y;
                                                            this.A08 = c5qf.A08;
                                                            this.A23 = Collections.unmodifiableSet(c5qf.A23);
                                                            boolean z = (A04() == C2A9.A0A) ^ (A08().A02 == C5QL.NONE);
                                                            if (z) {
                                                                PendingSendQueueKey pendingSendQueueKey = this.A0Q;
                                                                if ((pendingSendQueueKey == null || Objects.equal(pendingSendQueueKey.A01, this.A0V)) && (this.A0g == null || this.A0A == null)) {
                                                                    return;
                                                                } else {
                                                                    z = false;
                                                                }
                                                            }
                                                            Preconditions.checkArgument(z);
                                                        } else {
                                                            C2N6.A07(immutableList2, str);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }
}
