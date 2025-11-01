package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.credentials.SessionCookie;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.composer.params.ComposerInitParams;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.contacts.ranking.logging.ScoreLoggingItem;
import com.facebook.messaging.inbox.units.InboxLoggingExtra;
import com.facebook.messaging.inbox2.activenow.model.Entity;
import com.facebook.messaging.memories.model.MemoriesTrayPogModel;
import com.facebook.messaging.montage.model.MontageBirthdayBucketPreview;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageNoteBucketPreview;
import com.facebook.messaging.montage.model.MontageSelfPogIGCrossPostBucketPreview;
import com.facebook.messaging.montage.model.MontageViewerContent;
import com.facebook.messaging.montage.model.montageattribution.EntityAtRange;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.messaging.tray.model.metadata.memories.TrayListItemMemoriesMetadata;
import com.facebook.messaging.tray.model.metadata.ranklogging.TrayListItemRankLoggingMetadata;
import com.facebook.messaging.tray.model.metadata.unreadreels.TrayListItemUnreadReelsMetadata;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import com.facebook.presence.note.presentation.models.NoteUserProfileStyle;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.ccdeprecationcomposerblockmetadata.CcDeprecationComposerBlockMetadata;
import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.4M6 */
/* loaded from: classes3.dex */
public final class C4M6 implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f337$t;

    public C4M6(int i) {
        this.f337$t = i;
    }

    public static MessengerAccountInfo A00(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        MessengerAccountInfo messengerAccountInfo = new MessengerAccountInfo();
        messengerAccountInfo.A0A = parcel.readString();
        messengerAccountInfo.A05 = parcel.readString();
        messengerAccountInfo.A07 = parcel.readString();
        messengerAccountInfo.A01 = parcel.readLong();
        messengerAccountInfo.A09 = parcel.readString();
        messengerAccountInfo.A02 = parcel.readLong();
        String string = parcel.readString();
        if (string == null) {
            string = "FB_USER";
        }
        messengerAccountInfo.A03 = MessengerAccountType.valueOf(string);
        messengerAccountInfo.A0D = AnonymousClass001.A1N(parcel.readInt());
        messengerAccountInfo.A0E = C18P.A1S(parcel);
        messengerAccountInfo.A0F = C18P.A1S(parcel);
        messengerAccountInfo.A0G = C18P.A1S(parcel);
        messengerAccountInfo.A0C = C18P.A1S(parcel);
        messengerAccountInfo.A0B = parcel.readInt() != 0;
        messengerAccountInfo.A06 = parcel.readString();
        messengerAccountInfo.A00 = parcel.readInt();
        messengerAccountInfo.A04 = parcel.readString();
        messengerAccountInfo.A08 = parcel.readString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return messengerAccountInfo;
    }

    public static final TrayListItemMemoriesMetadata A01(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = TrayListItemMemoriesMetadata.CREATOR;
        MemoriesTrayPogModel memoriesTrayPogModel = (MemoriesTrayPogModel) C18O.A07(parcel, TrayListItemMemoriesMetadata.class);
        C24750yX.A0G(memoriesTrayPogModel, 1);
        TrayListItemMemoriesMetadata trayListItemMemoriesMetadata = new TrayListItemMemoriesMetadata();
        trayListItemMemoriesMetadata.A00 = memoriesTrayPogModel;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return trayListItemMemoriesMetadata;
    }

    public static final TrayListItemUnreadReelsMetadata A02(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = TrayListItemUnreadReelsMetadata.CREATOR;
        UnreadReelsViewerModel unreadReelsViewerModel = (UnreadReelsViewerModel) C18O.A07(parcel, TrayListItemUnreadReelsMetadata.class);
        C24750yX.A0G(unreadReelsViewerModel, 1);
        TrayListItemUnreadReelsMetadata trayListItemUnreadReelsMetadata = new TrayListItemUnreadReelsMetadata();
        trayListItemUnreadReelsMetadata.A00 = unreadReelsViewerModel;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return trayListItemUnreadReelsMetadata;
    }

    public static final CcDeprecationComposerBlockMetadata A03(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = CcDeprecationComposerBlockMetadata.CREATOR;
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        CcDeprecationComposerBlockMetadata ccDeprecationComposerBlockMetadata = new CcDeprecationComposerBlockMetadata();
        ccDeprecationComposerBlockMetadata.A00 = string;
        ccDeprecationComposerBlockMetadata.A01 = string2;
        ccDeprecationComposerBlockMetadata.A02 = string3;
        ccDeprecationComposerBlockMetadata.A03 = string4;
        ccDeprecationComposerBlockMetadata.A04 = string5;
        ccDeprecationComposerBlockMetadata.A05 = string6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ccDeprecationComposerBlockMetadata;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iA01;
        int iDataPosition;
        Parcelable parcelableA00;
        switch (this.f337$t) {
            case 0:
                SessionCookie sessionCookie = new SessionCookie();
                sessionCookie.mName = parcel.readString();
                sessionCookie.mValue = parcel.readString();
                sessionCookie.mExpires = parcel.readString();
                sessionCookie.mDomain = parcel.readString();
                sessionCookie.mSecure = AnonymousClass001.A1N(parcel.readByte());
                sessionCookie.mPath = parcel.readString();
                sessionCookie.mHttpOnly = parcel.readByte() != 0;
                sessionCookie.mSameSite = parcel.readString();
                parcelableA00 = sessionCookie;
                break;
            case 1:
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                if ("invalid_id".equals(string)) {
                    parcelableA00 = FbTraceNode.A03;
                    break;
                } else {
                    parcelableA00 = new FbTraceNode(string, string2, string3);
                    break;
                }
            case 2:
                parcelableA00 = A00(parcel);
                break;
            case 3:
                C24750yX.A0G(parcel, 0);
                parcelableA00 = MessengerAccountType.valueOf(parcel.readString());
                break;
            case 4:
                parcelableA00 = new VideoAttachmentData(parcel);
                break;
            case 5:
                C24750yX.A0G(parcel, 0);
                parcelableA00 = new CallToAction(parcel);
                break;
            case 6:
                C24750yX.A0G(parcel, 0);
                LinkedHashMap linkedHashMap = null;
                Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
                Long lValueOf2 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
                Long lValueOf3 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
                String string4 = parcel.readString();
                CNX cnxValueOf = CNX.valueOf(parcel.readString());
                String string5 = parcel.readString();
                CNC cncValueOf = CNC.valueOf(parcel.readString());
                String string6 = parcel.readString();
                Long lValueOf4 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                if (parcel.readInt() != 0) {
                    int i = parcel.readInt();
                    linkedHashMap = new LinkedHashMap(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        linkedHashMap.put(parcel.readString(), parcel.readString());
                    }
                }
                parcelableA00 = new CommunityMessagingNotificationsLoggerModel(cncValueOf, cnxValueOf, numValueOf, lValueOf, lValueOf2, lValueOf3, lValueOf4, string4, string5, string6, string7, string8, string9, linkedHashMap);
                break;
            case 7:
                parcelableA00 = new ComposerInitParams(parcel);
                break;
            case 8:
                parcelableA00 = new ScoreLoggingItem(parcel);
                break;
            case 9:
                C24750yX.A0G(parcel, 0);
                parcelableA00 = new InboxLoggingExtra(parcel);
                break;
            case 10:
                parcelableA00 = new Entity(parcel);
                break;
            case 11:
                parcelableA00 = new MontageBucketInfo(parcel);
                break;
            case 12:
                C24750yX.A0G(parcel, 0);
                parcelableA00 = new MontageViewerContent((MontageBirthdayBucketPreview) (parcel.readInt() == 0 ? null : MontageBirthdayBucketPreview.CREATOR.createFromParcel(parcel)), (MontageBucketPreview) (parcel.readInt() == 0 ? null : MontageBucketPreview.CREATOR.createFromParcel(parcel)), (MontageNoteBucketPreview) (parcel.readInt() == 0 ? null : MontageNoteBucketPreview.CREATOR.createFromParcel(parcel)), (MontageSelfPogIGCrossPostBucketPreview) (parcel.readInt() != 0 ? MontageSelfPogIGCrossPostBucketPreview.CREATOR.createFromParcel(parcel) : null));
                break;
            case 13:
                parcelableA00 = new com.facebook.messaging.montage.model.montageattribution.Entity(parcel);
                break;
            case 14:
                parcelableA00 = new EntityAtRange(parcel);
                break;
            case 15:
                parcelableA00 = new ThreadViewColorScheme(parcel);
                break;
            case 16:
                parcelableA00 = A01(parcel);
                break;
            case 17:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator = TrayListItemRankLoggingMetadata.CREATOR;
                parcelableA00 = new TrayListItemRankLoggingMetadata((RankingLoggingItem) C18O.A07(parcel, TrayListItemRankLoggingMetadata.class));
                break;
            case 18:
                parcelableA00 = A02(parcel);
                break;
            case 19:
                C24750yX.A0G(parcel, 0);
                Integer num = null;
                Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                int i3 = parcel.readInt();
                ArrayList arrayListA0u = AnonymousClass001.A0u(i3);
                int i4 = 0;
                while (true) {
                    int i5 = parcel.readInt();
                    if (i4 == i3) {
                        if (i5 != 0) {
                            String string10 = parcel.readString();
                            if (string10.equals("TOP_TO_BOTTOM")) {
                                num = C0RG.A00;
                            } else if (string10.equals(ECE.A00(128))) {
                                num = C0RG.A01;
                            } else if (string10.equals(ECE.A00(99))) {
                                num = C0RG.A0C;
                            } else {
                                if (!string10.equals("LEFT_TO_RIGHT")) {
                                    throw AnonymousClass001.A0L(string10);
                                }
                                num = C0RG.A0N;
                            }
                        }
                        parcelableA00 = new NoteBubbleStyle(numValueOf2, num, arrayListA0u);
                        break;
                    } else {
                        arrayListA0u.add(Integer.valueOf(i5));
                        i4++;
                    }
                }
            case 20:
                C24750yX.A0G(parcel, 0);
                parcelableA00 = new NotePresentation((NoteBubbleStyle) NoteBubbleStyle.CREATOR.createFromParcel(parcel), (NotePresentationDecoration) (parcel.readInt() == 0 ? null : NotePresentationDecoration.CREATOR.createFromParcel(parcel)), (NotePresentationDecoration) (parcel.readInt() == 0 ? null : NotePresentationDecoration.CREATOR.createFromParcel(parcel)), (NoteUserProfileStyle) (parcel.readInt() != 0 ? NoteUserProfileStyle.CREATOR.createFromParcel(parcel) : null));
                break;
            case 21:
                C24750yX.A0G(parcel, 0);
                int i6 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    arrayListA0u2.add(Integer.valueOf(parcel.readInt()));
                }
                parcelableA00 = new NoteUserProfileStyle(arrayListA0u2);
                break;
            case 22:
                C24750yX.A0G(parcel, 0);
                String string11 = parcel.readString();
                if (string11 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Object value = parcel.readValue(!string11.equals("NULL") ? Class.forName(string11).getClassLoader() : null);
                Parcelable parcelableA07 = C18O.A07(parcel, ZonePolicy.class);
                if (parcelableA07 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                ZonePolicy zonePolicy = (ZonePolicy) parcelableA07;
                String string12 = parcel.readString();
                if (string12 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                parcelableA00 = new ZonedValue(zonePolicy, value, string12);
                break;
            case 23:
                C24750yX.A0G(parcel, 0);
                parcelableA00 = new VideoDataSource(parcel);
                break;
            case 24:
                parcelableA00 = A03(parcel);
                break;
            case 25:
                parcelableA00 = new ZeroUrlRewriteRule(parcel);
                break;
            case 26:
                int iA00 = C2HF.A00(parcel);
                RootTelemetryConfiguration rootTelemetryConfiguration = null;
                int[] iArrCreateIntArray = null;
                int[] iArrCreateIntArray2 = null;
                boolean zA0E = false;
                boolean zA0E2 = false;
                int i8 = 0;
                while (parcel.dataPosition() < iA00) {
                    int i9 = parcel.readInt();
                    switch ((char) i9) {
                        case 1:
                            rootTelemetryConfiguration = (RootTelemetryConfiguration) C2HF.A04(parcel, RootTelemetryConfiguration.CREATOR, i9);
                            continue;
                        case 2:
                            zA0E = C2HF.A0E(parcel, i9);
                            continue;
                        case 3:
                            zA0E2 = C2HF.A0E(parcel, i9);
                            continue;
                        case 4:
                            iA01 = C2HF.A01(parcel, i9);
                            iDataPosition = parcel.dataPosition();
                            if (iA01 != 0) {
                                iArrCreateIntArray = parcel.createIntArray();
                                break;
                            } else {
                                iArrCreateIntArray = null;
                            }
                        case 5:
                            C2HF.A0A(parcel, i9);
                            i8 = parcel.readInt();
                            continue;
                        case 6:
                            iA01 = C2HF.A01(parcel, i9);
                            iDataPosition = parcel.dataPosition();
                            if (iA01 != 0) {
                                iArrCreateIntArray2 = parcel.createIntArray();
                                break;
                            } else {
                                iArrCreateIntArray2 = null;
                            }
                        default:
                            C2HF.A09(parcel, i9);
                            continue;
                    }
                    parcel.setDataPosition(iDataPosition + iA01);
                }
                C2HF.A08(parcel, iA00);
                parcelableA00 = new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, iArrCreateIntArray, iArrCreateIntArray2, i8, zA0E, zA0E2);
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return parcelableA00;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f337$t) {
            case 0:
                return new SessionCookie[i];
            case 1:
                return new FbTraceNode[i];
            case 2:
                return new MessengerAccountInfo[i];
            case 3:
                return new MessengerAccountType[i];
            case 4:
                return new VideoAttachmentData[i];
            case 5:
                return new CallToAction[i];
            case 6:
                return new CommunityMessagingNotificationsLoggerModel[i];
            case 7:
                return new ComposerInitParams[i];
            case 8:
                return new ScoreLoggingItem[i];
            case 9:
                return new InboxLoggingExtra[i];
            case 10:
                return new Entity[i];
            case 11:
                return new MontageBucketInfo[i];
            case 12:
                return new MontageViewerContent[i];
            case 13:
                return new com.facebook.messaging.montage.model.montageattribution.Entity[i];
            case 14:
                return new EntityAtRange[i];
            case 15:
                return new ThreadViewColorScheme[i];
            case 16:
                return new TrayListItemMemoriesMetadata[i];
            case 17:
                return new TrayListItemRankLoggingMetadata[i];
            case 18:
                return new TrayListItemUnreadReelsMetadata[i];
            case 19:
                return new NoteBubbleStyle[i];
            case 20:
                return new NotePresentation[i];
            case 21:
                return new NoteUserProfileStyle[i];
            case 22:
                return new ZonedValue[i];
            case 23:
                return new VideoDataSource[i];
            case 24:
                return new CcDeprecationComposerBlockMetadata[i];
            case 25:
                return new ZeroUrlRewriteRule[i];
            case 26:
                return new ConnectionTelemetryConfiguration[i];
            default:
                return C18N.A1Z();
        }
    }
}
