package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.threadviewbutton.BuyerViewCatalogButton;
import com.facebook.messaging.communitymessaging.plugins.adminactions.admodremovemessagecta.AdmodRemoveMessageCtaImplementation;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.dataload.BiimThreadActionSystemDataLoader;
import com.facebook.messaging.presence.plugins.core.communitythreadsubtitledata.CommunityPresenceThreadSubtitleData;
import com.facebook.messaging.publicchats.plugins.threadview.joinaspagehintcard.JoinAsPageForJoinedChannelHintCardImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.threadpreviewhintcard.PublicChannelsThreadPreviewHintCardImplementation;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.sharedalbum.plugins.adminmessagecta.SharedAlbumAdminMessageCta;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.orca.mca.MailboxOrca$ThreadViewDataObserverCallback;
import com.facebook.stickers.model.StickerCapabilities;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* renamed from: X.8rO */
/* loaded from: classes5.dex */
public final class C187208rO implements MailboxCallback {

    /* renamed from: $t */
    public final int f479$t;
    public final Object A00;

    @NeverInline
    public C187208rO(Object obj, int i) {
        this.f479$t = i;
        this.A00 = obj;
    }

    public static void A00(Object obj, Object obj2) {
        BTR btr;
        C207419st c207419st;
        AbstractC38141kx abstractC38141kxA0G;
        C9YZ c9yz;
        MailboxNullable mailboxNullable = (MailboxNullable) obj2;
        AnonymousClass794 anonymousClass794 = (AnonymousClass794) ((C187208rO) obj).A00;
        C24750yX.A0F(mailboxNullable);
        ECS ecs = (ECS) mailboxNullable.value;
        if (ecs == null) {
            btr = new BTR((List) null, 3);
        } else {
            C37991kY c37991kYA00 = C37991kY.A00();
            C066307b c066307bA09 = AbstractC066207a.A09(0, C18N.A04(ecs));
            ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
            Iterator it = c066307bA09.iterator();
            while (it.hasNext()) {
                int iA00 = ((AbstractC09700Me) it).A00();
                String string = ecs.mResultSet.getString(iA00, 7);
                if (string == null || (abstractC38141kxA0G = c37991kYA00.A0F(string).A0G("quick_reply")) == null) {
                    C9YZ c9yz2 = C9YZ.A0F;
                    c207419st = new C207419st();
                    c207419st.A00 = c9yz2;
                    c207419st.A02 = null;
                    c207419st.A01 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0G.A0G("payload");
                    String strA0J = C0FA.A0J(abstractC38141kxA0G2, null);
                    C9YZ[] c9yzArrValues = C9YZ.values();
                    int length = c9yzArrValues.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            c9yz = C9YZ.A0F;
                            break;
                        }
                        c9yz = c9yzArrValues[i];
                        if (C24750yX.areEqual(c9yz.type, strA0J)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    C9YZ c9yz3 = C9YZ.A0F;
                    if (c9yz == c9yz3) {
                        try {
                            c9yz = C0FA.A0L(c37991kYA00.A0F(C0FA.A0J(abstractC38141kxA0G2, null)).A0G("is_proactive_nudge"), false) ? C9YZ.A06 : c9yz3;
                        } catch (C79393mV unused) {
                            c9yz = c9yz3;
                        }
                    }
                    String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0G, "label", null);
                    String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0G, "id", null);
                    c207419st = new C207419st();
                    c207419st.A00 = c9yz;
                    c207419st.A02 = strA0q;
                    c207419st.A01 = strA0q2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                long j = ecs.mResultSet.getLong(iA00, 2);
                String string2 = ecs.mResultSet.getString(iA00, 4);
                C24750yX.A0C(string2);
                arrayListA1R.add(new C194929Hh(null, null, c207419st.A00, Long.valueOf(ecs.mResultSet.getLong(iA00, 3)), string2, ecs.mResultSet.getString(iA00, 13), c207419st.A02, c207419st.A01, null, 832, j));
            }
            btr = new BTR(arrayListA1R, 2);
        }
        anonymousClass794.A09(btr);
    }

    public static void A01(Object obj, Object obj2) throws NumberFormatException {
        C187208rO c187208rO = (C187208rO) obj;
        if (!AnonymousClass001.A1U(obj2)) {
            C18960nH.A0E("MSGBloksComponentsMessageLoader", AbstractC76793hO.A00(310));
            return;
        }
        final C200719fh c200719fh = (C200719fh) c187208rO.A00;
        C37771kB c37771kB = (C37771kB) C273418w.A0D(c200719fh.A04);
        C273418w.A0G(c200719fh.A05);
        boolean zA1X = C18N.A1X(C1OH.A00((C1OH) C273418w.A0D(c200719fh.A05)), 36322439638043522L);
        final ThreadKey threadKey = c200719fh.A07;
        String strA0n = AbstractC93744aC.A0n(threadKey);
        boolean zA1X2 = C18N.A1X(C1OH.A00((C1OH) C273418w.A0D(c200719fh.A05)), 36314700108145330L);
        final String str = c200719fh.A0B;
        FbUserSession fbUserSession = c200719fh.A02;
        final C208029u8 c208029u8 = c200719fh.A01;
        MailboxOrca$ThreadViewDataObserverCallback mailboxOrca$ThreadViewDataObserverCallback = new MailboxOrca$ThreadViewDataObserverCallback() { // from class: X.9TW
            @Override // com.facebook.orca.mca.MailboxOrca$ThreadViewDataObserverCallback
            public void callback(C112335Oa c112335Oa, C112345Ob c112345Ob, C112355Oc c112355Oc, C112365Od c112365Od, C112375Oe c112375Oe, C112385Of c112385Of, long j, long j2, int i, int i2, C5SJ c5sj, C5Xf c5Xf, C112395Og c112395Og, C180768er c180768er, Number number, Number number2, Number number3, String str2) {
                C200719fh c200719fh2 = c200719fh;
                C2N5 c2n5A08 = c200719fh2.A09.A08(C5SN.A00(c112375Oe, c112395Og, c112355Oc, c112345Ob, c112385Of, c112335Oa, c5Xf, c5sj), null);
                AbstractMsysMessagesCollectionTranslator abstractMsysMessagesCollectionTranslator = c200719fh2.A08;
                ThreadKey threadKey2 = threadKey;
                ThreadSummary threadSummary = c2n5A08.A00;
                Capabilities capabilities = threadSummary.A13;
                ImmutableMap immutableMap = c2n5A08.A02;
                Boolean boolValueOf = Boolean.valueOf(threadSummary.A2W);
                EnumC52332Tp enumC52332Tp = threadSummary.A0U;
                C02M.A05("MessagesCollection.translateFromQueryResult", 997557398);
                try {
                    MessagesCollection messagesCollectionA04 = AbstractMsysMessagesCollectionTranslator.A04(enumC52332Tp, threadKey2, abstractMsysMessagesCollectionTranslator, c112385Of, c180768er, capabilities, boolValueOf, number, null, immutableMap, i, i2);
                    C02M.A00(483858829);
                    if (messagesCollectionA04 == null) {
                        C18960nH.A0N("MSGBloksComponentsMessageBubbleRenderUnit", "Failed to load message: %s", str);
                        return;
                    }
                    C208029u8 c208029u82 = c208029u8;
                    C1CI c1ciA0N = AbstractC165627oS.A0N();
                    C118825ig c118825ig = c208029u82.A04;
                    FbUserSession fbUserSession2 = c208029u82.A03;
                    long j3 = c208029u82.A00;
                    String str3 = c208029u82.A06;
                    c1ciA0N.A06(new RunnableC21657AVd(c208029u82.A01, c208029u82.A02, fbUserSession2, messagesCollectionA04, threadSummary, c118825ig, c208029u82.A05, str3, j3));
                } catch (Throwable th) {
                    C02M.A00(1741391651);
                    throw th;
                }
            }
        };
        C273418w.A0G(c200719fh.A05);
        boolean zA02 = ((C1OH) C273418w.A0D(c200719fh.A05)).A02(threadKey);
        boolean zA01 = ((C1OH) C273418w.A0D(c200719fh.A05)).A01();
        C273418w.A0G(c200719fh.A05);
        Long.parseLong(((FbUserSessionImpl) fbUserSession).A02);
        c37771kB.A00(mailboxOrca$ThreadViewDataObserverCallback, null, null, AbstractC84463wF.A01(), strA0n, str, String.valueOf(C18O.A03(threadKey)), 0, 1, 0, -1L, true, zA1X, true, true, true, false, false, false, false, true, false, false, false, true, zA1X2, false, zA02, zA01, AbstractC112195Nk.A00(fbUserSession).Ac4(54324717749796981L), false, false).addResultCallback(C273418w.A0E(c200719fh.A06), new C187208rO(c200719fh, 0));
    }

    public static void A02(Object obj, Object obj2) {
        String str;
        C187208rO c187208rO = (C187208rO) obj;
        MailboxNullable mailboxNullable = (MailboxNullable) obj2;
        C24750yX.A0G(mailboxNullable, 0);
        ECS ecs = (ECS) mailboxNullable.value;
        if (ecs != null) {
            BuyerViewCatalogButton buyerViewCatalogButton = (BuyerViewCatalogButton) c187208rO.A00;
            if (C18N.A04(ecs) > 0) {
                long j = ecs.mResultSet.getLong(0, 1);
                C48c c48cA0A = C273418w.A0A(buyerViewCatalogButton.A02);
                C28051Cd c28051Cd = buyerViewCatalogButton.A08;
                User user = buyerViewCatalogButton.A07.A05;
                if (user == null || (str = user.A17) == null) {
                    str = XplatRemoteAsset.UNKNOWN;
                }
                c48cA0A.CkB(C18O.A0K(c28051Cd, str), j);
                c48cA0A.commit();
            }
        }
    }

    public static void A03(Object obj, Object obj2) {
        C187208rO c187208rO = (C187208rO) obj;
        ECS ecs = (ECS) ((MailboxNullable) obj2).value;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (ecs != null) {
            int iA04 = C18N.A04(ecs);
            for (int i = 0; i < iA04; i++) {
                int i2 = AvatarAudioMessagePose.A0J;
                int integer = ecs.mResultSet.getInteger(i, 0);
                String string = ecs.mResultSet.getString(i, 2);
                C24750yX.A0C(string);
                String string2 = ecs.mResultSet.getString(i, 3);
                String string3 = ecs.mResultSet.getString(i, 6);
                C24750yX.A0C(string3);
                String string4 = ecs.mResultSet.getString(i, 7);
                String string5 = ecs.mResultSet.getString(i, 22);
                C24750yX.A0C(string5);
                long j = ecs.mResultSet.getLong(i, 23);
                String string6 = ecs.mResultSet.getString(i, 14);
                C24750yX.A0C(string6);
                String string7 = ecs.mResultSet.getString(i, 10);
                C24750yX.A0C(string7);
                arrayListA0t.add(new AvatarAudioMessagePose(string, string2, string3, string4, string5, string6, string7, ecs.mResultSet.getString(i, 18), integer, j));
            }
        }
        C209609xw c209609xw = ((C205629pD) c187208rO.A00).A00;
        c209609xw.A03.post(new RunnableC21560ARk(c209609xw, arrayListA0t));
    }

    public static void A04(Object obj, Object obj2) {
        int readHoldCount;
        Long lValueOf;
        C187208rO c187208rO = (C187208rO) obj;
        MailboxNullable mailboxNullable = (MailboxNullable) obj2;
        ECS ecs = (ECS) mailboxNullable.value;
        int i = 0;
        int iA04 = ecs != null ? C18N.A04(ecs) : 0;
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C77573iz c77573iz = (C77573iz) c187208rO.A00;
        AnonymousClass289 anonymousClass289 = C77573iz.A0H;
        ReentrantReadWriteLock reentrantReadWriteLock = c77573iz.A0G;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        for (int i2 = 0; i2 < iA04; i2++) {
            try {
                C9TM c9tm = (C9TM) mailboxNullable.value;
                if (c9tm != null && (lValueOf = Long.valueOf(c9tm.mResultSet.getLong(i2, 0))) != null && c77573iz.A0B.containsKey(lValueOf)) {
                    linkedHashSetA1B.add(lValueOf);
                }
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        }
        lock.unlock();
        ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i3 = 0; i3 < readHoldCount; i3++) {
                lock2.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Set set = c77573iz.A0E;
            C77573iz.A01(c77573iz, arrayListA0t, linkedHashSetA1B, set);
            C77573iz.A01(c77573iz, arrayListA0t, set, linkedHashSetA1B);
            set.clear();
            set.addAll(linkedHashSetA1B);
            Function1 function1 = c77573iz.A02;
            if (function1 != null) {
                function1.invoke(arrayListA0t);
            }
        } finally {
            while (i < readHoldCount) {
                lock2.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public static void A05(Object obj, Object obj2) {
        BTR btr;
        MailboxNullable mailboxNullable = (MailboxNullable) obj2;
        C9WP c9wp = (C9WP) ((C187208rO) obj).A00;
        if (c9wp.A03.get()) {
            return;
        }
        C24750yX.A0F(mailboxNullable);
        ECS ecs = (ECS) mailboxNullable.value;
        if (ecs == null || C18N.A04(ecs) == 0) {
            btr = new BTR((List) null, 3);
        } else {
            C066307b c066307bA09 = AbstractC066207a.A09(0, C18N.A04(ecs));
            ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
            Iterator it = c066307bA09.iterator();
            while (it.hasNext()) {
                int iA00 = ((AbstractC09700Me) it).A00();
                long integer = ecs.mResultSet.getInteger(iA00, 0);
                String string = ecs.mResultSet.getString(iA00, 2);
                C24750yX.A0C(string);
                arrayListA1R.add(new C194929Hh(null, null, C24750yX.areEqual(AbstractC93734aB.A16(ecs, iA00, 5), "marketplace_genai_quick_reply") ? C9YZ.A08 : C9YZ.A09, null, string, null, null, ecs.mResultSet.getString(iA00, 5), null, 984, integer));
            }
            c9wp.A03.set(true);
            btr = new BTR(arrayListA1R, 2);
        }
        c9wp.A09(btr);
    }

    public static void A06(Object obj, Object obj2) {
        Capabilities capabilities;
        C5RU c5ru = (C5RU) obj2;
        PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation = (PublicChannelsThreadPreviewHintCardImplementation) ((C187208rO) obj).A00;
        C179708cY c179708cY = (C179708cY) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A06);
        ThreadSummary threadSummary = publicChannelsThreadPreviewHintCardImplementation.A09;
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        c179708cY.A07(threadKey, "attempt_to_join_channel_ended");
        C135196Vp c135196Vp = publicChannelsThreadPreviewHintCardImplementation.A0B;
        if (c135196Vp != null) {
            c135196Vp.A00.A00 = false;
        }
        if (c5ru.A00 != 0) {
            ((C179708cY) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A06)).A02();
            ((C179708cY) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A06)).A0D(false, c5ru.A02);
            return;
        }
        if (C2TH.A07(threadSummary)) {
            C22369AkV.A00.A0A(threadKey.A04, PublicChannelsThreadPreviewHintCardImplementation.A01(publicChannelsThreadPreviewHintCardImplementation));
        }
        C273418w.A0E(publicChannelsThreadPreviewHintCardImplementation.A08).execute(new RunnableC21506APi(publicChannelsThreadPreviewHintCardImplementation));
        ((C179708cY) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A06)).A07(threadKey, "joining_channel_started");
        ((C179708cY) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A06)).A0D(true, null);
        ThreadSummary threadSummary2 = publicChannelsThreadPreviewHintCardImplementation.A09;
        if (threadSummary2 == null || (capabilities = threadSummary2.A13) == null || !capabilities.A00(254)) {
            return;
        }
        ((C209339xO) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A07)).A00 = true;
    }

    public static void A07(Object obj, Object obj2) {
        C1CI c1ci;
        Runnable runnable;
        C187208rO c187208rO = (C187208rO) obj;
        ECS ecs = (ECS) ((MailboxNullable) obj2).value;
        if (ecs != null) {
            ecs.mResultSet.getCount();
            C52702Wk c52702Wk = (C52702Wk) c187208rO.A00;
            if (C18N.A04(ecs) > 0) {
                final Activity activityA0D = ((C1GO) c52702Wk.A01.get()).A0D();
                for (int i = 0; i < C18N.A04(ecs); i++) {
                    String string = ecs.mResultSet.getString(i, 6);
                    if (string == null || !string.equals("noop")) {
                        final String string2 = ecs.mResultSet.getString(i, 3);
                        final String string3 = ecs.mResultSet.getString(i, 4);
                        if (string3 != null) {
                            if (string2 == null || activityA0D == null) {
                                final Context contextA00 = FbInjector.A00();
                                c1ci = (C1CI) c52702Wk.A00.get();
                                runnable = new Runnable() { // from class: X.ARt
                                    public static final String __redex_internal_original_name = "MsysUserVisibleErrorNotificationHandler$$ExternalSyntheticLambda1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        AbstractC165607oQ.A1G(contextA00, string3, 1);
                                    }
                                };
                            } else {
                                final C93784aG c93784aG = (C93784aG) AbstractC272018e.A05(68401);
                                c1ci = (C1CI) c52702Wk.A00.get();
                                runnable = new Runnable() { // from class: X.AUg
                                    public static final String __redex_internal_original_name = "MsysUserVisibleErrorNotificationHandler$$ExternalSyntheticLambda0";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Activity activity = activityA0D;
                                        C93784aG c93784aG2 = c93784aG;
                                        String str = string2;
                                        String str2 = string3;
                                        if (activity.isFinishing() || activity.isDestroyed()) {
                                            return;
                                        }
                                        try {
                                            C23061AwO c23061AwOA04 = c93784aG2.A04(activity);
                                            c23061AwOA04.A0P(str);
                                            c23061AwOA04.A0J(str2);
                                            c23061AwOA04.A0K(true);
                                            c23061AwOA04.A0C(null, 2132029486);
                                            c23061AwOA04.A03();
                                        } catch (IllegalStateException e) {
                                            C18960nH.A0I("MsysUserVisibleErrorNotificationHandler", "Failed to show alert dialog, falling back to toast", e);
                                            AbstractC165607oQ.A1G(FbInjector.A00(), str2, 1);
                                        }
                                    }
                                };
                            }
                            c1ci.A06(runnable);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A08(Object obj, Object obj2) {
        Uri uriA04;
        Uri uriA042;
        C187208rO c187208rO = (C187208rO) obj;
        MailboxNullable mailboxNullable = (MailboxNullable) obj2;
        C24750yX.A0G(mailboxNullable, 0);
        ECS ecs = (ECS) mailboxNullable.value;
        if (ecs == null || C18N.A04(ecs) <= 0) {
            return;
        }
        StickerCapabilities stickerCapabilitiesA00 = AbstractC1718680i.A00();
        String string = ecs.mResultSet.getString(0, 8);
        C143476nB c143476nB = new C143476nB();
        if (ecs.mResultSet.getString(0, 4) != null) {
            try {
                uriA04 = C0C4.A04(AbstractC93734aB.A16(ecs, 0, 4));
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 == null) {
                uriA04 = Uri.EMPTY;
            }
        }
        c143476nB.A08 = uriA04;
        c143476nB.A03(stickerCapabilitiesA00);
        c143476nB.A0F = "";
        String strValueOf = String.valueOf(ecs.mResultSet.getLong(0, 0));
        C24750yX.A0G(strValueOf, 0);
        c143476nB.A0D = strValueOf;
        c143476nB.A0E = ecs.mResultSet.getString(0, 21);
        if (string != null) {
            try {
                uriA042 = C0C4.A04(string);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            if (uriA042 == null) {
                uriA042 = Uri.EMPTY;
            }
        }
        c143476nB.A01 = uriA042;
        ((InterfaceC22145AgV) c187208rO.A00).C5M(c143476nB.A00());
    }

    public static void A09(Object obj, Object obj2) {
        SharedPreferences.Editor editorRemove;
        C187208rO c187208rO = (C187208rO) obj;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ECS ecs = (ECS) ((MailboxNullable) obj2).value;
        String strA00 = ECE.A00(210);
        String strA002 = ECE.A00(209);
        if (ecs != null) {
            int iA04 = C18N.A04(ecs);
            for (int i = 0; i < iA04; i++) {
                hashSetA0x.add(String.valueOf(ecs.mResultSet.getLong(i, 0)));
            }
            if (hashSetA0x.isEmpty()) {
                return;
            }
            SharedPreferences sharedPreferences = (SharedPreferences) c187208rO.A00;
            sharedPreferences.edit().putStringSet(strA002, hashSetA0x).apply();
            editorRemove = sharedPreferences.edit().putInt(strA00, ecs.mResultSet.getInteger(0, 1));
        } else {
            SharedPreferences sharedPreferences2 = (SharedPreferences) c187208rO.A00;
            sharedPreferences2.edit().remove(strA002).apply();
            editorRemove = sharedPreferences2.edit().remove(strA00);
        }
        editorRemove.apply();
    }

    public static void A0A(Object obj, Object obj2) {
        C1O5 c1o5;
        Long l;
        C187208rO c187208rO = (C187208rO) obj;
        ECS ecs = (ECS) ((MailboxNullable) obj2).value;
        if (ecs == null) {
            C18960nH.A0F(C18M.A00(802), C18M.A00(1478));
            ((AbstractC63092tJ) C273418w.A0D(((C1O5) c187208rO.A00).A0H)).A0I("loadThreadRangesInfoV2_fetch_failed");
        } else {
            if (C18N.A04(ecs) <= 0 || (l = (c1o5 = (C1O5) c187208rO.A00).A00) == null || l.longValue() <= ecs.mResultSet.getLong(0, 7)) {
                return;
            }
            ((AbstractC63092tJ) C273418w.A0D(c1o5.A0H)).A0I("thread_ranges_updated");
            c1o5.A00 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:234:0x019f A[PHI: r2
      0x019f: PHI (r2v12 com.facebook.msys.mca.MailboxObservableImpl) = (r2v11 com.facebook.msys.mca.MailboxObservableImpl), (r2v15 com.facebook.msys.mca.MailboxObservableImpl) binds: [B:230:0x018f, B:227:0x017f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        Object obj2;
        AbstractC62992t9 abstractC62992t9;
        Object objValueOf;
        String str;
        MailboxObservableImpl mailboxObservableImpl;
        Object c9tg;
        ECS ecs;
        Function1 function1;
        BTN btn;
        switch (this.f479$t) {
            case 0:
                C5OS c5os = (C5OS) obj;
                C200719fh c200719fh = (C200719fh) this.A00;
                C24750yX.A0F(c5os);
                C5OS c5os2 = c200719fh.A0A;
                if (c5os2 != null) {
                    c5os2.DGk();
                    c200719fh.A0A = null;
                }
                c200719fh.A0A = c5os;
                break;
            case 1:
                A01(this, obj);
                break;
            case 2:
                A02(this, obj);
                break;
            case 3:
                ECS ecs2 = (ECS) obj;
                if (C18N.A04(ecs2) > 0) {
                    String string = ecs2.mResultSet.getString(0, 9);
                    Uri uriA04 = null;
                    if (string != null) {
                        try {
                            uriA04 = C0C4.A04(string);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                    ((AdmodRemoveMessageCtaImplementation) this.A00).A00(uriA04);
                    break;
                }
                break;
            case 4:
                A03(this, obj);
                break;
            case 5:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                Number number = (Number) mailboxNullable.value;
                if (number != null) {
                    ((C37781kC) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 65700)).A05(AFB.A00, number.longValue());
                    break;
                }
                break;
            case 6:
                ((Mailbox) obj).addStoredProcedureChangedListener(new C8u0(this.A00, 0));
                break;
            case 7:
                ECS ecs3 = (ECS) ((MailboxNullable) obj).value;
                if (ecs3 != null && C18N.A04(ecs3) != 0) {
                    ((InterfaceC09350Kg) this.A00).resumeWith(ecs3.mResultSet.getString(0, 9));
                    break;
                } else {
                    ((InterfaceC09350Kg) this.A00).resumeWith(null);
                    break;
                }
                break;
            case 8:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                String string2 = (mailboxNullable2 == null || (obj2 = mailboxNullable2.value) == null) ? null : obj2.toString();
                C03G c03g = (C03G) this.A00;
                if (string2 == null) {
                    string2 = "-1";
                }
                c03g.element = string2;
                break;
            case 9:
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                objValueOf = ((MailboxNullable) obj).value;
                abstractC62992t9.set(objValueOf);
                break;
            case 10:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable3, 0);
                Object obj3 = mailboxNullable3.value;
                int iIntValue = obj3 != null ? ((Number) obj3).intValue() : 0;
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                objValueOf = Integer.valueOf(iIntValue);
                abstractC62992t9.set(objValueOf);
                break;
            case 11:
                A0A(this, obj);
                break;
            case 12:
                A07(this, obj);
                break;
            case 13:
                boolean zA1U = AnonymousClass001.A1U(obj);
                InterfaceC22166Agu interfaceC22166Agu = (InterfaceC22166Agu) this.A00;
                if (interfaceC22166Agu != null) {
                    if (!zA1U) {
                        interfaceC22166Agu.CId("fetchMessagesPage error");
                        break;
                    } else {
                        interfaceC22166Agu.CIe();
                        break;
                    }
                }
                break;
            case 14:
                A09(this, obj);
                break;
            case 15:
                if (!AnonymousClass001.A1U(obj)) {
                    ((Handler) AbstractC272018e.A05(16396)).post(new RunnableC21502APe((AnonymousClass782) this.A00));
                    break;
                }
                break;
            case 16:
                A00(this, obj);
                break;
            case 17:
                A05(this, obj);
                break;
            case 18:
                MailboxObservableImpl mailboxObservableImpl2 = (MailboxObservableImpl) obj;
                C9WP c9wp = (C9WP) this.A00;
                c9wp.A04.set(mailboxObservableImpl2);
                mailboxObservableImpl2.addResultCallback(new C187208rO(c9wp, 17));
                break;
            case 19:
                BiimThreadActionSystemDataLoader biimThreadActionSystemDataLoader = (BiimThreadActionSystemDataLoader) this.A00;
                C273418w.A07(biimThreadActionSystemDataLoader.A04).A06(new RunnableC21571ARv(biimThreadActionSystemDataLoader, (MailboxNullable) obj));
                break;
            case 20:
                C9TD c9td = (C9TD) ((MailboxNullable) obj).value;
                if (c9td != null && C18N.A04(c9td) != 0) {
                    c9td.mResultSet.getLong(0, 0);
                    c9td.mResultSet.getLong(0, 1);
                    CommunityPresenceThreadSubtitleData communityPresenceThreadSubtitleData = (CommunityPresenceThreadSubtitleData) this.A00;
                    ((InterfaceC17960lN) C273418w.A0D(communityPresenceThreadSubtitleData.A03)).now();
                    C273418w.A07(communityPresenceThreadSubtitleData.A02).A04(new RunnableC21573ARx(communityPresenceThreadSubtitleData, c9td));
                    break;
                }
                break;
            case 21:
            case 23:
            default:
                if (((C5RU) obj).A00 == 0) {
                    ((C09Z) this.A00).A10();
                    break;
                }
                break;
            case 22:
                ((C200709fg) this.A00).A08 = (C1Uz) obj;
                break;
            case 24:
                C135196Vp c135196Vp = ((JoinAsPageForJoinedChannelHintCardImplementation) this.A00).A07;
                if (c135196Vp != null) {
                    c135196Vp.A00.A00 = false;
                    break;
                }
                break;
            case 25:
                if (((C5RU) obj).A00 == 0) {
                    PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation = (PublicChannelsThreadPreviewHintCardImplementation) this.A00;
                    C179708cY c179708cY = (C179708cY) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A06);
                    ThreadKey threadKey = publicChannelsThreadPreviewHintCardImplementation.A09.A0i;
                    C24750yX.A0C(threadKey);
                    c179708cY.A06(threadKey, "attempt_to_decline_invite_ended");
                }
                C179708cY c179708cY2 = (C179708cY) C273418w.A0D(((PublicChannelsThreadPreviewHintCardImplementation) this.A00).A06);
                C179708cY.A00(c179708cY2).markerAnnotate(947008942, "user_action", "declined_invite");
                C179708cY.A00(c179708cY2).markerEnd(947008942, (short) 2);
                break;
            case 26:
                A06(this, obj);
                break;
            case 27:
                MailboxNullable mailboxNullable4 = (MailboxNullable) obj;
                if (mailboxNullable4 != null && (ecs = (ECS) mailboxNullable4.value) != null) {
                    C2WE c2we = (C2WE) this.A00;
                    if (C18N.A04(ecs) > 0 && ecs.mResultSet.getLong(0, 1) != -1) {
                        c2we.A02(c2we.A0A);
                        break;
                    }
                }
                break;
            case 28:
                C24750yX.A0G(obj, 0);
                C78343kV.A03.A05("VoicemailRecordingControlsController", AnonymousClass001.A0Z(obj, "Audio Voicemail send result: ", AnonymousClass001.A0k()), new Object[0]);
                A5t.A00("AUDIO_ATTACHMENT_SEND_REQUESTED");
                str = "AUDIO_ATTACHMENT_SEND_RESULT";
                A5t.A01(str, obj.toString());
                ((C21077A1o) this.A00).A0D.invoke();
                break;
            case 29:
                C24750yX.A0G(obj, 0);
                C78343kV.A03.A05("VoicemailRecordingControlsController", AnonymousClass001.A0Z(obj, "Video Voicemail send result: ", AnonymousClass001.A0k()), new Object[0]);
                A5t.A00("VIDEO_ATTACHMENT_SEND_REQUESTED");
                str = "VIDEO_ATTACHMENT_SEND_RESULT";
                A5t.A01(str, obj.toString());
                ((C21077A1o) this.A00).A0D.invoke();
                break;
            case 30:
                ECS ecs4 = (ECS) obj;
                Long nullableLong = ecs4.mResultSet.getNullableLong(0, 11);
                if (nullableLong != null) {
                    long jLongValue = nullableLong.longValue();
                    SharedAlbumAdminMessageCta sharedAlbumAdminMessageCta = (SharedAlbumAdminMessageCta) this.A00;
                    C22470AmA c22470AmA = (C22470AmA) C273418w.A0D(sharedAlbumAdminMessageCta.A03);
                    ThreadKey threadKey2 = sharedAlbumAdminMessageCta.A06;
                    c22470AmA.A09(threadKey2, jLongValue);
                    C273418w.A0E(sharedAlbumAdminMessageCta.A04).execute(new ASV(new SharedAlbumArgs(threadKey2, C0RG.A01, ecs4.mResultSet.getString(0, 12), jLongValue), sharedAlbumAdminMessageCta));
                    break;
                }
                break;
            case 31:
                ((Mailbox) obj).removeStoredProcedureChangedListener(((C1XT) this.A00).A0F);
                break;
            case 32:
                if (!AnonymousClass001.A1U(obj)) {
                    function1 = (Function1) this.A00;
                    btn = new BTN(20, (Object) null, false);
                    function1.invoke(btn);
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                function1 = (Function1) this.A00;
                btn = new BTN((Integer) null, (DefaultConstructorMarker) null, 2, 20, zA1U2);
                function1.invoke(btn);
                break;
            case 34:
                A04(this, obj);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((MailboxCallback) this.A00).onCompletion(((Mailbox) obj).getAccountSession());
                break;
            case 36:
                CQLResultSet cQLResultSet = (CQLResultSet) obj;
                mailboxObservableImpl = ((AF6) this.A00).A03;
                c9tg = cQLResultSet != null ? new C9TG(cQLResultSet) : null;
                mailboxObservableImpl.setResult(new MailboxNullable(c9tg));
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                CQLResultSet cQLResultSet2 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((AF1) this.A00).A03;
                if (cQLResultSet2 != null) {
                    c9tg = new C9TI(cQLResultSet2);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(c9tg));
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                InterfaceC90664Ky interfaceC90664Ky = (InterfaceC90664Ky) obj;
                C24750yX.A0G(interfaceC90664Ky, 0);
                interfaceC90664Ky.DGk();
                Class<?> cls = interfaceC90664Ky.getClass();
                Map map = C08O.A03;
                C24750yX.A0G(cls, 1);
                AbstractC069208n.A01(cls);
                ((C4AO) this.A00).cancel();
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C5UA.A00(obj, (InterfaceC89424Fb) this.A00);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                A08(this, obj);
                break;
        }
    }
}
