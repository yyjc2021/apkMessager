package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.push.constants.PushProperty;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;

/* renamed from: X.52q */
/* loaded from: classes4.dex */
public final class C1073952q extends C79N implements CallerContextable {
    public static final String __redex_internal_original_name = "StellaMessageHandler";
    public InterfaceC76673fl A00;
    public static final Set A0F = new HashSet(Arrays.asList(C2A9.A0N));
    public static final Set A0C = new HashSet(Arrays.asList("image", "gif"));
    public static final Set A0D = new HashSet(Arrays.asList("image", "gif", "video", "sticker"));
    public static final ImmutableList A0E = ImmutableList.m414of((Object) C2d6.A05, (Object) C2d6.A04, (Object) C2d6.A03, (Object) C2d6.A02);
    public final C1074252t A0A = new C1074252t((C1074052r) C1Y5.A00("com_facebook_messaging_stella_plugins_interfaces_incomingmessageconfig_IncomingMessageConfigInterfaceSpec", "IncomingMessageConfig", new Object[0]));
    public final C0M4 A08 = new C271918d((InterfaceC76673fl) null, 100746);
    public final C0M4 A05 = C273518x.A00(131091);
    public final C0M4 A03 = new C271918d((InterfaceC76673fl) null, 66026);
    public final C0M4 A06 = new C271918d((InterfaceC76673fl) null, 99300);
    public final C0M4 A0B = new C271918d((InterfaceC76673fl) null, 67063);
    public final C0M4 A04 = new C271918d((InterfaceC76673fl) null, 69554);
    public final C0M4 A09 = new C271918d((InterfaceC76673fl) null, 100334);
    public final C0M4 A07 = new C271918d((InterfaceC76673fl) null, 67062);
    public final C0M4 A02 = new C271818c(16422);
    public final C0M4 A01 = new C271818c(100316);

    public C1073952q(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int A00(Message message, C1073952q c1073952q) {
        if (c1073952q.A06(((C209239xC) c1073952q.A04.get()).A01(message))) {
            ImmutableList immutableList = message.A10;
            if (!immutableList.isEmpty()) {
                if (((Attachment) immutableList.get(0)).A04 == EnumC55002cn.AUDIO) {
                    return Math.min(500, (Math.max(0, (r2.A05.A01 - 1) / 10) + 1) * 10);
                }
            }
        }
        return 0;
    }

    public static ListenableFuture A01(FbUserSession fbUserSession, ThreadKey threadKey, C1073952q c1073952q) {
        C112715Pz c112715Pz = new C112715Pz((C4GJ) C1C7.A03(c1073952q.A00, fbUserSession, 16585));
        SettableFuture settableFutureA0f = C18N.A0f();
        if (!threadKey.A15()) {
            return C1E6.A09(AbstractC93744aC.A0n(threadKey));
        }
        c112715Pz.A01(null, threadKey.A0x()).addResultCallback(new C30190ECh(c1073952q, settableFutureA0f, 7));
        return settableFutureA0f;
    }

    public static void A02(FbUserSession fbUserSession, Message message, ParticipantInfo participantInfo, ThreadKey threadKey, ThreadSummary threadSummary, C1073952q c1073952q, String str, String str2, String str3, long j) {
        ListenableFuture listenableFutureA01;
        C4LW c35955H8t;
        if (threadKey.A1C()) {
            InterfaceC76673fl interfaceC76673fl = c1073952q.A00;
            Integer num = C1C7.A00;
            C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSession, 16775);
            C113085Ry c113085RyA02 = ((C5Rw) c1073952q.A06.get()).A02(threadKey);
            c113085RyA02.A02 = true;
            c113085RyA02.A03 = true;
            c113085RyA02.A01 = CallerContext.A06(C1073952q.class);
            listenableFutureA01 = C4E6.A03(c113085RyA02.A00());
            C24750yX.A0C(listenableFutureA01);
            c35955H8t = new C35956H8u(fbUserSession, c29931Lm, message, participantInfo, threadKey, c1073952q, str, str3, str2, 1, j);
        } else {
            C2NK c2nk = (C2NK) C1C7.A03(c1073952q.A00, fbUserSession, 16775);
            listenableFutureA01 = A01(fbUserSession, threadKey, c1073952q);
            c35955H8t = new C35955H8t(fbUserSession, c2nk, message, participantInfo, threadKey, threadSummary, c1073952q, str, str2, str3, j);
        }
        C1E6.A0C(c1073952q.A02, c35955H8t, listenableFutureA01);
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A03(FbUserSession fbUserSession, Message message, ThreadSummary threadSummary, C4MI c4mi, EnumC89274Ei enumC89274Ei, PushProperty pushProperty, String str, String str2, int i) throws JSONException {
        String strA0Z;
        String str3;
        ListenableFuture c1fj;
        C4LW c35956H8u;
        String str4;
        Object obj = threadSummary;
        String str5 = message.A1f;
        if (str5 == null) {
            this.A01.get();
            C30388EKw.A00("foa_notif_ignored", str, null, "Message id is null", str2);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c4mi.A03) {
            this.A01.get();
            strA0Z = "Already sent";
        } else {
            ThreadKey threadKey = message.A0V;
            if (threadKey == null || !A0F.contains(message.A04())) {
                this.A01.get();
                strA0Z = "Not allowed message type";
            } else {
                if (!ThreadKey.A0Y(threadKey) || C18N.A1X(C18N.A0N(this.A05), 36313119566469746L)) {
                    C200259dn c200259dn = (C200259dn) this.A0B.get();
                    if (((C40321pS) c200259dn.A00.get()).A00().A02() && ((C40331pT) c200259dn.A01.get()).A03()) {
                        C0M4 c0m4 = c200259dn.A00;
                        if (((C40321pS) c0m4.get()).A08(i) && ((C40321pS) c0m4.get()).A09(i) && !(!((C40321pS) c0m4.get()).A02(C2PZ.A00(threadKey)).A02())) {
                            if (enumC89274Ei == EnumC89274Ei.A05 || enumC89274Ei == EnumC89274Ei.A06) {
                                if (pushProperty != null) {
                                    str3 = pushProperty.A0I;
                                    if (str3 != null && "mp_msg".equalsIgnoreCase(str3)) {
                                        this.A01.get();
                                        strA0Z = AbstractC10760Rg.A0Z("Ignoring notification for type: ", str3);
                                    }
                                } else {
                                    str3 = null;
                                }
                                if (C4IA.A03(message)) {
                                    c1fj = A01(fbUserSession, threadKey, this);
                                    c35956H8u = new H8K(1, fbUserSession, message, this);
                                } else {
                                    ParticipantInfo participantInfo = message.A0L;
                                    if (participantInfo == null) {
                                        this.A01.get();
                                        strA0Z = "Sender info is null";
                                        str4 = "foa_send_notif_failed";
                                    } else {
                                        if (threadSummary == null) {
                                            this.A0A.A00();
                                            if (threadKey.A19() && C18N.A1X(C18N.A0N(this.A05), 36312857567238107L)) {
                                                try {
                                                    C113085Ry c113085RyA02 = ((C5Rw) this.A06.get()).A02(threadKey);
                                                    c113085RyA02.A02 = true;
                                                    c113085RyA02.A01 = CallerContext.A06(C1073952q.class);
                                                    C4E6 c4e6A03 = C4E6.A03(c113085RyA02.A00());
                                                    C24750yX.A0C(c4e6A03);
                                                    obj = c4e6A03.get();
                                                } catch (InterruptedException | CancellationException | ExecutionException e) {
                                                    C18960nH.A0Q(__redex_internal_original_name, e, "Unable to fetch thread summary");
                                                    this.A01.get();
                                                    C30388EKw.A00("foa_send_notif_failed", str, str5, "ThreadSummary fetch failed", str2);
                                                    obj = null;
                                                }
                                            }
                                        }
                                        this.A0A.A00();
                                        c4mi.A03();
                                        String strA01 = ((C209239xC) this.A04.get()).A01(message);
                                        boolean zContains = (C18N.A1X(C18N.A0N(this.A05), 36312857567041497L) ? A0D : A0C).contains(strA01);
                                        ImmutableList immutableList = message.A10;
                                        if (immutableList.isEmpty() && (zContains || A06(strA01))) {
                                            c1fj = C18N.A0f();
                                            C1E6.A0C(this.A02, new H8K(2, message, c1fj, this), ((Ff6) this.A09.get()).A00(fbUserSession, new FetchThreadParams(EnumC28211Dd.A04, null, ThreadCriteria.A02.A00(threadKey), null, 20, 0L, false, false, true, false, false), str5, "fetch_thread", message.A05));
                                        } else {
                                            immutableList.size();
                                            c1fj = new C1FJ(message);
                                        }
                                        c35956H8u = new C35956H8u(fbUserSession, message, obj, participantInfo, threadKey, this, str, str2, str3, 0, jCurrentTimeMillis);
                                    }
                                }
                                C1E6.A0C(this.A02, c35956H8u, c1fj);
                                return;
                            }
                            this.A01.get();
                            strA0Z = "User is in the app";
                        }
                    } else {
                        this.A01.get();
                        strA0Z = "Notif setting is off or thread is muted";
                    }
                    C30388EKw.A00(str4, str, str5, strA0Z, str2);
                }
                this.A01.get();
                strA0Z = "E2EE thread";
            }
        }
        C24750yX.A0G(strA0Z, 1);
        str4 = "foa_notif_ignored";
        C30388EKw.A00(str4, str, str5, strA0Z, str2);
    }

    public static void A04(FbUserSession fbUserSession, C1073952q c1073952q, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i, long j, long j2, boolean z, boolean z2) throws JSONException {
        String strA0Z;
        String string;
        VideoData videoData;
        Uri uri;
        String strA0k = str3;
        String str14 = str7;
        String str15 = str4;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(strA0k) || ((TextUtils.isEmpty(str15) && "text".equals(str14)) || TextUtils.isEmpty(str5))) {
            C18960nH.A0F(__redex_internal_original_name, "Empty sender name, empty message or thread id");
            c1073952q.A01.get();
            strA0Z = AbstractC10760Rg.A0Z("Empty sender name, empty message or thread id for notif type: ", str12);
        } else {
            if (!z || immutableList2 != null) {
                if (str4 != null) {
                    if (str15.equals("Sent a live location.") || str15.equals("Sent a location.")) {
                        str14 = "location";
                    }
                    if (!"text".equals(str14) && !str14.equals(XplatRemoteAsset.UNKNOWN)) {
                        str15 = null;
                    }
                }
                if ("message_reaction".equals(str14)) {
                    strA0k = AbstractC10760Rg.A0k(strA0k, "_", Long.toString(j));
                }
                Intent intentA08 = AnonymousClass001.A08(ECE.A00(464));
                intentA08.putExtra(AbstractC22351AkC.A00(86), str);
                intentA08.putExtra("sender_id", str2);
                intentA08.putExtra("message_type", str14);
                intentA08.putExtra("viewer_id", str10);
                intentA08.putExtra(ECE.A00(73), str5);
                intentA08.putExtra(ECE.A00(72), strA0k);
                intentA08.putExtra("messenger_attachment_count", immutableList3.size());
                intentA08.putExtra("messenger_timestamp", j);
                intentA08.putExtra(ECE.A00(596), z);
                intentA08.putExtra("request_sent_time", SystemClock.elapsedRealtime());
                intentA08.putExtra("messenger_message_ise2ee", z2);
                intentA08.putExtra("messenger_e2ee_thread_fbid", str11);
                if (!TextUtils.isEmpty(str8)) {
                    intentA08.putExtra("push_id", str8);
                }
                intentA08.putExtra(ECE.A00(567), str13);
                intentA08.putExtra("receipt_timestamp", j2);
                if (!TextUtils.isEmpty(str9)) {
                    intentA08.putExtra("thread_profile_pic_url", str9);
                }
                if (!TextUtils.isEmpty(str15)) {
                    intentA08.putExtra("message_text", str15);
                }
                if (z) {
                    intentA08.putExtra("messenger_group_name", str6);
                    if (immutableList2 != null && immutableList != null) {
                        intentA08.putStringArrayListExtra("messenger_group_participant_ids", AnonymousClass001.A0v(immutableList));
                        intentA08.putStringArrayListExtra("messenger_group_participants", AnonymousClass001.A0v(immutableList2));
                    }
                    if (immutableList4 != null && !immutableList4.isEmpty()) {
                        intentA08.putStringArrayListExtra("participant_profile_pic_urls", AnonymousClass001.A0v(immutableList4.subList(0, Math.min(2, immutableList4.size()))));
                    }
                }
                if (c1073952q.A06(str14)) {
                    intentA08.putExtra("media_duration_in_sec", i);
                }
                if (!immutableList3.isEmpty()) {
                    ArrayList<String> arrayListA0t = AnonymousClass001.A0t();
                    ArrayList<String> arrayListA0t2 = AnonymousClass001.A0t();
                    C4GG it = immutableList3.iterator();
                    while (it.hasNext()) {
                        Attachment attachment = (Attachment) it.next();
                        arrayListA0t2.add(attachment.A0K);
                        EnumC55002cn enumC55002cn = attachment.A04;
                        if (enumC55002cn != EnumC55002cn.IMAGE && enumC55002cn != EnumC55002cn.ANIMATED_IMAGE) {
                            if (enumC55002cn == EnumC55002cn.VIDEO && (videoData = attachment.A08) != null && (uri = videoData.A0C) != null) {
                                string = uri.toString();
                                arrayListA0t.add(string);
                                break;
                            }
                        } else {
                            AttachmentImageMap attachmentImageMap = attachment.A07.A03;
                            C4GG it2 = A0E.iterator();
                            while (it2.hasNext()) {
                                ImageUrl imageUrlA00 = attachmentImageMap.A00((C2d6) it2.next());
                                if (imageUrlA00 != null) {
                                    string = imageUrlA00.A02;
                                    arrayListA0t.add(string);
                                    break;
                                }
                            }
                        }
                    }
                    intentA08.putStringArrayListExtra("messenger_attachment_uris", arrayListA0t);
                    intentA08.putStringArrayListExtra("messenger_attachment_ids", arrayListA0t2);
                }
                ((C30383EKq) c1073952q.A08.get()).A01((Context) c1073952q.A03.get(), intentA08, fbUserSession, "MANAGE_MESSAGING");
                return;
            }
            strA0Z = "Empty group participants for group message";
            C18960nH.A0F(__redex_internal_original_name, "Empty group participants for group message");
            c1073952q.A01.get();
        }
        C24750yX.A0G(strA0Z, 1);
        C30388EKw.A00("foa_send_notif_failed", str8, strA0k, strA0Z, str13);
    }

    public static void A05(FbUserSession fbUserSession, C1073952q c1073952q, String str, String str2) {
        Intent intentA08 = AnonymousClass001.A08(ECE.A00(465));
        intentA08.putExtra(ECE.A00(73), str);
        intentA08.putExtra(ECE.A00(72), str2);
        intentA08.putExtra("request_sent_time", SystemClock.elapsedRealtime());
        ((C30383EKq) c1073952q.A08.get()).A01((Context) c1073952q.A03.get(), intentA08, fbUserSession, "MANAGE_MESSAGING");
    }

    private boolean A06(String str) {
        return "audio".equals(str) && C18N.A1X(C18N.A0N(this.A05), 36312857567107034L);
    }

    @Override // p000X.HRF
    public final void ABD(MessagingNotification messagingNotification) {
    }

    @Override // p000X.HRF
    public final void Blc(FbUserSession fbUserSession, MessagingNotification messagingNotification) throws JSONException {
        String str;
        Message message;
        String str2;
        C0M4 c0m4;
        C4MI c4mi;
        PushProperty pushProperty;
        EnumC89274Ei enumC89274Ei;
        int i;
        ThreadSummary threadSummary;
        String str3;
        C0M4 c0m42 = this.A05;
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m42.get())).Ac4(2342155866779817940L) && ((AnonymousClass466) this.A07.get()).A01()) {
            EnumC83273tb enumC83273tb = messagingNotification.A02;
            PushProperty pushProperty2 = messagingNotification.A03;
            if (pushProperty2 == null || (str = pushProperty2.A0C) == null) {
                str = "";
            }
            String strA0e = C18O.A0e();
            int iOrdinal = enumC83273tb.ordinal();
            if (iOrdinal == 0 || iOrdinal == 4) {
                NewMessageNotification newMessageNotification = (NewMessageNotification) messagingNotification;
                message = newMessageNotification.A0I;
                str2 = message.A1f;
                c0m4 = this.A01;
                c0m4.get();
                AbstractC93754aD.A1L(fbUserSession, strA0e);
                C30388EKw.A00("push_notif_received", str, str2, null, strA0e);
                c4mi = newMessageNotification.A0J;
                if (c4mi != null) {
                    pushProperty = ((MessagingNotification) newMessageNotification).A03;
                    enumC89274Ei = newMessageNotification.A0K;
                    i = newMessageNotification.A0H;
                    threadSummary = newMessageNotification.A01;
                    A03(fbUserSession, message, threadSummary, c4mi, enumC89274Ei, pushProperty, str, strA0e, i);
                    return;
                }
                c0m4.get();
                str3 = "No alert disposition set for notification";
            } else {
                if (iOrdinal != 17) {
                    return;
                }
                MessageReactionNotification messageReactionNotification = (MessageReactionNotification) messagingNotification;
                message = messageReactionNotification.A02;
                str2 = message != null ? message.A1f : null;
                c0m4 = this.A01;
                c0m4.get();
                AbstractC93754aD.A1L(fbUserSession, strA0e);
                threadSummary = null;
                C30388EKw.A00("push_notif_received", str, str2, null, strA0e);
                if (!C18N.A1X(C18N.A0N(c0m42), 36312857567565791L)) {
                    c0m4.get();
                    str3 = "Reaction readout not enabled";
                } else if (message == null) {
                    c0m4.get();
                    str3 = "No message for notification";
                } else {
                    c4mi = messageReactionNotification.A03;
                    if (c4mi != null) {
                        pushProperty = ((MessagingNotification) messageReactionNotification).A03;
                        enumC89274Ei = messageReactionNotification.A04;
                        i = 10042;
                        A03(fbUserSession, message, threadSummary, c4mi, enumC89274Ei, pushProperty, str, strA0e, i);
                        return;
                    }
                    c0m4.get();
                    str3 = "No alert disposition set for notification";
                }
            }
            C30388EKw.A00("foa_notif_ignored", str, str2, str3, strA0e);
        }
    }

    @Override // p000X.HRF
    public String getName() {
        return __redex_internal_original_name;
    }
}
