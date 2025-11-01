package com.facebook.messaging.model.threads;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.TriState;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.communitymessaging.threadfull.model.ThreadFullnessState;
import com.facebook.messaging.events.model.EventData;
import com.facebook.messaging.games.pushnotification.model.GamesPushNotificationSettings;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ads.AdContextData;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerDataModel;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemePayload;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CS;
import p000X.C24750yX;
import p000X.C2MO;
import p000X.C2MQ;
import p000X.C2MT;
import p000X.C2N6;
import p000X.C2U3;
import p000X.C4GG;
import p000X.C50902Mt;
import p000X.C61592qo;
import p000X.EnumC22728AqY;
import p000X.EnumC28011By;
import p000X.EnumC50882Mq;
import p000X.EnumC52332Tp;
import p000X.InterfaceC56722gQ;
import p000X.InterfaceC89344Er;

/* loaded from: classes2.dex */
public final class ThreadSummary implements Parcelable, InterfaceC89344Er {
    public static volatile C2MO A2d;
    public static volatile TriState A2e;
    public static volatile ThreadFullnessState A2f;
    public static volatile GroupThreadData A2g;
    public static volatile NotificationSetting A2h;
    public static volatile NotificationSetting A2i;
    public static volatile C2U3 A2j;
    public static volatile ThreadCustomization A2k;
    public static volatile ThreadRtcCallInfoData A2l;
    public static volatile EnumC50882Mq A2m;
    public static volatile C2MT A2n;
    public static volatile HeterogeneousMap A2o;
    public static volatile CompositeThreadThemeInfo A2p;
    public static volatile ImmutableList A2q;
    public static volatile Integer A2r;
    public static volatile String A2s;
    public static volatile String A2t;
    public static volatile String A2u;
    public static final Parcelable.Creator CREATOR = new C61592qo(44);
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final long A0A;
    public final long A0B;
    public final long A0C;
    public final long A0D;
    public final long A0E;
    public final long A0F;
    public final long A0G;
    public final long A0H;
    public final long A0I;
    public final long A0J;
    public final long A0K;
    public final long A0L;
    public final long A0M;
    public final long A0N;
    public final long A0O;
    public final Uri A0P;
    public final Uri A0Q;
    public final Uri A0R;
    public final Uri A0S;
    public final C2MO A0T;
    public final EnumC52332Tp A0U;
    public final TriState A0V;
    public final CallToAction A0W;
    public final CallToAction A0X;
    public final ThreadFullnessState A0Y;
    public final EventData A0Z;
    public final GamesPushNotificationSettings A0a;
    public final MessageSuggestedReply A0b;
    public final EnumC28011By A0c;
    public final MessageDraft A0d;
    public final ParticipantInfo A0e;
    public final ThreadKey A0f;
    public final ThreadKey A0g;
    public final ThreadKey A0h;
    public final ThreadKey A0i;
    public final AdsConversionsQPData A0j;
    public final GroupThreadData A0k;
    public final MarketplaceThreadData A0l;
    public final MontageThreadPreview A0m;
    public final NewFriendBumpThreadData A0n;
    public final NotificationSetting A0o;
    public final NotificationSetting A0p;
    public final C2U3 A0q;
    public final ProfessionalMetadata A0r;
    public final RelatedPageThreadData A0s;
    public final ThreadBookingRequests A0t;
    public final ThreadConnectivityData A0u;
    public final ThreadCustomization A0v;
    public final ThreadMediaPreview A0w;
    public final ThreadRtcCallInfoData A0x;
    public final EnumC50882Mq A0y;
    public final AdContextData A0z;

    @Deprecated
    public final MontageBucketPreview A10;
    public final C2MT A11;
    public final AnimatedThreadActivityBannerDataModel A12;
    public final Capabilities A13;
    public final HeterogeneousMap A14;
    public final CompositeThreadThemeInfo A15;
    public final ImmutableList A16;
    public final ImmutableList A17;
    public final ImmutableList A18;
    public final ImmutableList A19;
    public final ImmutableList A1A;
    public final ImmutableList A1B;
    public final ImmutableList A1C;
    public final ImmutableList A1D;
    public final ImmutableList A1E;
    public final ImmutableList A1F;
    public final ImmutableList A1G;
    public final ImmutableList A1H;
    public final ImmutableMap A1I;
    public final ImmutableMap A1J;
    public final ImmutableSet A1K;
    public final Boolean A1L;
    public final Boolean A1M;
    public final Integer A1N;
    public final Integer A1O;
    public final Integer A1P;
    public final Integer A1Q;
    public final Integer A1R;
    public final Integer A1S;
    public final Integer A1T;
    public final Integer A1U;
    public final Long A1V;
    public final Long A1W;
    public final Long A1X;
    public final Long A1Y;
    public final Long A1Z;
    public final Long A1a;
    public final Long A1b;
    public final Long A1c;
    public final Long A1d;
    public final Long A1e;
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
    public final String A23;
    public final String A24;
    public final String A25;
    public final String A26;
    public final Set A27;
    public final boolean A28;
    public final boolean A29;
    public final boolean A2A;
    public final boolean A2B;
    public final boolean A2C;

    @Deprecated
    public final boolean A2D;
    public final boolean A2E;
    public final boolean A2F;
    public final boolean A2G;
    public final boolean A2H;
    public final boolean A2I;
    public final boolean A2J;
    public final boolean A2K;
    public final boolean A2L;
    public final boolean A2M;
    public final boolean A2N;
    public final boolean A2O;
    public final boolean A2P;
    public final boolean A2Q;
    public final boolean A2R;
    public final boolean A2S;
    public final boolean A2T;
    public final boolean A2U;
    public final boolean A2V;
    public final boolean A2W;
    public final boolean A2X;
    public final boolean A2Y;
    public final boolean A2Z;
    public final boolean A2a;
    public final boolean A2b;
    public final boolean A2c;

    public ThreadSummary(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A04 = parcel.readLong();
        ImmutableList immutableListCopyOf = null;
        if (parcel.readInt() == 0) {
            this.A1V = null;
        } else {
            this.A1V = C18O.A0a(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1f = null;
        } else {
            this.A1f = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0z = null;
        } else {
            this.A0z = (AdContextData) AdContextData.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1g = null;
        } else {
            this.A1g = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1h = null;
        } else {
            this.A1h = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1i = null;
        } else {
            this.A1i = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0j = null;
        } else {
            this.A0j = (AdsConversionsQPData) parcel.readParcelable(classLoaderA0Q);
        }
        int iA02 = 0;
        if (parcel.readInt() == 0) {
            this.A16 = null;
        } else {
            int i = parcel.readInt();
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            int iA01 = 0;
            while (iA01 < i) {
                iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
            }
            this.A16 = ImmutableList.copyOf((Collection) arrayListA0u);
        }
        if (parcel.readInt() == 0) {
            this.A1W = null;
        } else {
            this.A1W = C18O.A0a(parcel);
        }
        this.A28 = AnonymousClass001.A1P(parcel.readInt(), 1);
        if (parcel.readInt() == 0) {
            this.A1X = null;
        } else {
            this.A1X = C18O.A0a(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A12 = null;
        } else {
            this.A12 = (AnimatedThreadActivityBannerDataModel) AnimatedThreadActivityBannerDataModel.CREATOR.createFromParcel(parcel);
        }
        this.A05 = parcel.readLong();
        this.A01 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A0P = null;
        } else {
            this.A0P = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        int i2 = parcel.readInt();
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(i2);
        int iA012 = 0;
        while (iA012 < i2) {
            iA012 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u2, iA012);
        }
        this.A17 = ImmutableList.copyOf((Collection) arrayListA0u2);
        if (parcel.readInt() == 0) {
            this.A0o = null;
        } else {
            this.A0o = (NotificationSetting) NotificationSetting.CREATOR.createFromParcel(parcel);
        }
        this.A29 = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A0T = null;
        } else {
            this.A0T = C2MO.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A13 = null;
        } else {
            this.A13 = (Capabilities) Capabilities.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1N = null;
        } else {
            this.A1N = C0RG.A00(2)[parcel.readInt()];
        }
        int i3 = parcel.readInt();
        EnumC22728AqY[] enumC22728AqYArr = new EnumC22728AqY[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            enumC22728AqYArr[i4] = EnumC22728AqY.values()[parcel.readInt()];
        }
        this.A1K = ImmutableSet.A09(enumC22728AqYArr);
        if (parcel.readInt() == 0) {
            this.A18 = null;
        } else {
            int i5 = parcel.readInt();
            ArrayList arrayListA0u3 = AnonymousClass001.A0u(i5);
            int iA013 = 0;
            while (iA013 < i5) {
                iA013 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u3, iA013);
            }
            this.A18 = ImmutableList.copyOf((Collection) arrayListA0u3);
        }
        this.A06 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A1j = null;
        } else {
            this.A1j = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0Q = null;
        } else {
            this.A0Q = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        this.A07 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A15 = null;
        } else {
            this.A15 = (CompositeThreadThemeInfo) CompositeThreadThemeInfo.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1Y = null;
        } else {
            this.A1Y = C18O.A0a(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1k = null;
        } else {
            this.A1k = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1Z = null;
        } else {
            this.A1Z = C18O.A0a(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1a = null;
        } else {
            this.A1a = C18O.A0a(parcel);
        }
        this.A2A = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A1l = null;
        } else {
            this.A1l = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0d = null;
        } else {
            this.A0d = (MessageDraft) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1O = null;
        } else {
            this.A1O = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readInt() == 0) {
            this.A0Z = null;
        } else {
            this.A0Z = (EventData) EventData.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0c = null;
        } else {
            this.A0c = EnumC28011By.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A0a = null;
        } else {
            this.A0a = (GamesPushNotificationSettings) GamesPushNotificationSettings.CREATOR.createFromParcel(parcel);
        }
        this.A00 = parcel.readFloat();
        if (parcel.readInt() == 0) {
            this.A1P = null;
        } else {
            this.A1P = C0RG.A00(3)[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A0k = null;
        } else {
            this.A0k = (GroupThreadData) GroupThreadData.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0U = null;
        } else {
            this.A0U = EnumC52332Tp.values()[parcel.readInt()];
        }
        this.A2B = C18P.A1T(parcel);
        this.A2C = C18P.A1T(parcel);
        this.A2D = C18P.A1T(parcel);
        this.A2E = C18P.A1T(parcel);
        this.A2F = C18P.A1T(parcel);
        this.A2G = C18P.A1T(parcel);
        this.A2H = C18P.A1T(parcel);
        this.A2I = C18P.A1T(parcel);
        this.A2J = C18P.A1T(parcel);
        this.A2K = C18P.A1T(parcel);
        this.A2L = C18P.A1T(parcel);
        this.A2M = C18P.A1T(parcel);
        this.A2N = C18P.A1T(parcel);
        this.A2O = C18P.A1T(parcel);
        this.A2P = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A1L = null;
        } else {
            this.A1L = Boolean.valueOf(C18P.A1T(parcel));
        }
        this.A2Q = C18P.A1T(parcel);
        this.A2R = C18P.A1T(parcel);
        this.A2S = C18P.A1T(parcel);
        this.A2T = C18P.A1T(parcel);
        this.A2U = C18P.A1T(parcel);
        this.A2V = C18P.A1T(parcel);
        this.A02 = parcel.readInt();
        this.A2W = C18P.A1T(parcel);
        this.A2X = C18P.A1T(parcel);
        this.A2Y = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A0V = null;
        } else {
            this.A0V = TriState.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A1Q = null;
        } else {
            this.A1Q = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readInt() == 0) {
            this.A1M = null;
        } else {
            this.A1M = Boolean.valueOf(C18P.A1T(parcel));
        }
        this.A2Z = C18P.A1T(parcel);
        this.A2a = C18P.A1T(parcel);
        this.A2b = C18P.A1T(parcel);
        this.A2c = parcel.readInt() == 1;
        this.A08 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A0R = null;
        } else {
            this.A0R = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1b = null;
        } else {
            this.A1b = C18O.A0a(parcel);
        }
        this.A09 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A1m = null;
        } else {
            this.A1m = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0W = null;
        } else {
            this.A0W = (CallToAction) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1n = null;
        } else {
            this.A1n = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A1o = null;
        } else {
            this.A1o = parcel.readString();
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
        this.A0A = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A19 = null;
        } else {
            int i6 = parcel.readInt();
            ArrayList arrayListA0u4 = AnonymousClass001.A0u(i6);
            for (int i7 = 0; i7 < i6; i7++) {
                arrayListA0u4.add(C18O.A0a(parcel));
            }
            this.A19 = ImmutableList.copyOf((Collection) arrayListA0u4);
        }
        this.A0B = parcel.readLong();
        this.A0C = parcel.readLong();
        this.A0D = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A0X = null;
        } else {
            this.A0X = (CallToAction) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1R = null;
        } else {
            this.A1R = Integer.valueOf(parcel.readInt());
        }
        this.A1r = parcel.readString();
        HashMap mapA0w = AnonymousClass001.A0w();
        int i8 = parcel.readInt();
        for (int i9 = 0; i9 < i8; i9++) {
            mapA0w.put(parcel.readString(), MagicWord.CREATOR.createFromParcel(parcel));
        }
        this.A1I = ImmutableMap.copyOf((Map) mapA0w);
        if (parcel.readInt() == 0) {
            this.A0l = null;
        } else {
            this.A0l = (MarketplaceThreadData) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0w = null;
        } else {
            this.A0w = (ThreadMediaPreview) ThreadMediaPreview.CREATOR.createFromParcel(parcel);
        }
        this.A0E = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A0b = null;
        } else {
            this.A0b = (MessageSuggestedReply) MessageSuggestedReply.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A14 = null;
        } else {
            this.A14 = (HeterogeneousMap) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0y = null;
        } else {
            this.A0y = EnumC50882Mq.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A10 = null;
        } else {
            this.A10 = (MontageBucketPreview) MontageBucketPreview.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0f = null;
        } else {
            this.A0f = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0m = null;
        } else {
            this.A0m = (MontageThreadPreview) MontageThreadPreview.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1s = null;
        } else {
            this.A1s = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0n = null;
        } else {
            this.A0n = (NewFriendBumpThreadData) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1c = null;
        } else {
            this.A1c = C18O.A0a(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1S = null;
        } else {
            this.A1S = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readInt() == 0) {
            this.A0p = null;
        } else {
            this.A0p = (NotificationSetting) NotificationSetting.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1d = null;
        } else {
            this.A1d = C18O.A0a(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1A = null;
        } else {
            int i10 = parcel.readInt();
            ArrayList arrayListA0u5 = AnonymousClass001.A0u(i10);
            int iA014 = 0;
            while (iA014 < i10) {
                iA014 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u5, iA014);
            }
            this.A1A = ImmutableList.copyOf((Collection) arrayListA0u5);
        }
        if (parcel.readInt() == 0) {
            this.A0q = null;
        } else {
            this.A0q = C2U3.values()[parcel.readInt()];
        }
        this.A0F = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A1t = null;
        } else {
            this.A1t = parcel.readString();
        }
        this.A0G = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A0g = null;
        } else {
            this.A0g = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A1u = null;
        } else {
            this.A1u = parcel.readString();
        }
        int i11 = parcel.readInt();
        ArrayList arrayListA0u6 = AnonymousClass001.A0u(i11);
        int iA015 = 0;
        while (iA015 < i11) {
            iA015 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u6, iA015);
        }
        this.A1B = ImmutableList.copyOf((Collection) arrayListA0u6);
        if (parcel.readInt() == 0) {
            this.A1C = null;
        } else {
            int i12 = parcel.readInt();
            ArrayList arrayListA0u7 = AnonymousClass001.A0u(i12);
            for (int i13 = 0; i13 < i12; i13++) {
                arrayListA0u7.add(C1CS.values()[parcel.readInt()]);
            }
            this.A1C = ImmutableList.copyOf((Collection) arrayListA0u7);
        }
        if (parcel.readInt() == 0) {
            this.A1v = null;
        } else {
            this.A1v = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0S = null;
        } else {
            this.A0S = (Uri) parcel.readParcelable(classLoaderA0Q);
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
            this.A1y = null;
        } else {
            this.A1y = parcel.readString();
        }
        this.A0H = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A0r = null;
        } else {
            this.A0r = (ProfessionalMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1z = null;
        } else {
            this.A1z = parcel.readString();
        }
        this.A0I = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A1D = null;
        } else {
            int i14 = parcel.readInt();
            ArrayList arrayListA0u8 = AnonymousClass001.A0u(i14);
            int iA022 = 0;
            while (iA022 < i14) {
                iA022 = C18O.A02(parcel, arrayListA0u8, iA022);
            }
            this.A1D = ImmutableList.copyOf((Collection) arrayListA0u8);
        }
        if (parcel.readInt() == 0) {
            this.A1E = null;
        } else {
            int i15 = parcel.readInt();
            ArrayList arrayListA0u9 = AnonymousClass001.A0u(i15);
            int iA023 = 0;
            while (iA023 < i15) {
                iA023 = C18O.A02(parcel, arrayListA0u9, iA023);
            }
            this.A1E = ImmutableList.copyOf((Collection) arrayListA0u9);
        }
        if (parcel.readInt() == 0) {
            this.A1F = null;
        } else {
            int i16 = parcel.readInt();
            ArrayList arrayListA0u10 = AnonymousClass001.A0u(i16);
            int iA024 = 0;
            while (iA024 < i16) {
                iA024 = C18O.A02(parcel, arrayListA0u10, iA024);
            }
            this.A1F = ImmutableList.copyOf((Collection) arrayListA0u10);
        }
        if (parcel.readInt() == 0) {
            this.A1e = null;
        } else {
            this.A1e = C18O.A0a(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0s = null;
        } else {
            this.A0s = (RelatedPageThreadData) parcel.readParcelable(classLoaderA0Q);
        }
        this.A0J = parcel.readLong();
        this.A0K = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A20 = null;
        } else {
            this.A20 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0h = null;
        } else {
            this.A0h = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
        }
        int i17 = parcel.readInt();
        ArrayList arrayListA0u11 = AnonymousClass001.A0u(i17);
        int iA016 = 0;
        while (iA016 < i17) {
            iA016 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u11, iA016);
        }
        this.A1G = ImmutableList.copyOf((Collection) arrayListA0u11);
        this.A0L = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A21 = null;
        } else {
            this.A21 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0e = null;
        } else {
            this.A0e = (ParticipantInfo) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A1T = null;
        } else {
            this.A1T = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readInt() == 0) {
            this.A0t = null;
        } else {
            this.A0t = (ThreadBookingRequests) ThreadBookingRequests.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0u = null;
        } else {
            this.A0u = (ThreadConnectivityData) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0v = null;
        } else {
            this.A0v = (ThreadCustomization) ThreadCustomization.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0Y = null;
        } else {
            this.A0Y = ThreadFullnessState.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A1U = null;
        } else {
            this.A1U = Integer.valueOf(parcel.readInt());
        }
        this.A0i = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
        if (parcel.readInt() == 0) {
            this.A22 = null;
        } else {
            this.A22 = parcel.readString();
        }
        this.A0M = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A23 = null;
        } else {
            this.A23 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0x = null;
        } else {
            this.A0x = (ThreadRtcCallInfoData) ThreadRtcCallInfoData.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A11 = null;
        } else {
            this.A11 = C2MT.values()[parcel.readInt()];
        }
        HashMap mapA0w2 = AnonymousClass001.A0w();
        int i18 = parcel.readInt();
        for (int i19 = 0; i19 < i18; i19++) {
            mapA0w2.put(parcel.readString(), ThreadThemePayload.CREATOR.createFromParcel(parcel));
        }
        this.A1J = ImmutableMap.copyOf((Map) mapA0w2);
        if (parcel.readInt() == 0) {
            this.A24 = null;
        } else {
            this.A24 = parcel.readString();
        }
        this.A0N = parcel.readLong();
        this.A03 = parcel.readInt();
        this.A0O = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A25 = null;
        } else {
            this.A25 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A26 = null;
        } else {
            this.A26 = parcel.readString();
        }
        if (parcel.readInt() != 0) {
            int i20 = parcel.readInt();
            ArrayList arrayListA0u12 = AnonymousClass001.A0u(i20);
            int iA017 = 0;
            while (iA017 < i20) {
                iA017 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u12, iA017);
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u12);
        }
        this.A1H = immutableListCopyOf;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i21 = parcel.readInt();
        while (iA02 < i21) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A27 = Collections.unmodifiableSet(hashSetA0x);
    }

    @Override // p000X.InterfaceC89344Er
    public NotificationSetting AdG() {
        if (this.A27.contains("callNotificationSetting")) {
            return this.A0o;
        }
        if (A2h == null) {
            synchronized (this) {
                if (A2h == null) {
                    A2h = NotificationSetting.A06;
                }
            }
        }
        return A2h;
    }

    @Override // p000X.InterfaceC89344Er
    public C2MO Adv() {
        if (this.A27.contains("cannotReplyReason")) {
            return this.A0T;
        }
        if (A2d == null) {
            synchronized (this) {
                if (A2d == null) {
                    A2d = C2MO.A0B;
                }
            }
        }
        return A2d;
    }

    @Override // p000X.InterfaceC89344Er
    public CompositeThreadThemeInfo Afc() {
        if (this.A27.contains("compositeThreadThemeInfo")) {
            return this.A15;
        }
        if (A2p == null) {
            synchronized (this) {
                if (A2p == null) {
                    A2p = InterfaceC56722gQ.A00;
                }
            }
        }
        return A2p;
    }

    @Override // p000X.InterfaceC89344Er
    public GroupThreadData Aqk() {
        if (this.A27.contains("groupThreadData")) {
            return this.A0k;
        }
        if (A2g == null) {
            synchronized (this) {
                if (A2g == null) {
                    A2g = new GroupThreadData(new C50902Mt());
                }
            }
        }
        return A2g;
    }

    @Override // p000X.InterfaceC89344Er
    public String AvS() {
        if (this.A27.contains("lastMessageAdminTextType")) {
            return this.A1m;
        }
        if (A2s == null) {
            synchronized (this) {
                if (A2s == null) {
                    A2s = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                }
            }
        }
        return A2s;
    }

    @Override // p000X.InterfaceC89344Er
    public String AvT() {
        if (this.A27.contains("lastMessageBreadcrumbType")) {
            return this.A1n;
        }
        if (A2t == null) {
            synchronized (this) {
                if (A2t == null) {
                    A2t = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                }
            }
        }
        return A2t;
    }

    @Override // p000X.InterfaceC89344Er
    public ImmutableList AvU() {
        if (this.A27.contains("lastMissedCallParticipantIDs")) {
            return this.A19;
        }
        if (A2q == null) {
            synchronized (this) {
                if (A2q == null) {
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    C24750yX.A0C(immutableListM410of);
                    A2q = immutableListM410of;
                }
            }
        }
        return A2q;
    }

    @Override // p000X.InterfaceC89344Er
    public HeterogeneousMap B06() {
        if (this.A27.contains("metadata")) {
            return this.A14;
        }
        if (A2o == null) {
            synchronized (this) {
                if (A2o == null) {
                    A2o = HeterogeneousMap.A02;
                }
            }
        }
        return A2o;
    }

    @Override // p000X.InterfaceC89344Er
    public EnumC50882Mq B0f() {
        if (this.A27.contains("missedCallStatus")) {
            return this.A0y;
        }
        if (A2m == null) {
            synchronized (this) {
                if (A2m == null) {
                    A2m = EnumC50882Mq.A03;
                }
            }
        }
        return A2m;
    }

    @Override // p000X.InterfaceC89344Er
    public int B2T() {
        Integer num;
        if (this.A27.contains("notificationGroupSetting")) {
            num = this.A1S;
        } else {
            if (A2r == null) {
                synchronized (this) {
                    if (A2r == null) {
                        A2r = 0;
                    }
                }
            }
            num = A2r;
        }
        return num.intValue();
    }

    @Override // p000X.InterfaceC89344Er
    public NotificationSetting B2U() {
        if (this.A27.contains("notificationSetting")) {
            return this.A0p;
        }
        if (A2i == null) {
            synchronized (this) {
                if (A2i == null) {
                    A2i = NotificationSetting.A06;
                }
            }
        }
        return A2i;
    }

    @Override // p000X.InterfaceC89344Er
    public C2U3 B3R() {
        if (this.A27.contains("optimisticGroupState")) {
            return this.A0q;
        }
        if (A2j == null) {
            synchronized (this) {
                if (A2j == null) {
                    A2j = C2U3.A04;
                }
            }
        }
        return A2j;
    }

    @Override // p000X.InterfaceC89344Er
    public String B6Y() {
        if (this.A27.contains("policyViolationContentVisibility")) {
            return this.A1y;
        }
        if (A2u == null) {
            synchronized (this) {
                if (A2u == null) {
                    A2u = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                }
            }
        }
        return A2u;
    }

    @Override // p000X.InterfaceC89344Er
    public ThreadCustomization BIp() {
        if (this.A27.contains("threadCustomization")) {
            return this.A0v;
        }
        if (A2k == null) {
            synchronized (this) {
                if (A2k == null) {
                    A2k = ThreadCustomization.A03;
                }
            }
        }
        return A2k;
    }

    @Override // p000X.InterfaceC89344Er
    public ThreadFullnessState BIs() {
        if (this.A27.contains("threadFullnessState")) {
            return this.A0Y;
        }
        if (A2f == null) {
            synchronized (this) {
                if (A2f == null) {
                    A2f = ThreadFullnessState.A04;
                }
            }
        }
        return A2f;
    }

    @Override // p000X.InterfaceC89344Er
    public ThreadRtcCallInfoData BJ5() {
        if (this.A27.contains("threadRtcCallInfoData")) {
            return this.A0x;
        }
        if (A2l == null) {
            synchronized (this) {
                if (A2l == null) {
                    A2l = ThreadRtcCallInfoData.A05;
                }
            }
        }
        return A2l;
    }

    @Override // p000X.InterfaceC89344Er
    public C2MT BJ7() {
        if (this.A27.contains("threadStatus")) {
            return this.A11;
        }
        if (A2n == null) {
            synchronized (this) {
                if (A2n == null) {
                    A2n = C2MT.A03;
                }
            }
        }
        return A2n;
    }

    @Override // p000X.InterfaceC89344Er
    public TriState Bbu() {
        if (this.A27.contains("isThreadQueueEnabled")) {
            return this.A0V;
        }
        if (A2e == null) {
            synchronized (this) {
                if (A2e == null) {
                    A2e = TriState.UNSET;
                }
            }
        }
        return A2e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadSummary) {
                ThreadSummary threadSummary = (ThreadSummary) obj;
                if (this.A04 != threadSummary.A04 || !C24750yX.areEqual(this.A1V, threadSummary.A1V) || !C24750yX.areEqual(this.A1f, threadSummary.A1f) || !C24750yX.areEqual(this.A0z, threadSummary.A0z) || !C24750yX.areEqual(this.A1g, threadSummary.A1g) || !C24750yX.areEqual(this.A1h, threadSummary.A1h) || !C24750yX.areEqual(this.A1i, threadSummary.A1i) || !C24750yX.areEqual(this.A0j, threadSummary.A0j) || !C24750yX.areEqual(this.A16, threadSummary.A16) || !C24750yX.areEqual(this.A1W, threadSummary.A1W) || this.A28 != threadSummary.A28 || !C24750yX.areEqual(this.A1X, threadSummary.A1X) || !C24750yX.areEqual(this.A12, threadSummary.A12) || this.A05 != threadSummary.A05 || this.A01 != threadSummary.A01 || !C24750yX.areEqual(this.A0P, threadSummary.A0P) || !C24750yX.areEqual(this.A17, threadSummary.A17) || !C24750yX.areEqual(AdG(), threadSummary.AdG()) || this.A29 != threadSummary.A29 || Adv() != threadSummary.Adv() || !C24750yX.areEqual(this.A13, threadSummary.A13) || this.A1N != threadSummary.A1N || !C24750yX.areEqual(this.A1K, threadSummary.A1K) || !C24750yX.areEqual(this.A18, threadSummary.A18) || this.A06 != threadSummary.A06 || !C24750yX.areEqual(this.A1j, threadSummary.A1j) || !C24750yX.areEqual(this.A0Q, threadSummary.A0Q) || this.A07 != threadSummary.A07 || !C24750yX.areEqual(Afc(), threadSummary.Afc()) || !C24750yX.areEqual(this.A1Y, threadSummary.A1Y) || !C24750yX.areEqual(this.A1k, threadSummary.A1k) || !C24750yX.areEqual(this.A1Z, threadSummary.A1Z) || !C24750yX.areEqual(this.A1a, threadSummary.A1a) || this.A2A != threadSummary.A2A || !C24750yX.areEqual(this.A1l, threadSummary.A1l) || !C24750yX.areEqual(this.A0d, threadSummary.A0d) || !C24750yX.areEqual(this.A1O, threadSummary.A1O) || !C24750yX.areEqual(this.A0Z, threadSummary.A0Z) || this.A0c != threadSummary.A0c || !C24750yX.areEqual(this.A0a, threadSummary.A0a) || this.A00 != threadSummary.A00 || this.A1P != threadSummary.A1P || !C24750yX.areEqual(Aqk(), threadSummary.Aqk()) || this.A0U != threadSummary.A0U || this.A2B != threadSummary.A2B || this.A2C != threadSummary.A2C || this.A2D != threadSummary.A2D || this.A2E != threadSummary.A2E || this.A2F != threadSummary.A2F || this.A2G != threadSummary.A2G || this.A2H != threadSummary.A2H || this.A2I != threadSummary.A2I || this.A2J != threadSummary.A2J || this.A2K != threadSummary.A2K || this.A2L != threadSummary.A2L || this.A2M != threadSummary.A2M || this.A2N != threadSummary.A2N || this.A2O != threadSummary.A2O || this.A2P != threadSummary.A2P || !C24750yX.areEqual(this.A1L, threadSummary.A1L) || this.A2Q != threadSummary.A2Q || this.A2R != threadSummary.A2R || this.A2S != threadSummary.A2S || this.A2T != threadSummary.A2T || this.A2U != threadSummary.A2U || this.A2V != threadSummary.A2V || this.A02 != threadSummary.A02 || this.A2W != threadSummary.A2W || this.A2X != threadSummary.A2X || this.A2Y != threadSummary.A2Y || Bbu() != threadSummary.Bbu() || !C24750yX.areEqual(this.A1Q, threadSummary.A1Q) || !C24750yX.areEqual(this.A1M, threadSummary.A1M) || this.A2Z != threadSummary.A2Z || this.A2a != threadSummary.A2a || this.A2b != threadSummary.A2b || this.A2c != threadSummary.A2c || this.A08 != threadSummary.A08 || !C24750yX.areEqual(this.A0R, threadSummary.A0R) || !C24750yX.areEqual(this.A1b, threadSummary.A1b) || this.A09 != threadSummary.A09 || !C24750yX.areEqual(AvS(), threadSummary.AvS()) || !C24750yX.areEqual(this.A0W, threadSummary.A0W) || !C24750yX.areEqual(AvT(), threadSummary.AvT()) || !C24750yX.areEqual(this.A1o, threadSummary.A1o) || !C24750yX.areEqual(this.A1p, threadSummary.A1p) || !C24750yX.areEqual(this.A1q, threadSummary.A1q) || this.A0A != threadSummary.A0A || !C24750yX.areEqual(AvU(), threadSummary.AvU()) || this.A0B != threadSummary.A0B || this.A0C != threadSummary.A0C || this.A0D != threadSummary.A0D || !C24750yX.areEqual(this.A0X, threadSummary.A0X) || !C24750yX.areEqual(this.A1R, threadSummary.A1R) || !C24750yX.areEqual(this.A1r, threadSummary.A1r) || !C24750yX.areEqual(this.A1I, threadSummary.A1I) || !C24750yX.areEqual(this.A0l, threadSummary.A0l) || !C24750yX.areEqual(this.A0w, threadSummary.A0w) || this.A0E != threadSummary.A0E || !C24750yX.areEqual(this.A0b, threadSummary.A0b) || !C24750yX.areEqual(B06(), threadSummary.B06()) || B0f() != threadSummary.B0f() || !C24750yX.areEqual(this.A10, threadSummary.A10) || !C24750yX.areEqual(this.A0f, threadSummary.A0f) || !C24750yX.areEqual(this.A0m, threadSummary.A0m) || !C24750yX.areEqual(this.A1s, threadSummary.A1s) || !C24750yX.areEqual(this.A0n, threadSummary.A0n) || !C24750yX.areEqual(this.A1c, threadSummary.A1c) || B2T() != threadSummary.B2T() || !C24750yX.areEqual(B2U(), threadSummary.B2U()) || !C24750yX.areEqual(this.A1d, threadSummary.A1d) || !C24750yX.areEqual(this.A1A, threadSummary.A1A) || B3R() != threadSummary.B3R() || this.A0F != threadSummary.A0F || !C24750yX.areEqual(this.A1t, threadSummary.A1t) || this.A0G != threadSummary.A0G || !C24750yX.areEqual(this.A0g, threadSummary.A0g) || !C24750yX.areEqual(this.A1u, threadSummary.A1u) || !C24750yX.areEqual(this.A1B, threadSummary.A1B) || !C24750yX.areEqual(this.A1C, threadSummary.A1C) || !C24750yX.areEqual(this.A1v, threadSummary.A1v) || !C24750yX.areEqual(this.A0S, threadSummary.A0S) || !C24750yX.areEqual(this.A1w, threadSummary.A1w) || !C24750yX.areEqual(this.A1x, threadSummary.A1x) || !C24750yX.areEqual(B6Y(), threadSummary.B6Y()) || this.A0H != threadSummary.A0H || !C24750yX.areEqual(this.A0r, threadSummary.A0r) || !C24750yX.areEqual(this.A1z, threadSummary.A1z) || this.A0I != threadSummary.A0I || !C24750yX.areEqual(this.A1D, threadSummary.A1D) || !C24750yX.areEqual(this.A1E, threadSummary.A1E) || !C24750yX.areEqual(this.A1F, threadSummary.A1F) || !C24750yX.areEqual(this.A1e, threadSummary.A1e) || !C24750yX.areEqual(this.A0s, threadSummary.A0s) || this.A0J != threadSummary.A0J || this.A0K != threadSummary.A0K || !C24750yX.areEqual(this.A20, threadSummary.A20) || !C24750yX.areEqual(this.A0h, threadSummary.A0h) || !C24750yX.areEqual(this.A1G, threadSummary.A1G) || this.A0L != threadSummary.A0L || !C24750yX.areEqual(this.A21, threadSummary.A21) || !C24750yX.areEqual(this.A0e, threadSummary.A0e) || !C24750yX.areEqual(this.A1T, threadSummary.A1T) || !C24750yX.areEqual(this.A0t, threadSummary.A0t) || !C24750yX.areEqual(this.A0u, threadSummary.A0u) || !C24750yX.areEqual(BIp(), threadSummary.BIp()) || BIs() != threadSummary.BIs() || !C24750yX.areEqual(this.A1U, threadSummary.A1U) || !C24750yX.areEqual(this.A0i, threadSummary.A0i) || !C24750yX.areEqual(this.A22, threadSummary.A22) || this.A0M != threadSummary.A0M || !C24750yX.areEqual(this.A23, threadSummary.A23) || !C24750yX.areEqual(BJ5(), threadSummary.BJ5()) || BJ7() != threadSummary.BJ7() || !C24750yX.areEqual(this.A1J, threadSummary.A1J) || !C24750yX.areEqual(this.A24, threadSummary.A24) || this.A0N != threadSummary.A0N || this.A03 != threadSummary.A03 || this.A0O != threadSummary.A0O || !C24750yX.areEqual(this.A25, threadSummary.A25) || !C24750yX.areEqual(this.A26, threadSummary.A26) || !C24750yX.areEqual(this.A1H, threadSummary.A1H)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A04;
        int iA02 = C2N6.A02(C2N6.A04(AdG(), C2N6.A04(this.A17, C2N6.A04(this.A0P, (C2N6.A01(C2N6.A04(this.A12, C2N6.A04(this.A1X, C2N6.A02(C2N6.A04(this.A1W, C2N6.A04(this.A16, C2N6.A04(this.A0j, C2N6.A04(this.A1i, C2N6.A04(this.A1h, C2N6.A04(this.A1g, C2N6.A04(this.A0z, C2N6.A04(this.A1f, C2N6.A04(this.A1V, ((int) (j ^ (j >>> 32))) + 31))))))))), this.A28))), this.A05) * 31) + this.A01))), this.A29);
        C2MO c2moAdv = Adv();
        int iA04 = C2N6.A04(this.A13, (iA02 * 31) + (c2moAdv == null ? -1 : c2moAdv.ordinal()));
        Integer num = this.A1N;
        int iA042 = C2N6.A04(this.A0Z, C2N6.A04(this.A1O, C2N6.A04(this.A0d, C2N6.A04(this.A1l, C2N6.A02(C2N6.A04(this.A1a, C2N6.A04(this.A1Z, C2N6.A04(this.A1k, C2N6.A04(this.A1Y, C2N6.A04(Afc(), C2N6.A01(C2N6.A04(this.A0Q, C2N6.A04(this.A1j, C2N6.A01(C2N6.A04(this.A18, C2N6.A04(this.A1K, (iA04 * 31) + (num == null ? -1 : num.intValue()))), this.A06))), this.A07)))))), this.A2A)))));
        EnumC28011By enumC28011By = this.A0c;
        int iA043 = (C2N6.A04(this.A0a, (iA042 * 31) + (enumC28011By == null ? -1 : enumC28011By.ordinal())) * 31) + Float.floatToIntBits(this.A00);
        Integer num2 = this.A1P;
        int iA044 = C2N6.A04(Aqk(), (iA043 * 31) + (num2 == null ? -1 : num2.intValue()));
        EnumC52332Tp enumC52332Tp = this.A0U;
        int iA022 = C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A1L, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((iA044 * 31) + (enumC52332Tp == null ? -1 : enumC52332Tp.ordinal()), this.A2B), this.A2C), this.A2D), this.A2E), this.A2F), this.A2G), this.A2H), this.A2I), this.A2J), this.A2K), this.A2L), this.A2M), this.A2N), this.A2O), this.A2P)), this.A2Q), this.A2R), this.A2S), this.A2T), this.A2U), this.A2V) * 31) + this.A02, this.A2W), this.A2X), this.A2Y);
        TriState triStateBbu = Bbu();
        int iA045 = C2N6.A04(B06(), C2N6.A04(this.A0b, C2N6.A01(C2N6.A04(this.A0w, C2N6.A04(this.A0l, C2N6.A04(this.A1I, C2N6.A04(this.A1r, C2N6.A04(this.A1R, C2N6.A04(this.A0X, C2N6.A01(C2N6.A01(C2N6.A01(C2N6.A04(AvU(), C2N6.A01(C2N6.A04(this.A1q, C2N6.A04(this.A1p, C2N6.A04(this.A1o, C2N6.A04(AvT(), C2N6.A04(this.A0W, C2N6.A04(AvS(), C2N6.A01(C2N6.A04(this.A1b, C2N6.A04(this.A0R, C2N6.A01(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A1M, C2N6.A04(this.A1Q, (iA022 * 31) + (triStateBbu == null ? -1 : triStateBbu.ordinal()))), this.A2Z), this.A2a), this.A2b), this.A2c), this.A08))), this.A09))))))), this.A0A)), this.A0B), this.A0C), this.A0D))))))), this.A0E)));
        EnumC50882Mq enumC50882MqB0f = B0f();
        int iA046 = C2N6.A04(this.A1A, C2N6.A04(this.A1d, C2N6.A04(B2U(), (C2N6.A04(this.A1c, C2N6.A04(this.A0n, C2N6.A04(this.A1s, C2N6.A04(this.A0m, C2N6.A04(this.A0f, C2N6.A04(this.A10, (iA045 * 31) + (enumC50882MqB0f == null ? -1 : enumC50882MqB0f.ordinal()))))))) * 31) + B2T())));
        C2U3 c2u3B3R = B3R();
        int iA047 = C2N6.A04(BIp(), C2N6.A04(this.A0u, C2N6.A04(this.A0t, C2N6.A04(this.A1T, C2N6.A04(this.A0e, C2N6.A04(this.A21, C2N6.A01(C2N6.A04(this.A1G, C2N6.A04(this.A0h, C2N6.A04(this.A20, C2N6.A01(C2N6.A01(C2N6.A04(this.A0s, C2N6.A04(this.A1e, C2N6.A04(this.A1F, C2N6.A04(this.A1E, C2N6.A04(this.A1D, C2N6.A01(C2N6.A04(this.A1z, C2N6.A04(this.A0r, C2N6.A01(C2N6.A04(B6Y(), C2N6.A04(this.A1x, C2N6.A04(this.A1w, C2N6.A04(this.A0S, C2N6.A04(this.A1v, C2N6.A04(this.A1C, C2N6.A04(this.A1B, C2N6.A04(this.A1u, C2N6.A04(this.A0g, C2N6.A01(C2N6.A04(this.A1t, C2N6.A01((iA046 * 31) + (c2u3B3R == null ? -1 : c2u3B3R.ordinal()), this.A0F)), this.A0G)))))))))), this.A0H))), this.A0I)))))), this.A0J), this.A0K)))), this.A0L)))))));
        ThreadFullnessState threadFullnessStateBIs = BIs();
        int iA048 = C2N6.A04(BJ5(), C2N6.A04(this.A23, C2N6.A01(C2N6.A04(this.A22, C2N6.A04(this.A0i, C2N6.A04(this.A1U, (iA047 * 31) + (threadFullnessStateBIs == null ? -1 : threadFullnessStateBIs.ordinal())))), this.A0M)));
        C2MT c2mtBJ7 = BJ7();
        return C2N6.A04(this.A1H, C2N6.A04(this.A26, C2N6.A04(this.A25, C2N6.A01((C2N6.A01(C2N6.A04(this.A24, C2N6.A04(this.A1J, (iA048 * 31) + (c2mtBJ7 != null ? c2mtBJ7.ordinal() : -1))), this.A0N) * 31) + this.A03, this.A0O))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A04);
        C18P.A0z(parcel, this.A1V);
        C18P.A10(parcel, this.A1f);
        AdContextData adContextData = this.A0z;
        if (adContextData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            adContextData.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1g);
        C18P.A10(parcel, this.A1h);
        C18P.A10(parcel, this.A1i);
        C18P.A0w(parcel, this.A0j, i);
        ImmutableList immutableList = this.A16;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a = C18P.A0a(parcel, immutableList);
            while (c4ggA0a.hasNext()) {
                parcel.writeParcelable((Uri) c4ggA0a.next(), i);
            }
        }
        C18P.A0z(parcel, this.A1W);
        parcel.writeInt(this.A28 ? 1 : 0);
        C18P.A0z(parcel, this.A1X);
        AnimatedThreadActivityBannerDataModel animatedThreadActivityBannerDataModel = this.A12;
        if (animatedThreadActivityBannerDataModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            animatedThreadActivityBannerDataModel.writeToParcel(parcel, i);
        }
        parcel.writeLong(this.A05);
        parcel.writeInt(this.A01);
        C18P.A0w(parcel, this.A0P, i);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A17);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((ThreadParticipant) c4ggA0a2.next(), i);
        }
        NotificationSetting notificationSetting = this.A0o;
        if (notificationSetting == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            notificationSetting.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A29 ? 1 : 0);
        C18P.A0x(parcel, this.A0T);
        Capabilities capabilities = this.A13;
        if (capabilities == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            capabilities.writeToParcel(parcel, i);
        }
        C18P.A0y(parcel, this.A1N);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A1K);
        while (c4ggA0a3.hasNext()) {
            parcel.writeInt(((EnumC22728AqY) c4ggA0a3.next()).ordinal());
        }
        ImmutableList immutableList2 = this.A18;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a4 = C18P.A0a(parcel, immutableList2);
            while (c4ggA0a4.hasNext()) {
                parcel.writeParcelable((Uri) c4ggA0a4.next(), i);
            }
        }
        parcel.writeLong(this.A06);
        C18P.A10(parcel, this.A1j);
        C18P.A0w(parcel, this.A0Q, i);
        parcel.writeLong(this.A07);
        CompositeThreadThemeInfo compositeThreadThemeInfo = this.A15;
        if (compositeThreadThemeInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            compositeThreadThemeInfo.writeToParcel(parcel, i);
        }
        C18P.A0z(parcel, this.A1Y);
        C18P.A10(parcel, this.A1k);
        C18P.A0z(parcel, this.A1Z);
        C18P.A0z(parcel, this.A1a);
        parcel.writeInt(this.A2A ? 1 : 0);
        C18P.A10(parcel, this.A1l);
        C18P.A0w(parcel, this.A0d, i);
        C18P.A0y(parcel, this.A1O);
        EventData eventData = this.A0Z;
        if (eventData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            eventData.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A0c);
        GamesPushNotificationSettings gamesPushNotificationSettings = this.A0a;
        if (gamesPushNotificationSettings == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            gamesPushNotificationSettings.writeToParcel(parcel, i);
        }
        parcel.writeFloat(this.A00);
        C18P.A0y(parcel, this.A1P);
        GroupThreadData groupThreadData = this.A0k;
        if (groupThreadData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            groupThreadData.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A0U);
        parcel.writeInt(this.A2B ? 1 : 0);
        parcel.writeInt(this.A2C ? 1 : 0);
        parcel.writeInt(this.A2D ? 1 : 0);
        parcel.writeInt(this.A2E ? 1 : 0);
        parcel.writeInt(this.A2F ? 1 : 0);
        parcel.writeInt(this.A2G ? 1 : 0);
        parcel.writeInt(this.A2H ? 1 : 0);
        parcel.writeInt(this.A2I ? 1 : 0);
        parcel.writeInt(this.A2J ? 1 : 0);
        parcel.writeInt(this.A2K ? 1 : 0);
        parcel.writeInt(this.A2L ? 1 : 0);
        parcel.writeInt(this.A2M ? 1 : 0);
        parcel.writeInt(this.A2N ? 1 : 0);
        parcel.writeInt(this.A2O ? 1 : 0);
        parcel.writeInt(this.A2P ? 1 : 0);
        Boolean bool = this.A1L;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeInt(this.A2Q ? 1 : 0);
        parcel.writeInt(this.A2R ? 1 : 0);
        parcel.writeInt(this.A2S ? 1 : 0);
        parcel.writeInt(this.A2T ? 1 : 0);
        parcel.writeInt(this.A2U ? 1 : 0);
        parcel.writeInt(this.A2V ? 1 : 0);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A2W ? 1 : 0);
        parcel.writeInt(this.A2X ? 1 : 0);
        parcel.writeInt(this.A2Y ? 1 : 0);
        C18P.A0x(parcel, this.A0V);
        C18P.A0y(parcel, this.A1Q);
        Boolean bool2 = this.A1M;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        parcel.writeInt(this.A2Z ? 1 : 0);
        parcel.writeInt(this.A2a ? 1 : 0);
        parcel.writeInt(this.A2b ? 1 : 0);
        parcel.writeInt(this.A2c ? 1 : 0);
        parcel.writeLong(this.A08);
        C18P.A0w(parcel, this.A0R, i);
        C18P.A0z(parcel, this.A1b);
        parcel.writeLong(this.A09);
        C18P.A10(parcel, this.A1m);
        C18P.A0w(parcel, this.A0W, i);
        C18P.A10(parcel, this.A1n);
        C18P.A10(parcel, this.A1o);
        C18P.A10(parcel, this.A1p);
        C18P.A10(parcel, this.A1q);
        parcel.writeLong(this.A0A);
        ImmutableList immutableList3 = this.A19;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a5 = C18P.A0a(parcel, immutableList3);
            while (c4ggA0a5.hasNext()) {
                parcel.writeLong(AnonymousClass001.A07(c4ggA0a5.next()));
            }
        }
        parcel.writeLong(this.A0B);
        parcel.writeLong(this.A0C);
        parcel.writeLong(this.A0D);
        C18P.A0w(parcel, this.A0X, i);
        C18P.A0y(parcel, this.A1R);
        parcel.writeString(this.A1r);
        ImmutableMap immutableMap = this.A1I;
        parcel.writeInt(immutableMap.size());
        C4GG it = immutableMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            parcel.writeString(AnonymousClass001.A0j(entryA13));
            ((MagicWord) entryA13.getValue()).writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0l, i);
        ThreadMediaPreview threadMediaPreview = this.A0w;
        if (threadMediaPreview == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadMediaPreview.writeToParcel(parcel, i);
        }
        parcel.writeLong(this.A0E);
        MessageSuggestedReply messageSuggestedReply = this.A0b;
        if (messageSuggestedReply == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            messageSuggestedReply.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A14, i);
        C18P.A0x(parcel, this.A0y);
        MontageBucketPreview montageBucketPreview = this.A10;
        if (montageBucketPreview == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageBucketPreview.writeToParcel(parcel, i);
        }
        ThreadKey threadKey = this.A0f;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
        MontageThreadPreview montageThreadPreview = this.A0m;
        if (montageThreadPreview == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            montageThreadPreview.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1s);
        C18P.A0w(parcel, this.A0n, i);
        C18P.A0z(parcel, this.A1c);
        C18P.A0y(parcel, this.A1S);
        NotificationSetting notificationSetting2 = this.A0p;
        if (notificationSetting2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            notificationSetting2.writeToParcel(parcel, i);
        }
        C18P.A0z(parcel, this.A1d);
        ImmutableList immutableList4 = this.A1A;
        if (immutableList4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a6 = C18P.A0a(parcel, immutableList4);
            while (c4ggA0a6.hasNext()) {
                parcel.writeParcelable((Uri) c4ggA0a6.next(), i);
            }
        }
        C18P.A0x(parcel, this.A0q);
        parcel.writeLong(this.A0F);
        C18P.A10(parcel, this.A1t);
        parcel.writeLong(this.A0G);
        ThreadKey threadKey2 = this.A0g;
        if (threadKey2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey2.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1u);
        C4GG c4ggA0a7 = C18P.A0a(parcel, this.A1B);
        while (c4ggA0a7.hasNext()) {
            parcel.writeParcelable((ThreadParticipant) c4ggA0a7.next(), i);
        }
        ImmutableList immutableList5 = this.A1C;
        if (immutableList5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a8 = C18P.A0a(parcel, immutableList5);
            while (c4ggA0a8.hasNext()) {
                parcel.writeInt(((C1CS) c4ggA0a8.next()).ordinal());
            }
        }
        C18P.A10(parcel, this.A1v);
        C18P.A0w(parcel, this.A0S, i);
        C18P.A10(parcel, this.A1w);
        C18P.A10(parcel, this.A1x);
        C18P.A10(parcel, this.A1y);
        parcel.writeLong(this.A0H);
        C18P.A0w(parcel, this.A0r, i);
        C18P.A10(parcel, this.A1z);
        parcel.writeLong(this.A0I);
        ImmutableList immutableList6 = this.A1D;
        if (immutableList6 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a9 = C18P.A0a(parcel, immutableList6);
            while (c4ggA0a9.hasNext()) {
                C18O.A0z(parcel, c4ggA0a9);
            }
        }
        ImmutableList immutableList7 = this.A1E;
        if (immutableList7 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a10 = C18P.A0a(parcel, immutableList7);
            while (c4ggA0a10.hasNext()) {
                C18O.A0z(parcel, c4ggA0a10);
            }
        }
        ImmutableList immutableList8 = this.A1F;
        if (immutableList8 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a11 = C18P.A0a(parcel, immutableList8);
            while (c4ggA0a11.hasNext()) {
                C18O.A0z(parcel, c4ggA0a11);
            }
        }
        C18P.A0z(parcel, this.A1e);
        C18P.A0w(parcel, this.A0s, i);
        parcel.writeLong(this.A0J);
        parcel.writeLong(this.A0K);
        C18P.A10(parcel, this.A20);
        ThreadKey threadKey3 = this.A0h;
        if (threadKey3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey3.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a12 = C18P.A0a(parcel, this.A1G);
        while (c4ggA0a12.hasNext()) {
            parcel.writeParcelable((ParticipantInfo) c4ggA0a12.next(), i);
        }
        parcel.writeLong(this.A0L);
        C18P.A10(parcel, this.A21);
        C18P.A0w(parcel, this.A0e, i);
        C18P.A0y(parcel, this.A1T);
        ThreadBookingRequests threadBookingRequests = this.A0t;
        if (threadBookingRequests == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadBookingRequests.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0u, i);
        ThreadCustomization threadCustomization = this.A0v;
        if (threadCustomization == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadCustomization.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A0Y);
        C18P.A0y(parcel, this.A1U);
        this.A0i.writeToParcel(parcel, i);
        C18P.A10(parcel, this.A22);
        parcel.writeLong(this.A0M);
        C18P.A10(parcel, this.A23);
        ThreadRtcCallInfoData threadRtcCallInfoData = this.A0x;
        if (threadRtcCallInfoData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadRtcCallInfoData.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A11);
        ImmutableMap immutableMap2 = this.A1J;
        parcel.writeInt(immutableMap2.size());
        C4GG it2 = immutableMap2.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(it2);
            parcel.writeString(AnonymousClass001.A0j(entryA132));
            ((ThreadThemePayload) entryA132.getValue()).writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A24);
        parcel.writeLong(this.A0N);
        parcel.writeInt(this.A03);
        parcel.writeLong(this.A0O);
        C18P.A10(parcel, this.A25);
        C18P.A10(parcel, this.A26);
        ImmutableList immutableList9 = this.A1H;
        if (immutableList9 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a13 = C18P.A0a(parcel, immutableList9);
            while (c4ggA0a13.hasNext()) {
                parcel.writeParcelable((WorkchatSubthread) c4ggA0a13.next(), i);
            }
        }
        Set set = this.A27;
        parcel.writeInt(set.size());
        Iterator it3 = set.iterator();
        while (it3.hasNext()) {
            C18O.A0z(parcel, it3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThreadSummary(C2MQ c2mq) {
        this.A04 = c2mq.A04;
        this.A1V = c2mq.A1V;
        this.A1f = c2mq.A1f;
        this.A0z = c2mq.A0z;
        this.A1g = c2mq.A1g;
        this.A1h = c2mq.A1h;
        this.A1i = c2mq.A1i;
        this.A0j = c2mq.A0j;
        this.A16 = c2mq.A16;
        this.A1W = c2mq.A1W;
        this.A28 = c2mq.A28;
        this.A1X = c2mq.A1X;
        this.A12 = c2mq.A12;
        this.A05 = c2mq.A05;
        this.A01 = c2mq.A01;
        this.A0P = c2mq.A0P;
        ImmutableList immutableList = c2mq.A17;
        String str = "botParticipants";
        ImmutableList immutableList2 = immutableList;
        if (immutableList != null) {
            this.A17 = immutableList;
            this.A0o = c2mq.A0o;
            this.A29 = c2mq.A29;
            this.A0T = c2mq.A0T;
            this.A13 = c2mq.A13;
            this.A1N = c2mq.A1N;
            ImmutableSet immutableSet = c2mq.A1K;
            str = "communityChatFlags";
            immutableList2 = immutableSet;
            if (immutableSet != 0) {
                this.A1K = immutableSet;
                this.A18 = c2mq.A18;
                this.A06 = c2mq.A06;
                this.A1j = c2mq.A1j;
                this.A0Q = c2mq.A0Q;
                this.A07 = c2mq.A07;
                this.A15 = c2mq.A15;
                this.A1Y = c2mq.A1Y;
                this.A1k = c2mq.A1k;
                this.A1Z = c2mq.A1Z;
                this.A1a = c2mq.A1a;
                this.A2A = c2mq.A2A;
                this.A1l = c2mq.A1l;
                this.A0d = c2mq.A0d;
                this.A1O = c2mq.A1O;
                this.A0Z = c2mq.A0Z;
                this.A0c = c2mq.A0c;
                this.A0a = c2mq.A0a;
                this.A00 = c2mq.A00;
                this.A1P = c2mq.A1P;
                this.A0k = c2mq.A0k;
                this.A0U = c2mq.A0U;
                this.A2B = c2mq.A2B;
                this.A2C = c2mq.A2C;
                this.A2D = c2mq.A2D;
                this.A2E = c2mq.A2E;
                this.A2F = c2mq.A2F;
                this.A2G = c2mq.A2G;
                this.A2H = c2mq.A2H;
                this.A2I = c2mq.A2I;
                this.A2J = c2mq.A2J;
                this.A2K = c2mq.A2K;
                this.A2L = c2mq.A2L;
                this.A2M = c2mq.A2M;
                this.A2N = c2mq.A2N;
                this.A2O = c2mq.A2O;
                this.A2P = c2mq.A2P;
                this.A1L = c2mq.A1L;
                this.A2Q = c2mq.A2Q;
                this.A2R = c2mq.A2R;
                this.A2S = c2mq.A2S;
                this.A2T = c2mq.A2T;
                this.A2U = c2mq.A2U;
                this.A2V = c2mq.A2V;
                this.A02 = c2mq.A02;
                this.A2W = c2mq.A2W;
                this.A2X = c2mq.A2X;
                this.A2Y = c2mq.A2Y;
                this.A0V = c2mq.A0V;
                this.A1Q = c2mq.A1Q;
                this.A1M = c2mq.A1M;
                this.A2Z = c2mq.A2Z;
                this.A2a = c2mq.A2a;
                this.A2b = c2mq.A2b;
                this.A2c = c2mq.A2c;
                this.A08 = c2mq.A08;
                this.A0R = c2mq.A0R;
                this.A1b = c2mq.A1b;
                this.A09 = c2mq.A09;
                this.A1m = c2mq.A1m;
                this.A0W = c2mq.A0W;
                this.A1n = c2mq.A1n;
                this.A1o = c2mq.A1o;
                this.A1p = c2mq.A1p;
                this.A1q = c2mq.A1q;
                this.A0A = c2mq.A0A;
                this.A19 = c2mq.A19;
                this.A0B = c2mq.A0B;
                this.A0C = c2mq.A0C;
                this.A0D = c2mq.A0D;
                this.A0X = c2mq.A0X;
                this.A1R = c2mq.A1R;
                String str2 = c2mq.A1r;
                str = "loggedInUserId";
                immutableList2 = str2;
                if (str2 != 0) {
                    this.A1r = str2;
                    ImmutableMap immutableMap = c2mq.A1I;
                    str = "magicWords";
                    immutableList2 = immutableMap;
                    if (immutableMap != 0) {
                        this.A1I = immutableMap;
                        this.A0l = c2mq.A0l;
                        this.A0w = c2mq.A0w;
                        this.A0E = c2mq.A0E;
                        this.A0b = c2mq.A0b;
                        this.A14 = c2mq.A14;
                        this.A0y = c2mq.A0y;
                        this.A10 = c2mq.A10;
                        this.A0f = c2mq.A0f;
                        this.A0m = c2mq.A0m;
                        this.A1s = c2mq.A1s;
                        this.A0n = c2mq.A0n;
                        this.A1c = c2mq.A1c;
                        this.A1S = c2mq.A1S;
                        this.A0p = c2mq.A0p;
                        this.A1d = c2mq.A1d;
                        this.A1A = c2mq.A1A;
                        this.A0q = c2mq.A0q;
                        this.A0F = c2mq.A0F;
                        this.A1t = c2mq.A1t;
                        this.A0G = c2mq.A0G;
                        this.A0g = c2mq.A0g;
                        this.A1u = c2mq.A1u;
                        ImmutableList immutableList3 = c2mq.A1B;
                        str = "participants";
                        immutableList2 = immutableList3;
                        if (immutableList3 != null) {
                            this.A1B = immutableList3;
                            this.A1C = c2mq.A1C;
                            this.A1v = c2mq.A1v;
                            this.A0S = c2mq.A0S;
                            this.A1w = c2mq.A1w;
                            this.A1x = c2mq.A1x;
                            this.A1y = c2mq.A1y;
                            this.A0H = c2mq.A0H;
                            this.A0r = c2mq.A0r;
                            this.A1z = c2mq.A1z;
                            this.A0I = c2mq.A0I;
                            this.A1D = c2mq.A1D;
                            this.A1E = c2mq.A1E;
                            this.A1F = c2mq.A1F;
                            this.A1e = c2mq.A1e;
                            this.A0s = c2mq.A0s;
                            this.A0J = c2mq.A0J;
                            this.A0K = c2mq.A0K;
                            this.A20 = c2mq.A20;
                            this.A0h = c2mq.A0h;
                            ImmutableList immutableList4 = c2mq.A1G;
                            str = "senders";
                            immutableList2 = immutableList4;
                            if (immutableList4 != null) {
                                this.A1G = immutableList4;
                                this.A0L = c2mq.A0L;
                                this.A21 = c2mq.A21;
                                this.A0e = c2mq.A0e;
                                this.A1T = c2mq.A1T;
                                this.A0t = c2mq.A0t;
                                this.A0u = c2mq.A0u;
                                this.A0v = c2mq.A0v;
                                this.A0Y = c2mq.A0Y;
                                this.A1U = c2mq.A1U;
                                ThreadKey threadKey = c2mq.A0i;
                                str = "threadKey";
                                immutableList2 = threadKey;
                                if (threadKey != 0) {
                                    this.A0i = threadKey;
                                    this.A22 = c2mq.A22;
                                    this.A0M = c2mq.A0M;
                                    this.A23 = c2mq.A23;
                                    this.A0x = c2mq.A0x;
                                    this.A11 = c2mq.A11;
                                    ImmutableMap immutableMap2 = c2mq.A1J;
                                    str = "threadThemePayloadMap";
                                    immutableList2 = immutableMap2;
                                    if (immutableMap2 != 0) {
                                        this.A1J = immutableMap2;
                                        this.A24 = c2mq.A24;
                                        this.A0N = c2mq.A0N;
                                        this.A03 = c2mq.A03;
                                        this.A0O = c2mq.A0O;
                                        this.A25 = c2mq.A25;
                                        this.A26 = c2mq.A26;
                                        this.A1H = c2mq.A1H;
                                        this.A27 = Collections.unmodifiableSet(c2mq.A27);
                                        ThreadKey threadKey2 = this.A0i;
                                        if (threadKey2 != null) {
                                            if (this.A0c != null) {
                                                if (!ThreadKey.A0m(threadKey2) && !ThreadKey.A0o(threadKey2) && !ThreadKey.A0a(threadKey2) && !ThreadKey.A0j(threadKey2) && !ThreadKey.A0b(threadKey2)) {
                                                    JoinableInfo joinableInfo = Aqk().A06;
                                                    if (!joinableInfo.A06) {
                                                        if (!joinableInfo.A02.A02) {
                                                            if (Bbu() == TriState.YES) {
                                                                throw AnonymousClass001.A0P("Check failed.");
                                                            }
                                                            return;
                                                        }
                                                        throw AnonymousClass001.A0P("Check failed.");
                                                    }
                                                    throw AnonymousClass001.A0P("Check failed.");
                                                }
                                                return;
                                            }
                                            throw AnonymousClass001.A0P("Folder is not set for ThreadSummary");
                                        }
                                        throw AnonymousClass001.A0P("ThreadKey is not set for ThreadSummary");
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C2N6.A07(immutableList2, str);
        throw C0RU.createAndThrow();
    }
}
