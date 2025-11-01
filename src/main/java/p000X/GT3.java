package p000X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.games.pushnotification.model.GamesPushNotificationSettings;
import com.facebook.messaging.games.pushnotification.model.InstantGamePushNotificationState;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.AdsConversionsQPData;
import com.facebook.messaging.model.threads.BookingRequestDetail;
import com.facebook.messaging.model.threads.GroupApprovalInfo;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.model.threads.GroupThreadAssociatedObject;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadLabel;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.NewFriendBumpThreadData;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.messaging.model.threads.ProfessionalMetadata;
import com.facebook.messaging.model.threads.ProfileSellingInvoice;
import com.facebook.messaging.model.threads.RelatedPageThreadData;
import com.facebook.messaging.model.threads.SyncedGroupData;
import com.facebook.messaging.model.threads.ThreadBookingRequests;
import com.facebook.messaging.model.threads.ThreadConnectivityData;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadGameData;
import com.facebook.messaging.model.threads.ThreadJoinRequest;
import com.facebook.messaging.model.threads.ThreadMetadata;
import com.facebook.messaging.model.threads.ThreadPageMessageAssignedAdmin;
import com.facebook.messaging.model.threads.ThreadPageMessageCustomerTag;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadRtcCallInfoData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.model.threads.ads.AdContextData;
import com.facebook.messaging.model.threads.ads.AdContextMediaAttachmentData;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerDataModel;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerSingleViewModel;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.workshared.syncedgroups.model.WorkSyncGroupModelData;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemePayload;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Optional;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.SingletonImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GT3 {
    public C02S A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public InterfaceC76673fl A09;
    public EL7 A0A;
    public C34364GJz A0B;
    public C34440GSa A0C;
    public C70453Lb A0D;
    public C100894nS A0E;

    public static long A00(HT4 ht4) {
        return Long.parseLong(ht4.A0t(1930607596));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C58462jc A01(HT4 ht4, int i) {
        ImmutableList immutableListA0b = ht4.A0b(i, C58462jc.class);
        if (immutableListA0b.isEmpty()) {
            return null;
        }
        return (C58462jc) ((HT4) immutableListA0b.get(0)).A0T(C58462jc.class, 91960430);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BookingRequestDetail A02(C58462jc c58462jc, String str, String str2) {
        String strA0t;
        String strA0n;
        String strA0m;
        String strA0l = null;
        if (c58462jc == null) {
            return null;
        }
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 1014244451, -314517446);
        boolean zA1S = AnonymousClass001.A1S(ht4A0J);
        HT4 ht4 = (HT4) c58462jc.A0V(C58462jc.class, -487622717);
        boolean z = ht4 != null;
        String strA0m2 = c58462jc.A0m();
        String strA0l2 = zA1S ? ht4A0J.A0l() : null;
        EnumC40011Iya enumC40011Iya = (EnumC40011Iya) c58462jc.A0h(EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1833804136);
        String strA0t2 = c58462jc.A0t(-892481550);
        long timeValue = c58462jc.getTimeValue(-1573145462);
        if (zA1S) {
            strA0t = ht4A0J.A0t(1122476465);
            HT4 ht4A0O = ECF.A0O(ht4A0J, C58462jc.class, 167134693);
            if (ht4A0O != null) {
                strA0n = ht4A0O.A0n();
            }
            if (z) {
                strA0m = null;
            } else {
                strA0m = ht4.A0m();
                strA0l = ht4.A0l();
            }
            BookingRequestDetail bookingRequestDetail = new BookingRequestDetail();
            bookingRequestDetail.A07 = strA0m2;
            bookingRequestDetail.A08 = strA0l2;
            bookingRequestDetail.A01 = enumC40011Iya;
            bookingRequestDetail.A02 = strA0t2;
            bookingRequestDetail.A00 = timeValue;
            bookingRequestDetail.A05 = str2;
            bookingRequestDetail.A04 = str;
            bookingRequestDetail.A03 = strA0t;
            bookingRequestDetail.A06 = strA0n;
            bookingRequestDetail.A09 = strA0m;
            bookingRequestDetail.A0A = strA0l;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return bookingRequestDetail;
        }
        strA0t = null;
        strA0n = null;
        if (z) {
        }
        BookingRequestDetail bookingRequestDetail2 = new BookingRequestDetail();
        bookingRequestDetail2.A07 = strA0m2;
        bookingRequestDetail2.A08 = strA0l2;
        bookingRequestDetail2.A01 = enumC40011Iya;
        bookingRequestDetail2.A02 = strA0t2;
        bookingRequestDetail2.A00 = timeValue;
        bookingRequestDetail2.A05 = str2;
        bookingRequestDetail2.A04 = str;
        bookingRequestDetail2.A03 = strA0t;
        bookingRequestDetail2.A06 = strA0n;
        bookingRequestDetail2.A09 = strA0m;
        bookingRequestDetail2.A0A = strA0l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bookingRequestDetail2;
    }

    private ThreadMetadata A03(C58462jc c58462jc, ThreadKey threadKey) {
        ImmutableMap immutableMapBuild = null;
        C2N6.A07(threadKey, "threadKey");
        ImmutableList immutableListA1K = c58462jc.A1K(-279808948, 2027860744);
        if (immutableListA1K != null) {
            ImmutableMap.Builder builderA15 = ECF.A15();
            C4GG it = immutableListA1K.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                HT4 ht4A0J = C18N.A0J(ht4A0V, C58462jc.class, -5751371, -844435314);
                if (ht4A0J != null) {
                    String strA0t = ht4A0V.A0t(1001169767);
                    String strA0t2 = ht4A0J.A0t(-1872044231);
                    int intValue = ht4A0J.getIntValue(109264530);
                    ThreadGameData threadGameData = new ThreadGameData();
                    threadGameData.A01 = strA0t2;
                    threadGameData.A00 = intValue;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA15.put(strA0t, threadGameData);
                }
            }
            immutableMapBuild = builderA15.build();
        }
        HT4 ht4A0J2 = C18N.A0J(c58462jc, C31672EqZ.class, 696006808, 571461609);
        return new ThreadMetadata(threadKey, null, immutableMapBuild, 0, ht4A0J2 != null ? AnonymousClass001.A1S(ht4A0J2.A0L(256442756, C58462jc.class, -219947540)) : true);
    }

    public static ImmutableMap A04(C58462jc c58462jc, Map map, Set set) {
        ImmutableList immutableListA1K;
        map.clear();
        ImmutableMap.Builder builderA15 = ECF.A15();
        C58462jc c58462jcA0K = C18N.A0K(c58462jc, -499608363, 239109615);
        if (c58462jcA0K != null && (immutableListA1K = c58462jcA0K.A1K(96356950, 754397228)) != null) {
            C4GG it = immutableListA1K.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                HT4 ht4A0N = AbstractC22353AkE.A0N(ht4A0V, C58462jc.class, 495148243);
                if (ht4A0N != null) {
                    String strA0m = ht4A0N.A0m();
                    builderA15.put(strA0m, ht4A0V);
                    if (set.contains(strA0m)) {
                        C18N.A1N(strA0m, map, ht4A0V.getIntValue(688127530));
                    }
                }
            }
        }
        return builderA15.build();
    }

    public static String A05(C58462jc c58462jc) {
        if (c58462jc.getBooleanValue(-598351926)) {
            return "archived";
        }
        SXN sxn = (SXN) c58462jc.A0h(SXN.A01, -1268966290);
        Preconditions.checkNotNull(sxn);
        String strName = sxn.name();
        Preconditions.checkNotNull(strName);
        return strName.toLowerCase(Locale.US);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x000a, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x002b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x000a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A06(C30759EbW c30759EbW) {
        Class<C30758EbV> cls;
        int i;
        ImmutableList immutableListA0b;
        Class<C30757EbU> cls2;
        int i2;
        HT4 ht4A0N;
        Class<C30756EbT> cls3;
        int i3;
        HT4 ht4A0N2;
        String strA0k;
        switch (c30759EbW.mTypeTag) {
            case -461623551:
                cls = C30758EbV.class;
                i = 1385092378;
                immutableListA0b = c30759EbW.A0b(i, cls);
                break;
            case -97885392:
                cls = C30758EbV.class;
                i = 1465199736;
                immutableListA0b = c30759EbW.A0b(i, cls);
                break;
            default:
                immutableListA0b = null;
                break;
        }
        C4GG it = immutableListA0b.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            switch (ht4A0V.mTypeTag) {
                case 1385092378:
                    cls2 = C30757EbU.class;
                    i2 = -1487631290;
                    ht4A0N = AbstractC22353AkE.A0N(ht4A0V, cls2, i2);
                    if (ht4A0N == null) {
                        switch (ht4A0N.mTypeTag) {
                            case -1487631290:
                                cls3 = C30756EbT.class;
                                i3 = 150691226;
                                ht4A0N2 = ECF.A0N(ht4A0N, cls3, i3);
                                if (ht4A0N2 == null && (strA0k = ht4A0N2.A0k()) != null) {
                                    return strA0k;
                                }
                                break;
                                break;
                            case 1826719318:
                                cls3 = C30756EbT.class;
                                i3 = 136402465;
                                ht4A0N2 = ECF.A0N(ht4A0N, cls3, i3);
                                if (ht4A0N2 == null) {
                                    break;
                                } else {
                                    continue;
                                }
                        }
                    } else {
                        continue;
                    }
                    break;
                case 1465199736:
                    cls2 = C30757EbU.class;
                    i2 = 1826719318;
                    ht4A0N = AbstractC22353AkE.A0N(ht4A0V, cls2, i2);
                    if (ht4A0N == null) {
                    }
                    break;
            }
        }
        return null;
    }

    public static void A07(EnumC682038z enumC682038z, C2MQ c2mq) {
        EnumC22728AqY enumC22728AqY;
        if (enumC682038z != null) {
            int iOrdinal = enumC682038z.ordinal();
            if (iOrdinal == 5) {
                enumC22728AqY = EnumC22728AqY.A07;
            } else if (iOrdinal == 4) {
                enumC22728AqY = EnumC22728AqY.A05;
            } else if (iOrdinal == 1) {
                enumC22728AqY = EnumC22728AqY.A03;
            } else if (iOrdinal != 3) {
                return;
            } else {
                enumC22728AqY = EnumC22728AqY.A04;
            }
            c2mq.A1K = new SingletonImmutableSet(enumC22728AqY);
        }
    }

    public static void A08(FMT fmt, C2MQ c2mq) {
        C2TG c2tg;
        if (fmt != null) {
            int iOrdinal = fmt.ordinal();
            if (iOrdinal == 2) {
                c2tg = C2TG.A04;
            } else if (iOrdinal == 3) {
                c2tg = C2TG.A05;
            } else if (iOrdinal != 1) {
                return;
            } else {
                c2tg = C2TG.A03;
            }
            c2mq.A1T = Integer.valueOf(c2tg.takedownState);
        }
    }

    public ThreadKey A09(C58462jc c58462jc, User user) {
        String strA0e;
        C70453Lb c70453Lb;
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, -1184643414, -457674623);
        if (!((ht4A0J == null || (ht4A0J.A0t(1930607596) == null && ht4A0J.A0t(1333068768) == null)) ? false : true)) {
            c70453Lb = this.A0D;
            strA0e = AbstractC10760Rg.A0Z("ThreadKey is invalid: ", c58462jc.A0m());
        } else {
            if (EnumC28011By.A0Q == EnumC28011By.A00(A05(c58462jc))) {
                long jA00 = A00(ht4A0J);
                this.A04.get();
                return C868742j.A00(jA00);
            }
            Enum enumA0h = c58462jc.A0h(EnumC52332Tp.A0E, -369360379);
            if (enumA0h == EnumC52332Tp.A06) {
                return ThreadKey.A06(A00(ht4A0J));
            }
            if (c58462jc.getBooleanValue(-914085697) && EnumC28011By.A00(A05(c58462jc)) == EnumC28011By.A0E) {
                long jA002 = A00(ht4A0J);
                this.A02.get();
                return ThreadKey.A05(jA002);
            }
            if (enumA0h == EnumC52332Tp.A03) {
                return ThreadKey.A04(A00(ht4A0J));
            }
            if (enumA0h == EnumC52332Tp.A08 || enumA0h == EnumC52332Tp.A09) {
                return ThreadKey.A08(A00(ht4A0J));
            }
            if (enumA0h == EnumC52332Tp.A07) {
                return ThreadKey.A07(A00(ht4A0J));
            }
            if (c58462jc.getBooleanValue(-914085697)) {
                return ThreadKey.A0A(A00(ht4A0J));
            }
            String strA0t = ht4A0J.A0t(1333068768);
            if (strA0t != null) {
                if (user != null) {
                    return ThreadKey.A0N(Long.parseLong(strA0t), Long.parseLong(user.A17));
                }
                C18960nH.A0E("GQLThreadsConverter", "null_logged_in_user in getThreadKeyFromThreadInfo. Returning null.");
                return null;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Thread key is missing other user id. ");
            sbA0k.append("Folder: ");
            Enum enumA0h2 = c58462jc.A0h(SXN.A01, -1268966290);
            sbA0k.append(enumA0h2 != null ? enumA0h2.toString() : StrictModeDI.empty);
            sbA0k.append(", Is archived: ");
            sbA0k.append(c58462jc.getBooleanValue(-598351926));
            sbA0k.append(", Fbid: ");
            strA0e = AnonymousClass001.A0e(ht4A0J.A0t(1930607596), sbA0k);
            c70453Lb = this.A0D;
        }
        c70453Lb.A02(strA0e);
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:1357:0x0a99. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:1670:0x156d. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1103:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:1109:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:1113:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:1121:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:1124:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:1136:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:1139:0x0498 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1142:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:1144:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:1178:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:1182:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:1185:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:1188:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:1197:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:1200:0x0684 A[PHI: r6
      0x0684: PHI (r6v101 com.facebook.messaging.business.common.calltoaction.model.CallToAction) = 
      (r6v100 com.facebook.messaging.business.common.calltoaction.model.CallToAction)
      (r6v100 com.facebook.messaging.business.common.calltoaction.model.CallToAction)
      (r6v100 com.facebook.messaging.business.common.calltoaction.model.CallToAction)
      (r6v104 com.facebook.messaging.business.common.calltoaction.model.CallToAction)
     binds: [B:1187:0x05e4, B:1189:0x05ea, B:1191:0x05f6, B:1193:0x061b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1201:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:1206:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:1255:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:1260:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:1276:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:1279:0x085e  */
    /* JADX WARN: Removed duplicated region for block: B:1282:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:1295:0x08c3  */
    /* JADX WARN: Removed duplicated region for block: B:1298:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:1328:0x0984 A[PHI: r26
      0x0984: PHI (r26v7 long) = (r26v6 long), (r26v6 long), (r26v6 long), (r26v9 long) binds: [B:1327:0x0974, B:1320:0x0953, B:1322:0x0959, B:1324:0x0963] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1331:0x098b  */
    /* JADX WARN: Removed duplicated region for block: B:1333:0x09a2  */
    /* JADX WARN: Removed duplicated region for block: B:1338:0x09ee  */
    /* JADX WARN: Removed duplicated region for block: B:1346:0x0a45  */
    /* JADX WARN: Removed duplicated region for block: B:1354:0x0a8a  */
    /* JADX WARN: Removed duplicated region for block: B:1364:0x0ada  */
    /* JADX WARN: Removed duplicated region for block: B:1371:0x0b00  */
    /* JADX WARN: Removed duplicated region for block: B:1410:0x0c6d  */
    /* JADX WARN: Removed duplicated region for block: B:1412:0x0c73  */
    /* JADX WARN: Removed duplicated region for block: B:1414:0x0c95  */
    /* JADX WARN: Removed duplicated region for block: B:1424:0x0cf5  */
    /* JADX WARN: Removed duplicated region for block: B:1426:0x0cfb  */
    /* JADX WARN: Removed duplicated region for block: B:1428:0x0d20  */
    /* JADX WARN: Removed duplicated region for block: B:1440:0x0d4c  */
    /* JADX WARN: Removed duplicated region for block: B:1441:0x0d4f  */
    /* JADX WARN: Removed duplicated region for block: B:1443:0x0d5c  */
    /* JADX WARN: Removed duplicated region for block: B:1445:0x0d6e  */
    /* JADX WARN: Removed duplicated region for block: B:1447:0x0d80  */
    /* JADX WARN: Removed duplicated region for block: B:1450:0x0d94  */
    /* JADX WARN: Removed duplicated region for block: B:1455:0x0da9 A[PHI: r8 r10
      0x0da9: PHI (r8v12 java.lang.String) = (r8v9 java.lang.String), (r8v10 java.lang.String), (r8v13 java.lang.String) binds: [B:1478:0x0e0e, B:1472:0x0df8, B:1454:0x0da7] A[DONT_GENERATE, DONT_INLINE]
      0x0da9: PHI (r10v8 X.HT4) = (r10v6 X.HT4), (r10v7 X.HT4), (r10v9 X.HT4) binds: [B:1478:0x0e0e, B:1472:0x0df8, B:1454:0x0da7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1468:0x0de5  */
    /* JADX WARN: Removed duplicated region for block: B:1474:0x0dfb  */
    /* JADX WARN: Removed duplicated region for block: B:1480:0x0e11  */
    /* JADX WARN: Removed duplicated region for block: B:1481:0x0e14  */
    /* JADX WARN: Removed duplicated region for block: B:1482:0x0e18  */
    /* JADX WARN: Removed duplicated region for block: B:1498:0x0ef3  */
    /* JADX WARN: Removed duplicated region for block: B:1500:0x0efa  */
    /* JADX WARN: Removed duplicated region for block: B:1534:0x0ff2  */
    /* JADX WARN: Removed duplicated region for block: B:1547:0x10c3  */
    /* JADX WARN: Removed duplicated region for block: B:1550:0x10dc  */
    /* JADX WARN: Removed duplicated region for block: B:1553:0x10ec  */
    /* JADX WARN: Removed duplicated region for block: B:1557:0x110a  */
    /* JADX WARN: Removed duplicated region for block: B:1568:0x1181  */
    /* JADX WARN: Removed duplicated region for block: B:1571:0x11e2  */
    /* JADX WARN: Removed duplicated region for block: B:1574:0x1237  */
    /* JADX WARN: Removed duplicated region for block: B:1576:0x1241  */
    /* JADX WARN: Removed duplicated region for block: B:1579:0x1259  */
    /* JADX WARN: Removed duplicated region for block: B:1598:0x12d2  */
    /* JADX WARN: Removed duplicated region for block: B:1604:0x132b  */
    /* JADX WARN: Removed duplicated region for block: B:1605:0x1331  */
    /* JADX WARN: Removed duplicated region for block: B:1606:0x1358  */
    /* JADX WARN: Removed duplicated region for block: B:1652:0x14fd  */
    /* JADX WARN: Removed duplicated region for block: B:1661:0x152d  */
    /* JADX WARN: Removed duplicated region for block: B:1692:0x15f3  */
    /* JADX WARN: Removed duplicated region for block: B:1694:0x15f7  */
    /* JADX WARN: Removed duplicated region for block: B:1701:0x161d  */
    /* JADX WARN: Removed duplicated region for block: B:1702:0x1623  */
    /* JADX WARN: Removed duplicated region for block: B:1703:0x1626  */
    /* JADX WARN: Removed duplicated region for block: B:1748:0x178a  */
    /* JADX WARN: Removed duplicated region for block: B:1764:0x1810  */
    /* JADX WARN: Removed duplicated region for block: B:1767:0x182c  */
    /* JADX WARN: Removed duplicated region for block: B:1770:0x1847  */
    /* JADX WARN: Removed duplicated region for block: B:1786:0x18f6  */
    /* JADX WARN: Removed duplicated region for block: B:1791:0x1908  */
    /* JADX WARN: Removed duplicated region for block: B:1803:0x1949  */
    /* JADX WARN: Removed duplicated region for block: B:1812:0x1976  */
    /* JADX WARN: Removed duplicated region for block: B:1831:0x1a45  */
    /* JADX WARN: Removed duplicated region for block: B:1833:0x1a49  */
    /* JADX WARN: Removed duplicated region for block: B:1836:0x1a6b  */
    /* JADX WARN: Removed duplicated region for block: B:1841:0x1abd  */
    /* JADX WARN: Removed duplicated region for block: B:1856:0x1b1f  */
    /* JADX WARN: Removed duplicated region for block: B:1859:0x1b3a  */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r5v223, types: [X.HT4] */
    /* JADX WARN: Type inference failed for: r64v0, types: [com.google.common.collect.ImmutableMap] */
    /* JADX WARN: Type inference failed for: r8v52, types: [X.8lP] */
    /* JADX WARN: Type inference failed for: r8v56, types: [X.8lP] */
    /* JADX WARN: Type inference failed for: r8v59, types: [X.8lP] */
    /* JADX WARN: Type inference failed for: r8v70 */
    /* JADX WARN: Type inference failed for: r8v71 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ThreadSummary A0A(FbUserSession fbUserSession, C58462jc c58462jc, ThreadKey threadKey, User user, ImmutableMap immutableMap) {
        ImmutableMap immutableMapBuild;
        Class<C30762EbZ> cls;
        int i;
        HT4 ht4A0D;
        String strA0m;
        String strA0t;
        ImmutableMap immutableMapBuild2;
        String strA0m2;
        String strA0t2;
        String strA0t3;
        HT4 ht4A0J;
        ArrayList arrayListA0t;
        C2ME c2me;
        C58462jc c58462jcA0K;
        String strA0l;
        HT4 ht4A0J2;
        HT4 ht4A0Q;
        EnumC28011By enumC28011ByA00;
        String strA0t4;
        EnumC682038z enumC682038z;
        FM1 fm1;
        HT4 ht4A0J3;
        GamesPushNotificationSettings gamesPushNotificationSettings;
        C58462jc c58462jcA0K2;
        ThreadCustomization threadCustomization;
        ImmutableList immutableListA1K;
        ImmutableMap immutableMapBuild3;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        HT4 ht4A0J6;
        int iA01;
        C58462jc c58462jcA01;
        int iA012;
        C58462jc c58462jcA012;
        int iA013;
        C58462jc c58462jcA013;
        HT4 ht4A0P;
        String strA0m3;
        HT4 ht4A0J7;
        HT4 ht4A0J8;
        HT4 ht4A0J9;
        HT4 ht4A0J10;
        HT4 ht4A0J11;
        C58462jc c58462jcA0K3;
        HT4 ht4A0J12;
        ImmutableList immutableListA1K2;
        AnimatedThreadActivityBannerDataModel animatedThreadActivityBannerDataModel;
        TreeJNI treeJNIA0K;
        boolean z;
        HT4 ht4A0J13;
        NewFriendBumpThreadData newFriendBumpThreadData;
        HT4 ht4;
        C58462jc c58462jcA0K4;
        HT4 ht4A0J14;
        C31672EqZ c31672EqZ;
        String strA0t5;
        HT4 ht4A0J15;
        WorkSyncGroupModelData workSyncGroupModelData;
        HT4 ht42;
        ThreadPageMessageAssignedAdmin threadPageMessageAssignedAdmin;
        HT4 ht4A0J16;
        HT4 ht4A0J17;
        HT4 ht4A0J18;
        HT4 ht4A0J19;
        String strA0t6;
        String strA0t7;
        HT4 ht4A0J20;
        String strA0t8;
        long j;
        ThreadKey threadKeyA00;
        String strA0t9;
        HT4 ht4A0J21;
        HT4 ht4A0J22;
        int i2;
        C31672EqZ c31672EqZ2;
        Class<C30766Ebd> cls2;
        int i3;
        HT4 ht4A0O;
        HT4 ht4A0J23;
        HT4 ht4A0Q2;
        HT4 ht4A0J24;
        HT4 ht4A0J25;
        String strA0m4;
        ImmutableList immutableListA1J;
        ImmutableList immutableListA0c;
        HT4 ht4A0J26;
        HT4 ht43;
        GraphQLStringDefUtil graphQLStringDefUtilA00;
        String strA00;
        HT4 ht44;
        String strA0v;
        Integer num;
        boolean booleanValue;
        int intValue;
        int intValue2;
        MarketplaceThreadUserData marketplaceThreadUserData;
        double doubleValue;
        boolean booleanValue2;
        int intValue3;
        boolean booleanValue3;
        int intValue4;
        MarketplaceThreadUserData marketplaceThreadUserData2;
        ProfileSellingInvoice profileSellingInvoice;
        TreeJNI treeJNIA0L;
        String strA002;
        String strLocaleSafe;
        String strA0r;
        String strA0t10;
        String strA0t11;
        int intValue5;
        Integer num2;
        String strA0m5;
        C58462jc c58462jcA0K5;
        String strA0l2;
        String strA0v2;
        C6GM c6gmA1B;
        String strA0v3;
        C118265hN c118265hNBG0;
        HT4 ht4A0J27;
        String strA0y;
        C58462jc c58462jcA0K6;
        C58462jc c58462jcA0K7;
        long j2;
        ?? r8;
        C184128lO c184128lO;
        long j3;
        HT4 ht4A0J28;
        String strA0l3;
        ?? r12;
        boolean z2;
        C58462jc c58462jcA0K8;
        C58462jc c58462jcA0K9;
        String strA0k;
        String strA0t12;
        HT4 ht4A0J29;
        C58462jc c58462jc2;
        ?? A0J;
        long jA07;
        C2MQ c2mqA0U = ECG.A0U(threadKey);
        HT4 ht4A0J30 = C18N.A0J(c58462jc, C58462jc.class, -1599464154, -148606817);
        if (ht4A0J30 == null) {
            immutableMapBuild = RegularImmutableMap.A03;
        } else {
            ImmutableList immutableListA0a = ht4A0J30.A0a(-180231455, C30763Eba.class);
            ImmutableMap.Builder builderA15 = ECF.A15();
            C4GG it = immutableListA0a.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                switch (ht4A0V.mTypeTag) {
                    case -180231455:
                        cls = C30762EbZ.class;
                        i = 501102845;
                        ht4A0D = ECH.A0D(ht4A0V, cls, i);
                        if (ht4A0D == null && (strA0m = ht4A0D.A0m()) != null && (strA0t = ht4A0V.A0t(-679371726)) != null) {
                            builderA15.put(strA0m, C18O.A0c(strA0t));
                            break;
                        } else {
                            break;
                        }
                    case 1998679119:
                        cls = C30762EbZ.class;
                        i = 226996604;
                        ht4A0D = ECH.A0D(ht4A0V, cls, i);
                        if (ht4A0D == null) {
                            break;
                        }
                }
            }
            immutableMapBuild = builderA15.build();
        }
        HT4 ht4A0J31 = C18N.A0J(c58462jc, C58462jc.class, -336063036, -899608879);
        if (ht4A0J31 == null) {
            immutableMapBuild2 = RegularImmutableMap.A03;
        } else {
            ImmutableList immutableListA0a2 = ht4A0J31.A0a(1998679119, C30763Eba.class);
            ImmutableMap.Builder builderA152 = ECF.A15();
            C4GG it2 = immutableListA0a2.iterator();
            while (it2.hasNext()) {
                HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                HT4 ht4A0D2 = ECH.A0D(ht4A0V2, C30762EbZ.class, 226996604);
                if (ht4A0D2 != null && (strA0m2 = ht4A0D2.A0m()) != null && (strA0t2 = ht4A0V2.A0t(-679371726)) != null && (strA0t3 = ht4A0V2.A0t(-450813335)) != null) {
                    builderA152.put(strA0m2, new Pair(C18O.A0c(strA0t3), C18O.A0c(strA0t2)));
                }
            }
            immutableMapBuild2 = builderA152.build();
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashMap mapA0w = AnonymousClass001.A0w();
        ImmutableList immutableListA1K3 = c58462jc.A1K(-253143335, 1511545452);
        if (immutableListA1K3 != null) {
            C4GG it3 = immutableListA1K3.iterator();
            while (it3.hasNext()) {
                hashSetA0x.add(ECI.A12(it3));
            }
        }
        C58462jc c58462jcA0K10 = C18N.A0K(c58462jc, -1224321666, -418734808);
        if (c58462jcA0K10 == null) {
            if (immutableMap != 0 && (ht4A0J = C18N.A0J(c58462jc, C58462jc.class, -904965874, -1169248738)) != null) {
                EL7 el7 = this.A0A;
                ImmutableList immutableListA0a3 = ht4A0J.A0a(-1491418966, C58462jc.class);
                ImmutableMap immutableMapA04 = A04(c58462jc, mapA0w, hashSetA0x);
                ImmutableList immutableListA0Z = c58462jc.A0Z(1660330086);
                arrayListA0t = AnonymousClass001.A0t();
                C4GG it4 = immutableListA0a3.iterator();
                while (it4.hasNext()) {
                    HT4 ht4A0J32 = C18N.A0J(AbstractC93734aB.A0V(it4), C58462jc.class, 299287051, 769020727);
                    if (ht4A0J32 != null) {
                        String strA0m6 = ht4A0J32.A0m();
                        Preconditions.checkNotNull(strA0m6, "No user id");
                        User user2 = (User) immutableMap.get(strA0m6);
                        boolean zContains = hashSetA0x.contains(strA0m6);
                        Integer numValueOf = Integer.valueOf(zContains ? AnonymousClass001.A01(mapA0w.get(strA0m6)) : C2MG.A04.dbValue);
                        C1BN.A0B();
                        if (user2 == null) {
                            C18960nH.A0P("GQLUserConverter", "User with id %s not found in users list", strA0m6);
                            c2me = new C2ME();
                            C79113lz c79113lzA0l = ECF.A0l();
                            c79113lzA0l.A0A = C18N.A0a(strA0m6);
                            c79113lzA0l.A0E = strA0m6;
                            c2me.A01(c79113lzA0l.A00());
                        } else {
                            UserKey userKey = user2.A0n;
                            String str = user2.A0a.displayName;
                            String strA07 = user2.A07();
                            boolean z3 = user2.A1e;
                            C1CR c1cr = user2.A0X;
                            if (str == null) {
                                el7.A00.A00("GQUserConverter.getThreadParticipantsFromModel", userKey.f3830id);
                            }
                            C79113lz c79113lzA0l2 = ECF.A0l();
                            c79113lzA0l2.A0A = userKey;
                            c79113lzA0l2.A0E = str;
                            c79113lzA0l2.A0D = strA07;
                            c79113lzA0l2.A0F = null;
                            c79113lzA0l2.A0H = strA0m6;
                            c79113lzA0l2.A0M = z3;
                            c79113lzA0l2.A08 = c1cr;
                            ParticipantInfo participantInfoA00 = c79113lzA0l2.A00();
                            c2me = new C2ME();
                            c2me.A01(participantInfoA00);
                            Number number = (Number) immutableMapBuild.get(strA0m6);
                            if (number != null) {
                                c2me.A01 = number.longValue();
                            }
                            Pair pair = (Pair) immutableMapBuild2.get(strA0m6);
                            if (pair != null) {
                                c2me.A02 = AnonymousClass001.A07(pair.first);
                                c2me.A03 = AnonymousClass001.A07(pair.second);
                            }
                            c2me.A0F = zContains;
                            c2me.A02(AbstractC33156Fkt.A00(numValueOf.intValue()));
                            c2me.A08 = EL7.A03(strA0m6, immutableMapA04);
                            c2me.A00 = EL7.A00(strA0m6, immutableMapA04);
                        }
                        C2ME c2me2 = new C2ME(new ThreadParticipant(c2me));
                        c2me2.A0I = immutableListA0Z.contains(strA0m6);
                        ECG.A1I(c2me2, arrayListA0t);
                    }
                }
            }
            C70453Lb c70453Lb = this.A0D;
            String strA0m7 = c58462jc.A0m();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AbstractC165597oP.A00(110));
            sbA0k.append(threadKey);
            sbA0k.append(", threadInfoId=");
            sbA0k.append(strA0m7);
            C18N.A0I(c70453Lb.A00).DBI("invalid_gql_participants", sbA0k.toString());
            c58462jcA0K = C18N.A0K(c58462jc, -1051858651, 862822392);
            if (c58462jcA0K == null) {
                ImmutableList immutableListA1J2 = c58462jcA0K.A1J(526210280);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                C4GG it5 = immutableListA1J2.iterator();
                while (it5.hasNext()) {
                    HT4 ht4A0J33 = C18N.A0J(AbstractC93734aB.A0V(it5), C31686Eqn.class, 266399994, -1711920912);
                    if (ht4A0J33 != null) {
                        String strA0m8 = ht4A0J33.A0m();
                        C1CR c1crA0F = ECH.A0F(ht4A0J33);
                        UserKey userKeyA0a = C18N.A0a(strA0m8);
                        C79113lz c79113lzA0l3 = ECF.A0l();
                        c79113lzA0l3.A0A = userKeyA0a;
                        c79113lzA0l3.A0E = ht4A0J33.A0l();
                        c79113lzA0l3.A0D = null;
                        c79113lzA0l3.A0F = null;
                        c79113lzA0l3.A0H = null;
                        c79113lzA0l3.A0M = false;
                        c79113lzA0l3.A08 = c1crA0F;
                        arrayListA0t2.add(ECJ.A0J(c79113lzA0l3));
                    }
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t2);
                c2mqA0U.A17 = immutableListCopyOf;
                C2N6.A07(immutableListCopyOf, C18M.A00(332));
            } else {
                this.A0D.A02(AbstractC10760Rg.A0Z("Invalid bot thread participant information: ", c58462jc.A0m()));
            }
            if (user != null) {
                if (c58462jc.getIntValue(1949198463) == 0) {
                    jA07 = Long.parseLong(c58462jc.A0t(568848365));
                    String str2 = user.A17;
                    if (immutableMapBuild2.containsKey(str2)) {
                        jA07 = Math.max(AnonymousClass001.A07(((Pair) immutableMapBuild2.get(str2)).second), jA07);
                    }
                } else {
                    String str3 = user.A17;
                    jA07 = immutableMapBuild2.containsKey(str3) ? AnonymousClass001.A07(((Pair) immutableMapBuild2.get(str3)).second) : 0L;
                }
                c2mqA0U.A0C = jA07;
            }
            c2mqA0U.A0L = -1L;
            strA0l = c58462jc.A0l();
            if (strA0l != null) {
                c2mqA0U.A1s = strA0l;
            }
            ht4A0J2 = C18N.A0J(c58462jc, C58462jc.class, 1528054622, 707090160);
            if (ht4A0J2 != null) {
                ImmutableList immutableListA0c2 = ht4A0J2.A0c(104993457, C58462jc.class, -495646136);
                if (immutableListA0c2.size() == 1) {
                    C58462jc c58462jc3 = (C58462jc) immutableListA0c2.get(0);
                    HT4 ht4A0J34 = C18N.A0J(c58462jc3, C58462jc.class, 94043496, 970734768);
                    CallToAction callToActionA00 = null;
                    if (ht4A0J34 == null || (strA0m5 = ht4A0J34.A0m()) == null || (A0J = C18N.A0J(ht4A0J34, C58462jc.class, 266399994, -1866644084)) == null) {
                        C58462jc c58462jcA0K11 = C18N.A0K(c58462jc3, 994922861, 422852160);
                        if (c58462jcA0K11 == null || (c58462jcA0K5 = C18N.A0K(c58462jcA0K11, 266399994, -1892209117)) == null || (strA0m5 = c58462jcA0K5.A0m()) == null) {
                            strA0m5 = null;
                            if (c58462jc3.getTypeName() != null && user != null) {
                                C34440GSa c34440GSa = this.A0C;
                                String typeName = c58462jc3.getTypeName();
                                if (c58462jc3.getBooleanValue(-2058254867)) {
                                    boolean z4 = c58462jc3.getBooleanValue(2133719108);
                                    C2A9 c2a9A06 = c34440GSa.A06(user, typeName, strA0m5, c58462jc3.A0v(GraphQLStringDefUtil.A00(), "GraphQLPageAdminReplyType", -549161105), c58462jc3.A0v(GraphQLStringDefUtil.A00(), "GraphQLPeerToPeerPaymentMessageType", -1496212802), z4);
                                    HT4 ht4A0J35 = C18N.A0J(c58462jc, C58462jc.class, -2061635299, -316652349);
                                    if (ht4A0J35 == null || (strA0k = ht4A0J35.A0k()) == null || (strA0t12 = ht4A0J35.A0t(1590012271)) == null) {
                                        C6GM c6gmA1B2 = c58462jc3.A1B();
                                        ?? r122 = 0;
                                        r122 = 0;
                                        r122 = 0;
                                        r122 = 0;
                                        if (c6gmA1B2 != null && (c58462jcA0K8 = C18N.A0K(c58462jc3, 994922861, 422852160)) != null && (c58462jcA0K9 = C18N.A0K(c58462jcA0K8, 266399994, -1892209117)) != null && !AbstractC29281Ij.A0A(c58462jcA0K9.A0m())) {
                                            r122 = 1;
                                        }
                                        boolean z5 = false;
                                        String str4 = r122;
                                        if (r122 != 0) {
                                            C184138lP c184138lP = (C184138lP) this.A08.get();
                                            try {
                                                r122 = 0;
                                                r12 = 0;
                                                r122 = 0;
                                                z2 = true;
                                            } catch (NumberFormatException unused) {
                                            }
                                            if (Long.parseLong(c58462jc3.A0t(-153828060)) == 0) {
                                                z2 = false;
                                                r12 = r122;
                                            }
                                            str4 = r12;
                                            if (c184138lP.A00(c6gmA1B2, z2).D7L()) {
                                                z5 = true;
                                                str4 = r12;
                                            }
                                        }
                                        if (c2a9A06 != C2A9.A0N) {
                                            strA0y = ECG.A0y(c58462jc3);
                                            c2mqA0U.A1i = strA0y;
                                            if (c2a9A06 != C2A9.A0D) {
                                                c2mqA0U.A09(EnumC50882Mq.A07);
                                            } else if (c2a9A06 == C2A9.A0E) {
                                                c2mqA0U.A09(EnumC50882Mq.A06);
                                            } else {
                                                c2mqA0U.A09(EnumC50882Mq.A03);
                                            }
                                            this.A07.get();
                                            c2mqA0U.A0w = null;
                                        } else {
                                            HT4 ht4A0J36 = C18N.A0J(c58462jc3, C58462jc.class, 954925063, 965812481);
                                            if (ht4A0J36 == null || AbstractC29281Ij.A0A(ht4A0J36.A0k()) || z5) {
                                                if (c6gmA1B2 != null && (c58462jcA0K6 = C18N.A0K(c58462jc3, 994922861, 422852160)) != null && (c58462jcA0K7 = C18N.A0K(c58462jcA0K6, 266399994, -1892209117)) != null && !AbstractC29281Ij.A0A(c58462jcA0K7.A0m())) {
                                                    HT4 ht4A0J37 = C18N.A0J(c58462jc3, C58462jc.class, 94043496, 970734768);
                                                    try {
                                                    } catch (NumberFormatException unused2) {
                                                        j2 = 0;
                                                    }
                                                    if (ht4A0J37 == null || (ht4A0J28 = C18N.A0J(ht4A0J37, C58462jc.class, 266399994, -1866644084)) == null || (strA0l3 = ht4A0J28.A0l()) == null) {
                                                        boolean zA0B = AbstractC29281Ij.A0B(C1CL.A02(fbUserSession).mUserId, c58462jcA0K7.A0m());
                                                        ?? r82 = (C184138lP) this.A08.get();
                                                        if (zA0B) {
                                                            try {
                                                                j3 = Long.parseLong(c58462jc3.A0t(-153828060));
                                                            } catch (NumberFormatException unused3) {
                                                                j3 = 0;
                                                            }
                                                            c184128lO = new C184128lO(c6gmA1B2, null, null, j3);
                                                            r8 = r82;
                                                            strA0y = r8.A01(c184128lO);
                                                        } else {
                                                            String strA0l4 = c58462jcA0K7.A0l();
                                                            j2 = Long.parseLong(c58462jc3.A0t(-153828060));
                                                            ht4A0J37 = r82;
                                                            str4 = strA0l4;
                                                        }
                                                    } else {
                                                        ?? r83 = (C184138lP) this.A08.get();
                                                        j2 = Long.parseLong(c58462jc3.A0t(-153828060));
                                                        ht4A0J37 = r83;
                                                        str4 = strA0l3;
                                                    }
                                                    c184128lO = new C184128lO(c6gmA1B2, str4, null, j2);
                                                    r8 = ht4A0J37;
                                                    strA0y = r8.A01(c184128lO);
                                                }
                                                c2mqA0U.A1i = strA0y;
                                                if (c2a9A06 != C2A9.A0D) {
                                                }
                                                this.A07.get();
                                                c2mqA0U.A0w = null;
                                            } else {
                                                c2mqA0U.A21 = ECG.A0y(c58462jc3);
                                                if (c2a9A06 != C2A9.A0D) {
                                                }
                                                this.A07.get();
                                                c2mqA0U.A0w = null;
                                            }
                                        }
                                    } else {
                                        this.A06.get();
                                        if (C18N.A1V(C1DO.A0A, C1CO.A0B(fbUserSession, 0), 2342157816695038799L)) {
                                            long j4 = Long.parseLong(strA0t12);
                                            boolean booleanValue4 = ht4A0J35.getBooleanValue(-1301479854);
                                            String strA0t13 = ht4A0J35.A0t(32190309);
                                            C1CR c1cr2 = C1CR.A0D;
                                            if (strA0t13 == null || c58462jcA0K10 == null) {
                                                c2mqA0U.A1i = strA0k;
                                                c2mqA0U.A0D = j4;
                                            } else {
                                                C4GG it6 = c58462jcA0K10.A1K(104993457, 313241816).iterator();
                                                while (true) {
                                                    if (it6.hasNext()) {
                                                        C58462jc c58462jcA0S = ECF.A0S(it6);
                                                        String strA0m9 = c58462jcA0S.A0m();
                                                        if (strA0m9 != null && strA0m9.equals(strA0t13)) {
                                                            EL3 el3A19 = c58462jcA0S.A19();
                                                            if (el3A19 != null) {
                                                                String strA0l5 = el3A19.A0l();
                                                                C1CR c1crA0F2 = ECH.A0F(el3A19);
                                                                if (strA0l5 != null && c1crA0F2 != c1cr2) {
                                                                    C79113lz c79113lzA0l4 = ECF.A0l();
                                                                    c79113lzA0l4.A0A = C18N.A0a(strA0t13);
                                                                    c79113lzA0l4.A0E = strA0l5;
                                                                    c79113lzA0l4.A0D = null;
                                                                    c79113lzA0l4.A08 = c1crA0F2;
                                                                    ParticipantInfo participantInfoA002 = c79113lzA0l4.A00();
                                                                    if (!booleanValue4 && ((ht4A0J29 = C18N.A0J(c58462jc3, C58462jc.class, 954925063, 965812481)) == null || !AbstractC29281Ij.A0A(ht4A0J29.A0k()))) {
                                                                        c2mqA0U.A0e = participantInfoA002;
                                                                        c2mqA0U.A21 = strA0k;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                c2mqA0U.A1i = strA0k;
                                                c2mqA0U.A0D = j4;
                                            }
                                        }
                                        if (c2a9A06 != C2A9.A0D) {
                                        }
                                        this.A07.get();
                                        c2mqA0U.A0w = null;
                                    }
                                }
                            }
                            String strA0z = ECG.A0z(c58462jc3);
                            c2mqA0U.A1p = strA0z;
                            c2mqA0U.A0I(c58462jc3.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(57), 1616102560));
                            if (c58462jc3.getBooleanValue(1898781796)) {
                                c2mqA0U.A1q = strA0z;
                                c2mqA0U.A1f = c58462jc3.A0t(-2005255391);
                            }
                            strA0v2 = c58462jc3.A0v(GraphQLStringDefUtil.A00(), "GraphQLMNCommerceMessageType", -364417194);
                            if (strA0v2 == null) {
                                strA0v2 = null;
                            }
                            c2mqA0U.A1o = strA0v2;
                            c6gmA1B = c58462jc3.A1B();
                            if (c6gmA1B == null || (c118265hNBG0 = c6gmA1B.BG0()) == null || (ht4A0J27 = C18N.A0J(c118265hNBG0, C58462jc.class, 2144758284, 2047713190)) == null) {
                                strA0v3 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                                c2mqA0U.A0J(strA0v3);
                                c2mqA0U.A0W = callToActionA00;
                                c2mqA0U.A0A = ECI.A06(c58462jc3.A0t(-679371726));
                            } else {
                                callToActionA00 = AbstractC121895oX.A00((C121885oW) ht4A0J27.A0L(322316244, C121885oW.class, 423528630));
                                strA0v3 = ht4A0J27.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(251), -2114235146);
                                if (strA0v3 == null) {
                                }
                                c2mqA0U.A0J(strA0v3);
                                c2mqA0U.A0W = callToActionA00;
                                c2mqA0U.A0A = ECI.A06(c58462jc3.A0t(-679371726));
                            }
                        } else {
                            strA0l2 = c58462jcA0K5.A0l();
                            c58462jc2 = c58462jcA0K5;
                            C1CR c1crA0F3 = ECH.A0F(c58462jc2);
                            if (strA0m5 != null) {
                                c2mqA0U.A0e = new ParticipantInfo(c1crA0F3, C2MA.NOT_BLOCKED, C18N.A0a(strA0m5), null, C1CS.A05, strA0l2, null, null, null, null, null, null, null, null, 0, 0, 0, -1L, 0L, 0L, 0L, 0L, false, false, false, false);
                            }
                            if (c58462jc3.getTypeName() != null) {
                                C34440GSa c34440GSa2 = this.A0C;
                                String typeName2 = c58462jc3.getTypeName();
                                if (c58462jc3.getBooleanValue(-2058254867)) {
                                }
                            }
                            String strA0z2 = ECG.A0z(c58462jc3);
                            c2mqA0U.A1p = strA0z2;
                            c2mqA0U.A0I(c58462jc3.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(57), 1616102560));
                            if (c58462jc3.getBooleanValue(1898781796)) {
                            }
                            strA0v2 = c58462jc3.A0v(GraphQLStringDefUtil.A00(), "GraphQLMNCommerceMessageType", -364417194);
                            if (strA0v2 == null) {
                            }
                            c2mqA0U.A1o = strA0v2;
                            c6gmA1B = c58462jc3.A1B();
                            if (c6gmA1B == null) {
                                strA0v3 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                                c2mqA0U.A0J(strA0v3);
                                c2mqA0U.A0W = callToActionA00;
                                c2mqA0U.A0A = ECI.A06(c58462jc3.A0t(-679371726));
                            }
                        }
                    } else {
                        strA0l2 = A0J.A0l();
                        c58462jc2 = A0J;
                        if (strA0l2 != null) {
                            C1CR c1crA0F32 = ECH.A0F(c58462jc2);
                            if (strA0m5 != null) {
                            }
                            if (c58462jc3.getTypeName() != null) {
                            }
                            String strA0z22 = ECG.A0z(c58462jc3);
                            c2mqA0U.A1p = strA0z22;
                            c2mqA0U.A0I(c58462jc3.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(57), 1616102560));
                            if (c58462jc3.getBooleanValue(1898781796)) {
                            }
                            strA0v2 = c58462jc3.A0v(GraphQLStringDefUtil.A00(), "GraphQLMNCommerceMessageType", -364417194);
                            if (strA0v2 == null) {
                            }
                            c2mqA0U.A1o = strA0v2;
                            c6gmA1B = c58462jc3.A1B();
                            if (c6gmA1B == null) {
                            }
                        }
                    }
                }
            }
            c2mqA0U.A0N = Long.parseLong(c58462jc.A0t(568848365));
            c2mqA0U.A05 = ECF.A07(c58462jc, 990743644);
            c2mqA0U.A0O = ECF.A07(c58462jc, 1949198463);
            c2mqA0U.A03 = c58462jc.getIntValue(-1352459363);
            c2mqA0U.A29 = c58462jc.getBooleanValue(-186618228);
            c2mqA0U.A01((C2MO) c58462jc.A0h(C2MO.A0B, -2037297419));
            ht4A0Q = ECF.A0Q(c58462jc, C58462jc.class, 296328391);
            if (ht4A0Q != null) {
                String strA0n = ht4A0Q.A0n();
                if (!Platform.stringIsNullOrEmpty(strA0n)) {
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(strA0n);
                    } catch (SecurityException | UnsupportedOperationException unused4) {
                    }
                    c2mqA0U.A0S = uriA04;
                }
            }
            c2mqA0U.A2W = c58462jc.getBooleanValue(-87093038);
            c2mqA0U.A2N = c58462jc.getBooleanValue(373685240);
            c2mqA0U.A2Z = c58462jc.getBooleanValue(-1372882010);
            c2mqA0U.A2a = c58462jc.getBooleanValue(1012519791);
            enumC28011ByA00 = EnumC28011By.A00(A05(c58462jc));
            c2mqA0U.A0c = enumC28011ByA00;
            strA0t4 = c58462jc.A0t(-707140257);
            if (strA0t4 != null) {
                c2mqA0U.A0g = ThreadKey.A09(Long.parseLong(strA0t4));
            }
            enumC682038z = (EnumC682038z) c58462jc.A0h(EnumC682038z.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -404232252);
            if (enumC682038z == null) {
                enumC682038z = null;
            }
            A07(enumC682038z, c2mqA0U);
            fm1 = (FM1) c58462jc.A0h(FM1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1864291635);
            if (fm1 != null) {
                int iOrdinal = fm1.ordinal();
                if (iOrdinal == 2) {
                    num2 = C0RG.A01;
                } else if (iOrdinal == 1) {
                    num2 = C0RG.A00;
                }
                c2mqA0U.A1N = num2;
            }
            A08((FMT) c58462jc.A0h(FMT.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 159157584), c2mqA0U);
            c2mqA0U.A05(C2MM.A00(ECF.A07(c58462jc, 1613397432)));
            if (threadKey.A1L() && (intValue5 = c58462jc.getIntValue(-2054096073)) != 0) {
                c2mqA0U.A1S = Integer.valueOf(intValue5);
                C2MQ.A00(c2mqA0U, C18M.A00(1908));
            }
            ht4A0J3 = C18N.A0J(c58462jc, C58462jc.class, 682644265, 632209196);
            if (ht4A0J3 != null) {
                gamesPushNotificationSettings = null;
            } else {
                int intValue6 = ht4A0J3.getIntValue(1613397432);
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                ImmutableList immutableListA0c3 = ht4A0J3.A0c(98120385, C58462jc.class, -1164517095);
                if (immutableListA0c3 != null) {
                    C4GG it7 = immutableListA0c3.iterator();
                    while (it7.hasNext()) {
                        HT4 ht4A0V3 = AbstractC93734aB.A0V(it7);
                        String strA0t14 = ht4A0V3.A0t(-195606392);
                        long jA072 = ECF.A07(ht4A0V3, 1613397432);
                        InstantGamePushNotificationState instantGamePushNotificationState = new InstantGamePushNotificationState();
                        instantGamePushNotificationState.muteUntilSeconds = jA072;
                        instantGamePushNotificationState.gameId = strA0t14;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t3.add(instantGamePushNotificationState);
                    }
                }
                ImmutableList<InstantGamePushNotificationState> immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0t3);
                gamesPushNotificationSettings = new GamesPushNotificationSettings();
                gamesPushNotificationSettings.muteUntilSeconds = intValue6;
                gamesPushNotificationSettings.pushNotificationStates = immutableListCopyOf2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            c2mqA0U.A0a = gamesPushNotificationSettings;
            c58462jcA0K2 = C18N.A0K(c58462jc, -1829477990, -1595579384);
            if (c58462jcA0K2 != null) {
                threadCustomization = ThreadCustomization.A03;
            } else {
                String strA0t15 = c58462jcA0K2.A0t(-1029951700);
                String strA0t16 = c58462jcA0K2.A0t(-105535323);
                ImmutableList immutableListA1K4 = c58462jcA0K2.A1K(1216357772, 772200747);
                ImmutableMap.Builder builderA153 = ECF.A15();
                C4GG it8 = immutableListA1K4.iterator();
                while (it8.hasNext()) {
                    HT4 ht4A0V4 = AbstractC93734aB.A0V(it8);
                    builderA153.put(ht4A0V4.A0t(165695911), ht4A0V4.A0t(70690926));
                }
                threadCustomization = new ThreadCustomization(new NicknamesMap(builderA153.build()), strA0t16, strA0t15);
            }
            c2mqA0U.A07(threadCustomization);
            c2mqA0U.A0C(AbstractC34239GEh.A00((B83) c58462jc.A0L(-267602092, B83.class, 314570322)));
            immutableListA1K = c58462jc.A1K(327527331, 1287268788);
            if (immutableListA1K != null || immutableListA1K.isEmpty()) {
                immutableMapBuild3 = RegularImmutableMap.A03;
            } else {
                ImmutableMap.Builder builderA154 = ECF.A15();
                C4GG c4ggA0e = C18N.A0e(immutableListA1K);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0V5 = AbstractC93734aB.A0V(c4ggA0e);
                    String strA0t17 = ht4A0V5.A0t(910243886);
                    if (strA0t17 != null && strA0t17.length() != 0) {
                        long j5 = 0;
                        try {
                            strA0t11 = ht4A0V5.A0t(-531309313);
                        } catch (NumberFormatException e) {
                            C18960nH.A0K("GQLThreadThemeConverter", "expirationTimestampMs (%s) cannot be parsed to long", e, ht4A0V5.A0t(-531309313));
                        }
                        long j6 = (strA0t11 == null || strA0t11.length() == 0) ? 0L : Long.parseLong(strA0t11);
                        try {
                            strA0t10 = ht4A0V5.A0t(165695911);
                        } catch (NumberFormatException e2) {
                            C18960nH.A0K("GQLThreadThemeConverter", "participantId (%s) cannot be parsed to long", e2, ht4A0V5.A0t(165695911));
                        }
                        if (strA0t10 == null || strA0t10.length() == 0) {
                            strLocaleSafe = strA0t17;
                            strA0r = ht4A0V5.A0r();
                            if (strA0r == null) {
                                strA0r = "";
                            }
                            C2N6.A07(strA0r, "value");
                            builderA154.put(strLocaleSafe, new ThreadThemePayload(j6, strA0t17, j5, strA0r));
                        } else {
                            j5 = Long.parseLong(strA0t10);
                            if (j5 != 0) {
                                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s,%d", strA0t17, Long.valueOf(j5));
                                C24750yX.A0F(strLocaleSafe);
                            }
                            strA0r = ht4A0V5.A0r();
                            if (strA0r == null) {
                            }
                            C2N6.A07(strA0r, "value");
                            builderA154.put(strLocaleSafe, new ThreadThemePayload(j6, strA0t17, j5, strA0r));
                        }
                    }
                }
                immutableMapBuild3 = builderA154.build();
            }
            C24750yX.A0C(immutableMapBuild3);
            c2mqA0U.A1J = immutableMapBuild3;
            c2mqA0U.A0F = ECF.A07(c58462jc, -401892232);
            ht4A0J4 = C18N.A0J(c58462jc, C58462jc.class, 798156548, 35423833);
            ht4A0J5 = C18N.A0J(c58462jc, C58462jc.class, -958702227, -575582806);
            ht4A0J6 = C18N.A0J(c58462jc, C58462jc.class, -1659872971, -663458919);
            if (ht4A0J4 == null || ht4A0J5 != null || ht4A0J6 != null) {
                String str5 = null;
                String str6 = null;
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                iA01 = 0;
                if (ht4A0J4 == null) {
                    iA012 = AbstractC22354AkF.A01(ht4A0J4);
                    AnonymousClass001.A1E(EnumC40011Iya.REQUESTED, mapA0w3, iA012);
                    c58462jcA01 = A01(ht4A0J4, -2031361460);
                } else {
                    c58462jcA01 = null;
                    iA012 = 0;
                }
                if (ht4A0J5 == null) {
                    iA013 = AbstractC22354AkF.A01(ht4A0J5);
                    AnonymousClass001.A1E(EnumC40011Iya.PENDING, mapA0w3, iA013);
                    c58462jcA012 = A01(ht4A0J5, -1762035798);
                } else {
                    c58462jcA012 = null;
                    iA013 = 0;
                }
                if (ht4A0J6 == null) {
                    iA01 = AbstractC22354AkF.A01(ht4A0J6);
                    AnonymousClass001.A1E(EnumC40011Iya.CONFIRMED, mapA0w3, iA01);
                    c58462jcA013 = A01(ht4A0J6, -1517797544);
                } else {
                    c58462jcA013 = null;
                }
                if (iA012 + iA013 + iA01 != 0) {
                    if (c58462jcA01 != null && (ht4A0P = ECF.A0P(c58462jcA01, C58462jc.class, 680808654)) != null) {
                        strA0m3 = ht4A0P.A0m();
                        if (!AbstractC29281Ij.A0A(strA0m3)) {
                        }
                    } else if (c58462jcA012 == null || (ht4A0P = ECF.A0P(c58462jcA012, C58462jc.class, 680808654)) == null) {
                        if (c58462jcA013 != null && (ht4A0P = ECF.A0P(c58462jcA013, C58462jc.class, 680808654)) != null) {
                            strA0m3 = ht4A0P.A0m();
                            if (!AbstractC29281Ij.A0A(strA0m3)) {
                                Pair pairCreate = Pair.create(strA0m3, ht4A0P.A0l());
                                if (pairCreate != null) {
                                    str5 = (String) pairCreate.first;
                                    str6 = (String) pairCreate.second;
                                }
                            }
                        }
                        EnumC40011Iya enumC40011Iya = EnumC40011Iya.REQUESTED;
                        BookingRequestDetail bookingRequestDetailA02 = A02(c58462jcA01, str5, str6);
                        if (bookingRequestDetailA02 != null) {
                            mapA0w2.put(enumC40011Iya, bookingRequestDetailA02);
                        }
                        EnumC40011Iya enumC40011Iya2 = EnumC40011Iya.CONFIRMED;
                        BookingRequestDetail bookingRequestDetailA022 = A02(c58462jcA013, str5, str6);
                        if (bookingRequestDetailA022 != null) {
                            mapA0w2.put(enumC40011Iya2, bookingRequestDetailA022);
                        }
                        EnumC40011Iya enumC40011Iya3 = EnumC40011Iya.PENDING;
                        BookingRequestDetail bookingRequestDetailA023 = A02(c58462jcA012, str5, str6);
                        if (bookingRequestDetailA023 != null) {
                            mapA0w2.put(enumC40011Iya3, bookingRequestDetailA023);
                        }
                        c2mqA0U.A0t = new ThreadBookingRequests(str5, str6, mapA0w3, mapA0w2);
                    } else {
                        strA0m3 = ht4A0P.A0m();
                        if (!AbstractC29281Ij.A0A(strA0m3)) {
                        }
                    }
                }
            }
            ht4A0J7 = C18N.A0J(c58462jc, C58462jc.class, -1339496307, -440209431);
            if (ht4A0J7 != null) {
                String strA0t18 = ht4A0J7.A0t(1931207536);
                String str7 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                if (strA0t18 != null) {
                    switch (strA0t18.hashCode()) {
                        case -1164782942:
                            strA002 = "VIDEO_GROUP_CALL";
                            if (strA0t18.equals(strA002)) {
                                str7 = strA002;
                                break;
                            }
                            break;
                        case -221104551:
                            strA002 = C18M.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                            if (strA0t18.equals(strA002)) {
                            }
                            break;
                        case 298203776:
                            strA002 = "NO_ONGOING_CALL";
                            if (strA0t18.equals(strA002)) {
                            }
                            break;
                        case 703640679:
                            strA002 = "AUDIO_GROUP_CALL";
                            if (strA0t18.equals(strA002)) {
                            }
                            break;
                        case 1987305342:
                            strA002 = C18M.A00(39);
                            if (strA0t18.equals(strA002)) {
                            }
                            break;
                    }
                }
                String strA0t19 = ht4A0J7.A0t(-1798229345);
                HT4 ht4A0J38 = C18N.A0J(ht4A0J7, C58462jc.class, -248987089, 1633997970);
                c2mqA0U.A08(new ThreadRtcCallInfoData(Long.valueOf(C18P.A0D(this.A01)), str7, ht4A0J38 != null ? ht4A0J38.A0m() : null, strA0t19, ht4A0J7.getBooleanValue(-1818671307)));
            }
            ht4A0J8 = C18N.A0J(c58462jc, C58462jc.class, 1934729419, -415160809);
            if (ht4A0J8 != null) {
                HT4 ht4A0J39 = C18N.A0J(ht4A0J8, C58462jc.class, -906014849, -487362638);
                HT4 ht4A0J40 = C18N.A0J(ht4A0J8, C58462jc.class, 94110131, 73153335);
                if (ht4A0J39 != null || ht4A0J40 != null) {
                    boolean zEquals = true;
                    if (ht4A0J39 != null) {
                        boolean z6 = ht4A0J39.getBooleanValue(887162311);
                        HT4 ht4A0J41 = C18N.A0J(ht4A0J8, C58462jc.class, 1115618993, 1223705013);
                        String strA0m10 = ht4A0J41 != null ? ht4A0J41.A0m() : null;
                        HT4 ht4A0J42 = C18N.A0J(ht4A0J8, C58462jc.class, 1296721941, -352234391);
                        if (ht4A0J42 != null && (treeJNIA0L = ht4A0J42.A0L(319195338, C58462jc.class, 1782158680)) != null) {
                            zEquals = "Marketplace".equals(treeJNIA0L.getTypeName());
                            strA0m10 = ht4A0J42.A0m();
                        }
                        boolean booleanValue5 = ht4A0J8.getBooleanValue(-1294833533);
                        boolean booleanValue6 = ht4A0J8.getBooleanValue(586888766);
                        boolean booleanValue7 = ht4A0J8.getBooleanValue(1165317345);
                        boolean booleanValue8 = ht4A0J8.getBooleanValue(-214488203);
                        boolean booleanValue9 = ht4A0J8.getBooleanValue(-530075616);
                        boolean booleanValue10 = ht4A0J8.getBooleanValue(966071862);
                        ImmutableList immutableListA0d = ht4A0J8.A0d(GraphQLStringDefUtil.A00(), "GraphQLProfileSellingInvoiceActions", 877416446);
                        boolean zContains2 = immutableListA0d != null ? immutableListA0d.contains("REQUEST_PAYMENT") : false;
                        HT4 ht4A0J43 = C18N.A0J(ht4A0J8, C58462jc.class, -1416854638, 1586578476);
                        ImmutableList immutableListA0c4 = ht4A0J8.A0c(-1614095138, C58462jc.class, -92306525);
                        if (ht4A0J40 == null) {
                            marketplaceThreadUserData = null;
                        } else {
                            HT4 ht4A0J44 = C18N.A0J(ht4A0J40, C58462jc.class, -1927371071, -1817223905);
                            C30759EbW c30759EbW = (C30759EbW) ht4A0J40.A0L(661774770, C30759EbW.class, -461623551);
                            HT4 ht4A0J45 = C18N.A0J(ht4A0J40, C30755EbS.class, 1468405873, 398598184);
                            if (ht4A0J44 != null) {
                                booleanValue = ht4A0J44.getBooleanValue(1207912899);
                                TreeJNI treeJNIA0L2 = ht4A0J44.A0L(-327559405, C30754EbR.class, 866056339);
                                if (treeJNIA0L2 != null) {
                                    intValue2 = treeJNIA0L2.getIntValue(-2143958524);
                                    intValue = treeJNIA0L2.getIntValue(-85366964);
                                }
                                marketplaceThreadUserData = new MarketplaceThreadUserData(c30759EbW == null ? A06(c30759EbW) : null, ht4A0J45 != null ? ht4A0J45.A0l() : null, ht4A0J40.A0t(1565793390), ht4A0J40.A0m(), 0.0f, intValue, 0, intValue2, ht4A0J40.getTimeValue(-494085950), booleanValue, false);
                            } else {
                                booleanValue = true;
                            }
                            intValue = 0;
                            intValue2 = 0;
                            marketplaceThreadUserData = new MarketplaceThreadUserData(c30759EbW == null ? A06(c30759EbW) : null, ht4A0J45 != null ? ht4A0J45.A0l() : null, ht4A0J40.A0t(1565793390), ht4A0J40.A0m(), 0.0f, intValue, 0, intValue2, ht4A0J40.getTimeValue(-494085950), booleanValue, false);
                        }
                        if (ht4A0J39 == null) {
                            marketplaceThreadUserData2 = null;
                        } else {
                            HT4 ht4A0J46 = C18N.A0J(ht4A0J39, C58462jc.class, -1927371071, 831010529);
                            C30759EbW c30759EbW2 = (C30759EbW) ht4A0J39.A0L(661774770, C30759EbW.class, -97885392);
                            HT4 ht4A0J47 = C18N.A0J(ht4A0J39, C30755EbS.class, 1468405873, 1097870324);
                            int intValue7 = 0;
                            if (ht4A0J46 != null) {
                                booleanValue3 = ht4A0J46.getBooleanValue(144554383);
                                TreeJNI treeJNIA0L3 = ht4A0J46.A0L(31890399, C30754EbR.class, 400078307);
                                if (treeJNIA0L3 != null) {
                                    booleanValue2 = treeJNIA0L3.getBooleanValue(-239922892);
                                    intValue7 = treeJNIA0L3.getIntValue(-2143958524);
                                    intValue3 = treeJNIA0L3.getIntValue(-85366964);
                                    intValue4 = treeJNIA0L3.getIntValue(573084583);
                                    doubleValue = treeJNIA0L3.getDoubleValue(1856983252);
                                    marketplaceThreadUserData2 = new MarketplaceThreadUserData(c30759EbW2 == null ? A06(c30759EbW2) : null, ht4A0J47 != null ? ht4A0J47.A0l() : null, ht4A0J39.A0t(1565793390), ht4A0J39.A0m(), (float) doubleValue, intValue3, intValue4, intValue7, ht4A0J39.getTimeValue(-494085950), booleanValue3, booleanValue2);
                                } else {
                                    doubleValue = 0.0d;
                                    booleanValue2 = false;
                                    intValue3 = 0;
                                }
                            } else {
                                doubleValue = 0.0d;
                                booleanValue2 = false;
                                intValue3 = 0;
                                booleanValue3 = false;
                            }
                            intValue4 = 0;
                            marketplaceThreadUserData2 = new MarketplaceThreadUserData(c30759EbW2 == null ? A06(c30759EbW2) : null, ht4A0J47 != null ? ht4A0J47.A0l() : null, ht4A0J39.A0t(1565793390), ht4A0J39.A0m(), (float) doubleValue, intValue3, intValue4, intValue7, ht4A0J39.getTimeValue(-494085950), booleanValue3, booleanValue2);
                        }
                        if (ht4A0J43 == null) {
                            profileSellingInvoice = null;
                        } else {
                            String strA0m11 = ht4A0J43.A0m();
                            String strA0v4 = ht4A0J43.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(253), 737873220);
                            profileSellingInvoice = new ProfileSellingInvoice();
                            profileSellingInvoice.A00 = strA0m11;
                            profileSellingInvoice.A01 = strA0v4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        HT4 ht4A0J48 = C18N.A0J(c58462jc, C58462jc.class, 869797367, -184907055);
                        String strA0m12 = ht4A0J48 != null ? ht4A0J48.A0m() : null;
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        if (immutableListA0c4 != null) {
                            C4GG it9 = immutableListA0c4.iterator();
                            while (it9.hasNext()) {
                                HT4 ht4A0V6 = AbstractC93734aB.A0V(it9);
                                String strA0t20 = ht4A0V6.A0t(-335879236);
                                String strA0v5 = ht4A0V6.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(706), -1649475163);
                                if (strA0t20 != null && strA0v5 != null) {
                                    MarketplaceThreadLabel marketplaceThreadLabel = new MarketplaceThreadLabel();
                                    marketplaceThreadLabel.A00 = strA0t20;
                                    marketplaceThreadLabel.A01 = strA0v5;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builderA0x.add((Object) marketplaceThreadLabel);
                                }
                            }
                        }
                        ImmutableList immutableListBuild = builderA0x.build();
                        MarketplaceThreadData marketplaceThreadData = new MarketplaceThreadData();
                        marketplaceThreadData.A02 = profileSellingInvoice;
                        marketplaceThreadData.A00 = marketplaceThreadUserData;
                        marketplaceThreadData.A06 = booleanValue5;
                        marketplaceThreadData.A04 = strA0m12;
                        marketplaceThreadData.A05 = strA0m10;
                        marketplaceThreadData.A07 = booleanValue10;
                        marketplaceThreadData.A08 = zEquals;
                        marketplaceThreadData.A09 = booleanValue6;
                        marketplaceThreadData.A0A = z6;
                        marketplaceThreadData.A0B = zContains2;
                        marketplaceThreadData.A0C = booleanValue9;
                        marketplaceThreadData.A0D = booleanValue8;
                        marketplaceThreadData.A01 = marketplaceThreadUserData2;
                        marketplaceThreadData.A03 = immutableListBuild;
                        marketplaceThreadData.A0E = booleanValue7;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c2mqA0U.A0l = marketplaceThreadData;
                    }
                }
            }
            ht4A0J9 = C18N.A0J(c58462jc, C58462jc.class, 200349398, 1620487843);
            if (ht4A0J9 != null && (ht44 = (HT4) ht4A0J9.A0K(-266913019, C30923EeC.class, 191782820)) != null && ht44.A0t(92655287) != null && ht44.A0t(1330573458) != null && ht44.A0t(-1359893700) != null && ht44.A0t(1642883252) != null) {
                GD8 gd8 = new GD8();
                gd8.A03 = ht44.A0t(92655287);
                gd8.A01(ht44.A0t(1330573458));
                gd8.A09 = ht44.A0t(-1359893700);
                gd8.A08 = ht44.A0t(1642883252);
                gd8.A0B = ht44.getBooleanValue(-609437137);
                gd8.A0D = ht44.getBooleanValue(-83009086);
                gd8.A0E = ht44.getBooleanValue(-82842882);
                gd8.A0C = ht44.getBooleanValue(1861327086);
                strA0v = ht44.A0v(GraphQLStringDefUtil.A00(), "GraphQLAdContextWarningStatus", -908977193);
                if (strA0v == null) {
                    switch (strA0v.hashCode()) {
                        case -2051751285:
                            if (!strA0v.equals("REINSTATED")) {
                                num = C0RG.A00;
                                break;
                            } else {
                                num = C0RG.A0j;
                                break;
                            }
                        case 251880262:
                            if (strA0v.equals("SHOULD_SHOW_WARNING")) {
                                num = C0RG.A01;
                                break;
                            }
                            break;
                        case 355587283:
                            if (strA0v.equals("REPORTED")) {
                                num = C0RG.A0N;
                                break;
                            }
                            break;
                        case 696544716:
                            if (strA0v.equals("BLOCKED")) {
                                num = C0RG.A0Y;
                                break;
                            }
                            break;
                        case 1197760390:
                            if (strA0v.equals("WARNING_DISMISSED")) {
                                num = C0RG.A0C;
                                break;
                            }
                            break;
                    }
                    gd8.A00(num);
                    if (!TextUtils.isEmpty(ht44.A0t(195911497))) {
                        try {
                            JSONObject jSONObjectA18 = C18N.A18(ht44.A0t(195911497));
                            String str8 = (String) jSONObjectA18.get("intlNumberWithPlus");
                            String str9 = (String) jSONObjectA18.get("display_number");
                            gd8.A05 = str8;
                            gd8.A06 = str9;
                        } catch (JSONException unused5) {
                            C18960nH.A0E("GQLThreadsConverter", "Error parsing JSON for display number");
                        }
                    }
                    if (!TextUtils.isEmpty(ht44.A0t(1014238718))) {
                        gd8.A07 = ht44.A0t(1014238718);
                    }
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    C4GG c4ggA0h = AbstractC93754aD.A0h(ht44, C30922EeB.class, 1583793193, 1663559240);
                    while (c4ggA0h.hasNext()) {
                        HT4 ht4A0V7 = AbstractC93734aB.A0V(c4ggA0h);
                        String strA0v6 = AbstractC165647oU.A0K(ht4A0V7, C30921EeA.class, -796349868, 347287400).A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(248), 1939875509);
                        if (strA0v6 == null) {
                            strA0v6 = "PHOTO";
                        }
                        HashSet hashSetA0x2 = AnonymousClass001.A0x();
                        arrayListA0t4.add(new AdContextMediaAttachmentData(strA0v6, AbstractC165647oU.A0K(ht4A0V7, C30921EeA.class, -796349868, 347287400).A0t(2140787348), AbstractC93764aE.A0e("graphQLAdContextMediaType", hashSetA0x2, hashSetA0x2)));
                    }
                    ImmutableList immutableListCopyOf3 = ImmutableList.copyOf((Collection) arrayListA0t4);
                    gd8.A01 = immutableListCopyOf3;
                    C2N6.A07(immutableListCopyOf3, "adContextMediaAttachments");
                    c2mqA0U.A0z = new AdContextData(gd8);
                }
            }
            ht4A0J10 = C18N.A0J(c58462jc, C58462jc.class, 698237805, -1002623775);
            if (ht4A0J10 != null) {
                G63 g63 = new G63();
                String strA0v7 = ht4A0J10.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerAdsConversionDetectionType", 624279747);
                if (strA0v7 != null) {
                    g63.A02 = strA0v7;
                }
                String strA0t21 = ht4A0J10.A0t(1108728155);
                if (strA0t21 != null) {
                    g63.A03 = strA0t21;
                }
                g63.A0F = ht4A0J10.getBooleanValue(-634286772);
                g63.A00 = ht4A0J10.getDoubleValue(277108806);
                g63.A01 = ECF.A07(ht4A0J10, 55126294);
                g63.A06 = ht4A0J10.A0t(1628467514);
                g63.A04 = ht4A0J10.A0t(1548979745);
                g63.A05 = ht4A0J10.A0t(928726729);
                g63.A09 = ht4A0J10.A0t(1363517698);
                g63.A0E = ht4A0J10.A0t(-1324558330);
                g63.A0A = ht4A0J10.A0t(1175371562);
                g63.A0B = ht4A0J10.A0t(-1595528053);
                g63.A0D = ht4A0J10.A0t(208888189);
                g63.A0C = ht4A0J10.A0t(-467109298);
                g63.A08 = ht4A0J10.A0t(-133689903);
                g63.A07 = ht4A0J10.A0t(455204194);
                c2mqA0U.A0j = new AdsConversionsQPData(g63);
            }
            ProfessionalMetadata professionalMetadata = null;
            ht4A0J11 = C18N.A0J(c58462jc, C58462jc.class, -2023080325, 1112136690);
            if (ht4A0J11 != null && (ht43 = (HT4) ht4A0J11.A0K(-1575578437, C30944EeX.class, -1652329991)) != null) {
                C34174GAs c34174GAs = new C34174GAs();
                if (ht43.A0t(1246912830) != null) {
                    c34174GAs.A01 = ht43.A0t(1246912830);
                }
                graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
                strA00 = AbstractC93724aA.A00(114);
                if (ht43.A0v(graphQLStringDefUtilA00, strA00, -1649467243) != null) {
                    c34174GAs.A00(ECG.A10(ht43, strA00, -1649467243));
                }
                if (ht43.A0t(1363517698) != null) {
                    String strA0t22 = ht43.A0t(1363517698);
                    c34174GAs.A02 = strA0t22;
                    C2N6.A07(strA0t22, "triggerId");
                }
                c2mqA0U.A0b = new MessageSuggestedReply(c34174GAs);
            }
            c58462jcA0K3 = C18N.A0K(c58462jc, 1737163325, 772744581);
            if (c58462jcA0K3 != null) {
                String strA0v8 = c58462jcA0K3.A0v(GraphQLStringDefUtil.A00(), "GraphQLThreadConnectivityStatus", -375826566);
                if (strA0v8 != null) {
                    HashSet hashSetA0x3 = AnonymousClass001.A0x();
                    ImmutableList.m410of();
                    HashSet hashSetA0e = AbstractC93764aE.A0e("connectivityStatus", hashSetA0x3, hashSetA0x3);
                    String strA0t23 = c58462jcA0K3.A0t(1029136534);
                    if (strA0t23 == null) {
                        strA0t23 = "";
                    }
                    C2N6.A07(strA0t23, "firstSenderId");
                    String strA0v9 = c58462jcA0K3.A0v(GraphQLStringDefUtil.A00(), "GraphQLThreadConnectivityStatusSubtitleType", 1055247105);
                    if (strA0v9 == null) {
                        strA0v9 = "NONE";
                    }
                    C2N6.A07(strA0v9, "contextType");
                    HashSet hashSetA13 = AbstractC22362AkN.A13("contextType", hashSetA0e);
                    ImmutableList immutableListCopyOf4 = ImmutableList.copyOf((Collection) AbstractC29301Ir.A04(new H75(14), c58462jcA0K3.A1K(343564173, 1770423657)));
                    C2N6.A07(immutableListCopyOf4, "contextParams");
                    c2mqA0U.A0u = new ThreadConnectivityData(immutableListCopyOf4, strA0v8, strA0v9, strA0t23, hashSetA13);
                } else {
                    C18960nH.A0P("GQLThreadsConverter", "Unable to parse thread connectivity data with connectivity %s", strA0v8);
                }
            }
            ht4A0J12 = C18N.A0J(c58462jc, C58462jc.class, 1852574279, -1803104349);
            if (ht4A0J12 != null) {
                String strA0t24 = ht4A0J12.A0t(-1775718700);
                professionalMetadata = new ProfessionalMetadata();
                professionalMetadata.A00 = strA0t24;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            c2mqA0U.A0r = professionalMetadata;
            c2mqA0U.A00 = (float) c58462jc.getDoubleValue(1618266978);
            TriState triStateValueOf = TriState.valueOf(c58462jc.getBooleanValue(490811550));
            c2mqA0U.A0V = triStateValueOf;
            String strA003 = C18M.A00(1439);
            C2N6.A07(triStateValueOf, strA003);
            C2MQ.A00(c2mqA0U, strA003);
            c2mqA0U.A2c = c58462jc.getBooleanValue(-1179752955);
            c2mqA0U.A2X = c58462jc.getBooleanValue(-524107635);
            c2mqA0U.A0M = c58462jc.getTimeValue(1741628791);
            immutableListA1K2 = c58462jc.A1K(438098471, 1347902852);
            if (C0DB.A01(immutableListA1K2)) {
                HT4 ht45 = (HT4) C18N.A0p(immutableListA1K2);
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                ImmutableList.m410of();
                long jA073 = ECF.A07(ht45, 1725551537);
                String strA0u = ht45.A0u(GraphQLStringDefUtil.A00(), "GraphQLMessengerThreadActivityBannerType");
                HashSet hashSetA0m = ECJ.A0m(strA0u, "type", hashSetA0x4, hashSetA0x4);
                String strA0t25 = ht45.A0t(-1266120674);
                C2N6.A07(strA0t25, "aggregatedTitle");
                ImmutableList immutableListA0c5 = ht45.A0c(3076010, C58462jc.class, -714492073);
                ImmutableList.Builder builder = ImmutableList.builder();
                if (!C0DB.A01(immutableListA0c5)) {
                    C4GG it10 = immutableListA0c5.iterator();
                    while (it10.hasNext()) {
                        HT4 ht4A0V8 = AbstractC93734aB.A0V(it10);
                        String strA0m13 = ht4A0V8.A0m();
                        ECF.A1W(strA0m13);
                        String strA0l6 = ht4A0V8.A0l();
                        ECF.A1X(strA0l6);
                        String strA0t26 = ht4A0V8.A0t(1852205027);
                        String strA0t27 = ht4A0V8.A0t(-737588058);
                        C2N6.A07(strA0t27, "iconUri");
                        String strA0j = ht4A0V8.A0j();
                        int intValue8 = ht4A0V8.getIntValue(1725551537);
                        builder.add((Object) new AnimatedThreadActivityBannerSingleViewModel(null, null, intValue8 != 0 ? C18N.A0l(intValue8) : null, null, strA0t26, strA0j, strA0t27, strA0m13, strA0l6, null, null));
                    }
                }
                ImmutableList immutableListBuild2 = builder.build();
                C2N6.A07(immutableListBuild2, "banners");
                animatedThreadActivityBannerDataModel = new AnimatedThreadActivityBannerDataModel(immutableListBuild2, strA0t25, null, strA0u, hashSetA0m, jA073);
            } else {
                animatedThreadActivityBannerDataModel = null;
            }
            c2mqA0U.A12 = animatedThreadActivityBannerDataModel;
            c2mqA0U.A25 = c58462jc.A0t(2120542109);
            c2mqA0U.A0U = (EnumC52332Tp) c58462jc.A0h(EnumC52332Tp.A0E, -369360379);
            c2mqA0U.A0B = Long.parseLong((String) Optional.fromNullable(c58462jc.A0t(-1953803627)).mo10or(ConstantsKt.CAMERA_ID_FRONT));
            c2mqA0U.A2P = c58462jc.getBooleanValue(753167562);
            c2mqA0U.A2J = c58462jc.getBooleanValue(1079560346);
            treeJNIA0K = c58462jc.A0K(2123751446, C30931EeK.class, 882802827);
            if (treeJNIA0K == null) {
                z = treeJNIA0K.getBooleanValue(-1628918802);
            }
            c2mqA0U.A2T = z;
            c2mqA0U.A0H = c58462jc.getTimeValue(686472177);
            ht4A0J13 = C18N.A0J(c58462jc, C58462jc.class, 1102097777, -148004231);
            if (ht4A0J13 != null) {
                newFriendBumpThreadData = null;
            } else {
                TreeJNI treeJNIA0K2 = ht4A0J13.A0K(1742962894, C30945EeY.class, -4847399);
                long jA074 = ECF.A07(treeJNIA0K2, -2040455290);
                boolean booleanValue11 = treeJNIA0K2.getBooleanValue(140805376);
                newFriendBumpThreadData = new NewFriendBumpThreadData();
                newFriendBumpThreadData.A00 = jA074;
                newFriendBumpThreadData.A01 = booleanValue11;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            c2mqA0U.A0n = newFriendBumpThreadData;
            ht4 = (HT4) c58462jc.A0K(-1377073863, C30950Eed.class, 175694866);
            if (ht4 != null && (immutableListA0c = ht4.A0c(-748883501, C30949Eec.class, -709337704)) != null && immutableListA0c.size() == 1 && (ht4A0J26 = C18N.A0J(AbstractC165607oQ.A0G(immutableListA0c, 0), C30948Eeb.class, 954925063, -880382856)) != null) {
                c2mqA0U.A1w = ECG.A0z(ht4A0J26);
                c2mqA0U.A1x = ECG.A0y(ht4A0J26);
            }
            c58462jcA0K4 = C18N.A0K(c58462jc, -1346084919, 970688082);
            if (c58462jcA0K4 != null && (immutableListA1J = c58462jcA0K4.A1J(987437823)) != null && immutableListA1J.size() == 1) {
                c2mqA0U.A08 = ((TreeJNI) immutableListA1J.get(0)).getTimeValue(2003148228);
            }
            if (enumC28011ByA00 == EnumC28011By.A0M) {
                c2mqA0U.A2O = C18N.A0K(c58462jc, -462094004, 1105096044) != null;
            }
            ht4A0J14 = C18N.A0J(c58462jc, C58462jc.class, 238059890, 823233724);
            boolean zA1T = false;
            EnumC50912Mu enumC50912Mu = EnumC50912Mu.A02;
            JoinableInfo joinableInfo = new JoinableInfo(null, null, new GroupApprovalInfo(ImmutableList.m410of(), false, false), enumC50912Mu, null, false, false);
            MessengerJoinRequestApprovalSetting messengerJoinRequestApprovalSetting = MessengerJoinRequestApprovalSetting.A04;
            String strA0j2 = c58462jc.A0j();
            c31672EqZ = (C31672EqZ) c58462jc.A0L(696006808, C31672EqZ.class, 571461609);
            GroupThreadAssociatedObject groupThreadAssociatedObject = null;
            if (c31672EqZ != null) {
                String strA0m14 = c31672EqZ.A0m();
                try {
                    if (C18O.A0c(strA0m14) != null && c31672EqZ.getTypeName() != null) {
                        long j7 = Long.parseLong(strA0m14);
                        String typeName3 = c31672EqZ.getTypeName();
                        C24750yX.A0G(typeName3, 1);
                        GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup = null;
                        c58462jc.A0c(-699469962, C58462jc.class, -499956437);
                        String typeName4 = c31672EqZ.getTypeName();
                        if (typeName4 != null && typeName4.equals("Group")) {
                            if (c31672EqZ.getTypeName() == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (EnumC30397ELg.A03 != AbstractC30393ELc.A00(c31672EqZ.getTypeName())) {
                                throw C18N.A0k();
                            }
                            String strA0m15 = c31672EqZ.A0m();
                            if (strA0m15 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            long j8 = Long.parseLong(strA0m15);
                            EnumC30398ELh enumC30398ELh = EnumC30398ELh.A05;
                            EnumC30398ELh enumC30398ELh2 = enumC30398ELh;
                            String strA0l7 = c31672EqZ.A0l();
                            HT4 ht4A0O2 = ECF.A0O(c31672EqZ, C30766Ebd.class, -1696982696);
                            String strA10 = ht4A0O2 != null ? ECI.A10(ht4A0O2.A0n(), null) : null;
                            EnumC32486FMe enumC32486FMe = (EnumC32486FMe) c31672EqZ.A0h(EnumC32486FMe.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1941332754);
                            if (enumC32486FMe != null) {
                                String strName = enumC32486FMe.name();
                                Iterator it11 = EnumC30398ELh.A00.iterator();
                                while (true) {
                                    if (it11.hasNext()) {
                                        enumC30398ELh2 = (EnumC30398ELh) it11.next();
                                        if (C24750yX.areEqual(enumC30398ELh2.dbValue, strName)) {
                                        }
                                    } else {
                                        C18960nH.A0N(AbstractC93724aA.A00(715), AbstractC93724aA.A00(889), strName);
                                        enumC30398ELh2 = enumC30398ELh;
                                    }
                                }
                            }
                            boolean booleanValue12 = c31672EqZ.getBooleanValue(1855419682);
                            C30765Ebc c30765EbcA0x = c31672EqZ.A0x();
                            int iA014 = c30765EbcA0x != null ? AbstractC22354AkF.A01(c30765EbcA0x) : 0;
                            C30764Ebb c30764EbbA0w = c31672EqZ.A0w();
                            groupThreadAssociatedFbGroup = new GroupThreadAssociatedFbGroup(enumC30398ELh2, strA0l7, strA10, c30764EbbA0w != null ? AbstractC22354AkF.A01(c30764EbbA0w) : 0, iA014, j8, booleanValue12);
                        }
                        groupThreadAssociatedObject = new GroupThreadAssociatedObject(groupThreadAssociatedFbGroup, typeName3, j7);
                    }
                } catch (NumberFormatException unused6) {
                }
            }
            long timeValue = c58462jc.getTimeValue(-675002423);
            boolean booleanValue13 = c58462jc.getBooleanValue(772410025);
            boolean booleanValue14 = c58462jc.getBooleanValue(668030204);
            C2Mz c2Mz = c58462jc.getIntValue(430898271) != 0 ? C2Mz.A03 : C2Mz.A02;
            strA0t5 = c58462jc.A0t(1950232229);
            SyncedGroupData syncedGroupData = null;
            if (strA0t5 != null && (ht4A0J24 = C18N.A0J(c58462jc, C58462jc.class, -459196120, -1799769818)) != null && (ht4A0J25 = C18N.A0J(ht4A0J24, C58462jc.class, 1272441148, 1353401377)) != null) {
                strA0m4 = ht4A0J25.A0m();
                if (!Platform.stringIsNullOrEmpty(strA0m4)) {
                    long j9 = Long.parseLong(strA0m4);
                    boolean booleanValue15 = ht4A0J25.getBooleanValue(1855419682);
                    syncedGroupData = new SyncedGroupData(j9, strA0t5, booleanValue15 ? booleanValue15 : false);
                }
            }
            ht4A0J15 = C18N.A0J(c58462jc, C58462jc.class, -1937747562, -1515005018);
            if (ht4A0J15 != null || (c31672EqZ2 = (C31672EqZ) ht4A0J15.A0L(1272441148, C31672EqZ.class, 413084872)) == null) {
                workSyncGroupModelData = null;
            } else {
                String strA0n2 = null;
                String strA0n3 = null;
                PgQ pgQ = null;
                long j10 = Long.parseLong(c31672EqZ2.A0m());
                switch (c31672EqZ2.mTypeTag) {
                    case 413084872:
                        cls2 = C30766Ebd.class;
                        i3 = -1136660462;
                        ht4A0O = ECF.A0O(c31672EqZ2, cls2, i3);
                        if (ht4A0O != null) {
                            strA0n3 = ht4A0O.A0n();
                            break;
                        }
                        break;
                    case 571461609:
                        cls2 = C30766Ebd.class;
                        i3 = -1696982696;
                        ht4A0O = ECF.A0O(c31672EqZ2, cls2, i3);
                        if (ht4A0O != null) {
                        }
                        break;
                }
                HT4 ht4A0J49 = C18N.A0J(c31672EqZ2, C58462jc.class, 178851754, 75390130);
                if (ht4A0J49 != null && (ht4A0J23 = C18N.A0J(ht4A0J49, C58462jc.class, 106642994, 2128944219)) != null && (ht4A0Q2 = ECF.A0Q(ht4A0J23, C58462jc.class, -1990730188)) != null) {
                    strA0n2 = ht4A0Q2.A0n();
                }
                C30764Ebb c30764EbbA0w2 = c31672EqZ2.A0w();
                int iA015 = c30764EbbA0w2 != null ? AbstractC22354AkF.A01(c30764EbbA0w2) : 0;
                C30765Ebc c30765EbcA0x2 = c31672EqZ2.A0x();
                int iA016 = c30765EbcA0x2 != null ? AbstractC22354AkF.A01(c30765EbcA0x2) : 0;
                C58462jc c58462jcA0K12 = C18N.A0K(c31672EqZ2, -951336747, -397188459);
                if (c58462jcA0K12 != null) {
                    ImmutableList immutableListA1J3 = c58462jcA0K12.A1J(911027074);
                    if (!immutableListA1J3.isEmpty()) {
                        pgQ = (PgQ) AbstractC165607oQ.A0G(immutableListA1J3, 0).A0h(PgQ.A01, -1867132030);
                    }
                }
                workSyncGroupModelData = new WorkSyncGroupModelData();
                workSyncGroupModelData.A00 = iA015;
                workSyncGroupModelData.A04 = strA0n2;
                workSyncGroupModelData.A02 = j10;
                workSyncGroupModelData.A05 = strA0n3;
                workSyncGroupModelData.A03 = pgQ;
                workSyncGroupModelData.A01 = iA016;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            String strA0t28 = c58462jc.A0t(957447954);
            String str10 = Platform.stringIsNullOrEmpty(strA0t28) ? null : strA0t28;
            if (ht4A0J14 != null) {
                Uri uriA042 = null;
                Uri uriA043 = null;
                ImmutableList.m410of();
                String strA0t29 = c58462jc.A0t(-1383021199);
                if (!Platform.stringIsNullOrEmpty(strA0t29)) {
                    try {
                        uriA043 = C0C4.A04(strA0t29);
                    } catch (SecurityException | UnsupportedOperationException unused7) {
                    }
                }
                boolean z7 = false;
                boolean zA1P = AnonymousClass001.A1P(ht4A0J14.getIntValue(808387487), 1);
                ImmutableList immutableListM410of = ImmutableList.m410of();
                boolean zA1P2 = AnonymousClass001.A1P(c58462jc.getIntValue(430898271), C2Mz.A02.value);
                boolean z8 = c58462jc.A0L(696006808, C31672EqZ.class, 571461609) == null;
                C58462jc c58462jcA0K13 = C18N.A0K(c58462jc, 1811727639, 1503458585);
                if (c58462jcA0K13 != null) {
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    C4GG it12 = c58462jcA0K13.A1J(423048191).iterator();
                    while (it12.hasNext()) {
                        HT4 ht4A0V9 = AbstractC93734aB.A0V(it12);
                        if (ht4A0V9 != null && (ht4A0J21 = C18N.A0J(ht4A0V9, C58462jc.class, 693933948, 986974330)) != null && (ht4A0J22 = C18N.A0J(ht4A0V9, C58462jc.class, 1960030857, 1323173917)) != null) {
                            String strA0m16 = ht4A0J21.A0m();
                            if (!Platform.stringIsNullOrEmpty(strA0m16)) {
                                String strA0t30 = ht4A0V9.A0t(2131914598);
                                long j11 = AbstractC29281Ij.A0A(strA0t30) ? 0L : Long.parseLong(strA0t30);
                                try {
                                    i2 = Integer.parseInt(ht4A0V9.A0t(-1708833845));
                                } catch (NumberFormatException unused8) {
                                    i2 = -1;
                                }
                                EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
                                UserKey userKey2 = new UserKey(enumC27841Bf, strA0m16);
                                UserKey userKey3 = new UserKey(enumC27841Bf, ht4A0J22.A0m());
                                ThreadJoinRequest threadJoinRequest = new ThreadJoinRequest();
                                threadJoinRequest.A03 = userKey2;
                                threadJoinRequest.A01 = j11;
                                threadJoinRequest.A02 = userKey3;
                                threadJoinRequest.A00 = i2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder2.add((Object) threadJoinRequest);
                            }
                        }
                    }
                    immutableListM410of = builder2.build();
                    C24750yX.A0G(immutableListM410of, 0);
                }
                GroupApprovalInfo groupApprovalInfo = new GroupApprovalInfo(immutableListM410of, z8, zA1P2);
                if (c58462jc.getIntValue(-629292038) == 0) {
                    enumC50912Mu = EnumC50912Mu.A03;
                }
                String strA0t31 = ht4A0J14.A0t(977241356);
                HT4 ht4A0J50 = C18N.A0J(ht4A0J14, C58462jc.class, 380434302, -1580606305);
                if (ht4A0J50 != null) {
                    String strA0t32 = ht4A0J50.A0t(3321850);
                    if (!Platform.stringIsNullOrEmpty(strA0t32)) {
                        try {
                            uriA042 = C0C4.A04(strA0t32);
                        } catch (SecurityException | UnsupportedOperationException unused9) {
                        }
                    }
                    if (Integer.parseInt(ht4A0J50.A0t(3357091)) == 1) {
                        z7 = true;
                    }
                }
                joinableInfo = new JoinableInfo(uriA042, uriA043, groupApprovalInfo, enumC50912Mu, strA0t31, zA1P, z7);
                zA1T = AbstractC93754aD.A1T(ht4A0J14.getIntValue(975680451), 1);
            }
            c2mqA0U.A03(new GroupThreadData(messengerJoinRequestApprovalSetting, groupThreadAssociatedObject, c2Mz, joinableInfo, syncedGroupData, workSyncGroupModelData, strA0j2, str10, timeValue, zA1T, booleanValue13, booleanValue14));
            if (ThreadKey.A0q(threadKey) && !threadKey.A1W()) {
                if (immutableMap == 0) {
                    User user3 = (User) immutableMap.get(Long.toString(threadKey.A02));
                    this.A05.get();
                    if (user3 == null) {
                        threadKeyA00 = null;
                    } else {
                        long j12 = user3.A0R;
                        threadKeyA00 = j12 == 0 ? null : C868742j.A00(j12);
                    }
                } else if (c58462jcA0K10 != null) {
                    ImmutableList immutableListA1J4 = c58462jcA0K10.A1J(313241816);
                    if (immutableListA1J4.size() == 2 && user != null) {
                        EL3 el3A192 = ((C58462jc) immutableListA1J4.get(0)).A19();
                        if (el3A192 == null || user.A17.equals(el3A192.A0m()) || (strA0t9 = el3A192.A0t(-875324)) == null) {
                            EL3 el3A193 = ((C58462jc) immutableListA1J4.get(1)).A19();
                            if (el3A193 != null && !user.A17.equals(el3A193.A0m()) && (strA0t8 = el3A193.A0t(-875324)) != null) {
                                j = Long.parseLong(strA0t8);
                                if (j != 0) {
                                    this.A05.get();
                                    threadKeyA00 = C868742j.A00(j);
                                }
                            }
                        } else {
                            j = Long.parseLong(strA0t9);
                            if (j != 0) {
                                if (j != 0) {
                                }
                            }
                        }
                    }
                }
                c2mqA0U.A0f = threadKeyA00;
            }
            ht42 = (HT4) c58462jc.A0K(-1515369606, C30926EeF.class, 1417990055);
            if (ht42 != null || (ht4A0J20 = C18N.A0J(ht42, C30925EeE.class, 247623171, 206413916)) == null || AbstractC29281Ij.A0A(ht4A0J20.A0m())) {
                threadPageMessageAssignedAdmin = null;
            } else {
                String strA0m17 = ht4A0J20.A0m();
                String strA0l8 = ht4A0J20.A0l();
                String strA0n4 = ht4A0J20.A0P(C30924EeD.class, 1217903165) != null ? ECF.A0O(ht4A0J20, C30924EeD.class, 1217903165).A0n() : null;
                C2N6.A07(strA0m17, "assignedAdminId");
                threadPageMessageAssignedAdmin = new ThreadPageMessageAssignedAdmin();
                C2N6.A07(strA0m17, "assignedAdminId");
                threadPageMessageAssignedAdmin.A00 = strA0m17;
                threadPageMessageAssignedAdmin.A01 = strA0l8;
                threadPageMessageAssignedAdmin.A02 = strA0n4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            HT4 ht46 = (HT4) c58462jc.A0K(1275889070, C30959Eem.class, -116024535);
            ht4A0J16 = ht46 != null ? C18N.A0J(ht46, C30958Eel.class, 1106676646, -431895218) : null;
            HT4 ht47 = (HT4) c58462jc.A0K(-2068250408, C30947Eea.class, -213963715);
            ht4A0J17 = ht47 != null ? C18N.A0J(ht47, C30946EeZ.class, 1429193398, 1068386663) : null;
            ImmutableMap immutableMapCopyOf = null;
            String strA0m18 = null;
            ImmutableList immutableListA0e = null;
            HashSet hashSetA0x5 = AnonymousClass001.A0x();
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            if (ht4A0J16 != null) {
                if (ht4A0J16.A0L(1382962054, C30957Eek.class, -1972982223) != null) {
                    C4GG it13 = AbstractC22353AkE.A0p(C18N.A0J(ht4A0J16, C30957Eek.class, 1382962054, -1972982223), C30956Eej.class, -593206210).iterator();
                    while (it13.hasNext()) {
                        HT4 ht4A0V10 = AbstractC93734aB.A0V(it13);
                        if (!AbstractC29281Ij.A0A(ht4A0V10.A0m()) && !AbstractC29281Ij.A0A(ht4A0V10.A0l())) {
                            FMF fmf = null;
                            HashSet hashSetA0x6 = AnonymousClass001.A0x();
                            String strA0t33 = "";
                            String strA0m19 = ht4A0V10.A0m();
                            C2N6.A07(strA0m19, "customerTagId");
                            String strA0l9 = ht4A0V10.A0l();
                            C2N6.A07(strA0l9, "customerTagName");
                            boolean booleanValue16 = ht4A0V10.getBooleanValue(1989867837);
                            boolean booleanValue17 = ht4A0V10.getBooleanValue(680914910);
                            if (!AbstractC29281Ij.A0A(ht4A0V10.A0t(389876312))) {
                                strA0t33 = ht4A0V10.A0t(389876312);
                                C2N6.A07(strA0t33, "customerTagColor");
                            }
                            FMF fmf2 = FMF.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                            if (ht4A0V10.A0h(fmf2, -363404850) != null) {
                                fmf = (FMF) ht4A0V10.A0h(fmf2, -363404850);
                                hashSetA0x6 = ECJ.A0m(fmf, "dataSilo", hashSetA0x6, hashSetA0x6);
                            }
                            builderA0x2.add((Object) new ThreadPageMessageCustomerTag(fmf, strA0t33, strA0m19, strA0l9, hashSetA0x6, booleanValue16, false, booleanValue17));
                        }
                    }
                }
                if (ht4A0J16.A0L(-1781391361, C30955Eei.class, -60544908) != null) {
                    C4GG it14 = AbstractC22353AkE.A0p(C18N.A0J(ht4A0J16, C30955Eei.class, -1781391361, -60544908), C30954Eeh.class, -1857493115).iterator();
                    while (it14.hasNext()) {
                        HT4 ht4A0V11 = AbstractC93734aB.A0V(it14);
                        if (!AbstractC29281Ij.A0A(ht4A0V11.A0m()) && !AbstractC29281Ij.A0A(ht4A0V11.A0l())) {
                            FMF fmf3 = null;
                            HashSet hashSetA0x7 = AnonymousClass001.A0x();
                            String strA0t34 = "";
                            String strA0m20 = ht4A0V11.A0m();
                            C2N6.A07(strA0m20, "customerTagId");
                            String strA0l10 = ht4A0V11.A0l();
                            C2N6.A07(strA0l10, "customerTagName");
                            boolean booleanValue18 = ht4A0V11.getBooleanValue(-1960017006);
                            boolean booleanValue19 = ht4A0V11.getBooleanValue(1989867837);
                            boolean booleanValue20 = ht4A0V11.getBooleanValue(680914910);
                            if (!AbstractC29281Ij.A0A(ht4A0V11.A0t(389876312))) {
                                strA0t34 = ht4A0V11.A0t(389876312);
                                C2N6.A07(strA0t34, "customerTagColor");
                            }
                            FMF fmf4 = FMF.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                            if (ht4A0V11.A0h(fmf4, -363404850) != null) {
                                fmf3 = (FMF) ht4A0V11.A0h(fmf4, -363404850);
                                hashSetA0x7 = ECJ.A0m(fmf3, "dataSilo", hashSetA0x7, hashSetA0x7);
                            }
                            builderA0x2.add((Object) new ThreadPageMessageCustomerTag(fmf3, strA0t34, strA0m20, strA0l10, hashSetA0x7, booleanValue19, booleanValue18, booleanValue20));
                        }
                    }
                }
            }
            ImmutableList immutableListBuild3 = builderA0x2.build();
            HashSet hashSetA0m2 = ECJ.A0m(immutableListBuild3, "threadPageMessageCustomerTags", hashSetA0x5, hashSetA0x5);
            ThreadPageMessageAssignedAdmin threadPageMessageAssignedAdmin2 = threadPageMessageAssignedAdmin != null ? threadPageMessageAssignedAdmin : null;
            if (ht4A0J17 != null) {
                strA0m18 = ht4A0J17.A0m();
                immutableListA0e = ht4A0J17.A0e(EnumC32467FLj.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1544524578);
                C24750yX.A0C(immutableListA0e);
                hashSetA0m2 = AbstractC22362AkN.A13("threadBizInboxTags", hashSetA0m2);
            }
            ht4A0J18 = C18N.A0J(c58462jc, C58462jc.class, 1528054622, 707090160);
            if (ht4A0J18 != null) {
                ImmutableList immutableListA0a4 = ht4A0J18.A0a(-495646136, C58462jc.class);
                if (!immutableListA0a4.isEmpty()) {
                    immutableMapCopyOf = ImmutableMap.copyOf((Map) AbstractC33398Foy.A00(AbstractC165607oQ.A0G(immutableListA0a4, 0).A0Z(-1650402044)));
                    C2N6.A07(immutableMapCopyOf, "lastMessageClientTags");
                    hashSetA0m2 = AbstractC22362AkN.A13("lastMessageClientTags", hashSetA0m2);
                }
            }
            RelatedPageThreadData relatedPageThreadData = new RelatedPageThreadData();
            relatedPageThreadData.A03 = immutableMapCopyOf;
            relatedPageThreadData.A04 = strA0m18;
            relatedPageThreadData.A01 = immutableListA0e;
            relatedPageThreadData.A00 = threadPageMessageAssignedAdmin2;
            relatedPageThreadData.A02 = immutableListBuild3;
            relatedPageThreadData.A05 = Collections.unmodifiableSet(hashSetA0m2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2mqA0U.A0s = relatedPageThreadData;
            ht4A0J19 = C18N.A0J(c58462jc, C58462jc.class, 1692543576, -1116795899);
            if (ht4A0J19 != null) {
                String strA0t35 = ht4A0J19.A0t(-1861347092);
                if (strA0t35 != null) {
                    try {
                        c2mqA0U.A0J = Long.parseLong(strA0t35);
                    } catch (NumberFormatException e3) {
                        C18960nH.A0J("GQLThreadsConverter", "Cannot parse reported_timestamp_ms", e3);
                    }
                }
                String strA0t36 = ht4A0J19.A0t(-1613275632);
                if (strA0t36 != null) {
                    try {
                        c2mqA0U.A0K = Long.parseLong(strA0t36);
                    } catch (NumberFormatException e4) {
                        C18960nH.A0J("GQLThreadsConverter", "Cannot parse reviewed_timestamp_ms", e4);
                    }
                }
                String strA0v10 = ht4A0J19.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(713), 1941332754);
                if (strA0v10 != null) {
                    c2mqA0U.A0K(strA0v10);
                }
            }
            c2mqA0U.A0F(AbstractC33140Fkd.A00((C31076Egf) c58462jc.A0K(-1617913894, C31076Egf.class, 9800360)));
            strA0t6 = c58462jc.A0t(-917278645);
            if (strA0t6 != null) {
                c2mqA0U.A1V = C18O.A0c(strA0t6);
            }
            ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0U);
            strA0t7 = c58462jc.A0t(-378907261);
            C28051Cd c28051Cd = C34364GJz.A02;
            if (C24750yX.areEqual(strA0t7, "admin_model_v2_migration")) {
                C34364GJz c34364GJz = this.A0B;
                synchronized (c34364GJz) {
                    if (((C113355Tl) C273418w.A0D(c34364GJz.A01)).A07(threadSummaryA0q)) {
                        C28051Cd c28051CdA0K = C18O.A0K(C34364GJz.A02.A06("/migrated_tooltip"), Uri.encode(AbstractC22352AkD.A0b(threadSummaryA0q).toString()));
                        C0M4 c0m4 = c34364GJz.A00.A00;
                        if (!C18N.A0R(c0m4).BRj(c28051CdA0K)) {
                            C18P.A14(c0m4, c28051CdA0K, true);
                        }
                    }
                }
            }
            return threadSummaryA0q;
        }
        ImmutableList immutableListA1J5 = c58462jcA0K10.A1J(313241816);
        EL7 el72 = this.A0A;
        ImmutableMap immutableMapA042 = A04(c58462jc, mapA0w, hashSetA0x);
        ImmutableList immutableListA0Z2 = c58462jc.A0Z(1660330086);
        arrayListA0t = AnonymousClass001.A0t();
        C4GG it15 = immutableListA1J5.iterator();
        while (it15.hasNext()) {
            EL3 el3A194 = ECF.A0S(it15).A19();
            if (el3A194 != null) {
                String strA0m21 = el3A194.A0m();
                C1CR c1crA0F4 = ECH.A0F(el3A194);
                UserKey userKeyA0a2 = C18N.A0a(strA0m21);
                String strA0l11 = el3A194.A0l();
                if (strA0l11 == null) {
                    el72.A00.A00("GQUserConverter.getThreadParticipantsFromModel", strA0m21);
                }
                C79113lz c79113lzA0l5 = ECF.A0l();
                c79113lzA0l5.A0A = userKeyA0a2;
                c79113lzA0l5.A0E = strA0l11;
                c79113lzA0l5.A0D = null;
                c79113lzA0l5.A0F = null;
                c79113lzA0l5.A0H = null;
                c79113lzA0l5.A0M = el3A194.getBooleanValue(-1337442736);
                c79113lzA0l5.A08 = c1crA0F4;
                ParticipantInfo participantInfoA003 = c79113lzA0l5.A00();
                C2ME c2me3 = new C2ME();
                c2me3.A01(participantInfoA003);
                Number number2 = (Number) immutableMapBuild.get(strA0m21);
                if (number2 != null) {
                    c2me3.A01 = number2.longValue();
                }
                Pair pair2 = (Pair) immutableMapBuild2.get(strA0m21);
                if (pair2 != null) {
                    c2me3.A02 = AnonymousClass001.A07(pair2.first);
                    c2me3.A03 = AnonymousClass001.A07(pair2.second);
                }
                c2me3.A08 = EL7.A03(strA0m21, immutableMapA042);
                c2me3.A00 = EL7.A00(strA0m21, immutableMapA042);
                boolean zContains3 = hashSetA0x.contains(strA0m21);
                int iA017 = zContains3 ? AnonymousClass001.A01(mapA0w.get(strA0m21)) : C2MG.A04.dbValue;
                c2me3.A0F = zContains3;
                c2me3.A02(AbstractC33156Fkt.A00(iA017));
                c2me3.A0I = immutableListA0Z2.contains(strA0m21);
                ECG.A1I(c2me3, arrayListA0t);
            }
        }
        c2mqA0U.A0D(ImmutableList.copyOf((Collection) arrayListA0t));
        if (ThreadKey.A0q(threadKey) && threadKey != null && !threadKey.A1X() && arrayListA0t.size() < 2) {
            C70453Lb c70453Lb2 = this.A0D;
            String strA0m72 = c58462jc.A0m();
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append(AbstractC165597oP.A00(110));
            sbA0k2.append(threadKey);
            sbA0k2.append(", threadInfoId=");
            sbA0k2.append(strA0m72);
            C18N.A0I(c70453Lb2.A00).DBI("invalid_gql_participants", sbA0k2.toString());
        }
        c58462jcA0K = C18N.A0K(c58462jc, -1051858651, 862822392);
        if (c58462jcA0K == null) {
        }
        if (user != null) {
        }
        c2mqA0U.A0L = -1L;
        strA0l = c58462jc.A0l();
        if (strA0l != null) {
        }
        ht4A0J2 = C18N.A0J(c58462jc, C58462jc.class, 1528054622, 707090160);
        if (ht4A0J2 != null) {
        }
        c2mqA0U.A0N = Long.parseLong(c58462jc.A0t(568848365));
        c2mqA0U.A05 = ECF.A07(c58462jc, 990743644);
        c2mqA0U.A0O = ECF.A07(c58462jc, 1949198463);
        c2mqA0U.A03 = c58462jc.getIntValue(-1352459363);
        c2mqA0U.A29 = c58462jc.getBooleanValue(-186618228);
        c2mqA0U.A01((C2MO) c58462jc.A0h(C2MO.A0B, -2037297419));
        ht4A0Q = ECF.A0Q(c58462jc, C58462jc.class, 296328391);
        if (ht4A0Q != null) {
        }
        c2mqA0U.A2W = c58462jc.getBooleanValue(-87093038);
        c2mqA0U.A2N = c58462jc.getBooleanValue(373685240);
        c2mqA0U.A2Z = c58462jc.getBooleanValue(-1372882010);
        c2mqA0U.A2a = c58462jc.getBooleanValue(1012519791);
        enumC28011ByA00 = EnumC28011By.A00(A05(c58462jc));
        c2mqA0U.A0c = enumC28011ByA00;
        strA0t4 = c58462jc.A0t(-707140257);
        if (strA0t4 != null) {
        }
        enumC682038z = (EnumC682038z) c58462jc.A0h(EnumC682038z.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -404232252);
        if (enumC682038z == null) {
        }
        A07(enumC682038z, c2mqA0U);
        fm1 = (FM1) c58462jc.A0h(FM1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1864291635);
        if (fm1 != null) {
        }
        A08((FMT) c58462jc.A0h(FMT.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 159157584), c2mqA0U);
        c2mqA0U.A05(C2MM.A00(ECF.A07(c58462jc, 1613397432)));
        if (threadKey.A1L()) {
            c2mqA0U.A1S = Integer.valueOf(intValue5);
            C2MQ.A00(c2mqA0U, C18M.A00(1908));
        }
        ht4A0J3 = C18N.A0J(c58462jc, C58462jc.class, 682644265, 632209196);
        if (ht4A0J3 != null) {
        }
        c2mqA0U.A0a = gamesPushNotificationSettings;
        c58462jcA0K2 = C18N.A0K(c58462jc, -1829477990, -1595579384);
        if (c58462jcA0K2 != null) {
        }
        c2mqA0U.A07(threadCustomization);
        c2mqA0U.A0C(AbstractC34239GEh.A00((B83) c58462jc.A0L(-267602092, B83.class, 314570322)));
        immutableListA1K = c58462jc.A1K(327527331, 1287268788);
        if (immutableListA1K != null) {
            immutableMapBuild3 = RegularImmutableMap.A03;
        }
        C24750yX.A0C(immutableMapBuild3);
        c2mqA0U.A1J = immutableMapBuild3;
        c2mqA0U.A0F = ECF.A07(c58462jc, -401892232);
        ht4A0J4 = C18N.A0J(c58462jc, C58462jc.class, 798156548, 35423833);
        ht4A0J5 = C18N.A0J(c58462jc, C58462jc.class, -958702227, -575582806);
        ht4A0J6 = C18N.A0J(c58462jc, C58462jc.class, -1659872971, -663458919);
        if (ht4A0J4 == null) {
            String str52 = null;
            String str62 = null;
            HashMap mapA0w22 = AnonymousClass001.A0w();
            HashMap mapA0w32 = AnonymousClass001.A0w();
            iA01 = 0;
            if (ht4A0J4 == null) {
            }
            if (ht4A0J5 == null) {
            }
            if (ht4A0J6 == null) {
            }
            if (iA012 + iA013 + iA01 != 0) {
            }
        }
        ht4A0J7 = C18N.A0J(c58462jc, C58462jc.class, -1339496307, -440209431);
        if (ht4A0J7 != null) {
        }
        ht4A0J8 = C18N.A0J(c58462jc, C58462jc.class, 1934729419, -415160809);
        if (ht4A0J8 != null) {
        }
        ht4A0J9 = C18N.A0J(c58462jc, C58462jc.class, 200349398, 1620487843);
        if (ht4A0J9 != null) {
            GD8 gd82 = new GD8();
            gd82.A03 = ht44.A0t(92655287);
            gd82.A01(ht44.A0t(1330573458));
            gd82.A09 = ht44.A0t(-1359893700);
            gd82.A08 = ht44.A0t(1642883252);
            gd82.A0B = ht44.getBooleanValue(-609437137);
            gd82.A0D = ht44.getBooleanValue(-83009086);
            gd82.A0E = ht44.getBooleanValue(-82842882);
            gd82.A0C = ht44.getBooleanValue(1861327086);
            strA0v = ht44.A0v(GraphQLStringDefUtil.A00(), "GraphQLAdContextWarningStatus", -908977193);
            if (strA0v == null) {
            }
        }
        ht4A0J10 = C18N.A0J(c58462jc, C58462jc.class, 698237805, -1002623775);
        if (ht4A0J10 != null) {
        }
        ProfessionalMetadata professionalMetadata2 = null;
        ht4A0J11 = C18N.A0J(c58462jc, C58462jc.class, -2023080325, 1112136690);
        if (ht4A0J11 != null) {
            C34174GAs c34174GAs2 = new C34174GAs();
            if (ht43.A0t(1246912830) != null) {
            }
            graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
            strA00 = AbstractC93724aA.A00(114);
            if (ht43.A0v(graphQLStringDefUtilA00, strA00, -1649467243) != null) {
            }
            if (ht43.A0t(1363517698) != null) {
            }
            c2mqA0U.A0b = new MessageSuggestedReply(c34174GAs2);
        }
        c58462jcA0K3 = C18N.A0K(c58462jc, 1737163325, 772744581);
        if (c58462jcA0K3 != null) {
        }
        ht4A0J12 = C18N.A0J(c58462jc, C58462jc.class, 1852574279, -1803104349);
        if (ht4A0J12 != null) {
        }
        c2mqA0U.A0r = professionalMetadata2;
        c2mqA0U.A00 = (float) c58462jc.getDoubleValue(1618266978);
        TriState triStateValueOf2 = TriState.valueOf(c58462jc.getBooleanValue(490811550));
        c2mqA0U.A0V = triStateValueOf2;
        String strA0032 = C18M.A00(1439);
        C2N6.A07(triStateValueOf2, strA0032);
        C2MQ.A00(c2mqA0U, strA0032);
        c2mqA0U.A2c = c58462jc.getBooleanValue(-1179752955);
        c2mqA0U.A2X = c58462jc.getBooleanValue(-524107635);
        c2mqA0U.A0M = c58462jc.getTimeValue(1741628791);
        immutableListA1K2 = c58462jc.A1K(438098471, 1347902852);
        if (C0DB.A01(immutableListA1K2)) {
        }
        c2mqA0U.A12 = animatedThreadActivityBannerDataModel;
        c2mqA0U.A25 = c58462jc.A0t(2120542109);
        c2mqA0U.A0U = (EnumC52332Tp) c58462jc.A0h(EnumC52332Tp.A0E, -369360379);
        c2mqA0U.A0B = Long.parseLong((String) Optional.fromNullable(c58462jc.A0t(-1953803627)).mo10or(ConstantsKt.CAMERA_ID_FRONT));
        c2mqA0U.A2P = c58462jc.getBooleanValue(753167562);
        c2mqA0U.A2J = c58462jc.getBooleanValue(1079560346);
        treeJNIA0K = c58462jc.A0K(2123751446, C30931EeK.class, 882802827);
        if (treeJNIA0K == null) {
        }
        c2mqA0U.A2T = z;
        c2mqA0U.A0H = c58462jc.getTimeValue(686472177);
        ht4A0J13 = C18N.A0J(c58462jc, C58462jc.class, 1102097777, -148004231);
        if (ht4A0J13 != null) {
        }
        c2mqA0U.A0n = newFriendBumpThreadData;
        ht4 = (HT4) c58462jc.A0K(-1377073863, C30950Eed.class, 175694866);
        if (ht4 != null) {
            c2mqA0U.A1w = ECG.A0z(ht4A0J26);
            c2mqA0U.A1x = ECG.A0y(ht4A0J26);
        }
        c58462jcA0K4 = C18N.A0K(c58462jc, -1346084919, 970688082);
        if (c58462jcA0K4 != null) {
            c2mqA0U.A08 = ((TreeJNI) immutableListA1J.get(0)).getTimeValue(2003148228);
        }
        if (enumC28011ByA00 == EnumC28011By.A0M) {
        }
        ht4A0J14 = C18N.A0J(c58462jc, C58462jc.class, 238059890, 823233724);
        boolean zA1T2 = false;
        EnumC50912Mu enumC50912Mu2 = EnumC50912Mu.A02;
        JoinableInfo joinableInfo2 = new JoinableInfo(null, null, new GroupApprovalInfo(ImmutableList.m410of(), false, false), enumC50912Mu2, null, false, false);
        MessengerJoinRequestApprovalSetting messengerJoinRequestApprovalSetting2 = MessengerJoinRequestApprovalSetting.A04;
        String strA0j22 = c58462jc.A0j();
        c31672EqZ = (C31672EqZ) c58462jc.A0L(696006808, C31672EqZ.class, 571461609);
        GroupThreadAssociatedObject groupThreadAssociatedObject2 = null;
        if (c31672EqZ != null) {
        }
        long timeValue2 = c58462jc.getTimeValue(-675002423);
        boolean booleanValue132 = c58462jc.getBooleanValue(772410025);
        boolean booleanValue142 = c58462jc.getBooleanValue(668030204);
        if (c58462jc.getIntValue(430898271) != 0) {
        }
        strA0t5 = c58462jc.A0t(1950232229);
        SyncedGroupData syncedGroupData2 = null;
        if (strA0t5 != null) {
            strA0m4 = ht4A0J25.A0m();
            if (!Platform.stringIsNullOrEmpty(strA0m4)) {
            }
        }
        ht4A0J15 = C18N.A0J(c58462jc, C58462jc.class, -1937747562, -1515005018);
        if (ht4A0J15 != null) {
            workSyncGroupModelData = null;
        }
        String strA0t282 = c58462jc.A0t(957447954);
        if (Platform.stringIsNullOrEmpty(strA0t282)) {
        }
        if (ht4A0J14 != null) {
        }
        c2mqA0U.A03(new GroupThreadData(messengerJoinRequestApprovalSetting2, groupThreadAssociatedObject2, c2Mz, joinableInfo2, syncedGroupData2, workSyncGroupModelData, strA0j22, str10, timeValue2, zA1T2, booleanValue132, booleanValue142));
        if (ThreadKey.A0q(threadKey)) {
            if (immutableMap == 0) {
            }
            c2mqA0U.A0f = threadKeyA00;
        }
        ht42 = (HT4) c58462jc.A0K(-1515369606, C30926EeF.class, 1417990055);
        if (ht42 != null) {
            threadPageMessageAssignedAdmin = null;
        }
        HT4 ht462 = (HT4) c58462jc.A0K(1275889070, C30959Eem.class, -116024535);
        if (ht462 != null) {
        }
        HT4 ht472 = (HT4) c58462jc.A0K(-2068250408, C30947Eea.class, -213963715);
        if (ht472 != null) {
        }
        ImmutableMap immutableMapCopyOf2 = null;
        String strA0m182 = null;
        ImmutableList immutableListA0e2 = null;
        HashSet hashSetA0x52 = AnonymousClass001.A0x();
        ImmutableList.Builder builderA0x22 = AbstractC93734aB.A0x();
        if (ht4A0J16 != null) {
        }
        ImmutableList immutableListBuild32 = builderA0x22.build();
        HashSet hashSetA0m22 = ECJ.A0m(immutableListBuild32, "threadPageMessageCustomerTags", hashSetA0x52, hashSetA0x52);
        if (threadPageMessageAssignedAdmin != null) {
        }
        if (ht4A0J17 != null) {
        }
        ht4A0J18 = C18N.A0J(c58462jc, C58462jc.class, 1528054622, 707090160);
        if (ht4A0J18 != null) {
        }
        RelatedPageThreadData relatedPageThreadData2 = new RelatedPageThreadData();
        relatedPageThreadData2.A03 = immutableMapCopyOf2;
        relatedPageThreadData2.A04 = strA0m182;
        relatedPageThreadData2.A01 = immutableListA0e2;
        relatedPageThreadData2.A00 = threadPageMessageAssignedAdmin2;
        relatedPageThreadData2.A02 = immutableListBuild32;
        relatedPageThreadData2.A05 = Collections.unmodifiableSet(hashSetA0m22);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2mqA0U.A0s = relatedPageThreadData2;
        ht4A0J19 = C18N.A0J(c58462jc, C58462jc.class, 1692543576, -1116795899);
        if (ht4A0J19 != null) {
        }
        c2mqA0U.A0F(AbstractC33140Fkd.A00((C31076Egf) c58462jc.A0K(-1617913894, C31076Egf.class, 9800360)));
        strA0t6 = c58462jc.A0t(-917278645);
        if (strA0t6 != null) {
        }
        ThreadSummary threadSummaryA0q2 = ECF.A0q(c2mqA0U);
        strA0t7 = c58462jc.A0t(-378907261);
        C28051Cd c28051Cd2 = C34364GJz.A02;
        if (C24750yX.areEqual(strA0t7, "admin_model_v2_migration")) {
        }
        return threadSummaryA0q2;
    }

    public ThreadsCollection A0B(FbUserSession fbUserSession, User user, ImmutableList immutableList, ImmutableMap immutableMap, boolean z) {
        ThreadsCollection threadsCollection = ThreadsCollection.A03;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C58462jc c58462jc = (C58462jc) it.next();
            ThreadKey threadKeyA09 = A09(c58462jc, user);
            if (threadKeyA09 != null) {
                SXN sxn = SXN.A01;
                if (c58462jc.A0h(sxn, -1268966290) == sxn) {
                    C18N.A0I(this.A0D.A00).DBI("threads_fetch_no_folder", AnonymousClass001.A0Z(AbstractC165617oR.A0j(threadKeyA09), "Unexpected no-folder thread. Id: ", AnonymousClass001.A0k()));
                } else {
                    builder.add((Object) A0A(fbUserSession, c58462jc, threadKeyA09, user, immutableMap));
                }
            }
        }
        ThreadsCollection threadsCollection2 = new ThreadsCollection(builder.build(), z);
        C4GG it2 = threadsCollection2.A01.iterator();
        while (it2.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(it2);
            C4GG it3 = threadSummaryA0M.A1B.iterator();
            while (it3.hasNext()) {
                ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it3);
                C2NN.A00(threadParticipantA0j);
                if (C2NN.A00(threadParticipantA0j).A04() == null) {
                    C18N.A0I(this.A03).DBI("GQLThreadsConverter.checkEmptyUserKeyInParticipantsAndReport", AbstractC10760Rg.A0Z("User key is empty!!!, thread key: ", threadSummaryA0M.A0i.A0z()));
                }
            }
        }
        return threadsCollection2;
    }

    public FetchThreadResult A0C(FbUserSession fbUserSession, C58462jc c58462jc, ThreadKey threadKey, User user) {
        ThreadMetadata threadMetadataA03 = A03(c58462jc, threadKey);
        ThreadSummary threadSummaryA0A = A0A(fbUserSession, c58462jc, threadKey, user, null);
        MessagesCollection messagesCollectionA08 = this.A0C.A08(C18N.A0K(c58462jc, -462094004, 1105096044), threadKey, user);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) c58462jc);
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator<E> it = immutableListM411of.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            C58462jc c58462jcA0K = C18N.A0K(ht4A0V, -1224321666, -418734808);
            if (c58462jcA0K != null) {
                ImmutableList immutableListA1J = c58462jcA0K.A1J(313241816);
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator<E> it2 = immutableListA1J.iterator();
                while (it2.hasNext()) {
                    EL3 el3A19 = ECF.A0S(it2).A19();
                    if (el3A19 != null) {
                        builder.add((Object) EL7.A02(el3A19));
                    }
                }
                C4GG it3 = builder.build().iterator();
                while (it3.hasNext()) {
                    User userA0Z = C18N.A0Z(it3);
                    mapA0w.put(userA0Z.A17, userA0Z);
                }
            }
            C58462jc c58462jcA0K2 = C18N.A0K(ht4A0V, -1051858651, 862822392);
            if (c58462jcA0K2 != null) {
                ImmutableList immutableListA1J2 = c58462jcA0K2.A1J(526210280);
                ImmutableList.Builder builder2 = ImmutableList.builder();
                Iterator<E> it4 = immutableListA1J2.iterator();
                while (it4.hasNext()) {
                    C31686Eqn c31686Eqn = (C31686Eqn) AbstractC93734aB.A0V(it4).A0L(266399994, C31686Eqn.class, -1711920912);
                    if (c31686Eqn != null) {
                        C1CP c1cpA0g = AbstractC22352AkD.A0g();
                        c1cpA0g.A04(c31686Eqn.A0m());
                        c1cpA0g.A00(ECH.A0F(c31686Eqn));
                        c1cpA0g.A0v = c31686Eqn.A0l();
                        c1cpA0g.A0h = ELA.A00(C18N.A0K(c31686Eqn, -1058332932, 1679342960), C18N.A0K(c31686Eqn, 1372341280, 1679342960), C18N.A0K(c31686Eqn, -1065138896, 1679342960));
                        c1cpA0g.A2C = true;
                        c1cpA0g.A0H = System.currentTimeMillis();
                        ECH.A1U(c1cpA0g, builder2);
                    }
                }
                C4GG it5 = builder2.build().iterator();
                while (it5.hasNext()) {
                    User userA0Z2 = C18N.A0Z(it5);
                    mapA0w.put(userA0Z2.A17, userA0Z2);
                }
            }
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(mapA0w.values());
        FetchThreadResult fetchThreadResult = FetchThreadResult.A0C;
        C113095Sc c113095Sc = new C113095Sc();
        c113095Sc.A01 = DataFetchDisposition.A0H;
        c113095Sc.A04 = threadSummaryA0A;
        c113095Sc.A03 = threadMetadataA03;
        c113095Sc.A02 = messagesCollectionA08;
        c113095Sc.A06 = immutableListCopyOf;
        c113095Sc.A00 = System.currentTimeMillis();
        return c113095Sc.A00();
    }

    public ImmutableList A0D(User user, ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C58462jc c58462jcA0S = ECF.A0S(it);
            ThreadKey threadKeyA09 = A09(c58462jcA0S, user);
            if (threadKeyA09 != null) {
                C58462jc c58462jcA0K = C18N.A0K(c58462jcA0S, -462094004, 1105096044);
                C5T1 c5t1 = new C5T1();
                c5t1.A00 = threadKeyA09;
                c5t1.A01(ImmutableList.m410of());
                c5t1.A03 = false;
                c5t1.A02 = true;
                MessagesCollection messagesCollectionA00 = c5t1.A00();
                if (c58462jcA0K != null) {
                    try {
                        messagesCollectionA00 = this.A0C.A08(c58462jcA0K, threadKeyA09, user);
                    } catch (Exception e) {
                        C18960nH.A0S("GQLThreadsConverter", e, "exception processing messages for thread");
                    }
                }
                builder.add((Object) messagesCollectionA00);
            }
        }
        return builder.build();
    }

    public ImmutableList A0E(User user, ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C58462jc c58462jcA0S = ECF.A0S(it);
            ThreadKey threadKeyA09 = A09(c58462jcA0S, user);
            if (threadKeyA09 != null) {
                SXN sxn = SXN.A01;
                if (c58462jcA0S.A0h(sxn, -1268966290) == sxn) {
                    C18N.A0I(this.A0D.A00).DBI("threads_fetch_no_folder", AnonymousClass001.A0Z(AbstractC165617oR.A0j(threadKeyA09), "Unexpected no-folder thread. Id: ", AnonymousClass001.A0k()));
                } else {
                    builder.add((Object) A03(c58462jcA0S, threadKeyA09));
                }
            }
        }
        return builder.build();
    }
}
