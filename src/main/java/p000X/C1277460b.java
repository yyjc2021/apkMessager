package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.60b */
/* loaded from: classes4.dex */
public final class C1277460b {
    public final /* synthetic */ C60O A00;

    public C1277460b(C60O c60o) {
        this.A00 = c60o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00c8 A[Catch: all -> 0x0368, TryCatch #0 {all -> 0x0368, blocks: (B:153:0x003a, B:155:0x003e, B:157:0x0047, B:159:0x004b, B:161:0x0057, B:163:0x005b, B:164:0x0060, B:166:0x0074, B:173:0x0089, B:176:0x0097, B:179:0x00a6, B:182:0x00ac, B:186:0x00c8, B:264:0x02d8, B:266:0x0313, B:267:0x0315, B:268:0x0340, B:181:0x00aa, B:191:0x00d8, B:193:0x00dc, B:196:0x011e, B:198:0x0124, B:200:0x0128, B:208:0x013a, B:210:0x014b, B:213:0x0153, B:271:0x0351, B:275:0x0367, B:274:0x0362, B:272:0x0357, B:214:0x0168, B:217:0x0177, B:221:0x018b, B:223:0x0191, B:224:0x019d, B:226:0x01df, B:227:0x01e3, B:229:0x0213, B:231:0x0219, B:232:0x0221, B:237:0x022b, B:239:0x0231, B:240:0x0239, B:244:0x0240, B:246:0x0246, B:247:0x024e, B:220:0x0182, B:248:0x0275, B:253:0x028a, B:254:0x02a2, B:256:0x02b3, B:258:0x02be, B:260:0x02c2, B:261:0x02c7, B:263:0x02d2, B:262:0x02ca, B:252:0x0285, B:273:0x035d), top: B:279:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0313 A[Catch: all -> 0x0368, TryCatch #0 {all -> 0x0368, blocks: (B:153:0x003a, B:155:0x003e, B:157:0x0047, B:159:0x004b, B:161:0x0057, B:163:0x005b, B:164:0x0060, B:166:0x0074, B:173:0x0089, B:176:0x0097, B:179:0x00a6, B:182:0x00ac, B:186:0x00c8, B:264:0x02d8, B:266:0x0313, B:267:0x0315, B:268:0x0340, B:181:0x00aa, B:191:0x00d8, B:193:0x00dc, B:196:0x011e, B:198:0x0124, B:200:0x0128, B:208:0x013a, B:210:0x014b, B:213:0x0153, B:271:0x0351, B:275:0x0367, B:274:0x0362, B:272:0x0357, B:214:0x0168, B:217:0x0177, B:221:0x018b, B:223:0x0191, B:224:0x019d, B:226:0x01df, B:227:0x01e3, B:229:0x0213, B:231:0x0219, B:232:0x0221, B:237:0x022b, B:239:0x0231, B:240:0x0239, B:244:0x0240, B:246:0x0246, B:247:0x024e, B:220:0x0182, B:248:0x0275, B:253:0x028a, B:254:0x02a2, B:256:0x02b3, B:258:0x02be, B:260:0x02c2, B:261:0x02c7, B:263:0x02d2, B:262:0x02ca, B:252:0x0285, B:273:0x035d), top: B:279:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0346  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C60U c60u, C180688eh c180688eh) {
        ThreadKey threadKey;
        List listA05;
        Object obj;
        Message message;
        boolean z;
        ImmutableList immutableList;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        List list;
        Number number;
        C60O c60o = this.A00;
        C0M4 c0m4 = c60o.A0L.A00;
        ((MessagingPerformanceLogger) c0m4.get()).A0g("threadview_row_generation_start");
        ThreadSummary threadSummary = c60u.A03;
        if (threadSummary != null || c60u.A08 != null) {
            C02M.A05("ThreadViewMessagesFragment.computeRowItems", 878819706);
            try {
                if (threadSummary != null) {
                    MessagesCollection messagesCollection = c60u.A01;
                    if (messagesCollection != null && messagesCollection.A01.size() >= 4 && (number = c60o.A0C) != null) {
                        C60Q c60q = c60u.A04.A03;
                        if (number.equals(c60q.A00) && c60q.A01 != null) {
                            C60O.A05(c60o, c60u, c180688eh);
                            C02M.A00(-510844416);
                        }
                    }
                    c60o.A0B = C60O.A02(c60u);
                    C60Y c60y = c60u.A04;
                    c60o.A0C = c60y.A03.A02;
                    threadKey = c60o.A02;
                    if (messagesCollection != null) {
                        z2 = messagesCollection.A02;
                        z3 = messagesCollection.A03;
                        if (!messagesCollection.A01.isEmpty()) {
                            z4 = true;
                            if (z2) {
                            }
                            FbUserSession fbUserSession = c60o.A0G;
                            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                            z5 = c60u.A09;
                            if (!z5 || z2) {
                                z6 = false;
                                if (messagesCollection == null || messagesCollection.A01.isEmpty()) {
                                    z7 = false;
                                    MessageDeepLinkInfo messageDeepLinkInfo = c180688eh.A01;
                                    C6HM c6hm = (C6HM) c60o.A0N.A00.get();
                                    Context context = c60o.A0E;
                                    ImmutableList immutableList2 = c60o.A0B;
                                    C24750yX.A0B(immutableList2);
                                    ImmutableSet immutableSet = c180688eh.A05;
                                    ImmutableList immutableList3 = c180688eh.A04;
                                    ImmutableList immutableList4 = c180688eh.A03;
                                    ImmutableCollection immutableCollection = c180688eh.A02;
                                    MontageBucketInfo montageBucketInfo = c180688eh.A00;
                                    boolean zA00 = c60o.A0A.A00(20);
                                    boolean z8 = c180688eh.A06;
                                    listA05 = c6hm.A05(context, fbUserSession, C60O.A00(c60o, c60u), threadSummary, montageBucketInfo, c60y, messageDeepLinkInfo, c60o.A0A, immutableList4, immutableCollection, immutableList2, immutableList3, immutableSet, c60o.A0W, messageDeepLinkInfo != null ? messageDeepLinkInfo.A01 : -1L, z2, z3, zA00, z4, z7, z6, z8, z5, c60o.A0D);
                                } else {
                                    z7 = true;
                                    if (z3) {
                                    }
                                    MessageDeepLinkInfo messageDeepLinkInfo2 = c180688eh.A01;
                                    C6HM c6hm2 = (C6HM) c60o.A0N.A00.get();
                                    Context context2 = c60o.A0E;
                                    ImmutableList immutableList22 = c60o.A0B;
                                    C24750yX.A0B(immutableList22);
                                    ImmutableSet immutableSet2 = c180688eh.A05;
                                    ImmutableList immutableList32 = c180688eh.A04;
                                    ImmutableList immutableList42 = c180688eh.A03;
                                    ImmutableCollection immutableCollection2 = c180688eh.A02;
                                    MontageBucketInfo montageBucketInfo2 = c180688eh.A00;
                                    boolean zA002 = c60o.A0A.A00(20);
                                    boolean z82 = c180688eh.A06;
                                    listA05 = c6hm2.A05(context2, fbUserSession, C60O.A00(c60o, c60u), threadSummary, montageBucketInfo2, c60y, messageDeepLinkInfo2, c60o.A0A, immutableList42, immutableCollection2, immutableList22, immutableList32, immutableSet2, c60o.A0W, messageDeepLinkInfo2 != null ? messageDeepLinkInfo2.A01 : -1L, z2, z3, zA002, z4, z7, z6, z82, z5, c60o.A0D);
                                }
                            } else {
                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                if (mobileConfigUnsafeContext.Ac4(36322027321248271L)) {
                                    if (messagesCollection == null || (list = messagesCollection.A01) == null) {
                                        list = C17700kr.A00;
                                    }
                                    z6 = true;
                                    if (list.size() >= mobileConfigUnsafeContext.AxT(C1DO.A0A, 36603502298012548L, 20L)) {
                                    }
                                    if (messagesCollection == null) {
                                        z7 = false;
                                        MessageDeepLinkInfo messageDeepLinkInfo22 = c180688eh.A01;
                                        C6HM c6hm22 = (C6HM) c60o.A0N.A00.get();
                                        Context context22 = c60o.A0E;
                                        ImmutableList immutableList222 = c60o.A0B;
                                        C24750yX.A0B(immutableList222);
                                        ImmutableSet immutableSet22 = c180688eh.A05;
                                        ImmutableList immutableList322 = c180688eh.A04;
                                        ImmutableList immutableList422 = c180688eh.A03;
                                        ImmutableCollection immutableCollection22 = c180688eh.A02;
                                        MontageBucketInfo montageBucketInfo22 = c180688eh.A00;
                                        boolean zA0022 = c60o.A0A.A00(20);
                                        boolean z822 = c180688eh.A06;
                                        listA05 = c6hm22.A05(context22, fbUserSession, C60O.A00(c60o, c60u), threadSummary, montageBucketInfo22, c60y, messageDeepLinkInfo22, c60o.A0A, immutableList422, immutableCollection22, immutableList222, immutableList322, immutableSet22, c60o.A0W, messageDeepLinkInfo22 != null ? messageDeepLinkInfo22.A01 : -1L, z2, z3, zA0022, z4, z7, z6, z822, z5, c60o.A0D);
                                    }
                                }
                            }
                        }
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                    z4 = false;
                    FbUserSession fbUserSession2 = c60o.A0G;
                    InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                    z5 = c60u.A09;
                    if (z5) {
                        z6 = false;
                        if (messagesCollection == null) {
                        }
                    }
                } else {
                    List list2 = c60u.A08;
                    if (list2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    threadKey = c60o.A02;
                    C6HM c6hm3 = (C6HM) C273418w.A0D(c60o.A0N);
                    Context context3 = c60o.A0E;
                    FbUserSession fbUserSession3 = c60o.A0G;
                    C60Y c60y2 = c60u.A04;
                    List listA052 = AbstractC29301Ir.A05(list2);
                    C24750yX.A0C(listA052);
                    ImmutableSet immutableSet3 = c180688eh.A05;
                    ImmutableCollection immutableCollection3 = c180688eh.A02;
                    ThreadKey threadKey2 = c60o.A02;
                    User user = c60u.A05;
                    InterfaceC182638if interfaceC182638ifA00 = C60O.A00(c60o, c60u);
                    C24750yX.A0G(c60y2, 2);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C273418w.A0G(c6hm3.A01);
                    if (((!ThreadKey.A0q(threadKey2) || user == null || (user.A0D() && (immutableList = user.A0t) != null && immutableList.contains(FL3.COMMERCE_NUX_ENABLED))) ? false : true) && interfaceC182638ifA00 != null) {
                        AbstractC29061Hl.A06(fbUserSession3, 65584);
                        C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession3, 16670);
                        if (threadKey2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        C5TN c5tnA03 = C5TM.A03(user);
                        if (c5tnA03 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        if (user == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        InterfaceC78183kB interfaceC78183kBA0Q = c36571hz.A0Q(user);
                        C24750yX.A0C(interfaceC78183kBA0Q);
                        arrayListA0t.add(new C177388Up(interfaceC182638ifA00, EnumC28011By.A0S, threadKey2, c5tnA03, interfaceC78183kBA0Q, false));
                    }
                    AbstractC29061Hl.A06(fbUserSession3, 68326);
                    int size = listA052.size();
                    for (int i = 0; i < size; i++) {
                        Message message2 = (Message) listA052.get(i);
                        if (i == 0) {
                            message = null;
                            z = true;
                        } else {
                            message = (Message) listA052.get(i - 1);
                            z = false;
                        }
                        if (C181358gA.A01(message2, message, z)) {
                            arrayListA0t.add(new C178098Yy(C2A7.A00(message2)));
                        }
                        Integer num = C0RG.A00;
                        c6hm3.A02.A00.get();
                        boolean zA15 = AbstractC12100Xa.A15(immutableSet3, message2.A1q);
                        C0M4 c0m42 = c6hm3.A00.A00;
                        ImmutableList immutableListA0E = ((C83343tv) c0m42.get()).A0E(message2);
                        AudioAttachmentData audioAttachmentDataA0A = ((C83343tv) c0m42.get()).A0A(message2, null);
                        VideoAttachmentData videoAttachmentDataA0C = ((C83343tv) c0m42.get()).A0C(message2);
                        C8Z6 c8z6 = new C8Z6();
                        c8z6.A03 = message2;
                        c8z6.A0e = true;
                        c8z6.A0m = zA15;
                        if (immutableListA0E == null) {
                            immutableListA0E = ImmutableList.m410of();
                        }
                        c8z6.A0R = immutableListA0E;
                        c8z6.A01 = audioAttachmentDataA0A;
                        c8z6.A02 = videoAttachmentDataA0C;
                        c8z6.A0F = num;
                        c8z6.A0a = true;
                        c8z6.A0E = num;
                        c8z6.A00 = 0;
                        c8z6.A0Q = message2.A1u;
                        c8z6.A09 = EnumC113165Sn.values()[message2.A1R.intValue()];
                        c8z6.A0X = message2.A2F;
                        c8z6.A0U = message2.A25;
                        c8z6.A0G = message2.A1Q;
                        ImmutableList immutableList5 = message2.A10;
                        c8z6.A0J = (immutableList5 == null || immutableList5.isEmpty()) ? null : ((Attachment) immutableList5.get(0)).A0G;
                        c8z6.A0K = (immutableList5 == null || immutableList5.isEmpty()) ? null : ((Attachment) immutableList5.get(0)).A0O;
                        c8z6.A0I = (immutableList5 == null || immutableList5.isEmpty()) ? null : ((Attachment) immutableList5.get(0)).A0C;
                        C181488gO c181488gO = new C181488gO(c8z6);
                        C131016Ek c131016EkA00 = C8ZA.A00(context3, fbUserSession3, c181488gO);
                        C8Z6 c8z62 = new C8Z6(c181488gO);
                        c8z62.A0C = c131016EkA00;
                        arrayListA0t.add(new C181488gO(c8z62));
                        c6hm3.A06.A00.get();
                    }
                    C182978jK c182978jK = (C182978jK) c60y2.A05.A02(null, C182978jK.class);
                    ImmutableList immutableListM410of = (threadKey2 == null || c182978jK == null) ? ImmutableList.m410of() : ImmutableList.m411of((Object) new AnonymousClass957(QuickReplyLoggingType.A06, threadKey2, c182978jK.A00, null, "", null, true, c182978jK.A02));
                    C24750yX.A0C(immutableListM410of);
                    arrayListA0t.addAll(immutableListM410of);
                    arrayListA0t.addAll(immutableCollection3);
                    if (!arrayListA0t.isEmpty() && (obj = arrayListA0t.get(arrayListA0t.size() - 1)) != null) {
                        arrayListA0t.add(obj instanceof C181708gt ? new C181438gI(1) : new C181438gI());
                    }
                    listA05 = AbstractC29301Ir.A05(arrayListA0t);
                    C24750yX.A0C(listA05);
                }
                C60O.A03(threadKey, c60o, listA05);
                C02M.A00(-510844416);
            } catch (Throwable th) {
                C02M.A00(-736935607);
                throw th;
            }
        }
        ((MessagingPerformanceLogger) c0m4.get()).A0g("threadview_row_generation_end");
    }

    public void A01(C60U c60u, C180688eh c180688eh) {
        int i;
        C60O c60o = this.A00;
        C0M4 c0m4 = c60o.A0L.A00;
        ((MessagingPerformanceLogger) c0m4.get()).A0g("threadview_row_generation_for_pending_start");
        C02M.A05("ThreadViewFragmentViewModel.computeRowItemsForPendingSendImpl", -1929491617);
        try {
            if (c60u.A03 == null && c60u.A08 == null) {
                i = 255881493;
            } else {
                C60O.A05(c60o, c60u, c180688eh);
                i = -2124564861;
            }
            C02M.A00(i);
            ((MessagingPerformanceLogger) c0m4.get()).A0g("threadview_row_generation_for_pending_end");
        } catch (Throwable th) {
            C02M.A00(1020695523);
            throw th;
        }
    }
}
