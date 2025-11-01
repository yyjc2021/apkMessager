package p000X;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Parcelable;
import com.crossapp.graphql.facebook.enums.stringdefs.GraphQLThreadConnectivityStatusSubtitleParamIdentifierSet;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ReactionMetaData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadConnectivityContextParam;
import com.facebook.messaging.model.threads.ThreadConnectivityData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadsParams;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.messaging.sync.delta.PrefetchedSyncData;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerButtonModel;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerDataModel;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerSingleViewModel;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Joiner;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gzq */
/* loaded from: classes7.dex */
public abstract class AbstractC35722Gzq implements InterfaceC36357HPi {
    public static C29931Lm A0H(AnonymousClass473 anonymousClass473) {
        return new C29931Lm(anonymousClass473, 49382);
    }

    public static C29931Lm A0I(AnonymousClass473 anonymousClass473) {
        Integer num = C1C7.A00;
        return new C29931Lm(anonymousClass473, 100344);
    }

    public static ThreadSummary A0J(C0M4 c0m4, ThreadSummary threadSummary) {
        return ((C101054ni) c0m4.get()).A0D(threadSummary.A0i);
    }

    public static ThreadSummary A0K(C100654n3 c100654n3, ThreadSummary threadSummary, ThreadSummary threadSummary2, long j) {
        c100654n3.A0L(threadSummary, threadSummary2, j);
        return ((C101054ni) c100654n3.A03.get()).A0D(threadSummary.A0i);
    }

    public static C35504GtT A0L(C32393FEv c32393FEv) {
        return new C35504GtT((H21) C32393FEv.A00(c32393FEv, 24));
    }

    public static H5C A0M(Object obj) {
        return ((H5J) C32394FEw.A00((C32394FEw) obj, 51)).deltaNewMessage;
    }

    public static H5C A0N(Object obj) {
        return F6S.A00(((H18) C32393FEv.A00((C32393FEv) obj, 95)).message);
    }

    public static H5C A0O(Object obj) {
        return ((H4F) C32393FEv.A00((C32393FEv) obj, 55)).message;
    }

    public static H3Q A0P(Object obj) {
        return (H3Q) C32394FEw.A00((C32394FEw) obj, 22);
    }

    public static C34444GSs A0Q() {
        return (C34444GSs) C272118f.A01(100826);
    }

    public static SingletonImmutableSet A0R(C0M4 c0m4, H5C h5c) {
        return ((C34682Gda) c0m4.get()).A05(h5c);
    }

    public static SingletonImmutableSet A0S(C0M4 c0m4, C35827H3r c35827H3r) {
        return new SingletonImmutableSet(((GQV) c0m4.get()).A01(c35827H3r));
    }

    public static SingletonImmutableSet A0T(Number number) {
        return new SingletonImmutableSet(C868742j.A00(number.longValue()));
    }

    public static void A0U(C0M4 c0m4, ThreadKey threadKey, H08 h08) {
        ((C1OF) c0m4.get()).A0I(threadKey, null, h08.setField_);
    }

    public static void A0V(C0M4 c0m4, ThreadSummary threadSummary) {
        C34589Gc0.A00(threadSummary.A0i, (C34589Gc0) c0m4.get());
    }

    public static void A0W(C0M4 c0m4, Object obj, Collection collection) {
        ((C1OF) c0m4.get()).A0M(null, obj.getClass().toString(), new ArrayList(collection));
    }

    public static boolean A0X(C0M4 c0m4) {
        return ((MobileConfigUnsafeContext) C22937Au9.A01((C22937Au9) c0m4.get())).Ac4(36314786007229246L);
    }

    @Override // p000X.InterfaceC36357HPi
    /* renamed from: A0c */
    public void BQB(Bundle bundle, PrefetchedSyncData prefetchedSyncData, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!(this instanceof F6Y)) {
            if (this instanceof F5N) {
                F5N f5n = (F5N) this;
                H0Z h0zA00 = F5N.A00((C32394FEw) c34199GCc.A02);
                for (int i = 0; i < h0zA00.deltas.size(); i++) {
                    C32393FEv c32393FEv = (C32393FEv) h0zA00.deltas.get(i);
                    f5n.A00.A00(c32393FEv).BQB(bundle.getBundle(AbstractC10760Rg.A0V("client_only_delta_", i)), new C34199GCc(c34199GCc.A01, c32393FEv, c34199GCc.A00), prefetchedSyncData);
                }
                return;
            }
            return;
        }
        F6Y f6y = (F6Y) this;
        if (F6Y.A00(bundle) == null) {
            C35852H4q c35852H4q = (C35852H4q) C32393FEv.A00((C32393FEv) c34199GCc.A02, 10);
            GQd gQd = f6y.A01;
            String str = c35852H4q.messageId;
            if (str != null) {
                C101074nl c101074nl = gQd.A02;
                C101104no c101104noA05 = C101074nl.A05(c101074nl);
                try {
                    Message messageA02 = c101074nl.A0B.A02(str);
                    if (c101104noA05 != null) {
                        c101104noA05.close();
                    }
                    if (messageA02 != null) {
                        HashMultimap hashMultimap = new HashMultimap(messageA02.A00().A00);
                        UserKey userKeyA0a = C18N.A0a(String.valueOf(c35852H4q.userId));
                        F6Y.A03(userKeyA0a, hashMultimap);
                        FP4 fp4 = c35852H4q.action;
                        int iOrdinal = fp4.ordinal();
                        if (iOrdinal == 0) {
                            F6Y.A03(userKeyA0a, hashMultimap);
                            String str2 = c35852H4q.reaction;
                            Integer numA01 = F6Y.A01(c35852H4q.reactionStyle);
                            if (numA01 != null) {
                                Long l = c35852H4q.reactionTimestamp;
                                if (l != null) {
                                    String str3 = c35852H4q.reaction;
                                    String strA00 = AbstractC165597oP.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                                    if (str3 != null) {
                                        hashMultimap.Cjv(str2, new ReactionMetaData(userKeyA0a, numA01, l, str3));
                                    } else {
                                        C2N6.A07(str3, strA00);
                                    }
                                } else {
                                    C2N6.A07(l, "reactionTimestamp");
                                }
                            } else {
                                C2N6.A07(numA01, "reactionStyle");
                            }
                            throw C0RU.createAndThrow();
                        }
                        if (iOrdinal != 1) {
                            throw AnonymousClass001.A0T(AnonymousClass001.A0Z(fp4, "Got unexpected action while processing DeltaMessageReaction: ", AnonymousClass001.A0k()));
                        }
                        F6Y.A03(userKeyA0a, hashMultimap);
                        prefetchedSyncData.A01.get(f6y.A08.A01(c35852H4q.threadKey));
                        F6Y.A02(f6y, c35852H4q, hashMultimap);
                    }
                } catch (Throwable th) {
                    if (c101104noA05 == null) {
                        throw th;
                    }
                    try {
                        c101104noA05.close();
                        throw th;
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    }
                }
            }
        }
    }

    public long A0Y(C34199GCc c34199GCc) {
        if (this instanceof F5L) {
            return AbstractC93754aD.A09(((H59) C32394FEw.A00((C32394FEw) c34199GCc.A02, 19)).actionTimestampMs);
        }
        if (this instanceof F6L) {
            return AbstractC93754aD.A09(A0P(c34199GCc.A02).messageMetadata.timestamp);
        }
        if (this instanceof C32206F5l) {
            H5C h5cA0M = A0M(c34199GCc.A02);
            ((C32206F5l) this).A03.get();
            return AbstractC93754aD.A09(h5cA0M.messageMetadata.timestamp);
        }
        if (this instanceof F6J) {
            H5C h5c = (H5C) C32394FEw.A00((C32394FEw) c34199GCc.A02, 2);
            ((F6J) this).A07.get();
            return AbstractC93754aD.A09(h5c.messageMetadata.timestamp);
        }
        if (this instanceof C32204F5j) {
            H5C h5cA0O = A0O(c34199GCc.A02);
            ((C32204F5j) this).A03.get();
            return AbstractC93754aD.A09(h5cA0O.messageMetadata.timestamp);
        }
        if (this instanceof F6S) {
            H5C h5cA0N = A0N(c34199GCc.A02);
            ((F6S) this).A03.get();
            return AbstractC93754aD.A09(h5cA0N.messageMetadata.timestamp);
        }
        if (this instanceof F5J) {
            return AbstractC93754aD.A09(((C35810H3a) C32394FEw.A00((C32394FEw) c34199GCc.A02, 25)).deliveredWatermarkTimestampMs);
        }
        return -1L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:801:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:804:0x0a3b  */
    /* JADX WARN: Removed duplicated region for block: B:806:0x0a3e  */
    /* JADX WARN: Removed duplicated region for block: B:810:0x0a52  */
    /* JADX WARN: Removed duplicated region for block: B:950:0x0bdf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:953:0x0bd6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle A0Z(PrefetchedSyncData prefetchedSyncData, C34199GCc c34199GCc) throws Throwable {
        NewMessageResult newMessageResultA0O;
        Integer num;
        int iIntValue;
        Bundle bundleA0G;
        ImmutableList immutableListBuild;
        Message messageAz9;
        boolean z;
        String traceIdForAliasId;
        int i;
        Message messageA08;
        String str;
        ImageData imageData;
        ThreadSummary threadSummaryA0K;
        Bundle bundle;
        ImmutableList immutableListM410of;
        String strValueOf;
        String strA00;
        String str2;
        HashSet hashSetA0e;
        Parcelable parcelable;
        Bundle bundle2;
        if (this instanceof F6Z) {
            F6Z f6z = (F6Z) this;
            ImmutableSet immutableSetA0a = f6z.A0a(c34199GCc.A02);
            Preconditions.checkNotNull(immutableSetA0a);
            Preconditions.checkArgument(AbstractC93754aD.A1R(immutableSetA0a.size()), "Classes extending SingleThreadDeltaHandler should not ensure more than one thread.");
            Object next = immutableSetA0a.iterator().next();
            if (!prefetchedSyncData.A00.contains(next)) {
                if (!prefetchedSyncData.A02.contains(next)) {
                    return f6z.A0g((ThreadSummary) prefetchedSyncData.A01.get(next), c34199GCc);
                }
                next.toString();
                f6z.A00.get();
                return C18N.A0G();
            }
            next.toString();
            f6z.A00.get();
            ThreadSummary threadSummary = (ThreadSummary) prefetchedSyncData.A01.get(next);
            Preconditions.checkNotNull(threadSummary);
            if (f6z instanceof F6R) {
                F6R f6r = (F6R) f6z;
                F6R.A00(f6r.A00, threadSummary, f6r, c34199GCc);
            } else if (f6z instanceof C32206F5l) {
                ECJ.A0N(((C32206F5l) f6z).A03).A06(threadSummary, A0M(c34199GCc.A02));
            } else if (f6z instanceof F6J) {
                ECJ.A0N(((F6J) f6z).A07).A06(threadSummary, (H5C) C32394FEw.A00((C32394FEw) c34199GCc.A02, 2));
            } else if (f6z instanceof C32204F5j) {
                ECJ.A0N(((C32204F5j) f6z).A03).A06(threadSummary, A0O(c34199GCc.A02));
            } else if (f6z instanceof F6S) {
                ECJ.A0N(((F6S) f6z).A03).A06(threadSummary, A0N(c34199GCc.A02));
            } else if (f6z instanceof F5Z) {
                C34589Gc0.A00(ThreadKey.A0N(A0L((C32393FEv) c34199GCc.A02).A00.messageMetadata.actorFbid.longValue(), Long.parseLong(((User) AbstractC93744aC.A0b(69404)).A17)), (C34589Gc0) ((F6O) ((F5Z) f6z).A01.get()).A04.get());
            }
            bundleA0G = C18N.A0G();
            if (threadSummary != null) {
                str = "threadSummary";
                bundle2 = bundleA0G;
                parcelable = threadSummary;
                bundle2.putParcelable(str, parcelable);
                return bundle2;
            }
            return bundleA0G;
        }
        if (this instanceof F50) {
            return C18N.A0G();
        }
        if (this instanceof F5F) {
            F5F f5f = (F5F) this;
            H3S h3s = (H3S) C32394FEw.A00((C32394FEw) c34199GCc.A02, 12);
            FetchThreadResult fetchThreadResultA0G = f5f.A01.A0G(f5f.A03.A01(h3s.threadKey), 0);
            ThreadSummary threadSummary2 = fetchThreadResultA0G.A05;
            if (threadSummary2 != null) {
                ThreadKey threadKey = threadSummary2.A0i;
                C28051Cd c28051Cd = C1DM.A08;
                C28051Cd c28051CdA07 = C5S3.A07(threadKey);
                C100654n3 c100654n3 = f5f.A02;
                NotificationSetting notificationSettingA00 = C2MM.A00(h3s.expireTime.longValue());
                long j = fetchThreadResultA0G.A01;
                C2MQ c2mqA0n = ECF.A0n(threadSummary2);
                c2mqA0n.A05(notificationSettingA00);
                c100654n3.A0L(ECF.A0q(c2mqA0n), null, j);
                C48c c48cEdit = f5f.A04.edit();
                c48cEdit.CkB(c28051CdA07, h3s.expireTime.longValue());
                c48cEdit.commit();
                ECF.A0e(f5f.A00).A0N(false);
            }
            return C18N.A0G();
        }
        if (this instanceof F5Y) {
            F5Y f5y = (F5Y) this;
            C32394FEw c32394FEw = (C32394FEw) c34199GCc.A02;
            if (!F5Y.A00(c32394FEw)) {
                f5y.A03.A0R(f5y.A04.A01(((C35814H3e) C32394FEw.A00(c32394FEw, 14)).threadKey));
            }
            return C18N.A0G();
        }
        if (this instanceof F5M) {
            F5M f5m = (F5M) this;
            return f5m.A0g(ECJ.A0O(f5m.A09).A02(((H3R) C32394FEw.A00((C32394FEw) c34199GCc.A02, 7)).threadKeys));
        }
        if (this instanceof F5W) {
            F5W f5w = (F5W) this;
            bundleA0G = C18N.A0G();
            C35796H2m c35796H2m = (C35796H2m) C32393FEv.A00((C32393FEv) c34199GCc.A02, 64);
            if (c35796H2m != null) {
                FetchThreadResult fetchThreadResultA0G2 = ECJ.A0G(f5w.A02).A0G(ECJ.A0O(f5w.A05).A01(c35796H2m.threadKey), 0);
                ThreadSummary threadSummary3 = fetchThreadResultA0G2.A05;
                if (threadSummary3 != null) {
                    ThreadConnectivityData threadConnectivityData = threadSummary3.A0u;
                    String strA01 = null;
                    if (threadConnectivityData == null) {
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        immutableListM410of = ImmutableList.m410of();
                        strValueOf = "";
                        strA00 = F5W.A00(c35796H2m);
                        str2 = "connectivityStatus";
                        if (strA00 != null) {
                            hashSetA0e = AbstractC93764aE.A0e("connectivityStatus", hashSetA0x, hashSetA0x);
                        }
                        C2N6.A07(strA00, str2);
                        throw C0RU.createAndThrow();
                    }
                    strA00 = threadConnectivityData.A01;
                    immutableListM410of = threadConnectivityData.A00;
                    strA01 = threadConnectivityData.A02;
                    strValueOf = threadConnectivityData.A03;
                    hashSetA0e = C18N.A0y(threadConnectivityData.A04);
                    if (c35796H2m.threadConnectivityStatus != null) {
                        strA00 = F5W.A00(c35796H2m);
                        str2 = "connectivityStatus";
                        if (strA00 != null) {
                            hashSetA0e = AbstractC22362AkN.A13("connectivityStatus", hashSetA0e);
                        }
                        C2N6.A07(strA00, str2);
                        throw C0RU.createAndThrow();
                    }
                    Long l = c35796H2m.firstSenderID;
                    if (l != null) {
                        strValueOf = String.valueOf(l);
                        C2N6.A07(strValueOf, "firstSenderId");
                    }
                    String str3 = c35796H2m.subtitleType;
                    if (str3 != null) {
                        strA01 = threadConnectivityData != null ? threadConnectivityData.A01() : "NONE";
                        String[] strArr = F5W.A06;
                        int i2 = 0;
                        while (true) {
                            String str4 = strArr[i2];
                            if (str4.equals(str3)) {
                                strA01 = str4;
                                break;
                            }
                            i2++;
                            if (i2 >= 3) {
                                break;
                            }
                        }
                        C2N6.A07(strA01, "contextType");
                        hashSetA0e = AbstractC22362AkN.A13("contextType", hashSetA0e);
                    }
                    if (c35796H2m.subtitleParams != null) {
                        immutableListM410of = threadConnectivityData != null ? threadConnectivityData.A00 : ImmutableList.m410of();
                        ImmutableList.Builder builder = ImmutableList.builder();
                        Map map = c35796H2m.subtitleParams;
                        if (map != null) {
                            Iterator itA12 = AnonymousClass001.A12(map);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                String strA0j = AnonymousClass001.A0j(entryA13);
                                String strA0i = AnonymousClass001.A0i(entryA13);
                                Iterator it = GraphQLThreadConnectivityStatusSubtitleParamIdentifierSet.A00.iterator();
                                String str5 = null;
                                while (it.hasNext()) {
                                    if (AnonymousClass001.A0h(it).equals(strA0j)) {
                                        str5 = strA0j;
                                    }
                                }
                                if (str5 == null || strA0i == null) {
                                    C18960nH.A0P("DeltaThreadConnectivityStatusUpdateHandler", "Unable to convert connectivity status subtitle param with identifier <%s> and value <%s>", strA0j, strA0i);
                                    break;
                                }
                                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                builder.add((Object) new ThreadConnectivityContextParam(str5, strA0i, AbstractC93764aE.A0e("type", hashSetA0x2, hashSetA0x2)));
                            }
                            immutableListM410of = builder.build();
                        }
                        C2N6.A07(immutableListM410of, "contextParams");
                    }
                    ThreadConnectivityData threadConnectivityData2 = new ThreadConnectivityData(immutableListM410of, strA00, strA01, strValueOf, hashSetA0e);
                    C100654n3 c100654n3A0H = ECJ.A0H(f5w.A03);
                    long j2 = fetchThreadResultA0G2.A01;
                    C2MQ c2mqA0n2 = ECF.A0n(threadSummary3);
                    c2mqA0n2.A0u = threadConnectivityData2;
                    bundle = bundleA0G;
                    threadSummaryA0K = A0K(c100654n3A0H, ECF.A0q(c2mqA0n2), threadSummary3, j2);
                    str = "extra_updated_thread_summary";
                    bundle2 = bundle;
                    parcelable = threadSummaryA0K;
                }
            }
            return bundleA0G;
        }
        if (!(this instanceof F5E)) {
            if (!(this instanceof F59) && !(this instanceof F56)) {
                if (this instanceof F5L) {
                    F5L f5l = (F5L) this;
                    H59 h59 = (H59) C32394FEw.A00((C32394FEw) c34199GCc.A02, 19);
                    ThreadKey threadKeyA01 = f5l.A06.A01(h59.threadKey);
                    return f5l.A0g(threadKeyA01, UserKey.A00(ThreadKey.A0q(threadKeyA01) ? Long.valueOf(threadKeyA01.A02) : h59.actorFbId), h59.actionTimestampMs.longValue(), h59.watermarkTimestampMs.longValue());
                }
                if (!(this instanceof F55) && !(this instanceof F54)) {
                    if (!(this instanceof F58)) {
                        if (!(this instanceof F4y) && !(this instanceof F5S)) {
                            if (this instanceof F5U) {
                                F5U f5u = (F5U) this;
                                return ((F5M) f5u.A01.get()).A0g(F5U.A00(f5u, c34199GCc));
                            }
                            if (this instanceof F5D) {
                                F5D f5d = (F5D) this;
                                H4U h4u = (H4U) C32393FEv.A00((C32393FEv) c34199GCc.A02, 28);
                                f5d.A03.get();
                                return ((F5L) f5d.A01.get()).A0g(C868742j.A00(h4u.threadFbid.longValue()), UserKey.A00(h4u.actorFbid), h4u.actionTimestamp.longValue(), h4u.watermarkTimestamp.longValue());
                            }
                            if (this instanceof F5H) {
                                F5H f5h = (F5H) this;
                                H4J h4j = (H4J) C32393FEv.A00((C32393FEv) c34199GCc.A02, 23);
                                Message messageA082 = f5h.A02.A08(h4j.messageId);
                                if (messageA082 == null) {
                                    return C18N.A0G();
                                }
                                UserKey userKeyA00 = UserKey.A00(h4j.actor.userFbId);
                                List<H29> list = h4j.actions;
                                ArrayList<? extends Parcelable> arrayListA0r = C18O.A0r(list);
                                for (H29 h29 : list) {
                                    arrayListA0r.add(new MontageMessageReaction(h29.reaction, h29.offset.intValue(), 1000 * h29.timestamp.longValue()));
                                }
                                C32840Fd7 c32840Fd7 = f5h.A03;
                                String str6 = messageA082.A1f;
                                c32840Fd7.A00(userKeyA00, str6, arrayListA0r);
                                Bundle bundleA0G2 = C18N.A0G();
                                bundleA0G2.putString("message_id", str6);
                                bundleA0G2.putParcelable("thread_key", messageA082.A0V);
                                bundleA0G2.putParcelable("user", userKeyA00);
                                bundleA0G2.putParcelableArrayList("reactions", arrayListA0r);
                                return bundleA0G2;
                            }
                            if (this instanceof F5C) {
                                F5C f5c = (F5C) this;
                                H1A h1a = (H1A) C32393FEv.A00((C32393FEv) c34199GCc.A02, 25);
                                F5K f5k = (F5K) f5c.A01.get();
                                f5c.A03.get();
                                return f5k.A0g(C868742j.A00(h1a.threadFbid.longValue()), AbstractC29301Ir.A03(ECG.A13(h1a.messageFbid)), c34199GCc.A00, true);
                            }
                            if (this instanceof F5B) {
                                F5B f5b = (F5B) this;
                                H2O h2o = (H2O) C32393FEv.A00((C32393FEv) c34199GCc.A02, 29);
                                F5V f5v = (F5V) f5b.A01.get();
                                long jLongValue = h2o.threadFbid.longValue();
                                f5b.A03.get();
                                return f5v.A0g(ImmutableList.m411of((Object) C868742j.A00(jLongValue)), c34199GCc.A00, h2o.watermarkTimestamp.longValue());
                            }
                            if (!(this instanceof F52) && !(this instanceof F51)) {
                                if (this instanceof F5K) {
                                    F5K f5k2 = (F5K) this;
                                    C32394FEw c32394FEw2 = (C32394FEw) c34199GCc.A02;
                                    C35813H3d c35813H3d = (C35813H3d) C32394FEw.A00(c32394FEw2, 6);
                                    return f5k2.A0g((ThreadKey) AbstractC53412Zr.A06(ECK.A15(((C35813H3d) C32394FEw.A00(c32394FEw2, 6)).threadKey, f5k2.A06)), c35813H3d.messageIds, c34199GCc.A00, AbstractC22359AkK.A1X(c35813H3d.shouldRetainThreadIfEmpty));
                                }
                                if (this instanceof F5I) {
                                    F5I f5i = (F5I) this;
                                    H3A h3a = (H3A) C32394FEw.A00((C32394FEw) c34199GCc.A02, 5);
                                    ImmutableList immutableListA02 = f5i.A09.A02(h3a.threadKeys);
                                    ((C117575fp) f5i.A04.get()).A06(immutableListA02, false);
                                    C4GG it2 = immutableListA02.iterator();
                                    while (it2.hasNext()) {
                                        ThreadKey threadKeyA0m = ECF.A0m(it2);
                                        C100654n3 c100654n32 = f5i.A07;
                                        ImmutableList.Builder builder2 = ImmutableList.builder();
                                        Integer num2 = C0RG.A00;
                                        builder2.add((Object) new MarkThreadFields(null, threadKeyA0m, -1L, c34199GCc.A00, -1L, -1L, false));
                                        c100654n32.A0V(new MarkThreadsParams(builder2, num2, true));
                                    }
                                    List list2 = h3a.folders;
                                    if (list2 != null) {
                                        Iterator it3 = list2.iterator();
                                        while (it3.hasNext()) {
                                            C4GG it4 = C100914nU.A00(f5i.A06, EnumC28011By.A00(AbstractC165607oQ.A1A(GQV.A04, it3.next())), -1).iterator();
                                            while (it4.hasNext()) {
                                                ThreadSummary threadSummaryA0M = C18N.A0M(it4);
                                                C100654n3 c100654n33 = f5i.A07;
                                                ImmutableList.Builder builder3 = ImmutableList.builder();
                                                Integer num3 = C0RG.A00;
                                                builder3.add((Object) new MarkThreadFields(null, threadSummaryA0M.A0i, -1L, c34199GCc.A00, -1L, -1L, false));
                                                c100654n33.A0V(new MarkThreadsParams(builder3, num3, true));
                                            }
                                        }
                                    }
                                    return C18N.A0G();
                                }
                                if (!(this instanceof F5V)) {
                                    if (this instanceof F5R) {
                                        F5R f5r = (F5R) this;
                                        H12 h12 = (H12) C32393FEv.A00((C32393FEv) c34199GCc.A02, 103);
                                        if (h12 != null) {
                                            ThreadKey threadKeyA012 = ECJ.A0O(f5r.A01).A01(h12.threadKey);
                                            C28051Cd c28051Cd2 = C1DM.A08;
                                            C28051Cd c28051CdA06 = C5S3.A06(threadKeyA012);
                                            C48c c48cA0V = C18P.A0V(f5r.A00);
                                            c48cA0V.Ck8(c28051CdA06, h12.groupNotifSettings.intValue());
                                            c48cA0V.commit();
                                        }
                                        return C18N.A0G();
                                    }
                                    if (!(this instanceof F5Q) && !(this instanceof F5A) && !(this instanceof F5P) && !(this instanceof F5O) && !(this instanceof F5X)) {
                                        if (this instanceof F53) {
                                            F53 f53 = (F53) this;
                                            EnumC32573FPx enumC32573FPx = ((H3O) C32394FEw.A00((C32394FEw) c34199GCc.A02, 27)).threadFolder;
                                            if (enumC32573FPx != null && enumC32573FPx == EnumC32573FPx.FOLDER_PENDING) {
                                                f53.A02.get();
                                                FbUserSession fbUserSession = f53.A00;
                                                C24750yX.A0G(fbUserSession, 0);
                                                GE5 ge5 = (GE5) C1C7.A05(fbUserSession, 100363);
                                                C4GG c4ggA0e = C18N.A0e(EnumC28011By.A01);
                                                while (c4ggA0e.hasNext()) {
                                                    ge5.A03(AbstractC101554oX.A00((EnumC28011By) c4ggA0e.next()), ConstantsKt.CAMERA_ID_BACK);
                                                }
                                            }
                                            return C18N.A0G();
                                        }
                                        if (this instanceof F5J) {
                                            F5J f5j = (F5J) this;
                                            C35810H3a c35810H3a = (C35810H3a) C32394FEw.A00((C32394FEw) c34199GCc.A02, 25);
                                            ThreadKey threadKeyA013 = f5j.A0C.A01(c35810H3a.threadKey);
                                            UserKey userKeyA0a = C18N.A0a(Long.toString(ThreadKey.A0q(threadKeyA013) ? threadKeyA013.A02 : c35810H3a.actorFbId.longValue()));
                                            FbTraceNode fbTraceNodeA00 = C34370GKg.A00(c34199GCc.A01);
                                            InterfaceC36433HSo interfaceC36433HSoA00 = FhW.A00(fbTraceNodeA00);
                                            interfaceC36433HSoA00.put("op", "handle_delivery_receipt");
                                            interfaceC36433HSoA00.put("other_fbid", userKeyA0a);
                                            interfaceC36433HSoA00.put("thread_key", AnonymousClass001.A0Z(threadKeyA013, "", AnonymousClass001.A0k()));
                                            interfaceC36433HSoA00.put("user_id", Long.valueOf(threadKeyA013.A05));
                                            Parcelable.Creator creator = FbTraceNode.CREATOR;
                                            long jLongValue2 = c35810H3a.deliveredWatermarkTimestampMs.longValue();
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(ECJ.A0H(f5j.A05).A0F);
                                            AbstractC058503g.A01(sQLiteDatabaseA0F, -1033798278);
                                            try {
                                                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                                                AbstractC93744aC.A15(contentValuesA0A, "last_delivered_receipt_time", jLongValue2);
                                                contentValuesA0A.put("last_delivered_receipt_id", (String) null);
                                                ECI.A1B(contentValuesA0A, sQLiteDatabaseA0F, AbstractC105354x7.A00(new C38171l0("thread_key", threadKeyA013.toString()), new C38171l0("user_key", userKeyA0a.toString())), "thread_participants");
                                                sQLiteDatabaseA0F.setTransactionSuccessful();
                                                AbstractC058503g.A03(sQLiteDatabaseA0F, 865817466);
                                                ThreadSummary threadSummaryA0D = f5j.A08.A0D(threadKeyA013);
                                                List list3 = c35810H3a.messageIds;
                                                C18O.A12(f5j.A02);
                                                if (list3 == null) {
                                                    immutableListBuild = ImmutableList.m410of();
                                                } else {
                                                    ImmutableList.Builder builder4 = ImmutableList.builder();
                                                    ImmutableList.Builder builder5 = ImmutableList.builder();
                                                    ImmutableList immutableListBuild2 = builder5.build();
                                                    Iterator it5 = list3.iterator();
                                                    while (it5.hasNext()) {
                                                        String strA0h = AnonymousClass001.A0h(it5);
                                                        GQd gQd = (GQd) f5j.A03.get();
                                                        if (strA0h == null || (messageAz9 = gQd.A02.Az9(null, strA0h)) == null || messageAz9.A1q == null) {
                                                            builder5.add((Object) strA0h);
                                                        } else {
                                                            builder4.add((Object) messageAz9);
                                                        }
                                                    }
                                                    if (!immutableListBuild2.isEmpty()) {
                                                        Iterator itA122 = AnonymousClass001.A12(f5j.A08.A0I(immutableListBuild2, ImmutableList.m410of()));
                                                        while (itA122.hasNext()) {
                                                            Message message = (Message) C18P.A0g(itA122);
                                                            if (message != null && message.A1q != null) {
                                                                builder4.add((Object) message);
                                                            }
                                                        }
                                                    }
                                                    immutableListBuild = builder4.build();
                                                }
                                                String str7 = c35810H3a.source;
                                                if (!immutableListBuild.isEmpty()) {
                                                    C4GG it6 = immutableListBuild.iterator();
                                                    while (it6.hasNext()) {
                                                        Message messageA0h = AbstractC93734aB.A0h(it6);
                                                        String str8 = messageA0h.A1q;
                                                        if (str8 != null) {
                                                            if (C2A7.A0G(messageA0h) || C2A7.A0F(messageA0h)) {
                                                                z = false;
                                                                int i3 = z ? 1 : 4;
                                                                if (str7 != null) {
                                                                    switch (str7.hashCode()) {
                                                                        case -1548612125:
                                                                            if (str7.equals("offline")) {
                                                                                i = 51;
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case -859198101:
                                                                            if (str7.equals("realtime")) {
                                                                                i = 50;
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 595233003:
                                                                            if (str7.equals("notification")) {
                                                                                i = 52;
                                                                                break;
                                                                            }
                                                                            break;
                                                                    }
                                                                    Integer numValueOf = Integer.valueOf(i);
                                                                    if (numValueOf != null) {
                                                                        Arrays.asList(C18O.A0b(numValueOf));
                                                                    }
                                                                }
                                                                f5j.A07.get();
                                                                traceIdForAliasId = TraceLogger.getTraceIdForAliasId(i3, str8);
                                                                if (traceIdForAliasId != null) {
                                                                    TraceLogger.log(null, i3, null, 81, traceIdForAliasId, null, 0, null);
                                                                }
                                                                C48c c48cA0V2 = C18P.A0V(f5j.A06);
                                                                c48cA0V2.Co4(new C28051Cd(str8));
                                                                c48cA0V2.commit();
                                                                continue;
                                                            } else {
                                                                z = true;
                                                                if (C2A7.A0c(messageA0h)) {
                                                                }
                                                                if (z) {
                                                                }
                                                                if (str7 != null) {
                                                                }
                                                                f5j.A07.get();
                                                                traceIdForAliasId = TraceLogger.getTraceIdForAliasId(i3, str8);
                                                                if (traceIdForAliasId != null) {
                                                                }
                                                                C48c c48cA0V22 = C18P.A0V(f5j.A06);
                                                                c48cA0V22.Co4(new C28051Cd(str8));
                                                                c48cA0V22.commit();
                                                                continue;
                                                            }
                                                        }
                                                    }
                                                    f5j.A07.get();
                                                    TraceLogger.processPendingTraces();
                                                }
                                                bundleA0G = C18N.A0G();
                                                if (threadSummaryA0D != null) {
                                                    bundleA0G.putParcelable("threadSummary", threadSummaryA0D);
                                                    bundleA0G.putParcelable("fbTraceNode", fbTraceNodeA00);
                                                    return bundleA0G;
                                                }
                                            } catch (Throwable th) {
                                                AbstractC058503g.A03(sQLiteDatabaseA0F, -448104109);
                                                throw th;
                                            }
                                        } else {
                                            if (this instanceof F4z) {
                                                return C18N.A0G();
                                            }
                                            if (!(this instanceof F5N)) {
                                                if (!(this instanceof F5T)) {
                                                    return C18N.A0G();
                                                }
                                                F5T f5t = (F5T) this;
                                                H3D h3d = (H3D) C32394FEw.A00((C32394FEw) c34199GCc.A02, 20);
                                                List<H5E> list4 = h3d.messageMetadatas;
                                                ArrayList<? extends Parcelable> arrayListA0t = AnonymousClass001.A0t();
                                                int i4 = 0;
                                                int i5 = 0;
                                                for (H5E h5e : list4) {
                                                    FbUserSession fbUserSession2 = f5t.A00;
                                                    long j3 = c34199GCc.A00;
                                                    ThreadKey threadKeyA014 = f5t.A04.A01(h5e.threadKey);
                                                    ThreadSummary threadSummary4 = (ThreadSummary) prefetchedSyncData.A01.get(threadKeyA014);
                                                    if (prefetchedSyncData.A00.contains(threadKeyA014)) {
                                                        num = C0RG.A01;
                                                    } else if (prefetchedSyncData.A02.contains(threadKeyA014)) {
                                                        num = C0RG.A0C;
                                                    } else {
                                                        C34444GSs c34444GSs = f5t.A03;
                                                        C35505GtU c35505GtU = new C35505GtU();
                                                        c35505GtU.A00 = h5e;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        Message messageA03 = C34444GSs.A03(fbUserSession2, threadSummary4, c35505GtU, c34444GSs, null, h3d.stickerId, h3d.body, null, null, null, h3d.attachments, null, false);
                                                        C34444GSs.A05(messageA03, c34444GSs, fbUserSession2).A01(messageA03, EnumC182358i5.SYNC_PROTOCOL_BROADACST_DELTA);
                                                        C34682Gda c34682GdaA0N = ECJ.A0N(f5t.A02);
                                                        newMessageResultA0O = c34682GdaA0N.A0F.A0O(new NewMessageResult(EnumC94414bQ.A06, messageA03, null, null, c34682GdaA0N.A01.now()), C34041G1k.A02, j3, false);
                                                        num = C0RG.A00;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        iIntValue = num.intValue();
                                                        if (iIntValue != 0) {
                                                            arrayListA0t.add(newMessageResultA0O);
                                                        } else if (iIntValue != 1) {
                                                            i5++;
                                                        } else {
                                                            i4++;
                                                        }
                                                    }
                                                    newMessageResultA0O = null;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    iIntValue = num.intValue();
                                                    if (iIntValue != 0) {
                                                    }
                                                }
                                                if (i4 != 0 || i5 != 0) {
                                                    GC5 gc5 = (GC5) f5t.A01.get();
                                                    C2R7 c2r7A0H = ECF.A0H("sync_broadcast_thread_passed_over");
                                                    c2r7A0H.A0C("num_passed_because_of_fetch", i4);
                                                    c2r7A0H.A0C("num_passed_because_of_nonexistent", i5);
                                                    gc5.A00.A00(c2r7A0H, FLP.MESSAGES_QUEUE_TYPE);
                                                }
                                                Bundle bundleA0G3 = C18N.A0G();
                                                bundleA0G3.putParcelableArrayList("newMessageResults", arrayListA0t);
                                                return bundleA0G3;
                                            }
                                            F5N f5n = (F5N) this;
                                            bundleA0G = C18N.A0G();
                                            H0Z h0zA00 = F5N.A00((C32394FEw) c34199GCc.A02);
                                            PrefetchedSyncData prefetchedSyncDataA00 = prefetchedSyncData;
                                            for (int i6 = 0; i6 < h0zA00.deltas.size(); i6++) {
                                                C32393FEv c32393FEv = (C32393FEv) h0zA00.deltas.get(i6);
                                                Bundle bundleA0Z = f5n.A00.A00(c32393FEv).A0Z(prefetchedSyncDataA00, new C34199GCc(c34199GCc.A01, c32393FEv, c34199GCc.A00));
                                                prefetchedSyncDataA00 = GG3.A00(bundleA0Z, prefetchedSyncDataA00);
                                                bundleA0G.putBundle(AbstractC10760Rg.A0V("client_only_delta_", i6), bundleA0Z);
                                            }
                                            if (prefetchedSyncData != prefetchedSyncDataA00) {
                                                bundleA0G.putParcelable("updatedPrefetchData", prefetchedSyncDataA00);
                                                return bundleA0G;
                                            }
                                        }
                                    }
                                    return C18N.A0G();
                                }
                                F5V f5v2 = (F5V) this;
                                C35812H3c c35812H3c = (C35812H3c) C32394FEw.A00((C32394FEw) c34199GCc.A02, 4);
                                Preconditions.checkNotNull(c35812H3c.watermarkTimestamp);
                                long jLongValue3 = c35812H3c.watermarkTimestamp.longValue();
                                ImmutableList immutableListA022 = f5v2.A0C.A02(c35812H3c.threadKeys);
                                ((C117575fp) f5v2.A05.get()).A06(immutableListA022, true);
                                long j4 = c34199GCc.A00;
                                bundleA0G = f5v2.A0g(immutableListA022, j4, jLongValue3);
                                List list5 = c35812H3c.folders;
                                if (list5 != null) {
                                    Iterator it7 = list5.iterator();
                                    while (it7.hasNext()) {
                                        C4GG it8 = C100914nU.A00(f5v2.A07, EnumC28011By.A00(AbstractC165607oQ.A1A(GQV.A04, it7.next())), -1).iterator();
                                        while (it8.hasNext()) {
                                            F5V.A00(C18N.A0M(it8).A0i, f5v2, jLongValue3, j4);
                                        }
                                    }
                                }
                            }
                            return C18N.A0G();
                        }
                        return C18N.A0G();
                    }
                    F58 f58 = (F58) this;
                    bundleA0G = C18N.A0G();
                    C32393FEv c32393FEv2 = (C32393FEv) c34199GCc.A02;
                    FbUserSession fbUserSession3 = f58.A00;
                    String str9 = ((H4V) C32393FEv.A00(c32393FEv2, 77)).messageId;
                    String str10 = ((H4V) C32393FEv.A00(c32393FEv2, 77)).blurredImageUri;
                    Long l2 = ((H4V) C32393FEv.A00(c32393FEv2, 77)).imageId;
                    if (!Platform.stringIsNullOrEmpty(str9) && l2 != null && (messageA08 = ECK.A0W(fbUserSession3).A08(str9)) != null) {
                        ImmutableList immutableList = messageA08.A10;
                        if (!C0DB.A01(immutableList)) {
                            ImmutableList.Builder builder6 = ImmutableList.builder();
                            C4GG it9 = immutableList.iterator();
                            while (it9.hasNext()) {
                                Attachment attachment = (Attachment) it9.next();
                                if (!String.valueOf(l2).equals(attachment.A0K) || (imageData = attachment.A07) == null) {
                                    builder6.add((Object) attachment);
                                } else {
                                    ImageData imageData2 = new ImageData(imageData.A03, imageData.A02, imageData.A04, imageData.A06, str10, imageData.A01, imageData.A00, imageData.A07);
                                    C54982cl c54982cl = new C54982cl(attachment);
                                    c54982cl.A07 = imageData2;
                                    builder6.add((Object) new Attachment(c54982cl));
                                }
                            }
                            C5QF c5qfA0k = ECF.A0k(messageA08);
                            c5qfA0k.A0F(builder6.build());
                            NewMessageResult newMessageResultA0b = ECG.A0b(EnumC94414bQ.A06, AbstractC93734aB.A0g(c5qfA0k), C18P.A0D(f58.A01));
                            ((C100654n3) C1C7.A04(fbUserSession3, 49382)).A0O(newMessageResultA0b, C34041G1k.A02, -1L, true);
                            str = "newMessage";
                            bundle2 = bundleA0G;
                            parcelable = newMessageResultA0b;
                        }
                    }
                }
                return C18N.A0G();
            }
            return C18N.A0G();
        }
        F5E f5e = (F5E) this;
        bundleA0G = C18N.A0G();
        H4T h4t = (H4T) C32393FEv.A00((C32393FEv) c34199GCc.A02, 65);
        if (h4t != null) {
            ThreadKey threadKeyA015 = ECJ.A0O(f5e.A04).A01(h4t.threadKey);
            C0M4 c0m4 = f5e.A01;
            FetchThreadResult fetchThreadResultA0G3 = ECJ.A0G(c0m4).A0G(threadKeyA015, 0);
            if (fetchThreadResultA0G3.A05 == null) {
                fetchThreadResultA0G3 = ECJ.A0G(c0m4).A0G(ThreadKey.A0A(h4t.threadKey.otherUserFbId.longValue()), 0);
            }
            ThreadSummary threadSummary5 = fetchThreadResultA0G3.A05;
            if (threadSummary5 != null) {
                C35860H4y c35860H4y = h4t.singleViewData;
                String str11 = c35860H4y.f2009id;
                ECF.A1W(str11);
                String str12 = c35860H4y.name;
                ECF.A1X(str12);
                String str13 = c35860H4y.action_uri;
                String str14 = c35860H4y.icon_uri;
                C2N6.A07(str14, "iconUri");
                String str15 = c35860H4y.primary_line;
                Long l3 = c35860H4y.end_time;
                Long l4 = c35860H4y.completed_steps;
                Long l5 = c35860H4y.total_steps;
                C35766H1i c35766H1i = c35860H4y.button;
                String str16 = c35766H1i.title;
                C2N6.A07(str16, "title");
                String str17 = c35766H1i.message_on_action;
                AnimatedThreadActivityBannerButtonModel animatedThreadActivityBannerButtonModel = new AnimatedThreadActivityBannerButtonModel();
                animatedThreadActivityBannerButtonModel.A00 = str17;
                C2N6.A07(str16, "title");
                animatedThreadActivityBannerButtonModel.A01 = str16;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C35763H1f c35763H1f = c35860H4y.phone_banner_data;
                AnimatedThreadActivityBannerSingleViewModel animatedThreadActivityBannerSingleViewModel = new AnimatedThreadActivityBannerSingleViewModel(animatedThreadActivityBannerButtonModel, l4, l3, l5, str13, str15, str14, str11, str12, c35763H1f.page_name, c35763H1f.phone_number);
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                ImmutableList.m410of();
                long jLongValue4 = h4t.banner_visible_end_time.longValue();
                String str18 = c35860H4y.max_app_version;
                String strAVe = GraphQLStringDefUtil.A00().AVe("GraphQLMessengerThreadActivityBannerType", h4t.bannerType);
                HashSet hashSetA0m = ECJ.A0m(strAVe, "type", hashSetA0x3, hashSetA0x3);
                ImmutableList immutableListM411of = ImmutableList.m411of((Object) animatedThreadActivityBannerSingleViewModel);
                C2N6.A07(immutableListM411of, "banners");
                String str19 = h4t.aggregatedTitle;
                C2N6.A07(str19, "aggregatedTitle");
                AnimatedThreadActivityBannerDataModel animatedThreadActivityBannerDataModel = new AnimatedThreadActivityBannerDataModel(immutableListM411of, str19, str18, strAVe, hashSetA0m, jLongValue4);
                C100654n3 c100654n3A0H2 = ECJ.A0H(f5e.A02);
                AnimatedThreadActivityBannerDataModel animatedThreadActivityBannerDataModel2 = threadSummary5.A12;
                if (animatedThreadActivityBannerDataModel2 != null && animatedThreadActivityBannerDataModel2.A00().equals(animatedThreadActivityBannerDataModel.A00())) {
                    boolean z2 = false;
                    AnimatedThreadActivityBannerSingleViewModel animatedThreadActivityBannerSingleViewModel2 = (AnimatedThreadActivityBannerSingleViewModel) animatedThreadActivityBannerDataModel.A01.get(0);
                    ImmutableList immutableList2 = animatedThreadActivityBannerDataModel2.A01;
                    ImmutableList.Builder builder7 = ImmutableList.builder();
                    C4GG it10 = immutableList2.iterator();
                    while (it10.hasNext()) {
                        AnimatedThreadActivityBannerSingleViewModel animatedThreadActivityBannerSingleViewModel3 = (AnimatedThreadActivityBannerSingleViewModel) it10.next();
                        if (AbstractC29281Ij.A0B(animatedThreadActivityBannerSingleViewModel3.A07, animatedThreadActivityBannerSingleViewModel2.A07)) {
                            builder7.add((Object) animatedThreadActivityBannerSingleViewModel2);
                            z2 = true;
                        } else {
                            builder7.add((Object) animatedThreadActivityBannerSingleViewModel3);
                        }
                    }
                    if (!z2) {
                        builder7.add((Object) animatedThreadActivityBannerSingleViewModel2);
                    }
                    String str20 = animatedThreadActivityBannerDataModel.A02;
                    long j5 = animatedThreadActivityBannerDataModel.A00;
                    String str21 = animatedThreadActivityBannerDataModel.A03;
                    String str22 = animatedThreadActivityBannerDataModel.A04;
                    HashSet hashSetA0y = C18N.A0y(animatedThreadActivityBannerDataModel.A05);
                    ImmutableList immutableListBuild3 = builder7.build();
                    C2N6.A07(immutableListBuild3, "banners");
                    animatedThreadActivityBannerDataModel = new AnimatedThreadActivityBannerDataModel(immutableListBuild3, str20, str21, str22, hashSetA0y, j5);
                }
                long j6 = fetchThreadResultA0G3.A01;
                C2MQ c2mqA0n3 = ECF.A0n(threadSummary5);
                c2mqA0n3.A12 = animatedThreadActivityBannerDataModel;
                bundle = bundleA0G;
                threadSummaryA0K = A0K(c100654n3A0H2, ECF.A0q(c2mqA0n3), null, j6);
                str = "extra_updated_thread_summary";
                bundle2 = bundle;
                parcelable = threadSummaryA0K;
            }
        }
        return bundleA0G;
        bundle2.putParcelable(str, parcelable);
        return bundle2;
    }

    /* JADX WARN: Removed duplicated region for block: B:459:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableSet A0a(Object obj) {
        C35827H3r c35827H3r;
        boolean z;
        if (this instanceof F50) {
            return ImmutableSet.A08(ECJ.A0O(((F50) this).A00).A02(((H1T) C32393FEv.A00((C32393FEv) obj, 12)).threadKeys));
        }
        if (!(this instanceof F5F)) {
            if (this instanceof F5Y) {
                return ECK.A15(((C35814H3e) C32394FEw.A00((C32394FEw) obj, 14)).threadKey, ((F5Y) this).A04);
            }
            if (this instanceof F5M) {
                return ImmutableSet.A08(ECJ.A0O(((F5M) this).A09).A02(((H3R) C32394FEw.A00((C32394FEw) obj, 7)).threadKeys));
            }
            if (this instanceof F5W) {
                F5W f5w = (F5W) this;
                C35827H3r c35827H3r2 = ((C35796H2m) C32393FEv.A00((C32393FEv) obj, 64)).threadKey;
                if (c35827H3r2 != null) {
                    return A0S(f5w.A05, c35827H3r2);
                }
            } else if (this instanceof F5E) {
                F5E f5e = (F5E) this;
                C35827H3r c35827H3r3 = ((H4T) C32393FEv.A00((C32393FEv) obj, 65)).threadKey;
                if (c35827H3r3 != null) {
                    return A0S(f5e.A04, c35827H3r3);
                }
            } else if (this instanceof F59) {
                F59 f59 = (F59) this;
                String strValueOf = String.valueOf(((H0X) C32393FEv.A00((C32393FEv) obj, 82)).adminId);
                ViewerContext viewerContextA02 = C1CL.A02(f59.A00);
                ViewerContext viewerContextB4H = ((AnonymousClass497) C272118f.A01(65648)).B4H();
                String str = viewerContextB4H != null ? viewerContextB4H.mUserId : viewerContextA02.mUserId;
                if (!((C2AO) f59.A03.get()).A09() || str == null) {
                    z = false;
                    if (!(!((C2AO) r1.get()).A07())) {
                        C0M4 c0m4 = f59.A01;
                        if (((C1GO) c0m4.get()).A0J() && ((C1GO) c0m4.get()).A0M(2000L)) {
                            if (z) {
                                ((C5XH) f59.A02.get()).A00(f59.A00);
                            }
                        }
                    }
                } else {
                    boolean zEquals = String.valueOf(strValueOf).equals(str);
                    z = true;
                    if (!zEquals) {
                    }
                    if (!(!((C2AO) r1.get()).A07())) {
                    }
                }
            } else if (!(this instanceof F56)) {
                if (this instanceof F5L) {
                    return ECK.A15(((H59) C32394FEw.A00((C32394FEw) obj, 19)).threadKey, ((F5L) this).A06);
                }
                if (this instanceof F55) {
                    F55 f55 = (F55) this;
                    C35827H3r c35827H3r4 = ((C35794H2k) C32393FEv.A00((C32393FEv) obj, 20)).threadKey;
                    if (c35827H3r4 != null) {
                        return ECK.A15(c35827H3r4, f55.A02);
                    }
                } else if (!(this instanceof F54)) {
                    if (this instanceof F58) {
                        F58 f58 = (F58) this;
                        C35827H3r c35827H3r5 = ((H4V) C32393FEv.A00((C32393FEv) obj, 77)).threadKey;
                        if (c35827H3r5 != null) {
                            return A0S(f58.A03, c35827H3r5);
                        }
                    } else if (!(this instanceof F4y)) {
                        if (this instanceof F5S) {
                            H1B h1b = (H1B) C32393FEv.A00((C32393FEv) obj, 27);
                            ((F5S) this).A02.get();
                            return A0T(h1b.threadFbid);
                        }
                        if (this instanceof F5U) {
                            ((F5U) this).A03.get();
                            return A0T(((H0Q) C32393FEv.A00((C32393FEv) obj, 26)).threadFbid);
                        }
                        if (this instanceof F5D) {
                            ((F5D) this).A03.get();
                            return A0T(((H4U) C32393FEv.A00((C32393FEv) obj, 28)).threadFbid);
                        }
                        if (!(this instanceof F5H)) {
                            if (this instanceof F5C) {
                                H1A h1a = (H1A) C32393FEv.A00((C32393FEv) obj, 25);
                                ((F5C) this).A03.get();
                                return A0T(h1a.threadFbid);
                            }
                            if (this instanceof F5B) {
                                H2O h2o = (H2O) C32393FEv.A00((C32393FEv) obj, 29);
                                ((F5B) this).A03.get();
                                return A0T(h2o.threadFbid);
                            }
                            if (!(this instanceof F52) && !(this instanceof F51)) {
                                if (this instanceof F5K) {
                                    return ECK.A15(((C35813H3d) C32394FEw.A00((C32394FEw) obj, 6)).threadKey, ((F5K) this).A06);
                                }
                                if (this instanceof F5I) {
                                    return ImmutableSet.A08(((F5I) this).A09.A02(((H3A) C32394FEw.A00((C32394FEw) obj, 5)).threadKeys));
                                }
                                if (this instanceof F5V) {
                                    return ImmutableSet.A08(((F5V) this).A0C.A02(((C35812H3c) C32394FEw.A00((C32394FEw) obj, 4)).threadKeys));
                                }
                                if (!(this instanceof F5R) && !(this instanceof F5Q) && !(this instanceof F5A) && !(this instanceof F5P) && !(this instanceof F5O)) {
                                    if (this instanceof F5X) {
                                        return ECK.A15(((H3E) C32394FEw.A00((C32394FEw) obj, 18)).threadKey, ((F5X) this).A07);
                                    }
                                    if (!(this instanceof F53) && !(this instanceof F5J) && !(this instanceof F4z)) {
                                        if (this instanceof F5N) {
                                            F5N f5n = (F5N) this;
                                            H0Z h0zA00 = F5N.A00((C32394FEw) obj);
                                            C1F6 c1f6A17 = ECF.A17();
                                            for (C32393FEv c32393FEv : h0zA00.deltas) {
                                                c1f6A17.A07(f5n.A00.A00(c32393FEv).A0a(c32393FEv));
                                            }
                                            return c1f6A17.build();
                                        }
                                        if (this instanceof F5T) {
                                            return F5T.A00((F5T) this, (C32394FEw) obj);
                                        }
                                        if (!(this instanceof F5G) && !(this instanceof F57)) {
                                            if (this instanceof F6X) {
                                                return ECK.A15(((H5M) C32393FEv.A00((C32393FEv) obj, 57)).threadKey, ECJ.A0O(((F6X) this).A05));
                                            }
                                            if (this instanceof C32207F5m) {
                                                return ECK.A15(((C35843H4h) C32393FEv.A00((C32393FEv) obj, 99)).threadKey, ECJ.A0O(((C32207F5m) this).A03));
                                            }
                                            if (this instanceof C32219F5y) {
                                                return ECK.A15(((H1X) C32393FEv.A00((C32393FEv) obj, 90)).threadKey, ECJ.A0O(((C32219F5y) this).A04));
                                            }
                                            if (this instanceof C32198F5d) {
                                                return ECK.A15(((H49) C32393FEv.A00((C32393FEv) obj, 83)).threadKey, ECJ.A0O(((C32198F5d) this).A01));
                                            }
                                            if (this instanceof C32218F5x) {
                                                return ECK.A15(((C35815H3f) C32393FEv.A00((C32393FEv) obj, 124)).threadKey, ECJ.A0O(((C32218F5x) this).A04));
                                            }
                                            if (this instanceof F6T) {
                                                F6T f6t = (F6T) this;
                                                H48 h48 = (H48) C32393FEv.A00((C32393FEv) obj, 74);
                                                if (h48 != null && h48.threadKey != null) {
                                                    return ECK.A15(h48.threadKey, ECJ.A0O(f6t.A04));
                                                }
                                            } else if (this instanceof F6Q) {
                                                F6Q f6q = (F6Q) this;
                                                H47 h47 = (H47) C32393FEv.A00((C32393FEv) obj, 110);
                                                if (h47 != null && h47.threadKey != null) {
                                                    return ECK.A15(h47.threadKey, ECJ.A0O(f6q.A01));
                                                }
                                            } else if (this instanceof F6U) {
                                                F6U f6u = (F6U) this;
                                                H4M h4m = (H4M) C32393FEv.A00((C32393FEv) obj, 80);
                                                if (h4m != null && h4m.threadKey != null) {
                                                    return ECK.A15(h4m.threadKey, ECJ.A0O(f6u.A06));
                                                }
                                            } else if (this instanceof C32197F5c) {
                                                C32197F5c c32197F5c = (C32197F5c) this;
                                                H45 h45 = (H45) C32393FEv.A00((C32393FEv) obj, 100);
                                                if (h45 != null && h45.threadKey != null) {
                                                    return ECK.A15(h45.threadKey, ECJ.A0O(c32197F5c.A01));
                                                }
                                            } else {
                                                if (this instanceof F69) {
                                                    return ECK.A15(((H44) C32393FEv.A00((C32393FEv) obj, 47)).threadKey, ECJ.A0O(((F69) this).A05));
                                                }
                                                if (this instanceof F68) {
                                                    return ECK.A15(((C35842H4g) C32393FEv.A00((C32393FEv) obj, 48)).threadKey, ECJ.A0O(((F68) this).A05));
                                                }
                                                if (this instanceof F6M) {
                                                    return ECK.A14(((H50) C32394FEw.A00((C32394FEw) obj, 37)).messageMetadata, ((F6M) this).A0B);
                                                }
                                                if (this instanceof F6H) {
                                                    return ECK.A14(((H3J) C32394FEw.A00((C32394FEw) obj, 10)).messageMetadata, ((F6H) this).A08);
                                                }
                                                if (this instanceof C32217F5w) {
                                                    return ECK.A15(((H1F) C32393FEv.A00((C32393FEv) obj, 14)).threadKey, ECJ.A0O(((C32217F5w) this).A03));
                                                }
                                                if (this instanceof C32216F5v) {
                                                    return ECK.A15(((H1E) C32393FEv.A00((C32393FEv) obj, 15)).threadKey, ECJ.A0O(((C32216F5v) this).A03));
                                                }
                                                if (this instanceof F6G) {
                                                    return ECK.A14(((H3C) C32394FEw.A00((C32394FEw) obj, 11)).messageMetadata, ((F6G) this).A08);
                                                }
                                                if (this instanceof F6R) {
                                                    return ECK.A15(((H23) C32393FEv.A00((C32393FEv) obj, 58)).threadKey, ((F6R) this).A02);
                                                }
                                                if (this instanceof C32202F5h) {
                                                    return ECK.A15(((H34) C32394FEw.A00((C32394FEw) obj, 13)).threadKey, ((C32202F5h) this).A02);
                                                }
                                                if (this instanceof F6L) {
                                                    return ECK.A14(A0P(obj).messageMetadata, ((F6L) this).A0A);
                                                }
                                                if (this instanceof F67) {
                                                    return ECK.A15(((H1P) C32393FEv.A00((C32393FEv) obj, 11)).threadKey, ECJ.A0O(((F67) this).A05));
                                                }
                                                if (this instanceof F6E) {
                                                    return ECK.A14(((H33) C32394FEw.A00((C32394FEw) obj, 30)).newMessage.messageMetadata, ((F6E) this).A07);
                                                }
                                                if (this instanceof F66) {
                                                    return ECK.A15(((H2R) C32393FEv.A00((C32393FEv) obj, 115)).threadKey, ECJ.A0O(((F66) this).A05));
                                                }
                                                if (this instanceof C32215F5u) {
                                                    return ECK.A15(((H5L) C32394FEw.A00((C32394FEw) obj, 58)).threadKey, ECJ.A0O(((C32215F5u) this).A04));
                                                }
                                                if (this instanceof F6D) {
                                                    return ECK.A14(((C35817H3h) C32394FEw.A00((C32394FEw) obj, 15)).messageMetadata, ((F6D) this).A07);
                                                }
                                                if (this instanceof C32214F5t) {
                                                    return ECK.A15(((H1O) C32393FEv.A00((C32393FEv) obj, 61)).threadKey, ECJ.A0O(((C32214F5t) this).A04));
                                                }
                                                if (this instanceof C32213F5s) {
                                                    C32213F5s c32213F5s = (C32213F5s) this;
                                                    H22 h22 = (H22) C32393FEv.A00((C32393FEv) obj, 84);
                                                    if (h22 != null && h22.threadKey != null) {
                                                        return ECK.A15(h22.threadKey, ECJ.A0O(c32213F5s.A04));
                                                    }
                                                } else {
                                                    if (this instanceof C32201F5g) {
                                                        return A0S(((C32201F5g) this).A02, ((H2Q) C32393FEv.A00((C32393FEv) obj, 122)).threadKey);
                                                    }
                                                    if (this instanceof F65) {
                                                        return ECK.A15(((H1L) C32393FEv.A00((C32393FEv) obj, 52)).threadKey, ((F65) this).A05);
                                                    }
                                                    if (this instanceof F6V) {
                                                        return ECK.A14(((H3W) C32394FEw.A00((C32394FEw) obj, 8)).messageMetadata, ((F6V) this).A07);
                                                    }
                                                    if (this instanceof F6K) {
                                                        return ECK.A14(((H3H) C32394FEw.A00((C32394FEw) obj, 9)).messageMetadata, ((F6K) this).A09);
                                                    }
                                                    if (this instanceof F6C) {
                                                        return ECK.A14(((C35819H3j) C32394FEw.A00((C32394FEw) obj, 26)).messageMetadata, ((F6C) this).A07);
                                                    }
                                                    if (this instanceof C32206F5l) {
                                                        return A0R(((C32206F5l) this).A03, A0M(obj));
                                                    }
                                                    if (this instanceof F6J) {
                                                        return A0R(((F6J) this).A07, (H5C) C32394FEw.A00((C32394FEw) obj, 2));
                                                    }
                                                    if (this instanceof C32200F5f) {
                                                        C32200F5f c32200F5f = (C32200F5f) this;
                                                        H1G h1g = (H1G) C32393FEv.A00((C32393FEv) obj, 89);
                                                        if (h1g.threadKey != null) {
                                                            return ECK.A15(h1g.threadKey, ECJ.A0O(c32200F5f.A02));
                                                        }
                                                    } else {
                                                        if (this instanceof C32205F5k) {
                                                            return ECK.A15(((H1C) C32393FEv.A00((C32393FEv) obj, 86)).threadKey, ECJ.A0O(((C32205F5k) this).A03));
                                                        }
                                                        if (this instanceof C32212F5r) {
                                                            ((C32212F5r) this).A03.get();
                                                            return A0T(((C35783H1z) C32393FEv.A00((C32393FEv) obj, 17)).threadKey.threadFbId);
                                                        }
                                                        if (this instanceof F6O) {
                                                            F6O f6o = (F6O) this;
                                                            C35502GtR c35502GtR = new C35502GtR(f6o.A00, (H30) C32394FEw.A00((C32394FEw) obj, 32));
                                                            f6o.A07.get();
                                                            return A0T(c35502GtR.BIq());
                                                        }
                                                        if (this instanceof F6B) {
                                                            return ECK.A15(((H5B) C32393FEv.A00((C32393FEv) obj, 73)).threadkey, ECJ.A0O(((F6B) this).A07));
                                                        }
                                                        if (this instanceof C32204F5j) {
                                                            return A0R(((C32204F5j) this).A03, A0O(obj));
                                                        }
                                                        if (this instanceof F6F) {
                                                            F6F f6f = (F6F) this;
                                                            C35847H4l c35847H4l = (C35847H4l) C32393FEv.A00((C32393FEv) obj, 67);
                                                            if (c35847H4l.threadKey != null) {
                                                                return ECK.A15(c35847H4l.threadKey, ECJ.A0O(f6f.A07));
                                                            }
                                                        } else {
                                                            if (this instanceof F6Y) {
                                                                return ECK.A15(((C35852H4q) C32393FEv.A00((C32393FEv) obj, 10)).threadKey, ((F6Y) this).A08);
                                                            }
                                                            if (this instanceof F6S) {
                                                                return A0R(((F6S) this).A03, A0N(obj));
                                                            }
                                                            if (this instanceof F6I) {
                                                                return ECK.A15(((H17) C32393FEv.A00((C32393FEv) obj, 8)).threadKey, ECJ.A0O(((F6I) this).A07));
                                                            }
                                                            if (this instanceof F6P) {
                                                                return A0S(((F6P) this).A00, ((H16) C32393FEv.A00((C32393FEv) obj, 137)).threadKey);
                                                            }
                                                            if (!(this instanceof C32211F5q)) {
                                                                if (this instanceof F64) {
                                                                    return ECK.A14(((C35857H4v) C32394FEw.A00((C32394FEw) obj, 38)).messageMetadata, ((F64) this).A05);
                                                                }
                                                                if (this instanceof C32199F5e) {
                                                                    return ECK.A15(((H13) C32393FEv.A00((C32393FEv) obj, 78)).threadKey, ECJ.A0O(((C32199F5e) this).A02));
                                                                }
                                                                if (this instanceof F63) {
                                                                    return ECK.A15(((C35781H1x) C32393FEv.A00((C32393FEv) obj, 7)).threadKey, ECJ.A0O(((F63) this).A04));
                                                                }
                                                                if (this instanceof F62) {
                                                                    return ECK.A15(((H1W) C32393FEv.A00((C32393FEv) obj, 30)).threadKey, ECJ.A0O(((F62) this).A05));
                                                                }
                                                                if (this instanceof C32196F5b) {
                                                                    return ECK.A14(((C35809H2z) C32394FEw.A00((C32394FEw) obj, 33)).deltaNewMessage.messageMetadata, ((C32196F5b) this).A01);
                                                                }
                                                                if (this instanceof F6W) {
                                                                    return ECK.A15(((C35858H4w) C32393FEv.A00((C32393FEv) obj, 34)).threadKey, ECJ.A0O(((F6W) this).A08));
                                                                }
                                                                if (this instanceof C32210F5p) {
                                                                    return A0S(((C32210F5p) this).A04, ((H4E) C32393FEv.A00((C32393FEv) obj, 140)).threadKey);
                                                                }
                                                                if (this instanceof F61) {
                                                                    return ECK.A14(((H5K) C32394FEw.A00((C32394FEw) obj, 40)).messageMetadata, ((F61) this).A05);
                                                                }
                                                                if (this instanceof F6A) {
                                                                    return ECK.A14(((C35851H4p) C32394FEw.A00((C32394FEw) obj, 39)).messageMetadata, ((F6A) this).A06);
                                                                }
                                                                if (this instanceof F6N) {
                                                                    return ECK.A14(((H3Z) C32394FEw.A00((C32394FEw) obj, 17)).messageMetadata, ((F6N) this).A09);
                                                                }
                                                                if (this instanceof C32209F5o) {
                                                                    return ECK.A14(((C35850H4o) C32394FEw.A00((C32394FEw) obj, 36)).messageMetadata, ((C32209F5o) this).A04);
                                                                }
                                                                if (this instanceof C32208F5n) {
                                                                    return ECK.A14(((C35849H4n) C32394FEw.A00((C32394FEw) obj, 35)).messageMetadata, ((C32208F5n) this).A04);
                                                                }
                                                                if (this instanceof F60) {
                                                                    return A0S(((F60) this).A05, ((H3M) C32393FEv.A00((C32393FEv) obj, 32)).threadKey);
                                                                }
                                                                if (this instanceof C32195F5a) {
                                                                    return ECK.A15(((C35830H3u) C32393FEv.A00((C32393FEv) obj, 106)).threadKey, ECJ.A0O(((C32195F5a) this).A01));
                                                                }
                                                                if (this instanceof F5Z) {
                                                                    F6O f6o2 = (F6O) ((F5Z) this).A01.get();
                                                                    C35504GtT c35504GtTA0L = A0L((C32393FEv) obj);
                                                                    f6o2.A07.get();
                                                                    return A0T(c35504GtTA0L.BIq());
                                                                }
                                                                if (this instanceof C32220F5z) {
                                                                    return ECK.A15(((C35840H4e) C32393FEv.A00((C32393FEv) obj, 85)).threadkey, ECJ.A0O(((C32220F5z) this).A05));
                                                                }
                                                                C32393FEv c32393FEv2 = (C32393FEv) obj;
                                                                C24750yX.A0G(c32393FEv2, 0);
                                                                return ECK.A15(((C35832H3w) C32393FEv.A00(c32393FEv2, 66)).threadKey, (GQV) C273418w.A0D(((C32203F5i) this).A03));
                                                            }
                                                            C32211F5q c32211F5q = (C32211F5q) this;
                                                            H15 h15 = (H15) C32393FEv.A00((C32393FEv) obj, 105);
                                                            if (h15 != null && (c35827H3r = h15.threadKey) != null) {
                                                                return ECK.A15(c35827H3r, c32211F5q.A04);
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
        }
        return RegularImmutableSet.A05;
    }

    public ImmutableSet A0b(Object obj) {
        C35827H3r c35827H3r;
        if (!(this instanceof F50) && !(this instanceof F5F)) {
            if (this instanceof F5Y) {
                F5Y f5y = (F5Y) this;
                C32394FEw c32394FEw = (C32394FEw) obj;
                if (F5Y.A00(c32394FEw)) {
                    return ECK.A15(((C35814H3e) C32394FEw.A00(c32394FEw, 14)).threadKey, f5y.A04);
                }
            } else if (!(this instanceof F5M) && !(this instanceof F5W)) {
                if (this instanceof F5E) {
                    F5E f5e = (F5E) this;
                    C35827H3r c35827H3r2 = ((H4T) C32393FEv.A00((C32393FEv) obj, 65)).threadKey;
                    if (c35827H3r2 != null) {
                        return A0S(f5e.A04, c35827H3r2);
                    }
                } else if (!(this instanceof F59) && !(this instanceof F56) && !(this instanceof F5L)) {
                    if (this instanceof F55) {
                        F55 f55 = (F55) this;
                        C35827H3r c35827H3r3 = ((C35794H2k) C32393FEv.A00((C32393FEv) obj, 20)).threadKey;
                        if (c35827H3r3 != null) {
                            return ECK.A15(c35827H3r3, f55.A02);
                        }
                    } else if (!(this instanceof F54)) {
                        if (this instanceof F58) {
                            F58 f58 = (F58) this;
                            C35827H3r c35827H3r4 = ((H4V) C32393FEv.A00((C32393FEv) obj, 77)).threadKey;
                            if (c35827H3r4 != null) {
                                return A0S(f58.A03, c35827H3r4);
                            }
                        } else if (!(this instanceof F4y)) {
                            if (this instanceof F5S) {
                                F5S f5s = (F5S) this;
                                C32393FEv c32393FEv = (C32393FEv) obj;
                                H1B h1b = (H1B) C32393FEv.A00(c32393FEv, 27);
                                H1B h1b2 = (H1B) C32393FEv.A00(c32393FEv, 27);
                                C0M4 c0m4 = f5s.A02;
                                c0m4.get();
                                ThreadKey threadKeyA00 = C868742j.A00(h1b2.threadFbid.longValue());
                                Boolean bool = h1b2.isLazy;
                                if (bool == null || !bool.booleanValue() || F5S.A00(threadKeyA00, f5s)) {
                                    c0m4.get();
                                    return A0T(h1b.threadFbid);
                                }
                            } else if (!(this instanceof F5U) && !(this instanceof F5D) && !(this instanceof F5H) && !(this instanceof F5C) && !(this instanceof F5B) && !(this instanceof F52) && !(this instanceof F51) && !(this instanceof F5K) && !(this instanceof F5I) && !(this instanceof F5V) && !(this instanceof F5R) && !(this instanceof F5Q) && !(this instanceof F5A) && !(this instanceof F5P) && !(this instanceof F5O)) {
                                if (this instanceof F5X) {
                                    F5X f5x = (F5X) this;
                                    C32394FEw c32394FEw2 = (C32394FEw) obj;
                                    if (F5X.A01(f5x, c32394FEw2)) {
                                        H3E h3e = (H3E) C32394FEw.A00(c32394FEw2, 18);
                                        ThreadKey threadKeyA01 = f5x.A07.A01(h3e.threadKey);
                                        if (h3e.messageId == null || !F5X.A00(threadKeyA01, f5x)) {
                                            return new SingletonImmutableSet(threadKeyA01);
                                        }
                                    }
                                } else if (!(this instanceof F53) && !(this instanceof F5J) && !(this instanceof F4z)) {
                                    if (this instanceof F5N) {
                                        F5N f5n = (F5N) this;
                                        C1F6 c1f6A17 = ECF.A17();
                                        for (C32393FEv c32393FEv2 : F5N.A00((C32394FEw) obj).deltas) {
                                            c1f6A17.A07(f5n.A00.A00(c32393FEv2).A0b(c32393FEv2));
                                        }
                                        return c1f6A17.build();
                                    }
                                    if (this instanceof F5T) {
                                        return F5T.A00((F5T) this, (C32394FEw) obj);
                                    }
                                    if (!(this instanceof F5G) && !(this instanceof F57) && !(this instanceof F6X)) {
                                        if (this instanceof C32207F5m) {
                                            return ECK.A15(((C35843H4h) C32393FEv.A00((C32393FEv) obj, 99)).threadKey, ECJ.A0O(((C32207F5m) this).A03));
                                        }
                                        if (!(this instanceof C32219F5y)) {
                                            if (this instanceof C32198F5d) {
                                                return ECK.A15(((H49) C32393FEv.A00((C32393FEv) obj, 83)).threadKey, ECJ.A0O(((C32198F5d) this).A01));
                                            }
                                            if (!(this instanceof C32218F5x) && !(this instanceof F6T) && !(this instanceof F6Q) && !(this instanceof F6U) && !(this instanceof C32197F5c) && !(this instanceof F69) && !(this instanceof F68) && !(this instanceof F6M)) {
                                                if (this instanceof F6H) {
                                                    return ECK.A14(((H3J) C32394FEw.A00((C32394FEw) obj, 10)).messageMetadata, ((F6H) this).A08);
                                                }
                                                if (!(this instanceof C32217F5w) && !(this instanceof C32216F5v)) {
                                                    if (this instanceof F6G) {
                                                        return ECK.A14(((H3C) C32394FEw.A00((C32394FEw) obj, 11)).messageMetadata, ((F6G) this).A08);
                                                    }
                                                    if (this instanceof F6R) {
                                                        return ECK.A15(((H23) C32393FEv.A00((C32393FEv) obj, 58)).threadKey, ((F6R) this).A02);
                                                    }
                                                    if (this instanceof C32202F5h) {
                                                        C32202F5h c32202F5h = (C32202F5h) this;
                                                        C32394FEw c32394FEw3 = (C32394FEw) obj;
                                                        if (((H34) C32394FEw.A00(c32394FEw3, 13)).action == EnumC32564FPo.ACTION_UNARCHIVED) {
                                                            return ECK.A15(((H34) C32394FEw.A00(c32394FEw3, 13)).threadKey, c32202F5h.A02);
                                                        }
                                                    } else {
                                                        if (this instanceof F6L) {
                                                            return ECK.A14(A0P(obj).messageMetadata, ((F6L) this).A0A);
                                                        }
                                                        if (!(this instanceof F67) && !(this instanceof F6E) && !(this instanceof F66) && !(this instanceof C32215F5u)) {
                                                            if (this instanceof F6D) {
                                                                return ECK.A14(((C35817H3h) C32394FEw.A00((C32394FEw) obj, 15)).messageMetadata, ((F6D) this).A07);
                                                            }
                                                            if (!(this instanceof C32214F5t) && !(this instanceof C32213F5s) && !(this instanceof C32201F5g) && !(this instanceof F65)) {
                                                                if (this instanceof F6V) {
                                                                    return ECK.A14(((H3W) C32394FEw.A00((C32394FEw) obj, 8)).messageMetadata, ((F6V) this).A07);
                                                                }
                                                                if (!(this instanceof F6K)) {
                                                                    if (this instanceof F6C) {
                                                                        return ECK.A14(((C35819H3j) C32394FEw.A00((C32394FEw) obj, 26)).messageMetadata, ((F6C) this).A07);
                                                                    }
                                                                    if (this instanceof C32206F5l) {
                                                                        return A0R(((C32206F5l) this).A03, A0M(obj));
                                                                    }
                                                                    if (this instanceof F6J) {
                                                                        return A0R(((F6J) this).A07, (H5C) C32394FEw.A00((C32394FEw) obj, 2));
                                                                    }
                                                                    if (!(this instanceof C32200F5f) && !(this instanceof C32205F5k)) {
                                                                        if (this instanceof C32212F5r) {
                                                                            ((C32212F5r) this).A03.get();
                                                                            return A0T(((C35783H1z) C32393FEv.A00((C32393FEv) obj, 17)).threadKey.threadFbId);
                                                                        }
                                                                        if (this instanceof F6O) {
                                                                            F6O f6o = (F6O) this;
                                                                            C35502GtR c35502GtR = new C35502GtR(f6o.A00, (H30) C32394FEw.A00((C32394FEw) obj, 32));
                                                                            if (c35502GtR.B16() != null) {
                                                                                f6o.A07.get();
                                                                                return A0T(c35502GtR.BIq());
                                                                            }
                                                                        } else if (!(this instanceof F6B)) {
                                                                            if (this instanceof C32204F5j) {
                                                                                return A0R(((C32204F5j) this).A03, A0O(obj));
                                                                            }
                                                                            if (this instanceof F6F) {
                                                                                F6F f6f = (F6F) this;
                                                                                C35847H4l c35847H4l = (C35847H4l) C32393FEv.A00((C32393FEv) obj, 67);
                                                                                if (c35847H4l.threadKey != null) {
                                                                                    return ECK.A15(c35847H4l.threadKey, ECJ.A0O(f6f.A07));
                                                                                }
                                                                            } else if (!(this instanceof F6Y)) {
                                                                                if (this instanceof F6S) {
                                                                                    return A0R(((F6S) this).A03, A0N(obj));
                                                                                }
                                                                                if (!(this instanceof F6I) && !(this instanceof F6P)) {
                                                                                    if (this instanceof C32211F5q) {
                                                                                        C32211F5q c32211F5q = (C32211F5q) this;
                                                                                        H15 h15 = (H15) C32393FEv.A00((C32393FEv) obj, 105);
                                                                                        if (h15 != null && (c35827H3r = h15.threadKey) != null) {
                                                                                            return ECK.A15(c35827H3r, c32211F5q.A04);
                                                                                        }
                                                                                    } else if (!(this instanceof F64) && !(this instanceof C32199F5e) && !(this instanceof F63) && !(this instanceof F62)) {
                                                                                        if (this instanceof C32196F5b) {
                                                                                            return ECK.A14(((C35809H2z) C32394FEw.A00((C32394FEw) obj, 33)).deltaNewMessage.messageMetadata, ((C32196F5b) this).A01);
                                                                                        }
                                                                                        if (!(this instanceof F6W) && !(this instanceof C32210F5p) && !(this instanceof F61) && !(this instanceof F6A)) {
                                                                                            if (this instanceof F6N) {
                                                                                                F6N f6n = (F6N) this;
                                                                                                C32394FEw c32394FEw4 = (C32394FEw) obj;
                                                                                                Boolean bool2 = ((H3Z) C32394FEw.A00(c32394FEw4, 17)).messageMetadata.skipBumpThread;
                                                                                                if (bool2 == null || !bool2.booleanValue()) {
                                                                                                    return ECK.A14(((H3Z) C32394FEw.A00(c32394FEw4, 17)).messageMetadata, f6n.A09);
                                                                                                }
                                                                                            } else if (!(this instanceof C32209F5o) && !(this instanceof C32208F5n) && !(this instanceof F60) && !(this instanceof C32195F5a)) {
                                                                                                if (this instanceof F5Z) {
                                                                                                    F6O f6o2 = (F6O) ((F5Z) this).A01.get();
                                                                                                    C35504GtT c35504GtTA0L = A0L((C32393FEv) obj);
                                                                                                    if (c35504GtTA0L.A00.messageMetadata.actorFbid != null) {
                                                                                                        f6o2.A07.get();
                                                                                                        return A0T(c35504GtTA0L.BIq());
                                                                                                    }
                                                                                                } else if (!(this instanceof C32220F5z)) {
                                                                                                    C32393FEv c32393FEv3 = (C32393FEv) obj;
                                                                                                    C24750yX.A0G(c32393FEv3, 0);
                                                                                                    return ECK.A15(((C35832H3w) C32393FEv.A00(c32393FEv3, 66)).threadKey, (GQV) C273418w.A0D(((C32203F5i) this).A03));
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
        return RegularImmutableSet.A05;
    }

    public void A0d(C34199GCc c34199GCc) {
        if (this instanceof F5L) {
            F5L f5l = (F5L) this;
            H59 h59 = (H59) C32394FEw.A00((C32394FEw) c34199GCc.A02, 19);
            C82823sl c82823sl = f5l.A04;
            ThreadKey threadKeyA01 = f5l.A06.A01(h59.threadKey);
            long jLongValue = h59.actionTimestampMs.longValue();
            C24750yX.A0G(threadKeyA01, 1);
            c82823sl.A01.A0C("read_receipt_received", C82863sq.A00("thread_fbid", C18O.A0g(threadKeyA01), "user_fbid", AbstractC93734aB.A15(threadKeyA01), "timestamp", String.valueOf(jLongValue)));
            return;
        }
        if (this instanceof F5J) {
            F5J f5j = (F5J) this;
            C35810H3a c35810H3a = (C35810H3a) C32394FEw.A00((C32394FEw) c34199GCc.A02, 25);
            ThreadKey threadKeyA012 = f5j.A0C.A01(c35810H3a.threadKey);
            C82823sl c82823sl2 = f5j.A09;
            long j = c34199GCc.A00;
            List list = c35810H3a.messageIds;
            long jLongValue2 = c35810H3a.deliveredWatermarkTimestampMs.longValue();
            C24750yX.A0G(threadKeyA012, 0);
            HashMap mapA0w = AnonymousClass001.A0w();
            C82823sl.A06(threadKeyA012, mapA0w);
            mapA0w.put("sequence_id", String.valueOf(j));
            if (list != null) {
                mapA0w.put("message_id", new Joiner(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).join(list));
            }
            mapA0w.put("watermark_timestamp", String.valueOf(jLongValue2));
            c82823sl2.A01.A0C("delivery_receipt_received", mapA0w);
        }
    }

    public boolean A0e(C34199GCc c34199GCc) {
        if (!(this instanceof F5F) && !(this instanceof F5Y) && !(this instanceof F5M) && !(this instanceof F5W) && !(this instanceof F5E) && !(this instanceof F5L) && !(this instanceof F58) && !(this instanceof F5K) && !(this instanceof F5I) && !(this instanceof F5V) && !(this instanceof F5J)) {
            if (this instanceof F5N) {
                F5N f5n = (F5N) this;
                H0Z h0zA00 = F5N.A00((C32394FEw) c34199GCc.A02);
                for (int i = 0; i < h0zA00.deltas.size(); i++) {
                    C32393FEv c32393FEv = (C32393FEv) h0zA00.deltas.get(i);
                    if (!f5n.A00.A00(c32393FEv).A0e(new C34199GCc(c34199GCc.A01, c32393FEv, c34199GCc.A00))) {
                        return false;
                    }
                }
            } else if (!(this instanceof F5T) && !(this instanceof F6X) && !(this instanceof C32207F5m) && !(this instanceof C32219F5y) && !(this instanceof C32198F5d) && !(this instanceof C32218F5x) && !(this instanceof F6T) && !(this instanceof F6Q) && !(this instanceof F6U) && !(this instanceof C32197F5c) && !(this instanceof F69) && !(this instanceof F68) && !(this instanceof F6M) && !(this instanceof F6H) && !(this instanceof C32217F5w) && !(this instanceof C32216F5v) && !(this instanceof F6G) && !(this instanceof F6R) && !(this instanceof C32202F5h) && !(this instanceof F6L) && !(this instanceof F67) && !(this instanceof F6E) && !(this instanceof F66) && !(this instanceof C32215F5u) && !(this instanceof F6D) && !(this instanceof C32214F5t) && !(this instanceof C32213F5s) && !(this instanceof F65)) {
                if (this instanceof F6V) {
                    return !F6V.A00((F6V) this, (C32394FEw) c34199GCc.A02);
                }
                if (!(this instanceof F6K) && !(this instanceof F6C) && !(this instanceof C32206F5l) && !(this instanceof F6J) && !(this instanceof C32200F5f) && !(this instanceof C32205F5k) && !(this instanceof F6B) && !(this instanceof C32204F5j) && !(this instanceof F6F) && !(this instanceof F6Y) && !(this instanceof F6S) && !(this instanceof F6I) && !(this instanceof C32211F5q) && !(this instanceof F64) && !(this instanceof C32199F5e) && !(this instanceof F63) && !(this instanceof F62) && !(this instanceof C32196F5b) && !(this instanceof F6W)) {
                    if (this instanceof F61) {
                        H5K h5k = (H5K) C32394FEw.A00((C32394FEw) c34199GCc.A02, 40);
                        return (h5k.recipientFbId == null || h5k.action == null) ? false : true;
                    }
                    if (!(this instanceof F6A) && !(this instanceof F6N) && !(this instanceof C32209F5o) && !(this instanceof C32208F5n) && !(this instanceof F60) && !(this instanceof C32195F5a) && !(this instanceof C32220F5z) && !(this instanceof C32203F5i)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean A0f(Object obj) {
        boolean z;
        Parcelable parcelableA09;
        if (this instanceof F5Y) {
            return F5Y.A00((C32394FEw) obj);
        }
        if (this instanceof F6R) {
            F6R f6r = (F6R) this;
            FbUserSession fbUserSession = f6r.A00;
            H23 h23 = (H23) C32393FEv.A00((C32393FEv) obj, 58);
            C101054ni c101054niA0W = ECK.A0W(fbUserSession);
            ThreadKey threadKeyA01 = f6r.A02.A01(h23.threadKey);
            z = false;
            parcelableA09 = c101054niA0W.A0G(threadKeyA01, 0).A05;
        } else {
            if (this instanceof C32202F5h) {
                return C18O.A1W(((H34) C32394FEw.A00((C32394FEw) obj, 13)).action, EnumC32564FPo.ACTION_UNARCHIVED);
            }
            if (!(this instanceof F6L)) {
                if (this instanceof F6V) {
                    return F6V.A00((F6V) this, (C32394FEw) obj);
                }
                if (this instanceof F6K) {
                    F6K f6k = (F6K) this;
                    H3H h3h = (H3H) C32394FEw.A00((C32394FEw) obj, 9);
                    long jLongValue = h3h.leftParticipantFbId.longValue();
                    ThreadKey threadKeyA012 = f6k.A09.A01(h3h.messageMetadata.threadKey);
                    C1OF c1ofA0e = ECF.A0e(f6k.A04);
                    Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.ACTION_THREAD_PARTICIPANT_LEFT_GROUP");
                    intentA08.putExtra("participant_id", jLongValue);
                    intentA08.putExtra("thread_key", threadKeyA012);
                    C1OF.A02(intentA08, c1ofA0e);
                    return f6k.A0A.equals(String.valueOf(jLongValue));
                }
                if (this instanceof F5S) {
                    F5S f5s = (F5S) this;
                    H1B h1b = (H1B) C32393FEv.A00((C32393FEv) obj, 27);
                    f5s.A02.get();
                    ThreadKey threadKeyA00 = C868742j.A00(h1b.threadFbid.longValue());
                    Boolean bool = h1b.isLazy;
                    return bool == null || !bool.booleanValue() || F5S.A00(threadKeyA00, f5s);
                }
                if (this instanceof F5X) {
                    return F5X.A01((F5X) this, (C32394FEw) obj);
                }
                if (!(this instanceof F5N)) {
                    return false;
                }
                F5N f5n = (F5N) this;
                for (C32393FEv c32393FEv : F5N.A00((C32394FEw) obj).deltas) {
                    if (f5n.A00.A00(c32393FEv).A0f(c32393FEv)) {
                        return true;
                    }
                }
                return false;
            }
            F6L f6l = (F6L) this;
            H3Q h3qA0P = A0P(obj);
            ThreadKey threadKeyA013 = f6l.A0A.A01(h3qA0P.messageMetadata.threadKey);
            String strValueOf = String.valueOf(h3qA0P.messageMetadata.offlineThreadingId);
            z = false;
            if (f6l.A03.A03(threadKeyA013, strValueOf) != null) {
                return false;
            }
            parcelableA09 = f6l.A05.A09(strValueOf);
        }
        if (parcelableA09 == null) {
            return true;
        }
        return z;
    }
}
